import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import java.util.*;

public class cmain extends JFrame {
	int re = 0;

	public cmain() {
		setTitle("계산기");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.setLayout(null);

		// 필요한 오브젝트 생성
		JButton btn0 = new RoundButton("0");
		JButton btn1 = new RoundButton("1");
		JButton btn2 = new RoundButton("2");
		JButton btn3 = new RoundButton("3");
		JButton btn4 = new RoundButton("4");
		JButton btn5 = new RoundButton("5");
		JButton btn6 = new RoundButton("6");
		JButton btn7 = new RoundButton("7");
		JButton btn8 = new RoundButton("8");
		JButton btn9 = new RoundButton("9");
		JButton btndot = new RoundButton(".");
		JButton btnplus = new RoundButton("+");
		JButton btnmin = new RoundButton("-");
		JButton btnres = new RoundButton("=");
		JButton btncle1 = new RoundButton("C");
		JButton btncle2 = new RoundButton("CE");
		JButton btngoop = new RoundButton("×");
		JButton btnna = new RoundButton("÷");
		JButton btndel = new RoundButton("⌫");
		JButton btnpm = new RoundButton("⁺/₋");
		JButton btnper = new RoundButton("%");
		JButton btnx1 = new RoundButton("¹⁄ₓ");
		JButton btnxx = new RoundButton("x²");
		JButton btnrxx = new RoundButton("²√x");

		JButton mr = new mbutton("MR");
		JButton mc = new mbutton("MC");
		JButton mp = new mbutton("M+");
		JButton mm = new mbutton("M-");
		JButton ms = new mbutton("MS");
		JButton md = new mbutton("M˅");

		JLabel tres = new JLabel("0", JLabel.RIGHT);
		JLabel tres2 = new JLabel("",JLabel.RIGHT);

		// 오브젝트 위치선정
		btn0.setBounds(83, 448, 78, 50); // 0번째 줄
		btn1.setBounds(3, 395, 78, 50); // 1번째 줄
		btn2.setBounds(83, 395, 78, 50); // 1번째 줄
		btn3.setBounds(163, 395, 78, 50); // 1번째 줄
		btn4.setBounds(3, 342, 78, 50); // 2번째 줄
		btn5.setBounds(83, 342, 78, 50); // 2번째 줄
		btn6.setBounds(163, 342, 78, 50); // 2번째 줄
		btn7.setBounds(3, 289, 78, 50); // 3번째 줄
		btn8.setBounds(83, 289, 78, 50); // 2번째 줄
		btn9.setBounds(163, 289, 78, 50); // 2번째 줄
		btnpm.setBounds(3, 448, 78, 50); // 0번째 줄
		btndot.setBounds(163, 448, 78, 50); // 0번째 줄
		btnres.setBounds(243, 448, 78, 50); // 0번째 줄
		btnplus.setBounds(243, 395, 78, 50); // 1번째 줄
		btnmin.setBounds(243, 342, 78, 50); // 2번째 줄
		btngoop.setBounds(243, 289, 78, 50); // 2번째 줄
		btnna.setBounds(243, 236, 78, 50); // 4번째 줄
		btnx1.setBounds(3, 236, 78, 50); // 4번째 줄
		btnxx.setBounds(83, 236, 78, 50); // 4번째 줄
		btnrxx.setBounds(163, 236, 78, 50); // 4번째 줄
		btndel.setBounds(243, 183, 78, 50); // 5번째 줄
		btncle1.setBounds(163, 183, 78, 50); // 5번째 줄
		btncle2.setBounds(83, 183, 78, 50); // 5번째 줄
		btnper.setBounds(3, 183, 78, 50); // 5번째 줄
		mc.setBounds(5, 148, 40, 30);
		mr.setBounds(56, 148, 40, 30);
		mp.setBounds(107, 148, 40, 30);
		mm.setBounds(160, 148, 40, 30);
		ms.setBounds(215, 148, 40, 30);
		md.setBounds(268, 148, 40, 30);
		tres.setBounds(15, 77, 300, 60);
		tres2.setBounds(15, 20, 300, 60);

		btn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(0 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(0 + "");
					} else {
						tres.setText(a + 0 + "");
					}
				}

			}
		});
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(1 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(1 + "");
					} else {
						tres.setText(a + 1 + "");
					}
				}

			}
		});
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(2 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(2 + "");
					} else {
						tres.setText(a + 2 + "");
					}
				}

			}
		});
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(3 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(3 + "");
					} else {
						tres.setText(a + 3 + "");
					}
				}

			}
		});
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(4 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(4 + "");
					} else {
						tres.setText(a + 4 + "");
					}
				}

			}
		});
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(5 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(5 + "");
					} else {
						tres.setText(a + 5 + "");
					}
				}

			}
		});
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(6 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(6 + "");
					} else {
						tres.setText(a + 6 + "");
					}
				}

			}
		});
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(7 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(7 + "");
					} else {
						tres.setText(a + 7 + "");
					}
				}

			}
		});
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(8 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(8 + "");
					} else {
						tres.setText(a + 8 + "");
					}
				}

			}
		});
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				if (re == 1) {
					tres.setText(9 + "");
					re = 0;
				} else {
					if (a == "0") {
						tres.setText(9 + "");
					} else {
						tres.setText(a + 9 + "");
					}
				}

			}
		});
		btnplus.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				re = 0;
				String a = tres.getText();
				String[] s1 = a.split("");
				if (s1.length == 1) {
					tres.setText(a + " + ");
				} else {
					if (s1[s1.length - 2].equals("+")) {

					} else if (s1[s1.length - 2].equals("-")) {
						s1[s1.length - 2] = "+";
						String res = String.join("", s1);
						tres.setText(res);
					} else if (s1[s1.length - 2].equals("×")) {
						s1[s1.length - 2] = "+";
						String res = String.join("", s1);
						tres.setText(res);
					} else if (s1[s1.length - 2].equals("÷")) {
						s1[s1.length - 2] = "+";
						String res = String.join("", s1);
						tres.setText(res);
					} else {
						tres.setText(a + " + ");
					}
				}
			}
		});
		btnmin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				re = 0;
				String a = tres.getText();
				String[] s1 = a.split("");
				if (s1.length == 1) {
					tres.setText(a + " - ");
				} else {
					if (s1[s1.length - 2].equals("-")) {

					} else if (s1[s1.length - 2].equals("+")) {
						s1[s1.length - 2] = "-";
						String res = String.join("", s1);
						tres.setText(res);
					} else if (s1[s1.length - 2].equals("×")) {
						s1[s1.length - 2] = "-";
						String res = String.join("", s1);
						tres.setText(res);
					} else if (s1[s1.length - 2].equals("÷")) {
						s1[s1.length - 2] = "-";
						String res = String.join("", s1);
						tres.setText(res);
					} else {
						tres.setText(a + " - ");
					}
				}
			}
		});
		btngoop.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				re = 0;
				String a = tres.getText();
				String[] s1 = a.split("");
				if (s1.length == 1) {
					tres.setText(a + " × ");
				} else {
					if (s1[s1.length - 2].equals("×")) {

					} else if (s1[s1.length - 2].equals("-")) {
						s1[s1.length - 2] = "×";
						String res = String.join("", s1);
						tres.setText(res);
					} else if (s1[s1.length - 2].equals("+")) {
						s1[s1.length - 2] = "×";
						String res = String.join("", s1);
						tres.setText(res);
					} else if (s1[s1.length - 2].equals("÷")) {
						s1[s1.length - 2] = "×";
						String res = String.join("", s1);
						tres.setText(res);
					} else {
						tres.setText(a + " × ");
					}
				}
			}
		});
		btnna.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				re = 0;
				String a = tres.getText();
				String[] s1 = a.split("");
				if (s1.length == 1) {
					tres.setText(a + " ÷ ");
				} else {
					if (s1[s1.length - 2].equals("÷")) {

					} else if (s1[s1.length - 2].equals("-")) {
						s1[s1.length - 2] = "÷";
						String res = String.join("", s1);
						tres.setText(res);
					} else if (s1[s1.length - 2].equals("+")) {
						s1[s1.length - 2] = "÷";
						String res = String.join("", s1);
						tres.setText(res);
					} else if (s1[s1.length - 2].equals("×")) {
						s1[s1.length - 2] = "÷";
						String res = String.join("", s1);
						tres.setText(res);
					} else {
						tres.setText(a + " ÷ ");
					}
				}
			}
		});
		btncle1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				re = 0;
				tres.setText(0 + "");
				tres2.setText("");
			}
		});
		btndot.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = tres.getText();
				String[] s1 = a.split(" ");
				int isdot = 0;
				ArrayList<String> a1 = new ArrayList<String>();
				for (int i = 0; i < s1.length; i++) {
					a1.add(s1[i]);
				}

				if (a1.get(a1.size() - 1).equals(".")) {

				} else {
					if (a1.get(a1.size() - 1).contains(".")) {

					} else if (a1.get(a1.size() - 1).equals("+") || a1.get(a1.size() - 1).equals("-")
							|| a1.get(a1.size() - 1).equals("×") || a1.get(a1.size() - 1).equals("÷")
							|| a1.get(a1.size() - 1).contains("Infinity") || a1.get(a1.size() - 1).contains("NaN")) {

					} else {
						tres.setText(a + ".");
					}
				}
			}
		});
		btnres.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				re = 0;
				String a = tres.getText();
				String[] s1 = a.split(" ");
				ArrayList<String> a1 = new ArrayList<String>();
				for (int i = 0; i < s1.length; i++) {
					a1.add(s1[i]);
				}
				if (a1.get(a1.size() - 1).equals("+") || a1.get(a1.size() - 1).equals("-")
						|| a1.get(a1.size() - 1).equals("×") || a1.get(a1.size() - 1).equals("÷")) {

				} else {
					while (a1.size() != 1) {
						int i = 0;
						int isthere = 0;
						for (String x : a1) {
							if (x.equals("×") || x.equals("÷")) {
								double n = Calc(a1.get(i - 1), a1.get(i), a1.get(i + 1));
								String nx = String.valueOf(n);
								a1.set(i - 1, nx);
								a1.remove(i);
								a1.remove(i);
								isthere = 1;
								System.out.println("ss");
								break;
							}
							i++;
						}
						if (isthere == 1) {
							continue;
						}
						i = 0;
						for (String x : a1) {
							if (x.equals("+") || x.equals("-")) {
								double n = Calc(a1.get(i - 1), a1.get(i), a1.get(i + 1));
								String nx = String.valueOf(n);
								a1.set(i - 1, nx);
								a1.remove(i);
								a1.remove(i);
								isthere = 1;
								break;

							}
							i++;
						}
						if (isthere == 1) {
							continue;
						}
					}
					String res = a1.get(0);
					tres.setText(res);
					tres2.setText(a+" =");
					re = 1;
				}

			}
		});
		btndel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (re == 1) {
					tres.setText(0 + "");
					tres2.setText("");
					re = 0;
				} else {
					int onemore = 0;
					String a = tres.getText();
					String[] s1 = a.split("");
					ArrayList<String> a1 = new ArrayList<String>();
					for (int i = 0; i < s1.length; i++) {
						a1.add(s1[i]);
					}
					if (a1.get(a1.size() - 1).equals(" ")) {
						a1.remove(a1.size() - 1);
						onemore = 1;
					}
					a1.remove(a1.size() - 1);
					if (onemore == 1) {
						a1.remove(a1.size() - 1);
					}
					String res = String.join("", a1);
					if (s1.length == 1) {
						tres.setText(0 + "");
					} else {
						tres.setText(res);
					}
				}

			}
		});

		// 오브젝트 배치
		c.add(btn0);
		c.add(btn1);
		c.add(btn2);
		c.add(btn3);
		c.add(btn4);
		c.add(btn5);
		c.add(btn6);
		c.add(btn7);
		c.add(btn8);
		c.add(btn9);
		c.add(btndot);
		c.add(btnplus);
		c.add(btnmin);
		c.add(btnres);
		c.add(btncle1);
		c.add(btncle2);
		c.add(btngoop);
		c.add(btnna);
		c.add(btndel);
		c.add(btnpm);
		c.add(btnper);
		c.add(btnxx);
		c.add(btnrxx);
		c.add(btnx1);
		c.add(tres);
		c.add(mr);
		c.add(mc);
		c.add(mp);
		c.add(mm);
		c.add(md);
		c.add(ms);
		c.add(tres2);

		// 버튼색 없애기
		btn0.setBackground(Color.WHITE);
		btn1.setBackground(Color.WHITE);
		btn2.setBackground(Color.WHITE);
		btn3.setBackground(Color.WHITE);
		btn4.setBackground(Color.WHITE);
		btn5.setBackground(Color.WHITE);
		btn6.setBackground(Color.WHITE);
		btn7.setBackground(Color.WHITE);
		btn8.setBackground(Color.WHITE);
		btn9.setBackground(Color.WHITE);
		btndot.setBackground(Color.WHITE);
		btnpm.setBackground(Color.WHITE);
		btnres.setBackground(Color.BLUE);
		btnplus.setBackground(Color.LIGHT_GRAY);
		btnmin.setBackground(Color.LIGHT_GRAY);
		btncle1.setBackground(Color.LIGHT_GRAY);
		btncle2.setBackground(Color.LIGHT_GRAY);
		btngoop.setBackground(Color.LIGHT_GRAY);
		btnna.setBackground(Color.LIGHT_GRAY);
		btndel.setBackground(Color.LIGHT_GRAY);
		btnper.setBackground(Color.LIGHT_GRAY);
		btnx1.setBackground(Color.LIGHT_GRAY);
		btnxx.setBackground(Color.LIGHT_GRAY);
		btnrxx.setBackground(Color.LIGHT_GRAY);

		mc.setContentAreaFilled(false);
		mr.setContentAreaFilled(false);
		md.setContentAreaFilled(false);
		mm.setContentAreaFilled(false);
		mp.setContentAreaFilled(false);
		ms.setContentAreaFilled(false);

		mc.setBorderPainted(false);
		mr.setBorderPainted(false);
		md.setBorderPainted(false);
		mm.setBorderPainted(false);
		mp.setBorderPainted(false);
		ms.setBorderPainted(false);

		// 버튼 폰트 크기 설정
		btn0.setFont(btn0.getFont().deriveFont(15.0f));
		btn1.setFont(btn1.getFont().deriveFont(15.0f));
		btn2.setFont(btn2.getFont().deriveFont(15.0f));
		btn3.setFont(btn3.getFont().deriveFont(15.0f));
		btn4.setFont(btn4.getFont().deriveFont(15.0f));
		btn5.setFont(btn5.getFont().deriveFont(15.0f));
		btn6.setFont(btn6.getFont().deriveFont(15.0f));
		btn7.setFont(btn7.getFont().deriveFont(15.0f));
		btn8.setFont(btn8.getFont().deriveFont(15.0f));
		btn9.setFont(btn9.getFont().deriveFont(15.0f));
		btndot.setFont(btndot.getFont().deriveFont(15.0f));
		btnplus.setFont(btnplus.getFont().deriveFont(15.0f));
		btnmin.setFont(btnmin.getFont().deriveFont(15.0f));
		btnres.setFont(btnres.getFont().deriveFont(15.0f));
		btncle1.setFont(btncle1.getFont().deriveFont(15.0f));
		btncle2.setFont(btncle2.getFont().deriveFont(15.0f));
		btngoop.setFont(btngoop.getFont().deriveFont(15.0f));
		btnna.setFont(btnna.getFont().deriveFont(15.0f));
		btndel.setFont(btndel.getFont().deriveFont(15.0f));
		btnpm.setFont(btnpm.getFont().deriveFont(15.0f));
		btnper.setFont(btnper.getFont().deriveFont(15.0f));
		btnx1.setFont(btnx1.getFont().deriveFont(15.0f));
		btnxx.setFont(btnxx.getFont().deriveFont(15.0f));
		btnrxx.setFont(btnrxx.getFont().deriveFont(15.0f));
		tres.setFont(tres.getFont().deriveFont(50.0f));
		tres2.setFont(tres.getFont().deriveFont(15.0f));

		mc.setFont(mc.getFont().deriveFont(14.0f));
		mr.setFont(mr.getFont().deriveFont(14.0f));
		mp.setFont(mp.getFont().deriveFont(14.0f));
		mm.setFont(mm.getFont().deriveFont(14.0f));
		ms.setFont(ms.getFont().deriveFont(14.0f));
		md.setFont(md.getFont().deriveFont(14.0f));

		mc.setMargin(new Insets(0, 0, 0, 0));
		mr.setMargin(new Insets(0, 0, 0, 0));
		mp.setMargin(new Insets(0, 0, 0, 0));
		mm.setMargin(new Insets(0, 0, 0, 0));
		ms.setMargin(new Insets(0, 0, 0, 0));
		md.setMargin(new Insets(0, 0, 0, 0));

		setSize(340, 540);
		setVisible(true);
	}

	public static double Calc(String a, String b, String c) {
		double n1 = Double.parseDouble(a);
		double n2 = Double.parseDouble(c);
		double res = 0;
		switch (b) {
		case "+":
			res = n1 + n2;
			break;
		case "-":
			res = n1 - n2;
			break;
		case "×":
			res = n1 * n2;
			break;
		case "÷":
			res = n1 / n2;
			break;
		default:
			break;
		}
		return res;
	}

	public static void main(String[] args) {
		new cmain();
	}
}
