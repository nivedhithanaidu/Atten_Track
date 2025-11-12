import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class AttendanceManagementSystem extends JFrame {

    private Map<String, Boolean> attendanceMap;
    private Map<String, String> absentMessages;

    public AttendanceManagementSystem() {
        super("Attendance Management System");

        attendanceMap = new HashMap<>();
        absentMessages = new HashMap<>();

        initializeUI();

        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initializeUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton markAttendanceButton = new JButton("Mark Attendance");
        markAttendanceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                markAttendance(displayArea);
            }
        });

        JButton markAbsentButton = new JButton("Mark Absent");
        markAbsentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                markAbsent(displayArea);
            }
        });

        JButton clearAttendanceButton = new JButton("Clear Attendance");
        clearAttendanceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearAttendance(displayArea);
            }
        });

        JButton viewAttendanceButton = new JButton("View Attendance");
        viewAttendanceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewAttendance(displayArea);
            }
        });

        JButton sendMessageButton = new JButton("Send Message to Absent");
        sendMessageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessageToAbsent(displayArea);
            }
        });

        buttonPanel.add(markAttendanceButton);
        buttonPanel.add(markAbsentButton);
        buttonPanel.add(clearAttendanceButton);
        buttonPanel.add(viewAttendanceButton);
        buttonPanel.add(sendMessageButton);

        mainPanel.add(displayArea, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void markAttendance(JTextArea displayArea) {
        String studentRollNumber = JOptionPane.showInputDialog(this, "Enter student roll number:");

        if (studentRollNumber != null && !studentRollNumber.isEmpty()) {
            attendanceMap.put(studentRollNumber, true);
            displayArea.append("Roll number " + studentRollNumber + " is marked present.\n");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid student roll number.");
        }
    }

    private void markAbsent(JTextArea displayArea) {
        String studentRollNumber = JOptionPane.showInputDialog(this, "Enter student roll number:");

        if (studentRollNumber != null && !studentRollNumber.isEmpty()) {
            attendanceMap.put(studentRollNumber, false);
            displayArea.append("Roll number " + studentRollNumber + " is marked absent.\n");

            // Prompt for absent message
            String absentMessage = JOptionPane.showInputDialog(this, "Enter message for absent student:");
            if (absentMessage != null && !absentMessage.isEmpty()) {
                absentMessages.put(studentRollNumber, absentMessage);
                displayArea.append("Message for Roll number " + studentRollNumber + ": " + absentMessage + "\n");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid student roll number.");
        }
    }

    private void clearAttendance(JTextArea displayArea) {
        attendanceMap.clear();
        absentMessages.clear();
        displayArea.setText("Attendance has been cleared.\n");
    }

    private void viewAttendance(JTextArea displayArea) {
        if (attendanceMap.isEmpty()) {
            displayArea.setText("No attendance recorded yet.\n");
        } else {
            int presentCount = 0;
            int absentCount = 0;

            displayArea.setText("Attendance:\n");
            for (Map.Entry<String, Boolean> entry : attendanceMap.entrySet()) {
                String status = entry.getValue() ? "Present" : "Absent";
                displayArea.append("Roll number " + entry.getKey() + ": " + status + "\n");

                if (entry.getValue()) {
                    presentCount++;
                } else {
                    absentCount++;
                }
            }

            displayArea.append("\nStatistics:\n");
            displayArea.append("Present: " + presentCount + "\n");
            displayArea.append("Absent: " + absentCount + "\n");
        }
    }

    private void sendMessageToAbsent(JTextArea displayArea) {
        if (absentMessages.isEmpty()) {
            displayArea.append("No absent students to send messages to.\n");
        } else {
            StringBuilder messageBuilder = new StringBuilder("Messages for absent students:\n");
            for (Map.Entry<String, String> entry : absentMessages.entrySet()) {
                messageBuilder.append("Roll number " + entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
            displayArea.append(messageBuilder.toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AttendanceManagementSystem();
            }
        });
    }
}
