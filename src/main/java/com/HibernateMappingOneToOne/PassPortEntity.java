package com.HibernateMappingOneToOne;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class PassPortEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private int PassportId;
	@Column
	private long passportNo;
	@Column
	private String Validity;

	@OneToOne
	@JoinColumn(name = "Personid")
	PersonEntity personEntity;

	public PassPortEntity(long passportNo, String validity, PersonEntity personEntity) {
		this.passportNo = passportNo;
		this.Validity = validity;
		this.personEntity = personEntity;
	}
}