 package com.train.iRailAccess.model;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name ="stations")
public class Stations implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name="station_code")
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private String stationCode;
	
	@Column(name="station_name")
		
	private String stationName;
	
	@Column(name="distance")
	private double distance;
	
	
	
	@Column(name="station_type")
	private String stationType;
	
	@Column(name="halt_or_block")
	private String isHaltOrBlock;
	
	@Column(name="loops")
	private int loops;

	public Stations(String stationCode, String stationName, double distance, String stationType, String isHaltOrBlock,
			int loops) {
		super();
		this.stationCode = stationCode;
		this.stationName = stationName;
		this.distance = distance;
		this.stationType = stationType;
		this.isHaltOrBlock = isHaltOrBlock;
		this.loops = loops;
	}

	public Stations() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getStationCode() {
		return stationCode;
	}

	public void setStationCode(String stationCode) {
		this.stationCode = stationCode;
	}

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	public double getDistance() {
		return distance;
	}

	public void setDistance(double distance) {
		this.distance = distance;
	}

	public String getStationType() {
		return stationType;
	}

	public void setStationType(String stationType) {
		this.stationType = stationType;
	}

	public String getIsHaltOrBlock() {
		return isHaltOrBlock;
	}

	public void setIsHaltOrBlock(String isHaltOrBlock) {
		this.isHaltOrBlock = isHaltOrBlock;
	}

	public int getLoops() {
		return loops;
	}

	public void setLoops(int loops) {
		this.loops = loops;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "Stations [stationCode=" + stationCode + ", stationName=" + stationName + ", distance=" + distance
				+ ", stationType=" + stationType + ", isHaltOrBlock=" + isHaltOrBlock + ", loops=" + loops + "]";
	}
	
	
	
	
}
