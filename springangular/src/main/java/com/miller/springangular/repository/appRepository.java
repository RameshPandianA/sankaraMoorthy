package com.miller.springangular.repository;


import com.miller.springangular.model.appModel;

import org.springframework.data.jpa.repository.JpaRepository;

public interface appRepository extends JpaRepository<appModel, Long> {
}