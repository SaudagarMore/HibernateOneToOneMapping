package com.HibernateMappingOneToOne;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class PersonEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private int Personid;
	@Column
	private String Personname;
	@Column
	private String Pcontact;

	public PersonEntity(String personname, String pcontact) {
		Personname = personname;
		Pcontact = pcontact;
	}
}