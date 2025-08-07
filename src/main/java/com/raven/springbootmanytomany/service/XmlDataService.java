package com.raven.springbootmanytomany.service;

import com.raven.springbootmanytomany.entity.XmlData;
import com.raven.springbootmanytomany.repository.XmlDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class XmlDataService {

    @Autowired
    private XmlDataRepository xmlDataRepository;

    public XmlData saveXml(String xmlContent) {
        XmlData xmlData = new XmlData();
        xmlData.setXmlContent(xmlContent);
        return xmlDataRepository.save(xmlData);
    }

    public Optional<XmlData> getXmlById(Long id) {
        return xmlDataRepository.findById(id);
    }
}