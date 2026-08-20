package in.bloodsync.dbutil;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

class MyAuthenticator extends Authenticator {
    private String username, password;

    public MyAuthenticator(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    protected PasswordAuthentication getPasswordAuthentication() {
        return new PasswordAuthentication(this.username, this.password);
    }
}

public class EmailService {
    // Standard configurable sender credentials placeholders
    public static String SENDER_EMAIL = "bloodsync112@gmail.com";
    public static String SENDER_PASSWORD = "Ashwini@7654882084";

    public static void sendDonorRegistrationEmail(String recipientEmail, String donorName, String bloodType, String city, String contact) {
        System.out.println("\n>>> [EMAIL SERVICE CALLED] sendDonorRegistrationEmail to: " + recipientEmail);
        if (recipientEmail == null || recipientEmail.trim().isEmpty()) {
            System.err.println("❌ [EMAIL ERROR] Recipient email is null or empty!");
            return;
        }

        new Thread(() -> {
            try {
                String subject = "BloodSync - Donor Registration Successful! 🩸";
                String body = "Dear " + donorName + ",\n\n"
                        + "Thank you for registering with BloodSync as a volunteer blood donor!\n\n"
                        + "YOUR REGISTRATION DETAILS:\n"
                        + "--------------------------------------------------\n"
                        + "Full Name       : " + donorName + "\n"
                        + "Blood Group     : " + bloodType + "\n"
                        + "City            : " + city + "\n"
                        + "Contact Number  : " + contact + "\n"
                        + "--------------------------------------------------\n\n"
                        + "DONATION LOCATION & NEXT STEPS:\n"
                        + "1. Donation details and nearby hospital donation camps will be sent to your registered WhatsApp number (" + contact + ").\n"
                        + "2. When a patient or hospital in " + city + " needs " + bloodType + " blood, our emergency dispatch team will contact you.\n\n"
                        + "Thank you for joining our noble cause to save lives!\n\n"
                        + "Warm regards,\n"
                        + "BloodSync Lifesaving Team\n"
                        + "http://localhost:7654/BloodSync/html/Home.html";

                dispatchEmail(recipientEmail, subject, body);
            } catch (Throwable t) {
                System.err.println("❌ Thread execution error: " + t.getMessage());
                t.printStackTrace();
            }
        }).start();
    }

    public static void sendHospitalRequestEmail(String recipientEmail, String hospitalName, String bloodType, int units, String urgency) {
        System.out.println("\n>>> [EMAIL SERVICE CALLED] sendHospitalRequestEmail to: " + recipientEmail);
        if (recipientEmail == null || recipientEmail.trim().isEmpty()) {
            System.err.println("❌ [EMAIL ERROR] Recipient email is null or empty!");
            return;
        }

        new Thread(() -> {
            try {
                String subject = "BloodSync - Emergency Blood Request Received [Status: Pending] 🏥";
                String body = "Dear " + hospitalName + ",\n\n"
                        + "Your blood request has been successfully logged in the BloodSync Emergency System.\n\n"
                        + "REQUEST DETAILS:\n"
                        + "--------------------------------------------------\n"
                        + "Hospital Name   : " + hospitalName + "\n"
                        + "Blood Group     : " + bloodType + "\n"
                        + "Requested Units : " + units + " Units\n"
                        + "Urgency Level   : " + urgency + "\n"
                        + "Current Status  : PENDING VERIFICATION\n"
                        + "--------------------------------------------------\n\n"
                        + "OUR ACTIONS:\n"
                        + "Our inventory team is currently verifying stock availability and alerting matching active donors in your region.\n"
                        + "You will receive another confirmation email as soon as your request is verified and dispatched.\n\n"
                        + "Emergency Support,\n"
                        + "BloodSync Health Operations\n"
                        + "http://localhost:7654/BloodSync/html/Home.html";

                dispatchEmail(recipientEmail, subject, body);
            } catch (Throwable t) {
                System.err.println("❌ Thread execution error: " + t.getMessage());
                t.printStackTrace();
            }
        }).start();
    }

    private static void dispatchEmail(String toEmail, String subject, String body) {
        System.out.println("\n================ [EMAIL DISPATCH START] ================");
        System.out.println("FROM    : " + SENDER_EMAIL);
        System.out.println("TO      : " + toEmail);
        System.out.println("SUBJECT : " + subject);
        System.out.println("========================================================\n");

        if (SENDER_EMAIL.contains("your_email") || SENDER_PASSWORD.contains("your_app_password")) {
            System.out.println("[NOTE] Actual Gmail dispatch waiting for your Gmail ID & App Password placeholders in EmailService.java.");
            return;
        }

        try {
            Properties prop = new Properties();
            prop.put("mail.smtp.host", "smtp.gmail.com");
            prop.put("mail.smtp.port", "465");
            prop.put("mail.smtp.auth", "true");
            prop.put("mail.smtp.socketFactory.port", "465");
            prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");

            MyAuthenticator auth = new MyAuthenticator(SENDER_EMAIL.trim(), SENDER_PASSWORD.trim());
            Session session = Session.getInstance(prop, auth);
            session.setDebug(true);

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(SENDER_EMAIL.trim(), "BloodSync Team"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail.trim()));
            message.setSubject(subject);
            message.setText(body);

            Transport.send(message);
            System.out.println("\n✅✅✅ [SUCCESS] REAL GMAIL DISPATCHED TO: " + toEmail + "\n");

        } catch (Exception ex) {
            System.err.println("❌ Error sending email to " + toEmail + ": " + ex);
            ex.printStackTrace();
        }
    }
}
