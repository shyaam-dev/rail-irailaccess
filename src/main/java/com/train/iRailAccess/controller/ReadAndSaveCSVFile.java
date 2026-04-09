package com.train.iRailAccess.controller;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.opencsv.exceptions.CsvValidationException;
import com.train.iRailAccess.repository.StationsRepository;
import com.train.iRailAccess.service.ReadAndSaveStationService;

import ch.qos.logback.core.joran.spi.HttpUtil.RequestMethod;
@RestController
@RequestMapping("/stationsCSV")
public class ReadAndSaveCSVFile {
	/*
	
	@Value("${app.file.upload-path}")
    private String uploadDir;
	
	@Autowired
	private StationsRepository stationsRepository; 
	
	@Autowired
	private ReadAndSaveStationService readAndSaveStationService;
	
	@GetMapping("/csv")
	public ResponseEntity<String> readAndSaveCSVFile() throws CsvValidationException, RuntimeException, IOException
	{
		
		 readAndSaveStationService.readAndSaveStations();
		
		return ResponseEntity.ok("Data write to the db");
	}
*/
}
