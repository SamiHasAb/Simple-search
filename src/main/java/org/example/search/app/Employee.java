package org.example.search.app;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Employee {

  private Long id;
  private String name;
  private Integer age;
  private String phone;
  private LocalDate dateOfJoining;
  private Double salary;
  private Boolean active;
  private String email;
  private String department;
  private String position;
  private Long managerId;
  private BigDecimal annualBonus;
  private String employeeCode;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private String description;
  private Double performanceRating;
  private Boolean married;
  private Integer numberOfKids;
  private Boolean fullTime;
  private String address;
  private String nationality;
  private String gender;
  private String educationLevel;
  private String employmentType;
  private String emergencyContact;

  public Employee() {
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Integer getAge() {
    return age;
  }

  public void setAge(Integer age) {
    this.age = age;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }

  public LocalDate getDateOfJoining() {
    return dateOfJoining;
  }

  public void setDateOfJoining(LocalDate dateOfJoining) {
    this.dateOfJoining = dateOfJoining;
  }

  public Double getSalary() {
    return salary;
  }

  public void setSalary(Double salary) {
    this.salary = salary;
  }

  public Boolean getActive() {
    return active;
  }

  public void setActive(Boolean active) {
    this.active = active;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }

  public String getPosition() {
    return position;
  }

  public void setPosition(String position) {
    this.position = position;
  }

  public Long getManagerId() {
    return managerId;
  }

  public void setManagerId(Long managerId) {
    this.managerId = managerId;
  }

  public BigDecimal getAnnualBonus() {
    return annualBonus;
  }

  public void setAnnualBonus(BigDecimal annualBonus) {
    this.annualBonus = annualBonus;
  }

  public String getEmployeeCode() {
    return employeeCode;
  }

  public void setEmployeeCode(String employeeCode) {
    this.employeeCode = employeeCode;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Double getPerformanceRating() {
    return performanceRating;
  }

  public void setPerformanceRating(Double performanceRating) {
    this.performanceRating = performanceRating;
  }

  public Boolean getMarried() {
    return married;
  }

  public void setMarried(Boolean married) {
    this.married = married;
  }

  public Integer getNumberOfKids() {
    return numberOfKids;
  }

  public void setNumberOfKids(Integer numberOfKids) {
    this.numberOfKids = numberOfKids;
  }

  public Boolean getFullTime() {
    return fullTime;
  }

  public void setFullTime(Boolean fullTime) {
    this.fullTime = fullTime;
  }

  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }

  public String getNationality() {
    return nationality;
  }

  public void setNationality(String nationality) {
    this.nationality = nationality;
  }

  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public String getEducationLevel() {
    return educationLevel;
  }

  public void setEducationLevel(String educationLevel) {
    this.educationLevel = educationLevel;
  }

  public String getEmploymentType() {
    return employmentType;
  }

  public void setEmploymentType(String employmentType) {
    this.employmentType = employmentType;
  }

  public String getEmergencyContact() {
    return emergencyContact;
  }

  public void setEmergencyContact(String emergencyContact) {
    this.emergencyContact = emergencyContact;
  }

  public Employee(Long id, String name, Integer age, String phone, LocalDate dateOfJoining, Double salary,
      Boolean active,
      String email, String department, String position, Long managerId, BigDecimal annualBonus, String employeeCode,
      LocalDateTime createdAt, LocalDateTime updatedAt, String description, Double performanceRating, Boolean married,
      Integer numberOfKids, Boolean fullTime, String address, String nationality, String gender, String educationLevel,
      String employmentType, String emergencyContact) {
    this.id = id;
    this.name = name;
    this.age = age;
    this.phone = phone;
    this.dateOfJoining = dateOfJoining;
    this.salary = salary;
    this.active = active;
    this.email = email;
    this.department = department;
    this.position = position;
    this.managerId = managerId;
    this.annualBonus = annualBonus;
    this.employeeCode = employeeCode;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
    this.description = description;
    this.performanceRating = performanceRating;
    this.married = married;
    this.numberOfKids = numberOfKids;
    this.fullTime = fullTime;
    this.address = address;
    this.nationality = nationality;
    this.gender = gender;
    this.educationLevel = educationLevel;
    this.employmentType = employmentType;
    this.emergencyContact = emergencyContact;
  }


}
