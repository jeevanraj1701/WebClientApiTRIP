package in.jeev.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.jeev.request.Passenger;
import in.jeev.response.Ticket;
import in.jeev.service.TripService;

@Controller
public class TripController {
	
	@Autowired
	private TripService service;
	
	@GetMapping("/")
	public String index() {
		return "index";
	}
	
	@PostMapping("/bookTicket")
	public String bookTicket(Passenger passenger, Model model) {
		Ticket ticketInfo = service.processTicketBooking(passenger);
		model.addAttribute("ticket", ticketInfo);
		return "success";
	}
	
	@GetMapping("/searchTicket")
	public String searchTicket(@RequestParam Integer tid, Model model) {
		Ticket ticketInfo = service.searchTicket(tid);
		model.addAttribute("ticket", ticketInfo);
		return "success";
	}
}
