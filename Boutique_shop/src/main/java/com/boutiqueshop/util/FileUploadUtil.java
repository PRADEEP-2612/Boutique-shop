package com.boutiqueshop.util;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.Part;

public class FileUploadUtil {

    // Save uploaded file and return relative path
    public static String saveFile(Part filePart, String uploadDirPath) throws IOException {
        if (filePart == null || filePart.getSize() == 0) return null;

        String fileName = PathUtil.getFileName(filePart);
        fileName = fileName.replaceAll("[\\\\/:*?\"<>|() ]", "_"); // sanitize filename

        File uploadDir = new File(uploadDirPath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        String filePath = uploadDirPath + File.separator + fileName;
        filePart.write(filePath);

        return "images/" + fileName; // store in DB
    }

    // Delete file from server
    public static boolean deleteFile(String relativePath, ServletContext context) {
        if (relativePath == null) return false;
        String absolutePath = context.getRealPath("/") + relativePath.replace("/", File.separator);
        File file = new File(absolutePath);
        return file.exists() && file.delete();
    }
}
