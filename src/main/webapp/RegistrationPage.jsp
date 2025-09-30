<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Registration Form</title>
</head>
<body style="font-family: Arial, sans-serif; margin:0;">

    <img src="<%=request.getContextPath()%>/sport.jpeg"
         alt="Sports Background"
         style="position:fixed; top:0; left:0; width:100%; height:100%; object-fit:cover; z-index:-2;">
    <div style="position:fixed; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.35); z-index:-1;"></div>

    <div style="max-width:560px; margin:36px auto; background:#fff; border:1px solid #ccc; border-radius:8px; padding:20px;">
        <h2 style="margin:0 0 14px 0; font-size:22px; color:#222;">Registration Form</h2>
        <div style="text-align:center; margin-bottom:16px;">
            <img src="<%=request.getContextPath()%>/lion.jpeg"
                 alt="Lion"
                 style="width:84px; height:84px; border-radius:50%; object-fit:cover; border:2px solid #fff; box-shadow:0 0 0 1px #ccc;">
        </div>

        <form action="<%=request.getContextPath()%>/SignupServlet" method="post" style="text-align:left;">
            <label style="display:block; margin-bottom:6px;">User ID</label>
            <input type="text" name="userId" value="12345" required
                   style="width:100%; padding:8px; border:1px solid #ccc; border-radius:6px; margin-bottom:12px;">

            <label style="display:block; margin-bottom:6px;">Password</label>
            <input type="text" name="password" value="test123*" required
                   style="width:100%; padding:8px; border:1px solid #ccc; border-radius:6px; margin-bottom:12px;">

            <label style="display:block; margin-bottom:6px;">Name</label>
            <input type="text" name="name" value="John Doe" required
                   style="width:100%; padding:8px; border:1px solid #ccc; border-radius:6px; margin-bottom:12px;">

            <label style="display:block; margin-bottom:6px;">Address</label>
            <input type="text" name="address" value="123 Main Street"
                   style="width:100%; padding:8px; border:1px solid #ccc; border-radius:6px; margin-bottom:12px;">

            <label style="display:block; margin-bottom:6px;">Country</label>
            <select name="country" required
                    style="width:100%; padding:8px; border:1px solid #ccc; border-radius:6px; margin-bottom:12px; background:#fff;">
                <option value="">Please select a country</option>
                <option value="US">United States</option>
                <option value="Canada" selected>Canada</option>
                <option value="Germany">Germany</option>
                <option value="India">India</option>
            </select>

            <label style="display:block; margin-bottom:6px;">ZIP Code</label>
            <input type="text" name="zipCode" value="12345" required
                   style="width:100%; padding:8px; border:1px solid #ccc; border-radius:6px; margin-bottom:12px;">

            <label style="display:block; margin-bottom:6px;">Email</label>
            <input type="text" name="email" value="john.doe@example.com" required
                   style="width:100%; padding:8px; border:1px solid #ccc; border-radius:6px; margin-bottom:12px;">

            <div style="margin-bottom:12px;">
                <div style="margin-bottom:6px;">Sex</div>
                <label style="margin-right:10px;"><input type="radio" name="sex" value="Male" checked required> Male</label>
                <label><input type="radio" name="sex" value="Female" required> Female</label>
            </div>

            <div style="margin-bottom:12px;">
                <div style="margin-bottom:6px;">Language</div>
                <label style="margin-right:10px;"><input type="checkbox" name="language" value="English" checked required> English</label>
                <label><input type="checkbox" name="language" value="Hindi"> Hindi</label>
            </div>

            <label style="display:block; margin-bottom:6px;">About</label>
            <textarea name="about" rows="5" cols="30" placeholder="Tell us about yourself..."
                      style="width:100%; padding:8px; border:1px solid #ccc; border-radius:6px; resize:vertical; margin-bottom:16px;">I am a student learning web security and SQL injection prevention.</textarea>

            <div>
			    <input type="submit" value="Submit"
			           style="background:#198754; color:#fff; padding:10px 18px; border:1px solid #198754; border-radius:6px; cursor:pointer; margin-right:8px;">
			    <input type="reset" value="Reset"
			           style="background:#fd7e14; color:#fff; padding:10px 18px; border:1px solid #fd7e14; border-radius:6px; cursor:pointer;">
			</div>
        </form>
    </div>
</body>
</html>
