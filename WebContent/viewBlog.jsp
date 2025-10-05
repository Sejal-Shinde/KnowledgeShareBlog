<%@page import="com.ksb.model.Blog"%>
<%@page contentType="text/html;charset=UTF-8" language="java"%>
<%
  Blog b = (Blog) request.getAttribute("blog");
  if (b == null) { response.sendRedirect("index.jsp"); return; }
%>
<!DOCTYPE html>
<html>
<head><meta charset="utf-8"><title><%= b.getTitle() %></title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
<h1><%= b.getTitle() %></h1>
<p class="text-muted">Posted at: <%= b.getCreatedAt() %></p>
<div><%= b.getContent().replaceAll("\n","<br/>") %></div>
<a class="btn btn-secondary mt-3" href="index.jsp">Back</a>
</body>
</html>
