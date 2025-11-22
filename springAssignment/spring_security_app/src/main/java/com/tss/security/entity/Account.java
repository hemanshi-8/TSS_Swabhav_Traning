package com.tss.security.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@Entity
@Table(name="account")
@AllArgsConstructor
public class Account {
	
@Column
@Id
@GeneratedValue (strategy = GenerationType.IDENTITY)
private int accId;
@Column
private long accNumber;
@Column
private String name;
@Column
private double balance;
@Column
private boolean isActive;



}
