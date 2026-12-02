package com.smartdoc.extractor.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.File;
import java.io.IOException;

public class PdfExtractionService {

    public String extractText(File file) throws IOException {

        try (PDDocument pdDocument = Loader.loadPDF(file)) {

        PDFTextStripper pdfTextStripper;
        }
        return null;

    }
}
