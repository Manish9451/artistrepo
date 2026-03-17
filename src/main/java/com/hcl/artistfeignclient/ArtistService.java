package com.hcl.artistfeignclient;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.musicstreaming.model.Artist;

@Service
public class ArtistService implements ArtistFeignClient {
    
	@Autowired
	ArtistFeignClient artistFeignClient;

	@Override
	public List<Artist> getAllArtist() {
		
		return artistFeignClient.getAllArtist();
	}

	@Override
	public String saveArtist(Artist ar) {
		
		return artistFeignClient.saveArtist(ar);
	}

	@Override
	public Artist getById(Integer id) {
		
		return artistFeignClient.getById(id);
	}
	
	

	
	
	

}
