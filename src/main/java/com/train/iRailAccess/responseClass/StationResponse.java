package com.train.iRailAccess.responseClass;

import java.util.List;

import com.train.iRailAccess.model.Stations;

public class StationResponse {
	
	private List<Stations> staionsList;
	
	

	public StationResponse(List<Stations> staionsList) {
		super();
		this.staionsList = staionsList;
	}
	
	

	public StationResponse() {
		super();
		// TODO Auto-generated constructor stub
	}



	public List<Stations> getStaionsList() {
		return staionsList;
	}

	public void setStaionsList(List<Stations> staionsList) {
		this.staionsList = staionsList;
	}



	@Override
	public String toString() {
		return "StationList [staionsList=" + staionsList + "]";
	}
	
	
	
	

}
