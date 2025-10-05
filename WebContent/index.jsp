<%@page import="com.ksb.dao.BlogDAO,com.ksb.model.Blog,java.util.List"%>
<%@page contentType="text/html;charset=UTF-8" language="java"%>
<%
    BlogDAO dao = new BlogDAO();
    List<Blog> blogs = dao.findAll();
    Object u = session.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Knowledge Share Blog</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
<nav class="navbar navbar-expand-lg navbar-light bg-light mb-4">
  <a class="navbar-brand" href="#">KnowledgeShare</a>
  <div class="collapse navbar-collapse">
    <ul class="navbar-nav ms-auto">
      <% if(u==null){ %>
        <li class="nav-item"><a class="nav-link" href="register.jsp">Register</a></li>
        <li class="nav-item"><a class="nav-link" href="login.jsp">Login</a></li>
      <% } else { %>
        <li class="nav-item"><a class="nav-link" href="createBlog.jsp">Create Post</a></li>
        <li class="nav-item"><a class="nav-link" href="logout">Logout</a></li>
      <% } %>
    </ul>
  </div>
</nav>

<h1>Latest Blogs</h1>
<div class="row">
<% for(Blog b: blogs){ %>
  <div class="col-md-6 mb-3">
    <div class="card p-3">
      <h5 class="card-title"><%= b.getTitle() %></h5>
      <p class="card-text"><%= b.getContent().length()>200 ? b.getContent().substring(0,200)+"..." : b.getContent() %></p>
      <a href="view-blog?id=<%=b.getId()%>" class="btn btn-primary">Read</a>
    </div>
  </div>
<% } %>
</div>
</body>
</html>
