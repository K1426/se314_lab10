package lab;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Task004 {

	// shared mutable state
	private static int sharedAccumulator = 0;

	// uses parameters and local stack frames
	public static int sumArray(int[] arr, int index) {
		if (arr == null || index < 0 || index >= arr.length) {
			return 0;
		}
		int currentElement = arr[index];
		return currentElement + sumArray(arr, index + 1);
	}

	// non-reentrant version relies on shared mutable static state
	public static int sumArrayNonReentrant(int[] arr, int index) {
		if (index == 0) {
			sharedAccumulator = 0;
		}
		if (arr == null || index < 0 || index >= arr.length) {
			return sharedAccumulator;
		}
		sharedAccumulator += arr[index];
		Thread.yield();
		return sumArrayNonReentrant(arr, index + 1);
	}

	// synchronised wrapper around the non-reentrant version
	public static synchronized int sumArraySynchronized(int[] arr, int index) {
		return sumArrayNonReentrant(arr, index);
	}

	public static void main(String[] args) throws InterruptedException {
		// sum of 1 to 100 is 5050
		int[] numbers = new int[100];
		for (int i = 0; i < numbers.length; i++) {
			numbers[i] = i + 1;
		}
		int expectedSum = 5050;
		int threadCount = 10;

		System.out.println("Expected Sum: " + expectedSum);
		System.out.println("--------------------------------------------------");

		// reentrant method
		runConcurrentTest("1. Reentrant-Safe (Local Stack Only)", threadCount, () -> {
			int result = sumArray(numbers, 0);
			if (result != expectedSum) {
				System.out.println("  [MISMATCH] Got: " + result);
			}
		});

		// non-reentrant method
		runConcurrentTest("2. Non-Reentrant (Unsynchronized Shared State)", threadCount, () -> {
			int result = sumArrayNonReentrant(numbers, 0);
			if (result != expectedSum) {
				System.out.println("  [CORRUPTED] Got: " + result);
			}
		});

		// non-reentrant Method protected by synchronisation
		runConcurrentTest("3. Non-Reentrant + Synchronized (Thread-Safe via Lock)", threadCount, () -> {
			int result = sumArraySynchronized(numbers, 0);
			if (result != expectedSum) {
				System.out.println("  [MISMATCH] Got: " + result);
			}
		});
	}

	// launch multiple threads simultaneously
	private static void runConcurrentTest(String label, int threadCount, Runnable task) throws InterruptedException {
		System.out.println("Running: " + label);
		ExecutorService executor = Executors.newFixedThreadPool(threadCount);
		CountDownLatch startGate = new CountDownLatch(1);
		CountDownLatch endGate = new CountDownLatch(threadCount);

		for (int i = 0; i < threadCount; i++) {
			executor.submit(() -> {
				try {
					startGate.await();
					task.run();
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				} finally {
					endGate.countDown();
				}
			});
		}

		startGate.countDown();
		endGate.await();
		executor.shutdown();
		executor.awaitTermination(5, TimeUnit.SECONDS);
		System.out.println("Completed: " + label + "\n");
	}
}
