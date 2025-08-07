//package com.raven.springbootmanytomany.controller;
//import com.raven.springbootmanytomany.entity.XmlData;
//import com.raven.springbootmanytomany.service.XmlDataService;
//import org.apache.fop.apps.FopFactory;
//import org.apache.fop.apps.FOUserAgent;
//import org.apache.fop.apps.MimeConstants;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import javax.xml.transform.*;
//import javax.xml.transform.sax.SAXResult;
//import javax.xml.transform.stream.StreamResult;
//import javax.xml.transform.stream.StreamSource;
//import java.io.*;
//import java.util.Base64;
//
//@RestController
//@RequestMapping("/api/xml")
//public class XmlDataController {
//
//    @Autowired
//    XmlDataService xmlDataService;
//
//
//    @GetMapping("/{id}/pdf-base64")
//    public ResponseEntity<byte[]> getPdfAsBase64(@PathVariable Long id) {
//        try {
//            // Tạo nội dung XSLT trực tiếp trong mã Java
//            XmlData xmlData = xmlDataService.getXmlById(id)
//                    .orElseThrow(() -> new RuntimeException("XML data not found"));
//
//            String xsltContent =
//                    "<xsl:stylesheet xmlns:xsl=\"http://www.w3.org/1999/XSL/Transform\" version=\"1.0\">" +
//                            "    <xsl:template match=\"/\">" +
//                            "        <fo:root xmlns:fo=\"http://www.w3.org/1999/XSL/Format\">" +
//                            "            <fo:layout-master-set>" +
//                            "                <fo:simple-page-master master-name=\"A4\" page-height=\"29.7cm\" page-width=\"21cm\" margin=\"2cm\">" +
//                            "                    <fo:region-body/>" +
//                            "                </fo:simple-page-master>" +
//                            "            </fo:layout-master-set>" +
//                            "            <fo:page-sequence master-reference=\"A4\">" +
//                            "                <fo:flow flow-name=\"xsl-region-body\">" +
//                            "                    <fo:block font-family=\"Arial\" font-size=\"12pt\">" +
//                            "                        <xsl:for-each select=\"employees/employee\">" +
//                            "                            <fo:block>" +
//                            "                                <xsl:value-of select=\"name\"/> - <xsl:value-of select=\"department\"/>" +
//                            "                            </fo:block>" +
//                            "                        </xsl:for-each>" +
//                            "                    </fo:block>" +
//                            "                </fo:flow>" +
//                            "            </fo:page-sequence>" +
//                            "        </fo:root>" +
//                            "    </xsl:template>" +
//                            "</xsl:stylesheet>";
//
//
//            // Tạo FopFactory và các thành phần cần thiết
//            FopFactory fopFactory = FopFactory.newInstance(new File(".").toURI());
//            FOUserAgent foUserAgent = fopFactory.newFOUserAgent();
//
//            // Lưu PDF tạm thời trong bộ nhớ
//            ByteArrayOutputStream out = new ByteArrayOutputStream();
//            var fop = fopFactory.newFop(MimeConstants.MIME_PDF, foUserAgent, out);
//
//            // Tạo Transformer từ nội dung XSLT
//            TransformerFactory transformerFactory = TransformerFactory.newInstance();
//            Transformer transformer = transformerFactory.newTransformer(new StreamSource(new StringReader(xsltContent)));
//
//            // Chuyển đổi XML thành PDF
//            transformer.transform(new StreamSource(new StringReader(xmlData.getXmlContent())), new SAXResult(fop.getDefaultHandler()));
//
//            // Trả PDF dưới dạng byte array
//            byte[] pdfBytes = out.toByteArray();
//            return ResponseEntity.ok()
//                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=document.pdf")
//                    .contentType(MediaType.APPLICATION_PDF)
//                    .body(pdfBytes);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500).body(null);
//        }
//    }
//}
