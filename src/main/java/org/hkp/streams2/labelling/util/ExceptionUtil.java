package org.hkp.streams2.labelling.util;

import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

public class ExceptionUtil {
    public static String exceptionToString(Exception e, Logger logger){
        try (StringWriter sw = new StringWriter();
             PrintWriter pw = new PrintWriter(sw);){
            e.printStackTrace(pw);
            return sw.toString();
        } catch (IOException ex) {
            logger.error("StringWriter exception: {}", ex);
        }
        return null;
    }
}
