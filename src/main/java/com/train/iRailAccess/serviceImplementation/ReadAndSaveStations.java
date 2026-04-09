package com.train.iRailAccess.serviceImplementation;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.train.iRailAccess.model.Stations;
import com.train.iRailAccess.repository.StationsRepository;
import com.train.iRailAccess.service.ReadAndSaveStationService;





@Service
public class ReadAndSaveStations implements ReadAndSaveStationService{

	@Override
	public ResponseEntity<String> readAndSaveStations() throws CsvValidationException, RuntimeException, IOException {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*@Autowired
	private StationsRepository stationsRepository; 
	
	@Value("${app.file.upload-path}")
	private String filePath;
	
	@Override
	public ResponseEntity<String> readAndSaveStations() throws CsvValidationException, RuntimeException, IOException 
	{
		if(!Files.exists(Paths.get(filePath)))
		{
			System.out.println("File not exist in the path: " + filePath);
			//return null;
		}
		
		try {
			CSVReader reader = new CSVReader(new FileReader(filePath));
			
			String[]header = Optional.ofNullable(reader.readNext()).orElseThrow(() -> 
				new RuntimeException("Empty File!"));
			
			List<Stations> stations = new ArrayList<>();
			String[] line;
			
			while((line = reader.readNext())!=null)
			{
				stations.add(mapToStations(header, line));
				
			}
			stationsRepository.saveAll(stations);
	        return new ResponseEntity<>("Stations saved successfully from " + filePath, HttpStatus.OK);

				
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
	        return new ResponseEntity<>("Error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);

		}
	}
		

	private Stations mapToStations(String[] header, String[] line) {
		Map<String, String> row = new HashMap<>();
		
		for(int i = 0; i<header.length && i<line.length; i++)
		{
			row.put(header[i],line[i]);
		}
	
	
	Stations stations = new Stations();
	
	stations.setStationCode(row.get("station_code"));
	stations.setStationName(row.get("station_name"));
	stations.setDistance(parseInt(row.get("distance")));
	stations.setStationType(row.get("station_type"));
    stations.setIsHaltOrBlock(row.get("halt_or_block"));
    stations.setLoops(parseInt(row.get("loops")));
    return stations;		
	}
	
	private int parseInt(String value)
	{try {
		return Optional.ofNullable(value).filter(n->!n.trim().isEmpty())
				.map(Integer::parseInt).orElse(0);
	}
	
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return 0;
	}*/
}
