package com.example.aisupport.service;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class PdfService {

    @Value("classpath:docs/FAQService.pdf")
    private Resource pdf;

    public List<Document> read() {
        var config = PdfDocumentReaderConfig.builder()
                .withPagesPerDocument(1)
                .build();

        return new PagePdfDocumentReader(pdf, config).read();
    }
}
