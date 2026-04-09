package com.train.iRailAccess.responseClass;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

public class AddStations {

	
		private String stationCode;
		
		private String stationName;
		
		private double distance;
		
		
		
		private String stationType;
		
		private String isHaltOrBlock;
		
		private int loops;

		public AddStations(String stationCode, String stationName, double distance, String stationCodeAndName,
				String stationType, String isHaltOrBlock, int loops) {
			super();
			this.stationCode = stationCode;
			this.stationName = stationName;
			this.distance = distance;
			this.stationType = stationType;
			this.isHaltOrBlock = isHaltOrBlock;
			this.loops = loops;
		}

		public AddStations() {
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

		@Override
		public String toString() {
			return "AddStations [stationCode=" + stationCode + ", stationName=" + stationName + ", distance=" + distance
					 + ", stationType=" + stationType + ", isHaltOrBlock="
					+ isHaltOrBlock + ", loops=" + loops + "]";
		}
		
		
	
	

}
