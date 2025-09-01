package org.hkp.streams2.base.util;

import org.apache.commons.io.FileUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;

public class FileUtil {

    /**
     * MultipartFile to File
     */
    public static File multipartFileToFile(MultipartFile file) throws Exception {
        File toFile = null;
        if (file.equals("") || file.getSize() <= 0) {
            file = null;
        } else {
            InputStream ins = null;
            ins = file.getInputStream();
            toFile = new File(file.getOriginalFilename());
            OutputStream os = new FileOutputStream(toFile);
            int bytesRead = 0;
            byte[] buffer = new byte[8192];
            while ((bytesRead = ins.read(buffer, 0, 8192)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            os.close();
            ins.close();
        }
        return toFile;
    }

    public static void moveFileFromDir(File sourceDir, File targetDir) {
        try {
            if (sourceDir.isFile()) {
                FileUtils.copyFile(sourceDir, targetDir);
                FileUtils.delete(sourceDir);
            } else {
                FileUtils.copyDirectory(sourceDir, targetDir);
                FileUtils.deleteDirectory(sourceDir);
            }
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    public static void deleteFileFromDir(File file) {
        if (file.isDirectory()) {
            File[] fileList = file.listFiles();
            if (fileList != null) {
                for (File item : fileList) {
                    if (file.isDirectory()) {
                        deleteFileFromDir(item);
                    }
                }
            }
        }
        if (!file.delete()) throw new RuntimeException("file: " + file.getPath() + " is not deleted");
    }

    public static void deleteFileByPath(String filePath) {
        File file = new File(filePath);
        deleteFileFromDir(file);
    }
}
