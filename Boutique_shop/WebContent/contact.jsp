<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Contact - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        h3, h4, label { color: #007BFF; }  /* Matching blue theme */
        .container-bg {
            background: url('images/boutique.jpg') no-repeat center center fixed;
            background-size: cover;
            min-height: 100vh;
            padding-top: 50px;
            padding-bottom: 50px;
        }
        .overlay-container {
            background-color: rgba(255,255,255,0.9);
            padding: 20px;
            border-radius: 10px;
            margin-top: 30px;
        }
        input, textarea, .btn {
            border-radius: 5px;
        }
        input, textarea {
            border: 1px solid #ced4da;
            color: #000;
        }
        input::placeholder, textarea::placeholder {
            color: #666;
        }
        input:focus, textarea:focus {
            border-color: #007BFF; /* Blue border on focus */
            box-shadow: 0 0 5px rgba(0, 123, 255, 0.5); /* subtle glow */
            outline: none;
        }
        .btn-primary {
            background-color: #007BFF;
            border: none;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<jsp:include page="navbar.jsp" />

<div class="container-bg d-flex justify-content-center align-items-start">
    <div class="overlay-container col-md-6">

        <h3 class="mb-3 text-center">Contact Us</h3>
        <p><strong>Email:</strong> <a href="mailto:devawrk0@gmail.com" style="color: #ffd700;">devawrk0@gmail.com</a></p>
        <p><strong>Phone:</strong> +91-1234567890</p>

        <h4 class="mt-4 mb-3">Send us a message</h4>
        <form action="${pageContext.request.contextPath}/sendContact" method="post">
            <div class="mb-3">
                <label class="form-label">Name</label>
                <input type="text" class="form-control" name="name" placeholder="Your Name" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" class="form-control" name="email" placeholder="Your Email" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Phone Number</label>
                <input type="text" class="form-control" name="Phno" placeholder="Your Phno" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Message</label>
                <textarea class="form-control" name="message" rows="5" placeholder="Type your message here..." required></textarea>
            </div>
            <div class="text-center">
                <button class="btn btn-primary" type="submit">Send</button>
            </div>
        </form>

    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
