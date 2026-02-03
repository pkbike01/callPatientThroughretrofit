package com.callPatientServiceThroughRetrofitCall;

import java.util.Map;

public class FileTypeUtil {

    private static final Map<String, String> MIME_TYPES = Map.ofEntries(
        Map.entry("pdf", "application/pdf"),
        Map.entry("png", "image/png"),
        Map.entry("jpg", "image/jpeg"),
        Map.entry("jpeg", "image/jpeg"),
        Map.entry("gif", "image/gif"),
        Map.entry("txt", "text/plain"),
        Map.entry("csv", "text/csv"),
        Map.entry("json", "application/json"),
        Map.entry("xml", "application/xml"),
        Map.entry("zip", "application/zip")
    );

    public static String getMimeType(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "application/octet-stream";
        }

        String extension = fileName.substring(fileName.lastIndexOf('.') + 1)
                                     .toLowerCase();

        return MIME_TYPES.getOrDefault(extension, "application/octet-stream");
    }
    
    
//    return ResponseEntity.ok()
//            .header(HttpHeaders.CONTENT_TYPE, FileTypeUtil.getMimeType(fileName))
//            .body(resource);
}
