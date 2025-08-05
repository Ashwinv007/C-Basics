package CalculatorJava;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.UIDefaults;
import javax.swing.UIManager;
import javax.swing.border.Border;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;

//import com.formdev.flatlaf.demo.FlatLightLaf;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.io.File;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
public class Calculator implements ActionListener {
	BigDecimal resultB,oldValueB,newValueB,memory=new BigDecimal(0);
	JFrame jf;
	JButton sevenButton,percentageButton,mrcButton,squareRootButton,mMinusButton,mPlusButton,offButton;
	JButton eightButton,allClearButton,plusMinusButton;
	JButton nineButton;
	JButton fourButton;
	JButton fiveButton;
	JButton sixButton;
	JButton oneButton;
	JButton twoButton;
	JButton threeButton;
	JButton dotButton;
	JButton zeroButton;
	JButton divButton;
	JButton equalButton;
	JButton multiplyButton;
	JButton minusButton;
	JButton plusButton;
	JLabel displayLabel;
	JButton clearButton;
	String oldValue,newValue;
	Font digital;
	InputStream fontStream;
	float oldValueF,newValueF,result;
	boolean isOperatorClicked=false,percentageCheck=false,continueInput=false,alreadyClicked=false,turnOn=false;
	int operatorNumber=0,previousOperatorNumber,counter=1,turnOnIndex=0;
	public Calculator() {
//		FlatMacDarkLaf.setup();
//		JFrame.setDefaultLookAndFeelDecorated(true);
//		
	
//		UIDefaults uiDefaults=UIManager.getDefaults();
//		uiDefaults.put("activeCaption", new javax.swing.plaf.ColorUIResource(Color.gray));
//		uiDefaults.put("activeCaptionText", new javax.swing.plaf.ColorUIResource(Color.white));
//		jf.setDefaultLookAndFeelDecorated(true);
		try {
			fontStream=new BufferedInputStream(new FileInputStream("src/CalculatorJava/digital-7.ttf"));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			digital=Font.createFont(Font.TRUETYPE_FONT, fontStream).deriveFont(80f);
			GraphicsEnvironment ge= GraphicsEnvironment.getLocalGraphicsEnvironment();
			ge.registerFont(Font.createFont(Font.TRUETYPE_FONT, fontStream));
		}
		catch(IOException | FontFormatException e) {
			System.out.println(e);		}
		jf=new JFrame("Calculator");
//		jf.getRootPane().putClientProperty("JRootPane.titleBarBackground", new Color(0,1,1,255));
//		jf.setBackground(Color.BLACK);
		jf.setLayout(null);
		jf.setSize(450,650);
		jf.setVisible(true);
		jf.setLocation(455,60);
		jf.getContentPane().setBackground(new Color(0,1,1,255));
		jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//		UIDefaults uiDefaults=UIManager.getDefaults();
//		uiDefaults.put("activeCaption",new javax.swing.plaf.ColorUIResource(Color.gray));
//		uiDefaults.put("activeCaptionText",new javax.swing.plaf.ColorUIResource(Color.white));
//		jf.setDefaultLookAndFeelDecorated(true);
//		flatlaf.useWindowDecorations(false);
		
		
		displayLabel = new JLabel();
		displayLabel.setLayout(new GridBagLayout());
		displayLabel.setBounds(25,6,382,95);
		displayLabel.setBackground(new Color(51,51,51));
		displayLabel.setOpaque(true);
		displayLabel.setForeground(new Color(255,255,255));
		displayLabel.setFont(digital);
//		displayLabel.setText("hello");
		displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		displayLabel.setVerticalAlignment(SwingConstants.CENTER);
		jf.add(displayLabel, new GridBagConstraints());
		
		
		sevenButton=new JButton("7");
//		sevenButton.setBorder(new RounedBorder(10));
		sevenButton.setBackground(new Color(80,80,80));
		sevenButton.setContentAreaFilled(false);
		sevenButton.setFocusPainted(false);
		sevenButton.setForeground(new Color(255,255,255));
//		Border border= BorderFactory.createLineBorder(Color.orange);
//		sevenButton.setBorder(border);
		sevenButton.setOpaque(true);
		sevenButton.setBounds(30,270,70,70);
		sevenButton.setFont(new Font("Arial", Font.PLAIN,40));
		sevenButton.addActionListener(this);
		jf.add(sevenButton);
		
		eightButton=new JButton("8");
		eightButton.setBackground(new Color(80,80,80));
		eightButton.setContentAreaFilled(false);
		eightButton.setFocusPainted(false);
		eightButton.setOpaque(true);
		eightButton.setForeground(new Color(255,255,255));
		eightButton.setBounds(130,270,70,70);
		eightButton.setFont(new Font("Arial",Font.PLAIN,40 ));
		eightButton.addActionListener(this);
		jf.add(eightButton);
		
		nineButton = new JButton("9");
		nineButton.setBounds(230,270,70,70);
		nineButton.setBackground(new Color(80,80,80));
		nineButton.setContentAreaFilled(false);
		nineButton.setFocusPainted(false);
		nineButton.setOpaque(true);
		nineButton.setForeground(new Color(255,255,255));
		nineButton.setFont(new Font("Arial", Font.PLAIN,40));
		nineButton.addActionListener(this);
		jf.add(nineButton);
		
		fourButton=new JButton("4");
		fourButton.setBackground(new Color(80,80,80));
		fourButton.setContentAreaFilled(false);
		fourButton.setFocusPainted(false);
		fourButton.setOpaque(true);
		fourButton.setForeground(new Color(255,255,255));
		fourButton.setBounds(30,350,70,70);
		fourButton.setFont(new Font("Arial", Font.PLAIN,40));
		fourButton.addActionListener(this);
		jf.add(fourButton);
		
		fiveButton = new JButton("5");
		fiveButton.setBackground(new Color(80,80,80));
		fiveButton.setContentAreaFilled(false);
		fiveButton.setFocusPainted(false);
		fiveButton.setOpaque(true);
		fiveButton.setForeground(new Color(255,255,255));
		fiveButton.setBounds(130,350,70,70);
		fiveButton.setFont(new Font("Arial",Font.PLAIN,40));
		fiveButton.addActionListener(this);
		jf.add(fiveButton);
		
		sixButton= new JButton("6");
		sixButton.setBackground(new Color(80,80,80));
		sixButton.setContentAreaFilled(false);
		sixButton.setFocusPainted(false);
		sixButton.setOpaque(true);
		sixButton.setForeground(new Color(255,255,255));
		sixButton.setBounds(230,350,70,70);
		sixButton.setFont(new Font("Arial", Font.PLAIN,40));
		sixButton.addActionListener(this);
		jf.add(sixButton);
		
		oneButton =new JButton("1");
		oneButton.setBackground(new Color(80,80,80));
		oneButton.setContentAreaFilled(false);
		oneButton.setFocusPainted(false);
		oneButton.setOpaque(true);
		oneButton.setForeground(new Color(255,255,255));
		oneButton.setBounds(30,430,70,70);
		oneButton.setFont(new Font("Arial",Font.PLAIN, 40));
		oneButton.addActionListener(this);
		jf.add(oneButton);
		
		twoButton =new JButton("2");
		twoButton.setBackground(new Color(80,80,80));
		twoButton.setContentAreaFilled(false);
		twoButton.setFocusPainted(false);
		twoButton.setOpaque(true);
		twoButton.setForeground(new Color(255,255,255));
		twoButton.setBounds(130,430,70,70);
		twoButton.setFont(new Font("Arial",Font.PLAIN,40));
		twoButton.addActionListener(this);
		jf.add(twoButton);
		
		threeButton = new JButton("3");
		threeButton.setBackground(new Color(80,80,80));
		threeButton.setContentAreaFilled(false);
		threeButton.setFocusPainted(false);
		threeButton.setOpaque(true);
		threeButton.setForeground(new Color(255,255,255));
		threeButton.setBounds(230,430,70,70);
		threeButton.setFont(new Font("Arial",Font.PLAIN,40));
		threeButton.addActionListener(this);
		jf.add(threeButton);
		
		zeroButton = new JButton("0");
		zeroButton.setBackground(new Color(80,80,80));
		zeroButton.setContentAreaFilled(false);
		zeroButton.setFocusPainted(false);
		zeroButton.setOpaque(true);
		zeroButton.setForeground(new Color(255,255,255));
		zeroButton.setBounds(30,510,70,70);
		zeroButton.setFont(new Font("Arial",Font.PLAIN,40));
		zeroButton.addActionListener(this);
		jf.add(zeroButton);
		
		dotButton=new JButton(".");
		dotButton.setBackground(new Color(80,80,80));
		dotButton.setContentAreaFilled(false);
		dotButton.setFocusPainted(false);
		dotButton.setOpaque(true);
		dotButton.setForeground(new Color(255,255,255));
		dotButton.setBounds(130,510,70,70);
		dotButton.setFont(new Font("Arial",Font.PLAIN,40));
		dotButton.addActionListener(this);
		jf.add(dotButton);
		
		equalButton= new JButton("=");
//		equalButton.setBackground(new Color(40,167,69));
		equalButton.setBackground(new Color(255,159,10));
		equalButton.setContentAreaFilled(false);
		equalButton.setFocusPainted(false);
		equalButton.setForeground(new Color(255,255,255));
		equalButton.setOpaque(true);
		equalButton.setBounds(230,510,70,70);
		equalButton.setFont(new Font("Arial",Font.PLAIN,40));
		equalButton.addActionListener(this);
		jf.add(equalButton);
		
		divButton=new JButton("/");
		divButton.setBackground(new Color(255,159,10));
		divButton.setContentAreaFilled(false);
		divButton.setFocusPainted(false);
		divButton.setOpaque(true);
		divButton.setForeground(new Color(255,255,255));
		divButton.setBounds(330,270,70,70);
		divButton.setFont(new Font("Arial",Font.PLAIN,40));
		divButton.addActionListener(this);
		jf.add(divButton);
		
		multiplyButton=new JButton("x");
		multiplyButton.setBackground(new Color(255,159,10));
		multiplyButton.setContentAreaFilled(false);
		multiplyButton.setFocusPainted(false);
		multiplyButton.setForeground(new Color(255,255,255));
		multiplyButton.setOpaque(true);
		multiplyButton.setBounds(330,350,70,70);
		multiplyButton.setFont(new Font("Arial",Font.PLAIN,40));
		multiplyButton.addActionListener(this);
		jf.add(multiplyButton);
		
		minusButton=new JButton("-");
		minusButton.setBackground(new Color(255,159,10));
		minusButton.setContentAreaFilled(false);
		minusButton.setFocusPainted(false);
		minusButton.setForeground(new Color(255,255,255));
		minusButton.setOpaque(true);
		minusButton.setBounds(330,430,70,70);
		minusButton.setFont(new Font("Arial",Font.PLAIN, 40));
		minusButton.addActionListener(this);
		jf.add(minusButton);
		
		plusButton = new JButton("+");
		plusButton.setBackground(new Color(255,159,10));
		plusButton.setContentAreaFilled(false);
		plusButton.setFocusPainted(false);
		plusButton.setForeground(new Color(255,255,255));
		plusButton.setOpaque(true);
//		plusButton.setBackground(new Color(254,160,11,255));
//		plusButton.setForeground(new Color(255,255,255));
		plusButton.setBounds(330,510,70,70);
		plusButton.setFont(new Font("Arial",Font.PLAIN,40));
		plusButton.addActionListener(this);
		jf.add(plusButton);
		
		allClearButton=new JButton("AC");
		allClearButton.setBackground(new Color(170,170,170));
		allClearButton.setContentAreaFilled(false);
		allClearButton.setFocusPainted(false);
		allClearButton.setForeground(new Color(0,0,0));
		allClearButton.setOpaque(true);
		allClearButton.setBounds(30,190,70,70);
		allClearButton.setFont(new Font("Arial",Font.PLAIN,26));
		allClearButton.addActionListener(this);
		jf.add(allClearButton);
		
		clearButton = new JButton("C");
		clearButton.setBackground(new Color(170,170,170));
		clearButton.setContentAreaFilled(false);
		clearButton.setFocusPainted(false);
		clearButton.setForeground(new Color(0,0,0));
		clearButton.setOpaque(true);
		clearButton.setBounds(130,190,70,70);
		clearButton.setFont(new Font("Arial",Font.PLAIN,30));
		clearButton.addActionListener(this);
		jf.add(clearButton);
		
		plusMinusButton=new JButton("+/-");
		plusMinusButton.setBackground(new Color(170,170,170));
		plusMinusButton.setContentAreaFilled(false);
		plusMinusButton.setFocusPainted(false);
		plusMinusButton.setForeground(new Color(0,0,0));
		plusMinusButton.setOpaque(true);
		plusMinusButton.setBounds(230,190,70,70);
		plusMinusButton.setFont(new Font("Arial",Font.PLAIN,30));
		plusMinusButton.addActionListener(this);
		jf.add(plusMinusButton);
		
		percentageButton=new JButton("%");
		percentageButton.setBackground(new Color(255,159,10));
		percentageButton.setContentAreaFilled(false);
		percentageButton.setFocusPainted(false);
		percentageButton.setForeground(new Color(255,255,255));
		percentageButton.setOpaque(true);
		percentageButton.setBounds(330,190,70,70);
		percentageButton.setFont(new Font("Arial",Font.PLAIN,30));
		percentageButton.addActionListener(this);
		jf.add(percentageButton);
		
		mrcButton=new JButton("MRC");
		mrcButton.setBackground(new Color(170,170,170));
		mrcButton.setContentAreaFilled(false);
		mrcButton.setFocusPainted(false);
		mrcButton.setForeground(new Color(0,0,0));
		mrcButton.setOpaque(true);
		mrcButton.setBounds(25,120,60,60);
		mrcButton.setFont(new Font("Arial",Font.PLAIN,11));
		mrcButton.addActionListener(this);
		jf.add(mrcButton);
		
		mMinusButton=new JButton("M-");
		mMinusButton.setBackground(new Color(170,170,170));
		mMinusButton.setContentAreaFilled(false);
		mMinusButton.setFocusPainted(false);
		mMinusButton.setForeground(new Color(0,0,0));
		mMinusButton.setOpaque(true);
		mMinusButton.setBounds(105,120,60,60);
		mMinusButton.setFont(new Font("Arial",Font.PLAIN,20));
		mMinusButton.addActionListener(this);
		jf.add(mMinusButton);
		
		mPlusButton=new JButton("M+");
		mPlusButton.setBackground(new Color(170,170,170));
		mPlusButton.setContentAreaFilled(false);
		mPlusButton.setFocusPainted(false);
		mPlusButton.setForeground(new Color(0,0,0));
		mPlusButton.setOpaque(true);
		mPlusButton.setBounds(185,120,60,60);
		mPlusButton.setFont(new Font("Arial",Font.PLAIN,19));
		mPlusButton.addActionListener(this);
		jf.add(mPlusButton);
		
		squareRootButton=new JButton("\u221A");
		squareRootButton.setBackground(new Color(170,170,170));
		squareRootButton.setContentAreaFilled(false);
		squareRootButton.setFocusPainted(false);
		squareRootButton.setForeground(new Color(0,0,0));
		squareRootButton.setOpaque(true);
		squareRootButton.setBounds(265,120,60,60);
		squareRootButton.setFont(new Font("Arial",Font.PLAIN,30));
		squareRootButton.addActionListener(this);
		jf.add(squareRootButton);
		
		offButton=new JButton("OFF");
		offButton.setBackground(new Color(220,53,69));
		offButton.setContentAreaFilled(false);
		offButton.setFocusPainted(false);
		offButton.setForeground(new Color(255,255,255));
		offButton.setOpaque(true);
		offButton.setBounds(345,120,60,60);
		offButton.setFont(new Font("Arial",Font.PLAIN,13));
		offButton.addActionListener(this);
		jf.add(offButton);

		
	}

	
	public static void main(String ar[]) {
		
		new Calculator();
		}

public String getOldValue() {
	
	String oldInput=displayLabel.getText();
	if(counter<2) {
		oldValue=oldInput;
		return oldValue;
	}else {
		
	return oldInput;}
	}

public String getNewValue() {
	
String input=displayLabel.getText();
String[] elements = input.split("\\s*(?=[+\\-*/])|(?<=[+\\-*/])\\s*");
ArrayList<String> arrayList=new ArrayList<>();
for(String element:elements) {
	arrayList.add(element);
}
String newValueFromString=arrayList.get(arrayList.size()-1);
newValue=newValueFromString;
//return newValueFromString;
//	newValue=displayLabel.getText();
	return newValue;
}

public String getResult() {
	
	getNewValue();
	BigDecimal newValueB=new BigDecimal(newValue);
	
	if(counter<2) {
		previousOperatorNumber=operatorNumber;
		if(previousOperatorNumber==4) {
			oldValueB=newValueB.multiply(newValueB);
			oldValue=oldValueB+"";
			System.out.println("counter 1 if worked: old: "+oldValueF);
		}else if(previousOperatorNumber==3) {
			oldValueB=new BigDecimal(1);
			oldValue=oldValueB+"";
			
		}else {
			oldValueB=new BigDecimal(0);
			oldValue=oldValueB+"";
		}
	}
//	getNewValue();
		try {
//			if(previousOperatorNumber==4) {
//				oldValueF=(Float.parseFloat(newValue)*Float.parseFloat(newValue));
//				System.out.println("if worked old is: "+oldValueF);
//			}else {
	oldValueF=Float.parseFloat(oldValue);
	oldValueB=new BigDecimal(oldValue);
	System.out.println("try worked old is: "+oldValueB);
			
	System.out.println("old1: "+oldValueB);
		}catch(Exception e){
			switch(previousOperatorNumber) {
			case 3:oldValueB=new BigDecimal(1);
			break;
			case 4:oldValueB=newValueB.multiply(newValueB);
			break;
			default: oldValueB=new BigDecimal(0);
			break;
			}
//			oldValueF=0;
			System.out.println("old2(catch): "+oldValue);
		}
//	newValueF=Float.parseFloat(newValue);
	System.out.println("new: "+newValue);
	switch(previousOperatorNumber) {
	case 1:resultB=oldValueB.add(newValueB);
	break;
	case 2:
		if(counter<2) {
			newValueB=newValueB.multiply(new BigDecimal("-1"));
		}
		resultB=oldValueB.subtract(newValueB);
	break;
	case 3:resultB=oldValueB.multiply(newValueB);
	if(percentageCheck) {
		resultB=resultB.divide(new BigDecimal(100));
		percentageCheck=false;
	}
	break;
	case 4: resultB=oldValueB.divide(newValueB);
	break;
	default: System.out.println(operatorNumber);
	break;
	}
	
	String resultS=resultB+"";
	oldValue=resultS;
	previousOperatorNumber=operatorNumber;
	return resultS;
}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(turnOn) {
			if(turnOnIndex==1) {
				turnOnIndex++;
			displayLabel.setText("");
			turnOnIndex=0;
			}
	if(e.getSource()==sevenButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"7");
			isOperatorClicked=false;
		}else {
//			if(continueInput) {
//				
//			}
			displayLabel.setText(getOldValue()+"7");
		}
	}else if(e.getSource()==eightButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"8");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(getOldValue()+"8");
		}
	}else if(e.getSource()==nineButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"9");
			isOperatorClicked =false;
		}else {
		displayLabel.setText(getOldValue()+"9");
		}
	}else if(e.getSource()==fourButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"4");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(getOldValue()+"4");
		}
	}else if(e.getSource()==fiveButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"5");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(getOldValue()+"5");
		}
	}else if(e.getSource()==sixButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"6");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(getOldValue()+"6");
		}
	}else if(e.getSource()==oneButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"1");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(getOldValue()+"1");
		}
	}else if(e.getSource()==twoButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"2");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(getOldValue()+"2");
		}
	}else if(e.getSource()==threeButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"3");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(getOldValue()+"3");
		}
	}else if(e.getSource()==zeroButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+"0");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(getOldValue()+"0");
		}
	}else if(e.getSource()==dotButton) {
		continueInput=true;
		if(isOperatorClicked) {
			getOldValue();
			displayLabel.setText(getOldValue()+".");
		}else {
		displayLabel.setText(getOldValue()+".");
		}
	}else if(e.getSource()==equalButton) {
		continueInput=false;
		String resultS=getResult();
//		getNewValue();
//		oldValueF=Float.parseFloat(oldValue);
//		newValueF=Float.parseFloat(newValue);
//		switch(operatorNumber) {
//		case 1: result=oldValueF+newValueF;
//		break;
//		case 2: result=oldValueF-newValueF;
//		break;
//		case 3: result=oldValueF*newValueF;
//		break;
//		case 4: result=oldValueF/newValueF;
//		break;
//			
//		}
//		String newValue=displayLabel.getText();
//		float oldValueF=Float.parseFloat(oldValue);
//		float newValueF=Float.parseFloat(newValue);
//		float result=oldValueF+newValueF;
		displayLabel.setText(resultS);
	}else if(e.getSource()==mPlusButton) {
		
		memory=memory.add(new BigDecimal(getNewValue()));
//				memory+Float.parseFloat(getNewValue());
	} else if(e.getSource()==mMinusButton) {
		memory=memory.subtract(new BigDecimal(getNewValue()));
//				memory-Float.parseFloat(getNewValue());
	}else if(e.getSource()==mrcButton) {
		if(alreadyClicked) {
			if(memory!=new BigDecimal(0)) {
				memory=new BigDecimal(0);
				displayLabel.setText(memory+"");
				alreadyClicked=false;
				
			}
//			memory=new BigDecimal(0);
//			displayLabel.setText(memory+"");
//			alreadyClicked=false;
		}else {
			displayLabel.setText(memory+"");
			alreadyClicked=true;}
	}else if(e.getSource()==squareRootButton) {
		displayLabel.setText(Math.sqrt(Float.parseFloat(getNewValue()))+"");
	}else if(e.getSource()==percentageButton) {
		continueInput=false;
		percentageCheck=true;
		String resultS=getResult();
		displayLabel.setText(resultS);
	}else if(e.getSource()==plusMinusButton) { 
		continueInput=false;
		oldValueB=new BigDecimal(getOldValue()).multiply(new BigDecimal(-1));
		displayLabel.setText(oldValueB+"");
	}else if(e.getSource()==plusButton) {
		continueInput=false;
		isOperatorClicked=true;
		operatorNumber=1;
		getResult();
//		getOldValue();
//	String oldValueS=getResult();
	displayLabel.setText(getOldValue()+"+");
		counter++;
		
	}else if(e.getSource()==minusButton) {
		continueInput=false;
		isOperatorClicked=true;
		operatorNumber=2;
		getResult();
//		getOldValue();
		displayLabel.setText(getOldValue()+"-");
		counter++;
		
	}else if(e.getSource()==divButton) {
		continueInput=false;
		isOperatorClicked=true;
		operatorNumber=4;
		getResult();
//		getOldValue();
		displayLabel.setText(getOldValue()+"/");
		counter++;
	}else if(e.getSource()==multiplyButton) {
		continueInput=false;
		isOperatorClicked=true;
		operatorNumber=3;
		getResult();
//		getOldValue();
		displayLabel.setText(getOldValue()+"*");
		counter++;
	}else if(e.getSource()==clearButton) {
//		continueInput=false;
		String deleteValue=displayLabel.getText();
		StringBuilder sb=new StringBuilder(deleteValue);
		int len=deleteValue.length();
		sb.deleteCharAt(len-1);
		displayLabel.setText(sb+"");
		
		
//		displayLabel.setText("");
//		oldValue="";
//		counter=1;
		}
//	else if(e.getSource()==allClearButton) {
//			continueInput=false;
//			displayLabel.setText("0");
//			oldValue="";
//			counter=1;
//			alreadyClicked=false;
//			turnOn=true;
//			
//		}
		else if(e.getSource()==offButton) {
			continueInput=false;
			displayLabel.setText("");
			oldValue="";
			counter=1;
			alreadyClicked=false;
			turnOn=false;
			turnOnIndex=0;
		}
		}
		if(e.getSource()==allClearButton) {
			continueInput=false;
			displayLabel.setText("0");
			oldValue="";
			counter=1;
			alreadyClicked=false;
			turnOnIndex++;
			turnOn=true;
//			turnOnIndex++;
		}
		//end
	}
}
