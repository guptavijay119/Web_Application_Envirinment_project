package com.crud.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vk.enable.scheduling.chrone.job.DemoApplication;

@RestController
@RequestMapping("/api")
public class MeetingController {

    private final DemoApplication demoApplication;
	
	
    @Autowired(required = true)
    private MeetingRepository meetingRepository;

    MeetingController(DemoApplication demoApplication) {
        this.demoApplication = demoApplication;
    }
    
    @PostMapping("/createMeeting")
    public Meeting createMeeting(@RequestBody Meeting meeting) {
    	
    	System.out.println("asdfhagshdghag");
    	
    	
    	
    	
        return meetingRepository.save(meeting);
    }
    
    
    
    @DeleteMapping("/deleteMeeting/{id}")
    public String deleteMeeting(@PathVariable Long id) {
    	
    	
    	 meetingRepository.deleteById(id);
      
    	 return "Meeting deleted successfully.";
    }
    
    
    

//    @GetMapping
//    public List<Meeting> getAllMeetings() {
//    	
//    	
//        return meetingRepository.findAll();
//    }

   
}
