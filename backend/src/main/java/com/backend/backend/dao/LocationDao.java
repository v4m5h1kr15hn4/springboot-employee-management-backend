package com.backend.backend.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.backend.backend.entity.LocationEntity;
import com.backend.backend.repository.LocationRepository;

@Repository
public class LocationDao {
	
	private final LocationRepository locationRepository;
	
	public LocationDao(LocationRepository locationRepository) {
		this.locationRepository = locationRepository;
	}
	
	/*
	 * 
	 */
	public LocationEntity saveLocationDao(LocationEntity location) {
		return locationRepository.save(location);
	}
	
	/*
	 * 
	 */
	public LocationEntity getLocationByIdDao(Long id) {
		Optional<LocationEntity> loc = locationRepository.findById(id);
		
		if(loc.isPresent()) {
			return loc.get();
		} else {
			throw new RuntimeException("Location not found...");
		}
	}
	
	public List<LocationEntity> getAllLocationDao(){
		return locationRepository.findAll();
	}
	
	public boolean deleteLocationByIdDao(Long id) {
		if(locationRepository.existsById(id)) {
			locationRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
	
	
	public LocationEntity updateLocationbyIdDao(Long id, LocationEntity updated) {
		LocationEntity loc = locationRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Location not found..."));
		
		if(updated.getLocationAddress() != null)
			loc.setLocationAddress(updated.getLocationAddress());
		if(updated.getLocationState() != null)
			loc.setLocationState(updated.getLocationState());
		if(updated.getLocationCity() != null)
			loc.setLocationCity(updated.getLocationCity());
		if(updated.getLocationCountry() != null)
			loc.setLocationCountry(updated.getLocationCountry());
		
		return locationRepository.save(loc);
	}
}
