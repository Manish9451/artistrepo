package com.hcl.artistfeignclient;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.musicstreaming.model.Artist;

@RestController
public class ArtistController {
	
	@Autowired
	ArtistService artistService;
	
	@GetMapping("/get")
	public List<Artist> getAllArtis()
	{
		return artistService.getAllArtist();
	}
	
	@PostMapping("/save")
	public String saveArtist(@RequestBody Artist ar)
	{
		return artistService.saveArtist(ar);
	}

	 @GetMapping("/find/{id}")
	 public Artist findArtist(@RequestParam Integer id)
	 {
		 return artistService.getById(id);
	 }
}
