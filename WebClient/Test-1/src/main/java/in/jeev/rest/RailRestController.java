package in.jeev.rest;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.jeev.request.Passenger;
import in.jeev.response.Ticket;

@RestController
public class RailRestController {
	
	Map<Integer, Ticket> mp = new HashMap();
	
	@PostMapping(
			value = "/ticket",
			consumes = {"application/json", "application/xml"},
			produces = {"application/json", "application/xml"}
	)
	public Ticket ticketSend(@RequestBody Passenger passenger) {
		Random r = new Random();
		Ticket t = new Ticket();
		Integer tid = r.nextInt();
		t.setTid(tid);
		t.setName(passenger.getName());
		t.setFrom(passenger.getFrom());
		t.setTo(passenger.getTo());
		t.setDate(passenger.getDate());
		t.setCost(passenger.getCost());
		
		mp.put(tid, t);
		return t;
	}
	
	@GetMapping(
			value = "/ticket/{tid}",
			produces = {"application/xml", "application/json"}
	)	
	public Ticket getTicket(@PathVariable Integer tid) {
		if(mp.containsKey(tid)) {
			return mp.get(tid);
		}
		return null;
	}
}
