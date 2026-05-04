package com.backend.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.backend.backend.dao.LocationDao;
import com.backend.backend.entity.LocationEntity;

@Service
public class LocationService {
	
	private final LocationDao locationDao;
	
	public LocationService(LocationDao locationDao) {
		this.locationDao = locationDao;
	}
	
	public LocationEntity saveLocationService(LocationEntity loc) {
		return locationDao.saveLocationDao(loc);
	}
	
	public LocationEntity getLocationByIdService(Long id) {
		return locationDao.getLocationByIdDao(id);
	}
	
	public List<LocationEntity> getAllLocationService(){
		return locationDao.getAllLocationDao();
	}
	
	public boolean deleteLocationByIdService(Long id) {
		return locationDao.deleteLocationByIdDao(id);
	}
	public LocationEntity updateLocationByIdService(Long id, LocationEntity updated) {
		return locationDao.updateLocationbyIdDao(id, updated);
	}
}
