package com.train.iRailAccess.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.opencsv.exceptions.CsvValidationException;
import com.train.iRailAccess.repository.StationsRepository;
import com.train.iRailAccess.service.ReadAndSaveExcelStationService;
import com.train.iRailAccess.service.ReadAndSaveStationService;

@RestController
@RequestMapping("/stationsDetails")
public class readAndSaveStationDetails {
	/*
	@Value("${app.file.upload-path}")
    private String uploadDir;
	
	@Autowired
	private StationsRepository stationsRepository; 
	
	@Autowired
	private ReadAndSaveExcelStationService readAndSaveExcelStationService;
	
	@GetMapping("/upload")
	public ResponseEntity<String> readAndSaveExcelStationDetails() throws CsvValidationException, RuntimeException, IOException
	{
		
		readAndSaveExcelStationService.readAndWriteExcelStationDeatils();
		
		return ResponseEntity.ok("Excel Data write to the db");
	}
*/

}
