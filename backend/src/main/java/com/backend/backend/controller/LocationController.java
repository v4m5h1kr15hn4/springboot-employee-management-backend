package com.backend.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.backend.entity.LocationEntity;
import com.backend.backend.service.LocationService;

@RestController
@RequestMapping("/location")
public class LocationController {
	
	private final LocationService locationService;
	
	public LocationController(LocationService locationService) {
		this.locationService = locationService;
	}
	
	/*
	 * 
	 */
	
	@PostMapping("/save")
	public LocationEntity saveLocationController(@RequestBody LocationEntity loc) {
		return locationService.saveLocationService(loc);
	}
	
	
	@GetMapping("/{id}")
	public LocationEntity getLocationByIdController(@PathVariable long id) {
		return locationService.getLocationByIdService(id);
	}
	
	@GetMapping("/all")
	public List<LocationEntity> getAllLocationsController(){
		return locationService.getAllLocationService();
	}
	
	@DeleteMapping("/{id}")
	public boolean deleteLocationByIdController(@PathVariable long id) {
		return locationService.deleteLocationByIdService(id);
	}
	
	@PutMapping("/{id}")
	public LocationEntity updateDepartmentByIdController(@PathVariable Long id, @RequestBody LocationEntity updated) {
		return locationService.updateLocationByIdService(id, updated);
	}
}
