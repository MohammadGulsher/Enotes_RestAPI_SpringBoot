package com.enotes.ServiceImpl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.enotes.Entity.Notes;
import com.enotes.Respository.NotesRepository;
import com.enotes.Service.NotesSerivce;

@Service
public class NoteServiceImpl implements NotesSerivce{

	@Autowired
	private NotesRepository notesRepository;
	@Override
	public Boolean saveEnotes(Notes notes) {
		notes.setCreatedBy(1);
		notes.setCreatedOn(new Date());
		Notes n= notesRepository.save(notes);
		if(ObjectUtils.isEmpty(n))
		{
			return true;
		}
		return false;
	}

	@Override
	public List<Notes> getAllNotes() {
		return notesRepository.findAll();
	}

}
