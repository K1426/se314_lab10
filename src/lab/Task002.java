package lab;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

public class Task002 {
	// Stores extensions to exclude
	private final Set<String> excludedExtensions;

	public Task002(String... excludedExtensions) {
		this.excludedExtensions = new HashSet<>();
		for (String ext : excludedExtensions) {
			String normalized = ext.startsWith(".") ? ext.toLowerCase() : "." + ext.toLowerCase();
			this.excludedExtensions.add(normalized);
		}
	}

	/*
	 * computes the total size (in bytes) of all allowed files
	 * within the folder and its subfolders.
	 */
	public long getDirectorySize(File folder) {
		if (folder == null || !folder.exists()) {
			return 0;
		}
		return traverseFolder(folder);
	}

	// Iterates through directory contents and sends each entry to processFile().
	private long traverseFolder(File folder) {
		long totalBytes = 0;
		File[] entries = folder.listFiles();

		if (entries == null) {
			return 0;
		}

		for (File entry : entries) {
			totalBytes += processFile(entry);
		}
		return totalBytes;
	}

	// Adds file size if valid, or calls traverseFolder() if it's a subfolder.
	private long processFile(File file) {
		if (file.isDirectory()) {
			return traverseFolder(file);
		}
		if (file.isFile() && !isExcluded(file)) {
			return file.length();
		}
		return 0;
	}

	// check if a file's extension matches the exclusion list.
	private boolean isExcluded(File file) {
		String name = file.getName().toLowerCase();
		for (String ext : excludedExtensions) {
			if (name.endsWith(ext)) {
				return true;
			}
		}
		return false;
	}

	// convert bytes into B, KB, MB, GB, TB etc.
	public static String formatSize(long bytes) {
		if (bytes < 1024) {
			return bytes + " B";
		}
		String[] units = {"B", "KB", "MB", "GB", "TB"};
		int unitIndex = (int) (Math.log(bytes) / Math.log(1024));
		unitIndex = Math.min(unitIndex, units.length - 1);
		double readableSize = bytes / Math.pow(1024, unitIndex);
		return String.format("%.2f %s", readableSize, units[unitIndex]);
	}

	// Example
	public static void main(String[] args) {
		File targetFolder = new File("./");

		// Exclude .tmp and .log files
		Task002 calculator = new Task002(".tmp", ".log");

		long sizeInBytes = calculator.getDirectorySize(targetFolder);
		System.out.println("Raw size: " + sizeInBytes + " bytes");
		System.out.println("Formatted size: " + formatSize(sizeInBytes));
	}
}