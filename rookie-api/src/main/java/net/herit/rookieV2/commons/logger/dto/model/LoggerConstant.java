package net.herit.rookieV2.commons.logger.dto.model;

public class LoggerConstant {
	
	private LoggerConstant() {
		throw new IllegalAccessError("Util class");
	}
	
	public static final String APP_TO_SVC = "APP --> SVC";
	public static final String SVC_TO_APP = "APP <-- SVC";
	public static final String SVC_TO_DB = "SVC --> DB";
	public static final String DB_TO_SVC = "SVC <-- DB";
}
