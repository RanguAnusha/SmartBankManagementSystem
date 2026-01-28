<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Smart-Bank Home</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css">
</head>
<body class="home-body">

  <div class="home-container">
    <h1>Welcome to <span>Smart Bank</span> Management System</h1>
    <p class="subtitle">Secure | Reliable | Fast Banking Experience</p>

    <div class="button-group">
      <a href="${pageContext.request.contextPath}/bank/user/login" class="btn btn-primary">User Login</a>
      <a href="${pageContext.request.contextPath}/bank/admin/login" class="btn btn-outline">Admin Login</a>
    </div>
  </div>

  <footer>
    <p>© <span id="year"></span> Smart Bank Management System</p>
  </footer>

  <script>
    document.getElementById('year').innerText = new Date().getFullYear();
  </script>
</body>
</html>
