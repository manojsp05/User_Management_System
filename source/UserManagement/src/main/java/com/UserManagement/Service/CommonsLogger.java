package com.UserManagement.Service;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class CommonsLogger {
	private static final Log infoLogger = LogFactory.getLog("UMS-INFO");
	private static final Log errorLogger = LogFactory.getLog("UMS-ERROR");
	private static final Log warnLogger = LogFactory.getLog("UMS-WARN");
	private static final Log debugLogger = LogFactory.getLog("UMS-DEBUG");

	public static void printError(String sMessage) {
		try {
			if (errorLogger.isErrorEnabled())
				errorLogger.error(sMessage);
		} catch (Exception e) {
			printError(e.getMessage(), e);
		}
	}

	public static void printError(String sMessage, Throwable t) {
		try {
			if (errorLogger.isErrorEnabled())
				errorLogger.error(sMessage, t);
		} catch (Exception e) {
			printError(e.getMessage(), e);
		}
	}

	public static void printInfo(String sInfo) {
		try {
			if (infoLogger.isInfoEnabled())
				infoLogger.info(sInfo);
		} catch (Exception e) {
			printError(e.getMessage(), e);
		}
	}

	public static void printWarn(String sWarn) {
		try {
			if (warnLogger.isWarnEnabled())
				warnLogger.warn(sWarn);
		} catch (Exception e) {
			printError(e.getMessage(), e);
		}
	}

	public static void printDebug(String sDebug) {
		try {
			if (debugLogger.isDebugEnabled())
				debugLogger.debug(sDebug);
		} catch (Exception e) {
			printError(e.getMessage(), e);
		}
	}

}
