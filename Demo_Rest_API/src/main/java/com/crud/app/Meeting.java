package com.crud.app;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "meetings")
public class Meeting  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="meeting_id")
    private Long id;
   
    
    @Column(name="meeting_title")
    private String title;
    
    @Column(name="meeting_start_date_time")
    private LocalDateTime MeetingStartDateTime;
    
    @Column(name="meeting_end_date_time")
    private LocalDateTime MeetingEndDateTime;
    
    
    @Column(name="location")
    private String location;


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public LocalDateTime getMeetingStartDateTime() {
		return MeetingStartDateTime;
	}


	public void setMeetingStartDateTime(LocalDateTime meetingStartDateTime) {
		MeetingStartDateTime = meetingStartDateTime;
	}


	public LocalDateTime getMeetingEndDateTime() {
		return MeetingEndDateTime;
	}


	public void setMeetingEndDateTime(LocalDateTime meetingEndDateTime) {
		MeetingEndDateTime = meetingEndDateTime;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}
    
    
    
    
    
    
	
}

