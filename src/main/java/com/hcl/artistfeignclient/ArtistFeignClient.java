package com.hcl.artistfeignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.hcl.musicstreaming.model.Artist;

@FeignClient(name = "Artist",url = "http://localhost:9092/music/plateform/v1")
public interface ArtistFeignClient {
	
	@GetMapping("/artists")
	List<Artist> getAllArtist();
	
	@PostMapping("/artists")
	String saveArtist(@RequestBody Artist ar );
	
	@GetMapping("/artists/{id}")
	Artist getById(@RequestParam Integer id);

}
