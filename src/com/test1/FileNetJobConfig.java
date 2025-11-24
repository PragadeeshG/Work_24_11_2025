package com.test1;

public class FileNetJobConfig {
	private long jobConfigId;
	private String jobName;
	private String description;
	private String repositoryName;
	private String objectStore;
	private String documentClass;
	private String scheduledCron;
	private boolean isActive;
	private long retryCount;
	private String notificationEmail;
	private String createdBy;

	public FileNetJobConfig() {

	}

	public FileNetJobConfig(long jobConfigId, String jobName, String description, String repositoryName,
			String objectStore, String documentClass, String scheduledCron, boolean isActive, long retryCount,
			String notificationEmail, String createdBy) {
		super();
		this.jobConfigId = jobConfigId;
		this.jobName = jobName;
		this.description = description;
		this.repositoryName = repositoryName;
		this.objectStore = objectStore;
		this.documentClass = documentClass;
		this.scheduledCron = scheduledCron;
		this.isActive = isActive;
		this.retryCount = retryCount;
		this.notificationEmail = notificationEmail;
		this.createdBy = createdBy;
	}

	public long getJobConfigId() {
		return jobConfigId;
	}

	public void setJobConfigId(long jobConfigId) {
		this.jobConfigId = jobConfigId;
	}

	public String getJobName() {
		return jobName;
	}

	public void setJobName(String jobName) {
		this.jobName = jobName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getRepositoryName() {
		return repositoryName;
	}

	public void setRepositoryName(String repositoryName) {
		this.repositoryName = repositoryName;
	}

	public String getObjectStore() {
		return objectStore;
	}

	public void setObjectStore(String objectStore) {
		this.objectStore = objectStore;
	}

	public String getDocumentClass() {
		return documentClass;
	}

	public void setDocumentClass(String documentClass) {
		this.documentClass = documentClass;
	}

	public String getScheduledCron() {
		return scheduledCron;
	}

	public void setScheduledCron(String scheduledCron) {
		this.scheduledCron = scheduledCron;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public long getRetryCount() {
		return retryCount;
	}

	public void setRetryCount(long retryCount) {
		this.retryCount = retryCount;
	}

	public String getNotificationEmail() {
		return notificationEmail;
	}

	public void setNotificationEmail(String notificationEmail) {
		this.notificationEmail = notificationEmail;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

}
