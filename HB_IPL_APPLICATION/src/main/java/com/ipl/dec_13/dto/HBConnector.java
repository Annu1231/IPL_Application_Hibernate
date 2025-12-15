package com.ipl.dec_13.dto;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HBConnector {

	public static SessionFactory getSessionFactory()
	{
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		
		return sf;
	}
}
