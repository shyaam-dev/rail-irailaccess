package com.train.iRailAccess.model;

public class StationLoop {
	
	
	private String sectionId;
	
	private String fromStation;
	
	private String toStation;
	
	private String status;
	
	private String remarks;

	public StationLoop(String sectionId, String fromStation, String toStation, String status, String remarks) {
		super();
		this.sectionId = sectionId;
		this.fromStation = fromStation;
		this.toStation = toStation;
		this.status = status;
		this.remarks = remarks;
	}

	public String getSectionId() {
		return sectionId;
	}

	public void setSectionId(String sectionId) {
		this.sectionId = sectionId;
	}

	public String getFromStation() {
		return fromStation;
	}

	public void setFromStation(String fromStation) {
		this.fromStation = fromStation;
	}

	public String getToStation() {
		return toStation;
	}

	public void setToStation(String toStation) {
		this.toStation = toStation;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public StationLoop() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
	

}
