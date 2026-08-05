package Listeners;

import java.util.List;
import java.util.Map;

import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.xml.XmlSuite;

public class IReporterClass implements IReporter
{
	

	public void generateReport(List<XmlSuite> xmlsuite, List<ISuite> suites, String outputDirectory)
	{
		for(ISuite suite:suites)
		{
			String SuiteName=suite.getName();
			Map<String, ISuiteResult> suiteResults=suite.getResults();
			for(ISuiteResult result:suiteResults.values())
			{
				ITestContext context=result.getTestContext();
				System.out.println("Capturing all Passed Test  "+SuiteName+" number of testcases  "+context.getPassedTests().getAllResults().size());
				System.out.println("Capturing all Failed Test  "+SuiteName+" number of testcases  "+context.getFailedTests().getAllResults().size());
				System.out.println("Capturing all Skipped Test  "+SuiteName+" number of testcases  "+context.getSkippedTests().getAllResults().size());
			}
		}
	}

}
