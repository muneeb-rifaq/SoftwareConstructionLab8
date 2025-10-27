package work;

import java.io.File;
import java.util.*;


public class fileSearch {
	
	String directoryName;
	String targetFileName;
	boolean isCaseSensitive;
	private LinkedList<String> names;
	
	public fileSearch(String directoryName, String targetFileName, boolean isCaseSensitive) {
        this.directoryName = directoryName;
        this.targetFileName = targetFileName;
        this.isCaseSensitive = isCaseSensitive;
        this.names = new LinkedList<>();
    }
	
	public LinkedList<String> getNames() {
		return names;
	}

    // ----- Recursive Search Method -----
    public void searchFile(File dir) {
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                // Recursive call for subfolders
                searchFile(file);
            } else {
                boolean match = isCaseSensitive
                        ? file.getName().equals(targetFileName)
                        : file.getName().equalsIgnoreCase(targetFileName);

                if (match) {
                    names.add(file.getAbsolutePath());
                }
            }
        }
    }

    // ----- Run the Search -----
    public void executeSearch() {
        File rootDir = new File(directoryName);
        if (!rootDir.exists() || !rootDir.isDirectory()) {
            System.out.println(" Error: The specified directory does not exist or is invalid.");
            return;
        }

        searchFile(rootDir);

        if (names.isEmpty()) {
            System.out.println(" File not found.");
        } else {
            System.out.println(" File(s) found:");
            for (String path : names) {
                System.out.println("Path " + path);
            }
            System.out.println(" Total occurrences: " + names.size());
        }
    }
    

    // ----- Command-Line Entry Point -----
    public static void main(String[] args) {
        // Usage: java work.fileSearch <directory> <caseSensitive:true/false> <file1> [<file2> <file3> ...]
        if (args.length < 3) {
            System.out.println("Usage: java work.fileSearch <directory> <caseSensitive:true/false> <file1> [file2 file3 ...]");
            return;
        }

        String directory = args[0];
        boolean caseSensitive = Boolean.parseBoolean(args[1]);

        // Loop over all provided file names
        for (int i = 2; i < args.length; i++) {
            String filename = args[i];
            System.out.println("\n Searching for: " + filename);
            fileSearch searcher = new fileSearch(directory, filename, caseSensitive);
            searcher.executeSearch();
        }
    }
    
}
