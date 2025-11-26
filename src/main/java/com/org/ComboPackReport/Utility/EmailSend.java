package com.org.ComboPackReport.Utility;

import java.io.IOException;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import com.org.ComboPackReport.config.Configurator;

public class EmailSend {

	

	public static void sendEmail(String msg, String subject,String filepath)
			throws IOException {
		
		Configurator obj=Configurator.getInstance();

		
		String from = obj.getProperty("SenderEmail");
        System.out.println(msg);

		
		final String username = obj.getProperty("SenderUsername");
		
		
		final String password = obj.getProperty("SenderPass");
		//final String password = "Vertex@12$";
        System.out.println("password------------");
		
		Properties properties = new Properties();
		// properties.put("mail.smtp.host", "smtp.emailsrvr.com");
		
		
	    //properties.put("mail.smtp.host", "smtp.altruistindia.nsfleximail.com");
				properties.put("mail.smtp.host", "smtp3.altruistindia.com");
		  properties.put("mail.smtp.socketFactory.port", "25");
	      properties.put("mail.smtp.auth", "true");
		  properties.put("mail.smtp.port", "25");
		

		Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {

				return new PasswordAuthentication(username, password);
			}
		});

		try {
			/*******************************************
			 * Create a default MimeMessage object.
			 ******************************************/
			Message message = new MimeMessage(session);

			/*******************************************
			 * Set From: header field of the header.
			 ******************************************/
			message.setFrom(new InternetAddress(from));

			/*******************************************
			 * Set To: header field of the header.
			 ******************************************/

			// String recipient = "parmod.malav@altruistindia.com";

			 String recipient = obj.getProperty("ReceiverList");
			 
			
			
			
		//	String recipient = prop.getProperty("recipient" +opr);
			System.out.println("dsfa" + recipient);
			String[] recipientList = recipient.split(",");
			System.out.println(recipientList);
			InternetAddress[] recipientAddress = new InternetAddress[recipientList.length];
			int counter = 0;
			for (String recipients : recipientList) {
				recipientAddress[counter] = new InternetAddress(recipients.trim());
				counter++;
			}
			message.setRecipients(Message.RecipientType.TO, recipientAddress);

			/*******************************************
			 * Set Subject: header field
			 ******************************************/

			message.setSubject(subject);

			/*******************************************
			 * Create the message part
			 ******************************************/
			BodyPart messageBodyPart1 = new MimeBodyPart();

			messageBodyPart1.setContent(msg, "text/html");

			/***********************************************************************
			 * Create a multipar message
			 ************************************************************************/
			Multipart multipart = new MimeMultipart();

			/***********************************************************************
			 * Set text message part
			 ************************************************************************/
			multipart.addBodyPart(messageBodyPart1);

			/***********************************************************************
			 * Part two is attachment
			 ************************************************************************/
			//messageBodyPart = new MimeBodyPart();
			

			/***********************************************************************
			 * Set file source.
			 ************************************************************************/
		String filename = filepath;
	//	String filenmae1=filepath1 ;	
		String fileattach[]= {filename};
		for(String str: fileattach)
        {
            MimeBodyPart messageBodyPart2 = new MimeBodyPart();
            DataSource source = new FileDataSource(str);
            messageBodyPart2.setDataHandler(new DataHandler(source));
            messageBodyPart2.setFileName(source.getName());
            multipart.addBodyPart(messageBodyPart2);
        }
		
		
		    // DataSource source = new FileDataSource(fileattach[0]);
			// messageBodyPart.setDataHandler(new DataHandler(source));
			
			
			 
			/***********************************************************************
			 * Set file name.
			 ************************************************************************/
			// messageBodyPart.setFileName("MIS Robi  Report - VMS 2020.xlsx");
			// messageBodyPart2.setFileName("MIS Airtel  Report - VMS 2020.xlsx");
			 //multipart.addBodyPart(messageBodyPart);

			/***********************************************************************
			 * Send the complete message parts
			 ************************************************************************/
	//		 List <filename> list=new List();
			 
			 message.setContent(multipart);

			/***********************************************************************
			 * Send  message.
			 ************************************************************************/
			System.out.println(message.getContent().toString());
			Transport.send(message);

			System.out.println("Sent message successfully....");

		} catch (MessagingException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}

	}


}

