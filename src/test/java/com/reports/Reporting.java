package com.reports;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.base.BaseClass;


import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;


/**
 * @author Logakarthick
 * @see purpose of this class is to generate jvm reports
 * @since 13-05-2023
 */

public class Reporting extends BaseClass {
	
	
	/**
	 * @author Logakarthick
	 * @see this method is used to configure and generate jvm reports
	 * @since 13-05-2023
	 */
	public static void generateJvmReports(String jsonFile) throws FileNotFoundException, IOException {

		File file= new File(getProjectPath() +getPropertyFileValue("jvmPath"));
		Configuration configuration= new Configuration(file, "OmrBranch Automation");

		configuration.addClassifications("browser", "chrome");
		configuration.addClassifications("browser version", "109");
		configuration.addClassifications("OS", "Windows 8");
		configuration.addClassifications("sprint", "3");

		List<String> jsonFiles= new ArrayList<String>();
		jsonFiles.add(jsonFile);
		ReportBuilder builder = new ReportBuilder(jsonFiles, configuration);
		builder.generateReports();
	}

}
