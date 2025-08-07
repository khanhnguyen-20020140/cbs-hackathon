//package com.raven.springbootmanytomany.generatePdf;
//
//import org.apache.poi.xwpf.usermodel.*;
//import java.io.*;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//public class WordToPdf {
//
//    public static void main(String[] args) throws Exception {
//        // JSON data
//        Map<String, String> data = new HashMap<>();
//        data.put("landlord_name", "Louise Landlord");
//        data.put("landlord_birthPlace", "Budapest");
//        data.put("landlord_birthDate", "1978-12-01");
////        data.put("tenant_name", "Thomas Tenant");
////        data.put("tenant_birthPlace", "Budapest");
////        data.put("tenant_birthDate", "1980-01-01");
//
//        // Load the Word template
//        FileInputStream fis = new FileInputStream("C:\\Users\\ADMIN\\KhanhNguyenTutorials\\springbootmanytomany\\src\\main\\resources\\template.docx");
//        XWPFDocument document = new XWPFDocument(fis);
//
//        // Replace placeholders in the document
//        for (XWPFParagraph paragraph : document.getParagraphs()) {
//            StringBuilder fullText = new StringBuilder();
//            List<XWPFRun> runs = paragraph.getRuns();
//
//            // Concatenate the text from all runs
//            for (XWPFRun run : runs) {
//                fullText.append(run.getText(0));
//            }
//
//            String paragraphText = fullText.toString();
//
//            // Check if the paragraph contains placeholders
//            for (Map.Entry<String, String> entry : data.entrySet()) {
//                if (paragraphText.contains("{" + entry.getKey() + "}")) {
//                    paragraphText = paragraphText.replace("{" + entry.getKey() + "}", entry.getValue());
//
//                    // Clear existing runs
//                    for (int i = runs.size() - 1; i >= 0; i--) {
//                        paragraph.removeRun(i);
//                    }
//
//                    // Set the updated text in a single run
//                    XWPFRun newRun = paragraph.createRun();
//                    newRun.setText(paragraphText);
//                    break;
//                }
//            }
//        }
//
//
//        // Save the modified Word document
//        FileOutputStream fos = new FileOutputStream("C:\\Users\\ADMIN\\KhanhNguyenTutorials\\springbootmanytomany\\src\\main\\resources\\output.docx");
//        document.write(fos);
//        fos.close();
//        document.close();
//
//        // Convert the Word document to PDF
////        convertWordToPdf("output.docx", "output.pdf");
//    }
//
//    public static void convertWordToPdf(String wordPath, String pdfPath) throws Exception {
//        // Use a library like Apache PDFBox or Aspose for a seamless Word-to-PDF conversion.
//        // Below is an example using Aspose.Words (requires a license):
//        /*
//        com.aspose.words.Document doc = new com.aspose.words.Document(wordPath);
//        doc.save(pdfPath, com.aspose.words.SaveFormat.PDF);
//        */
//        System.out.println("Word document converted to PDF: " + pdfPath);
//    }
//}
