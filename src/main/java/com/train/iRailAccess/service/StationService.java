package com.train.iRailAccess.service;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.train.iRailAccess.model.Stations;
import com.train.iRailAccess.responseClass.AddStations;

@Component
public interface StationService {
	
	 ResponseEntity<String> getAllStations();

	//ResponseEntity<String> findByStationCode(Stations stationCode);

	ResponseEntity<String> addStation(Stations addStations);

	//ResponseEntity<String> findByStationCode(String stationCode);

	//ResponseEntity<String> findByStationCode(Stations stationCode);

	ResponseEntity<String> findByStationCode(String stationCode);


}
