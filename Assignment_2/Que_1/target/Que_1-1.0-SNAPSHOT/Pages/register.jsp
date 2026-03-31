<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Registration</title>
    
</head>
<body>

    <h2>User Registration</h2>

    <form action="<%= request.getContextPath() %>/RegisterServlet" method="post">
        <label>Username</label>
        <input type="text" name="username" required>
        <br><br>

        <label>Login ID</label>
        <input type="text" name="login_id" required>
        <br><br>

        <label>Password</label>
        <input type="password" name="password" required>
        <br><br>

        <label>Confirm Password</label>
        <input type="password" name="confirm_password" required>
        <br><br>

        <label>Security Question</label>
        <select name="password_question" required>
            <option value="">-- Select Question --</option>
            <option value="pet">Your first pet name?</option>
            <option value="school">Your school name?</option>
            <option value="city">Your birth city?</option>
        </select>
        <br><br>

        <label>Security Answer</label>
        <input type="text" name="password_answer" required>
        <br><br>

        <label>Email</label>
        <input type="email" name="email" required>
        <br><br>

        <label>Phone</label>
        <input type="text" name="phone" required>
        <br><br>

        <label>Address</label>
        <textarea name="address"></textarea>
        <br><br>

        <label>City</label>
        <input type="text" name="city">
        <br><br>

        <label>State</label>
        <input type="text" name="state">
        <br><br>

        <label>Country</label>
        <input type="text" name="country">
        <br><br>

        <label>Pin Code</label>
        <input type="text" name="pin">
        <br><br>
        
        <label>Date of Birth</label>
        <input type="date" name="dob" required>
        <br><br>


        <label>Captcha Code</label>
        <b>
            <%
                String captcha = "" + (int)(Math.random()*9000 + 1000);
                session.setAttribute("captcha", captcha);
                out.print(captcha);
            %>
        </b>

        <input type="text" name="captcha_input" placeholder="Enter Captcha" required>

        <br><br>
        <input type="submit" value="Register" class="btn">

    </form>

</body>
</html>
