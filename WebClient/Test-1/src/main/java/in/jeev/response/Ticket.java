package in.jeev.response;

import lombok.Data;

@Data
public class Ticket {
	private Integer tid;
	private String name;
	private String from;
	private String to;
	private String date;
	private String cost;
}
