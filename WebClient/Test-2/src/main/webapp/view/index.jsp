<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Book Ticket</h1>
	<form action="bookTicket" method="post">
		<table>
			<tr>
				<td>Name : </td>
				<td><input type="text" name = name></td>
			</tr>
			<tr>
				<td>From : </td>
				<td><input type="text" name = from></td>
			</tr>
			<tr>
				<td>To : </td>
				<td><input type="text" name = to></td>
			</tr>
			<tr>
				<td>Date : </td>
				<td><input type="text" name = date></td>
			</tr>
			<tr>
				<td>Cost : </td>
				<td><input type="text" name = cost></td>
			</tr>
			<tr>
				<td></td>
				<td><input type="submit" value = "bookTicket"></td>
			</tr>
		</table>
	</form>
	<form action="searchTicket" method="get">
		<table>
			<tr>
			<td>Search ticket</td>
			<td><input type="search" name="tid"></td>
			<td><input type="submit" value="Search"></td>
			</tr>
		</table>
	</form>
</body>
</html>