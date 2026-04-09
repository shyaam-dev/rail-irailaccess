package com.train.iRailAccess.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.train.iRailAccess.model.StationLoop;
import com.train.iRailAccess.model.Stations;

@EnableJpaRepositories
public interface StationsRepository extends JpaRepository<Stations, String> {

	//Stations findByStationCode(String stationCode);

	Stations findByStationCodeIgnoreCase(String stationCode);

	StationLoop findBySectionIdIgnoreCase(String sectionId);


	//Optional<Stations> findAllById(String stationCode);


	//List<Stations> findById(Stations stationCode);

	//Optional<Stations> findAll(Stations stationCode);

	//List<Stations> findByStationcode(String stationsCode);

	//List<Stations> findById(Stations stationCode);
	
}
