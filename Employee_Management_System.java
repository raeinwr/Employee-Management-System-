package wong;

import java.awt.Font;
import java.io.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Employee_Management_System extends JFrame {

	DefaultTableModel model;
	File file = new File("employees.txt");

	Employee_Management_System() {

		setLayout(null);
		setSize(900, 600);
		setTitle("Employee Management System");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(false);

		JLabel lbl = new JLabel("EMS Inc.");
		add(lbl).setBounds(40, 10, 200, 30);

		JLabel empID = new JLabel("Employee ID");
		add(empID).setBounds(40, 50, 100, 25);
		empID.setFont(empID.getFont().deriveFont(Font.BOLD));

		JTextField txtID = new JTextField();
		add(txtID).setBounds(40, 75, 170, 25);

		JLabel name = new JLabel("Full Name");
		add(name).setBounds(40, 105, 100, 25);
		name.setFont(name.getFont().deriveFont(Font.BOLD));

		JTextField txtName = new JTextField();
		add(txtName).setBounds(40, 130, 170, 25);

		JLabel birth = new JLabel("Date of Birth");
		add(birth).setBounds(40, 160, 100, 25);
		birth.setFont(birth.getFont().deriveFont(Font.BOLD));

		JTextField txtBirth = new JTextField();
		add(txtBirth).setBounds(40, 185, 170, 25);

		JLabel age = new JLabel("Age");
		add(age).setBounds(250, 50, 100, 25);
		age.setFont(age.getFont().deriveFont(Font.BOLD));

		JTextField txtAge = new JTextField();
		add(txtAge).setBounds(250, 75, 170, 25);

		JLabel cvStatus = new JLabel("Civil Status");
		add(cvStatus).setBounds(250, 105, 100, 25);
		cvStatus.setFont(cvStatus.getFont().deriveFont(Font.BOLD));

		String[] status = { "Single", "Married", "Widowed", "Separated", "Divorced" };

		JComboBox<String> civilStatus = new JComboBox<>(status);
		civilStatus.setBounds(250, 130, 170, 25);
		add(civilStatus);

		JLabel nat = new JLabel("Nationality");
		add(nat).setBounds(250, 160, 100, 25);
		nat.setFont(nat.getFont().deriveFont(Font.BOLD));

		JTextField txtNat = new JTextField();
		add(txtNat).setBounds(250, 185, 170, 25);

		JLabel gender = new JLabel("Gender");
		add(gender).setBounds(460, 50, 100, 25);
		gender.setFont(gender.getFont().deriveFont(Font.BOLD));

		JRadioButton male = new JRadioButton("Male");
		add(male).setBounds(460, 75, 80, 25);

		JRadioButton female = new JRadioButton("Female");
		add(female).setBounds(540, 75, 80, 25);

		ButtonGroup genderGroup = new ButtonGroup();
		genderGroup.add(male);
		genderGroup.add(female);

		JLabel contact = new JLabel("Contact Number");
		add(contact).setBounds(460, 105, 150, 25);
		contact.setFont(contact.getFont().deriveFont(Font.BOLD));

		JTextField txtContact = new JTextField();
		add(txtContact).setBounds(460, 130, 170, 25);

		JLabel email = new JLabel("Email");
		add(email).setBounds(460, 160, 100, 25);
		email.setFont(email.getFont().deriveFont(Font.BOLD));

		JTextField txtEmail = new JTextField();
		add(txtEmail).setBounds(460, 185, 170, 25);

		JLabel dept = new JLabel("Department");
		add(dept).setBounds(670, 105, 100, 25);
		dept.setFont(dept.getFont().deriveFont(Font.BOLD));

		JTextField txtDept = new JTextField();
		add(txtDept).setBounds(670, 130, 170, 25);

		JLabel job = new JLabel("Job Title/Description");
		add(job).setBounds(670, 160, 170, 25);
		job.setFont(job.getFont().deriveFont(Font.BOLD));

		JTextField txtJob = new JTextField();
		add(txtJob).setBounds(670, 185, 170, 25);

		JButton btnAdd = new JButton("Add Employee");
		add(btnAdd).setBounds(460, 230, 170, 30);

		JButton btnDelete = new JButton("Delete Employee");
		add(btnDelete).setBounds(670, 230, 170, 30);

		String[] column = { "Employee ID", "Full Name", "Birth", "Age", "Civil Status", "Nationality", "Gender",
				"Contact", "Email", "Department", "Job Title" };

		model = new DefaultTableModel(column, 0);

		JTable table = new JTable(model);

		JScrollPane pane = new JScrollPane(table);
		add(pane).setBounds(20, 290, 820, 240);

		btnAdd.addActionListener(e -> {

			String genderValue = "";

			if (male.isSelected()) {
				genderValue = "Male";
			} else if (female.isSelected()) {
				genderValue = "Female";
			}

			String[] data = { txtID.getText(), txtName.getText(), txtBirth.getText(), txtAge.getText(),
					civilStatus.getSelectedItem().toString(), txtNat.getText(), genderValue, txtContact.getText(),
					txtEmail.getText(), txtDept.getText(), txtJob.getText() };

			model.addRow(data);

			try (FileWriter fw = new FileWriter(file, true)) {

				fw.write(String.join("-", data) + "\n");

			} catch (Exception x) {

				JOptionPane.showMessageDialog(null, "Error saving file");
			}

			txtID.setText("");
			txtName.setText("");
			txtBirth.setText("");
			txtAge.setText("");
			txtNat.setText("");
			txtContact.setText("");
			txtEmail.setText("");
			txtDept.setText("");
			txtJob.setText("");

			genderGroup.clearSelection();
		});

		btnDelete.addActionListener(e -> {

			int selectedRow = table.getSelectedRow();

			if (selectedRow != -1) {

				model.removeRow(selectedRow);

				try {

					FileWriter fw = new FileWriter(file);

					for (int i = 0; i < model.getRowCount(); i++) {

						StringBuilder data = new StringBuilder();

						for (int j = 0; j < model.getColumnCount(); j++) {

							data.append(model.getValueAt(i, j));

							if (j != model.getColumnCount() - 1) {
								data.append("-");
							}
						}

						fw.write(data.toString() + "\n");
					}

					fw.close();

				} catch (Exception x) {

					JOptionPane.showMessageDialog(null, "Error deleting data");
				}

			} else {

				JOptionPane.showMessageDialog(null, "Select a row first");
			}
		});

		loadData();

		setVisible(true);
	}

	void loadData() {

		if (!file.exists())
			return;

		try (BufferedReader br = new BufferedReader(new FileReader(file))) {

			String line;

			while ((line = br.readLine()) != null) {

				model.addRow(line.split("-"));
			}

		} catch (Exception e) {

			JOptionPane.showMessageDialog(null, "Error loading file");
		}
	}

	public static void main(String[] args) {

		new Employee_Management_System();
	}
}