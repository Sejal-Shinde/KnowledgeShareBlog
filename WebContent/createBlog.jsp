<%@page contentType="text/html;charset=UTF-8" language="java"%>
<%
  if(session.getAttribute("user") == null){
    response.sendRedirect("login.jsp"); return;
  }
%>
<!DOCTYPE html>
<html>
<head><meta charset="utf-8"><title>Create Blog</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
<h2>Create Blog</h2>
<form method="post" action="create-blog">
  <div class="mb-3">
    <label>Title</label>
    <input class="form-control" name="title" required>
  </div>
  <div class="mb-3">
    <label>Content</label>
    <textarea class="form-control" name="content" rows="8" required></textarea>
  </div>
  <button class="btn btn-primary" type="submit">Publish</button>
</form>
</body>
</html>
