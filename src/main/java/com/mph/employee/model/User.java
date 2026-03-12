package com.mph.employee.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name="users")
public class User
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id", nullable=false, unique=true, length=50)
	private Long id;
	
	@Column(name="username", nullable=false, length=255)
	private String username;
	
	@Column(name="password", nullable=false, length=255)
	private String password;
	
	@Enumerated(EnumType.STRING)
	@Column(name="role", nullable=false, length=20)
	private Role role;
	
	@Column(name="name", nullable=false, length=255)
	private String name;
	
	@Column(name="email", nullable=false, length=100)
	private String email;
	
	@Column(name="contactnumber", nullable=false, length=10, unique=true)
	@Pattern(regexp = "^[0-9]{10}$", message = "Contact number must be exactly 10 digits and contain only numbers")
	private String contact;
	
	@Enumerated(EnumType.STRING)
	@Column(name="department", nullable=false, length=20)
	private Department department;
	
	@Column(name="designation", nullable=false, length=20)
	private String designation;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", username=" + username + ", password=" + password + ", role=" + role + ", name="
				+ name + ", email=" + email + ", contact=" + contact + ", department=" + department + ", designation="
				+ designation + "]";
	}
	
	
}
