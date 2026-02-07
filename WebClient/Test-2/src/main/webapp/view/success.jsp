<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1> Ticket Details</h1>
	<table>
		<tr>
			<td>Ticket Id</td>
			<td>${ticket.tid}</td>
		</tr>
		<tr>
			<td>Name</td>
			<td>${ticket.name}</td>
		</tr>
		<tr>
			<td>From</td>
			<td>${ticket.from}</td>
		</tr>
		<tr>
			<td>To</td>
			<td>${ticket.to}</td>
		</tr>
		<tr>
			<td>Date</td>
			<td>${ticket.date}</td>
		</tr>
		<tr>
			<td>Cost</td>
			<td>${ticket.cost}</td>
		</tr>
		
	</table>
	
	<a href="/">Go back</a>
</body>
</html>