package com.train.iRailAccess.serviceImplementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.train.iRailAccess.model.StationLoop;
import com.train.iRailAccess.model.Stations;
import com.train.iRailAccess.repository.StationsRepository;
import com.train.iRailAccess.responseClass.AddStations;
import com.train.iRailAccess.responseClass.StationLoopResponse;
import com.train.iRailAccess.responseClass.StationResponse;
import com.train.iRailAccess.service.StationService;

@Service("stationServiceImpl")
public class StationsImplementation implements StationService {
	
	
	@Autowired
	private StationsRepository stationsRepo;
	
	@Override
	public ResponseEntity<String> getAllStations()
	{
		List<Stations> stationList = stationsRepo.findAll();
		return new ResponseEntity<>("Station details successfully populated "+ stationList, HttpStatus.OK);
		        //return new ResponseEntity<>("Stations saved successfully from " + filePath, HttpStatus.OK);

	}
	
	@Override
	public ResponseEntity<String> findByStationCode(String stationCode)
	{
		final ObjectMapper mapper = new ObjectMapper();
		mapper.findAndRegisterModules();
		
		String jsonInString = null;
		List<Stations> stationList = new ArrayList<>();
		
		StationResponse stationResponse = new StationResponse();
		
		Stations stations = null;
		
		stations = stationsRepo.findByStationCodeIgnoreCase(stationCode);
		
		stationList.add(stations);
		
		stationResponse.setStaionsList(stationList);
		
		
		try {
			jsonInString = mapper.writeValueAsString(stationResponse);
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
				
		return new ResponseEntity<>("Details for this StationCode " + jsonInString, HttpStatus.OK);
		
	}
	
	@Override
	public ResponseEntity<String> addStation(Stations addStations)
	{
		final ObjectMapper mapper = new ObjectMapper();
		mapper.findAndRegisterModules();
		
		String jsonInString = null;
		
		List<Stations> stationList = new ArrayList<Stations>();
		
		//List<AddStations> stationList = new ArrayList<AddStations>();
		
			StationResponse stationResponse = new StationResponse();
		
			
			Stations ss = new Stations();
			
			
				ss.setStationCode(addStations.getStationCode());
				ss.setStationCode(addStations.getStationName());
				ss.setDistance(addStations.getDistance());
				ss.setStationType(addStations.getStationType());
				ss.setIsHaltOrBlock(addStations.getIsHaltOrBlock());
				ss.setLoops(addStations.getLoops());
				
				Stations saveDb = stationsRepo.save(ss);
				
				stationList.add(saveDb);
				
				//stationResponse.setStaionsList(stationList);
				
				try {
					jsonInString = mapper.writeValueAsString(stationList);
				} catch (JsonProcessingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
		
		return new ResponseEntity<>(jsonInString, HttpStatus.OK);
		
	
		
	}
	
	public ResponseEntity<String> updateStatus(String sectionId)
	{
		if(sectionId==null)
		{
			
		}
		final ObjectMapper mapper = new ObjectMapper();
		mapper.findAndRegisterModules();
		
		String jsonInString = null;
		
		List<StationLoop> sectionDetailsList = new ArrayList<>();
		
		//StationLoopResponse loopResponse = new StationLoopResponse();
		
		StationLoop loopList = stationsRepo.findBySectionIdIgnoreCase(sectionId);
		
		
		
		
		return null; 
	}
	

}
