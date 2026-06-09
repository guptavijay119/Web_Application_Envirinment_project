package com.crud.app;

import org.springframework.stereotype.Repository;

@Repository
public interface MeetingRepository  {

	Meeting save(Meeting meeting);

	void deleteById(Long id);
	
	

}
