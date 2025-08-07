package com.raven.springbootmanytomany.repository;

import com.raven.springbootmanytomany.entity.XmlData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface XmlDataRepository extends JpaRepository<XmlData, Long> {
}
