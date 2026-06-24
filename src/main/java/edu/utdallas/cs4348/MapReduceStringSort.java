package edu.utdallas.cs4348;

import java.util.ArrayList;
import java.util.List;

public class MapReduceStringSort {
    // What you need to subtract from a character to get its index into all
    // capital letters (i.e. make it 0-25)
    private static final int ASCII_A = 65;

    private final List<LetterSorter> letterSorters = new ArrayList<>();

    public MapReduceStringSort() {
        // TODO: create your LetterSorters, 1 for each capital letter
        // NOTE: there's no need for them to "know" what letter they
        // represent, as this class will send the right words
        // to the right sorter
        for (char Letter = 'A'; Letter <= 'Z'; Letter++) {
            LetterSorter sorter = new LetterSorter();
            sorter.start();
            letterSorters.add(sorter);
        }
    }

    public void addWord(String word) throws Exception {
        // TODO: check to see if the word is empty or doesn't start
        // with a capital letter (throw a new Exception in either
        // case); otherwise add it to the appropriate sorter
        // NOTE: the ASCII_A variable will be useful here :)
        if (word == null || word.isEmpty() || word.charAt(0) < 'A' || word.charAt(0) > 'Z') {
            throw new Exception("The word can not be empty and have to begin with a capital letter");
        }
        letterSorters.get(word.charAt(0) - ASCII_A).addWord(word);
        // NOTE2: after finishing this method you should pass the
        // "ErrorTest" test cases
    }

    public List<String> getResults() {
        List<String> results = new ArrayList<>();
        for (LetterSorter sorter : letterSorters) {
            results.addAll(sorter.getSortedStrings());
        }
        return results;
    }

    public void done() {
        // TODO: stop all of the LetterSorters
        letterSorters.forEach(LetterSorter::stop);
    }
}
