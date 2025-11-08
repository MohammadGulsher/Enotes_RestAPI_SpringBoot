package com.enotes.Service;

import java.util.List;

import com.enotes.Entity.Notes;

public interface NotesSerivce {

	public Boolean saveEnotes(Notes notes);
	
	public List<Notes> getAllNotes();
}
