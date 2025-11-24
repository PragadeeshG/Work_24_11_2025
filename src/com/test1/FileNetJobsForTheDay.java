package com.test1;

public class FileNetJobsForTheDay {
	private long jobId;
	private long jobConfigId;
	private String executionString;
	private String startTime;
	private String endTime;
	private long totalDocumentsProcessed;
	private long sucessCount;
	private long failureCount;
	private String status;
	private String errorLog;

	public FileNetJobsForTheDay() {

	}

	public FileNetJobsForTheDay(long jobId, long jobConfigId, String executionString, String startTime, String endTime,
			long totalDocumentsProcessed, long sucessCount, long failureCount, String status, String errorLog) {
		super();
		this.jobId = jobId;
		this.jobConfigId = jobConfigId;
		this.executionString = executionString;
		this.startTime = startTime;
		this.endTime = endTime;
		this.totalDocumentsProcessed = totalDocumentsProcessed;
		this.sucessCount = sucessCount;
		this.failureCount = failureCount;
		this.status = status;
		this.errorLog = errorLog;
	}

	public long getJobId() {
		return jobId;
	}

	public void setJobId(long jobId) {
		this.jobId = jobId;
	}

	public long getJobConfigId() {
		return jobConfigId;
	}

	public void setJobConfigId(long jobConfigId) {
		this.jobConfigId = jobConfigId;
	}

	public String getExecutionString() {
		return executionString;
	}

	public void setExecutionString(String executionString) {
		this.executionString = executionString;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public long getTotalDocumentsProcessed() {
		return totalDocumentsProcessed;
	}

	public void setTotalDocumentsProcessed(long totalDocumentsProcessed) {
		this.totalDocumentsProcessed = totalDocumentsProcessed;
	}

	public long getSucessCount() {
		return sucessCount;
	}

	public void setSucessCount(long sucessCount) {
		this.sucessCount = sucessCount;
	}

	public long getFailureCount() {
		return failureCount;
	}

	public void setFailureCount(long failureCount) {
		this.failureCount = failureCount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getErrorLog() {
		return errorLog;
	}

	public void setErrorLog(String errorLog) {
		this.errorLog = errorLog;
	}

}
