package com.enotes.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

import com.enotes.Entity.Notes;
import com.enotes.Service.NotesSerivce;

@RestController
@RequestMapping("/api/v1/Note")
public class NotesController {

	@Autowired
	private NotesSerivce notesSerivce;
	@PostMapping("/notesSave")
	public ResponseEntity<?> saveNotes(@RequestBody Notes notes)
	{
		return new ResponseEntity<>("Register is SuccessFully"+notesSerivce.saveEnotes(notes),HttpStatus.OK);
	}
	
	@GetMapping("/allNotes")
	public ResponseEntity<?> getallNotesDetails()
	{
		return new ResponseEntity<>(notesSerivce.getAllNotes(),HttpStatus.OK);
	}
}
