package org.hkp.streams2.base.s3;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.Protocol;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.S3ClientOptions;
import com.amazonaws.services.s3.model.*;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.util.FileUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class S3Util {

    private final Logger logger = LogManager.getLogger(S3Util.class);

    @Value("${s3.endPoint}")
    private String endPoint;

    @Value("${s3.bucketName}")
    private String bucketName;
    @Value("${s3.bucketNameForHousekeep}")
    private String bucketNameForHousekeep;
    @Value("${s3.endpointForHousekeep}")
    private String endPointForHousekeep;

    @Value("${s3.accessKey}")
    private String accessKey;

    @Value("${s3.secretKey}")
    private String secretKey;

    @Value("${s3.protocol}")
    private String protocol;


    public AmazonS3 getS3Client() {

        ClientConfiguration config = new ClientConfiguration();
        config.setMaxConnections(200);
        System.setProperty("com.amazonaws.sdk.disableCertChecking", "true");
        config.setProtocol("http".equals(protocol) ? Protocol.HTTP : Protocol.HTTPS);

        AmazonS3 s3Client = new AmazonS3Client(new BasicAWSCredentials(accessKey, secretKey), config);
        s3Client.setEndpoint(endPoint);
        s3Client.setS3ClientOptions(S3ClientOptions.builder().setPathStyleAccess(true).disableChunkedEncoding().build());

        BucketVersioningConfiguration bucketVersioningConfiguration = new BucketVersioningConfiguration("Enabled");
        s3Client.setBucketVersioningConfiguration(new SetBucketVersioningConfigurationRequest(bucketName, bucketVersioningConfiguration));


        System.out.println("Bucket versioning is enabled successfully");

        return s3Client;
    }

    public AmazonS3 getS3ClientForHousekeep() {

        ClientConfiguration config = new ClientConfiguration();
        config.setMaxConnections(200);
        System.setProperty("com.amazonaws.sdk.disableCertChecking", "true");
        config.setProtocol("http".equals(protocol) ? Protocol.HTTP : Protocol.HTTPS);

        AmazonS3 s3Client = new AmazonS3Client(new BasicAWSCredentials(accessKey, secretKey), config);
        s3Client.setEndpoint(endPointForHousekeep);
        s3Client.setS3ClientOptions(S3ClientOptions.builder().setPathStyleAccess(true).disableChunkedEncoding().build());

        BucketVersioningConfiguration bucketVersioningConfiguration = new BucketVersioningConfiguration("Enabled");
        s3Client.setBucketVersioningConfiguration(new SetBucketVersioningConfigurationRequest(bucketNameForHousekeep, bucketVersioningConfiguration));


        System.out.println("Bucket versioning is enabled successfully");

        return s3Client;
    }

    public void uploadFileByPart(String s3Key, File file) {
        uploadFileByPart(bucketName, s3Key, file);
    }

    public void uploadFileByPart(String bucketName, String s3Key, File file) {
        AmazonS3 s3 = getS3Client();

        long size = file.length();
        int minPartSize = 10 * 1024 * 1024;
        List<Long> positions = Collections.synchronizedList(new ArrayList<>());
        long filePosition = 0;
        while (filePosition < size) {
            positions.add(filePosition);
            filePosition += Math.min(minPartSize, (size - filePosition));
        }

        // for empty file, direct upload using putObject
        if (size == 0) {
            s3.putObject(new PutObjectRequest(bucketName, s3Key, file));
        } else {

            logger.info("total size：{}, segments: {} ", size, positions.size());
            List<PartETag> partETags = Collections.synchronizedList(new ArrayList<>());
            InitiateMultipartUploadRequest initRequest = new InitiateMultipartUploadRequest(bucketName, s3Key);
            InitiateMultipartUploadResult initResponse = s3.initiateMultipartUpload(initRequest);
            logger.info("upload starting");
            long begin = System.currentTimeMillis();
            try (FileInputStream fis = new FileInputStream(file)) {
                for (int i = 0; i < positions.size(); i++) {
                    long time1 = System.currentTimeMillis();
                    UploadPartRequest uploadRequest = new UploadPartRequest()
                            .withBucketName(bucketName)
                            .withKey(s3Key)
                            .withUploadId(initResponse.getUploadId())
                            .withPartNumber(i + 1)
                            .withInputStream(fis)
                            .withPartSize(Math.min(minPartSize, (size - positions.get(i))));
                    partETags.add(s3.uploadPart(uploadRequest).getPartETag());
                    long time2 = System.currentTimeMillis();
                    logger.info("the {} segment has been uploaded, cost time：{} ", i + 1, (time2 - time1));
                }

                // upload finished, merge file
                CompleteMultipartUploadRequest compRequest = new CompleteMultipartUploadRequest(bucketName, s3Key,
                        initResponse.getUploadId(), partETags);
                s3.completeMultipartUpload(compRequest);
            } catch (Exception e) {
                s3.abortMultipartUpload(new AbortMultipartUploadRequest(bucketName, s3Key, initResponse.getUploadId()));
                logger.error("Failed to upload, {}", e.getMessage());
            }
            long end = System.currentTimeMillis();
            logger.info("total upload time：{}", (end - begin));
        }
    }

    public void uploadFileToS3(String s3Key, File file) {
        logger.info("to be uploaded File Path: {}", s3Key);
        AmazonS3 s3Client = getS3Client();
        s3Client.putObject(new PutObjectRequest(bucketName, s3Key, file));
    }

    public void uploadFileToS3(String s3Key, MultipartFile multipartFile) throws Exception {
        logger.info("to be uploaded File Path: {}", s3Key);
        File file = FileUtil.multipartFileToFile(multipartFile);
        AmazonS3 s3Client = getS3Client();
        s3Client.putObject(new PutObjectRequest(bucketName, s3Key, file));
    }

    public void uploadFileToS3(String s3Key, byte[] contentBytes) {
        logger.info("to be uploaded File Path: {}", s3Key);
        AmazonS3 s3Client = getS3Client();
        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentLength(contentBytes.length);
        s3Client.putObject(new PutObjectRequest(bucketName, s3Key, new ByteArrayInputStream(contentBytes), metadata));
    }

    public void uploadFileInputStreamToS3(String s3Key, InputStream is) throws IOException {
        logger.info("to be uploaded File Path: {}", s3Key);
        AmazonS3 s3Client = getS3Client();
        ObjectMetadata metadata = new ObjectMetadata();
        byte[] contentBytes = IOUtils.toByteArray(is);
        metadata.setContentLength(contentBytes.length);
        s3Client.putObject(new PutObjectRequest(bucketName, s3Key, is, metadata));
    }

    public void removeObjectFromS3(String path) {
        removeObjectFromS3(bucketNameForHousekeep, path);
    }

    public void removeObjectFromS3(String bucketName, String path) {
        AmazonS3 s3Client = getS3ClientForHousekeep();
        DeleteObjectRequest req = new DeleteObjectRequest(bucketName, path);
        s3Client.deleteObject(req);
    }

    public S3Object getObjectFromS3(String path) {
        return getObjectFromS3(bucketName, path);
    }

    public byte[] getObjectBytesFromS3(String path) throws IOException {
        S3Object s3Object = getObjectFromS3(bucketName, path);
        return s3Object.getObjectContent().readAllBytes();
    }

    public S3Object getObjectFromS3(String bucketName, String path) {
        AmazonS3 s3Client = getS3Client();
        GetObjectRequest getObjectRequest = new GetObjectRequest(bucketName, path);
        return s3Client.getObject(getObjectRequest);
    }

}
