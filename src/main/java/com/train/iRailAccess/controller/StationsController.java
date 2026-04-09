package com.train.iRailAccess.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.train.iRailAccess.model.Stations;
import com.train.iRailAccess.responseClass.AddStations;
import com.train.iRailAccess.service.StationService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/ev")
public class StationsController {
	
	@Autowired
	private StationService stationService;
	
	@GetMapping("getAllStation")
	public ResponseEntity<String> getStationList()
	{
		return stationService.getAllStations();
		
	}
	
	@GetMapping("/chargerId/{stationCode}")
	public ResponseEntity<String> findById(@PathVariable String stationCode)
	{
		 return stationService.findByStationCode(stationCode);

		
	}
	
	
	@PostMapping("addStation")

	public ResponseEntity<String> addStationsDetails(@RequestBody Stations addStation)
	{
	 stationService.addStation(addStation);
	 return new ResponseEntity<>("Station is created", HttpStatus.CREATED);
		
		
	}
	

}
