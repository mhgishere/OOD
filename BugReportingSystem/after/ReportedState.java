package after;

public class ReportedState extends BugReportState {
	
	@Override
	public void reportBug(BugReport ctx,String bugDescription){
		ctx.setBugDescription(bugDescription);
		ctx.setCurrentState(BugReport.REPORTED);
	}
	
	@Override
	public void acceptBugReport(BugReport ctx){
		ctx.setCurrentState(BugReport.ACCEPTED);
	}

}
