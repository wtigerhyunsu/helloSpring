package net.herit.rookieV2.base.watcher;

import java.util.ArrayList;
import java.util.List;

public class TestResultCounter {
	
	private TestResultCounter() throws IllegalAccessException {
		throw new IllegalAccessException();
	}

	public static int disabledCount;
	public static int successCount;
	public static int abortedCount;
	public static int failCount;

	public static List<String> successDisplayNames;
	public static List<String> failDisplayNames;
	public static List<String> disabledDisplayNames;
	public static List<String> abortedDisplayNames;
	
	static {
		successDisplayNames = new ArrayList<>();
		failDisplayNames = new ArrayList<>();
		disabledDisplayNames = new ArrayList<>();
		abortedDisplayNames = new ArrayList<>();
	}
}
