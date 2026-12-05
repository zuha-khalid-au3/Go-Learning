public class LogLevels {
        String[] levels = {"INFO","WARNING","ERROR"};
    public static String message(String logLine) {
        int index = logLine.indexOf(":");
        return  logLine.substring(index+1,logLine.length()).trim();
    }

    public static String logLevel(String logLine) {
        int startIndex = logLine.indexOf("[") + 1;
        int endIndex = logLine.indexOf("]");
        String level = logLine.substring(startIndex, endIndex).trim().toUpperCase();
        return level.toLowerCase();
    }

    public static String reformat(String logLine) {
        return  message(logLine) + " (" +logLevel(logLine)+ ")";
    }
}
