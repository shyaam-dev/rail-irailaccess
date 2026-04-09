package com.train.iRailAccess.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;


public class Segment implements Serializable{
	
	private static final long serialVersionUID = 1L;

	
	private String segmentId;
	
	private String segmentIdName;
	
	private float distance;
	
	
	

}
