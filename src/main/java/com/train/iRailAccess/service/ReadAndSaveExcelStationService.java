package com.train.iRailAccess.service;

import java.io.IOException;

import org.springframework.http.ResponseEntity;

public interface ReadAndSaveExcelStationService {

	ResponseEntity<String> readAndWriteExcelStationDeatils() throws IOException;

}
