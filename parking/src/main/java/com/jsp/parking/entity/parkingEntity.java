package com.jsp.parking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class parkingEntity {
	private long zoneId; 
	private String zoneName; 
	private int totalSpaces; 
	private int freeSpace;
	
	public parkingEntity() {
		
	}
	public parkingEntity(long zoneId, String zoneName, int totalSpaces, int freeSpace) {
		super();
		this.zoneId = zoneId;
		this.zoneName = zoneName;
		this.totalSpaces = totalSpaces;
		this.freeSpace = freeSpace;
	}

	public long getZoneId() {
		return zoneId;
	}

	public void setZoneId(long zoneId) {
		this.zoneId = zoneId;
	}

	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public int getTotalSpaces() {
		return totalSpaces;
	}

	public void setTotalSpaces(int totalSpaces) {
		this.totalSpaces = totalSpaces;
	}

	public int getFreeSpace() {
		return freeSpace;
	}

	public void setFreeSpace(int freeSpace) {
		this.freeSpace = freeSpace;
	}

	
	

	
	
}
