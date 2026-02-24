package com.neotech.testbase;

import com.neotech.pages.AddEmployeePageElements;
import com.neotech.pages.DashboardPageElements;
import com.neotech.pages.EmployeeListPageElements;
import com.neotech.pages.LoginPageElements;
import com.neotech.pages.PersonalDetailsPageElements;

import group.project.pages.AddEducationPageElements;
import group.project.pages.AddLanguagePageElements;
import group.project.pages.AddLicensePageElements;
import group.project.pages.AddSkillsPageElements;
import group.project.pages.AddWorkExperiencePageElements;
import group.project.pages.QualificationsPageElements;

public class PageInitializer extends BaseClass{
	
	
	public static LoginPageElements loginPage; 
	public static DashboardPageElements dashboardPage;
	public static AddEmployeePageElements addEmployeePage; 
	public static PersonalDetailsPageElements personalDetailsPage;
	public static EmployeeListPageElements employeeListPage;
	public static QualificationsPageElements qualificationsPage;
	public static AddWorkExperiencePageElements addWorkExperiencePage;
	public static AddEducationPageElements addEducationPage;
	public static AddSkillsPageElements addSkillsPage;
	public static AddLanguagePageElements addLanguagePage;
	public static AddLicensePageElements addLicensePage;
	
	
	public static void initialize() {
		loginPage = new LoginPageElements();
		dashboardPage = new DashboardPageElements();
		addEmployeePage = new AddEmployeePageElements();
		personalDetailsPage = new PersonalDetailsPageElements();
		employeeListPage = new EmployeeListPageElements();
		qualificationsPage = new QualificationsPageElements();
		addWorkExperiencePage = new AddWorkExperiencePageElements();
		addEducationPage = new AddEducationPageElements();
		addSkillsPage = new AddSkillsPageElements();
		addLanguagePage = new AddLanguagePageElements();
		addLicensePage = new AddLicensePageElements();
		
	}
	

}
