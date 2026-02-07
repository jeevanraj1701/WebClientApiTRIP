package in.jeev.service;

import java.awt.MediaTracker;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import in.jeev.request.Passenger;
import in.jeev.response.Ticket;

@Service
public class TripService {
	@Value("${book.endpoint.book.ticket}")
	private String URL;
	@Value("${book.endpoint.get.ticket}")
	private String URL2;
		
	public Ticket processTicketBooking(Passenger passenger) {
		WebClient webClient = WebClient.create();
	    Ticket ticket = webClient.post()
	            .uri(URL)                               // URL only
	            .contentType(MediaType.APPLICATION_JSON)
	            .accept(MediaType.APPLICATION_JSON)
	            .bodyValue(passenger)                  // ✅ request body
	            .retrieve()
	            .bodyToMono(Ticket.class)
	            .block();                              // sync call

	    return ticket;
	}
	
	public Ticket searchTicket(Integer tid) {
		WebClient webClient = WebClient.create();
		Ticket ticket = webClient.get()
						.uri(URL2,tid)
						.accept(MediaType.APPLICATION_JSON)
						.retrieve()
						.bodyToMono(Ticket.class)
						.block();
		if(ticket!=null) {
			return ticket;
		}

		return null;
	}
}
