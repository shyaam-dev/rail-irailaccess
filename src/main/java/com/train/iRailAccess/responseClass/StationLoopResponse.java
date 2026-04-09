package com.train.iRailAccess.responseClass;

import java.util.List;

import com.train.iRailAccess.model.StationLoop;

public class StationLoopResponse {
	
	private List<StationLoop> stationLoopList;
	
	

	public StationLoopResponse(List<StationLoop> stationLoopList) {
		super();
		this.stationLoopList = stationLoopList;
	}

	public List<StationLoop> getStationLoopList() {
		return stationLoopList;
	}

	public void setStationLoopList(List<StationLoop> stationLoopList) {
		this.stationLoopList = stationLoopList;
	}

	public StationLoopResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
