package com.train.iRailAccess.service;

import java.io.IOException;

import org.springframework.http.ResponseEntity;

import com.opencsv.exceptions.CsvValidationException;

public interface ReadAndSaveStationService {

	ResponseEntity<String> readAndSaveStations() throws CsvValidationException, RuntimeException, IOException;


}
