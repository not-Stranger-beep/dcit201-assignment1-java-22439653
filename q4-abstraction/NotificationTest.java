public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your lecture has been moved to Friday at 10am"));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are ready"));
        service.add(new PushNotification("tok_abc12345", "New assignment posted"));
        service.add(new SmsNotification("12345", "Hello"));
        service.add(new SmsNotification("0201234567", "Dear student, registration for the second semester opens on Monday. Please pay your fees, register your courses online and submit your forms to the department office before the deadline."));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        service.scheduleAll("2026-12-24 09:00");
    }
}