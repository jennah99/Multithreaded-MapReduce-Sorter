package edu.utdallas.cs4348;

import java.util.ArrayList;
import java.util.List;

public class LetterSorter implements Runnable {
    // The list you will keep in sorted order
    private final List<String> sortedStrings = new ArrayList<>();
    // The "worker" thread you'll start, send work to, and stop
    private Thread thread;
    // A word to pass to the "worker" thread (used by both threads!)
    private String newWord = null;
    // Tells the worker thread that it's time to stop
    private boolean done = false;

    public void start() {
        // TODO: start the thread (with this object as the argument)
        thread = new Thread(this);
        thread.start();
    }

    // TODO: make this method synchronized
    @Override
    public synchronized void run() {
        // Keep running until we are told to stop and have processed any pending word
        while (true) {
            // Wait until there is work to do or done is signaled
            while (newWord == null && !done) {
                try {
                    wait();
                } catch (InterruptedException e) {

                }
            }

            if (newWord != null) {

                insertSorted(newWord);

                newWord = null;
                notify();
            }
            // If done is true and there's no pending word, exit the loop
            if (done && newWord == null) {
                break;
            }
        }
    }
    private void insertSorted(String word) {
        int index = 0;
        while (index < sortedStrings.size() && sortedStrings.get(index).compareTo(word) < 0) {
            index++;
        }
        sortedStrings.add(index, word);
    }
    // TODO: make this method synchronized, also :)
    public synchronized void addWord(String word) {
        // TODO:
        //    1. Loop where you wait (on this object)
        //       until newWord is null. Catch and ignore
        //       InterruptedException
        //    2. After the loop, set newWord to the...
        //       new word and notify() the other thread
        while (newWord != null) {
            try {
                wait();
            } catch (InterruptedException e) {

            }
        }
        newWord = word;
        notify();
    }



    public void stop() {
        synchronized (this) {
            done = true;
            notify();
        }
        try {
            thread.join();
        } catch (InterruptedException e) {
        }
    }

    public List<String> getSortedStrings() {
        return sortedStrings;
    }
}
