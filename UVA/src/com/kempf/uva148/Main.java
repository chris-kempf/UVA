package com.kempf.uva148;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String phrase;
		StringTokenizer data;
		Dictionary dictionary = readDictionary();
		List<String> words = new ArrayList<String>();

		while ( ( phrase = readNextNonEmptyLine() ) != null ) {
			phrase = phrase.trim();

			if ( phrase.startsWith( "#" ) ) {
				break;
			}

			words.clear();
			data = new StringTokenizer( phrase );
			while ( data.hasMoreTokens() ) {
				words.add( data.nextToken() );
			}

			findAnagrams( dictionary, phrase, new CharCount( words ), words );
		}
	}

	private void findAnagrams( Dictionary dict, String phrase, CharCount phraseCount, List<String> original ) {
		Set<String> solutions = new HashSet<String>();
		Dictionary startingState = dict.getWordMatches( phraseCount );
		Set<Word> wordsInCurrentSolution = new HashSet<Word>();

		allAnagramsForDictionary( startingState, phraseCount, solutions, wordsInCurrentSolution );
		printSolutions( phrase, solutions, original );
	}

	private void printSolutions( String phrase, Set<String> solutions, List<String> original ) {
		String anagramToIgnore = getAnagramFromWords( original );
		List<String> anagrams = new ArrayList<String>( solutions );
		Collections.sort( anagrams );

		for ( String anagram : anagrams ) {
			if ( !anagram.equals( anagramToIgnore ) ) {
				System.out.println( phrase + " = " + anagram );
			}
		}
	}

	private void allAnagramsForDictionary( Dictionary dict, CharCount phraseCount, Set<String> anagrams, Set<Word> wordsInCurrentSolution ) {
		if ( phraseCount.isEmpty() ) {
			anagrams.add( getAnagram( wordsInCurrentSolution ) );
		} else {
			for ( Word word : dict.words ) {
				if ( word.count.fitsIn( phraseCount ) ) {
					Dictionary dictCopy = new Dictionary( dict );
					dictCopy.removeWord( word );
					CharCount phraseCountCopy = new CharCount( phraseCount );
					phraseCountCopy.removeChars( word.count );
					Set<Word> wordsInSolutionCopy = new HashSet<Word>( wordsInCurrentSolution );
					wordsInSolutionCopy.add( word );

					allAnagramsForDictionary( dictCopy, phraseCountCopy, anagrams, wordsInSolutionCopy );
				}
			}
		}
	}

	private String getAnagram( Collection<Word> words ) {
		List<String> wordList = new ArrayList<String>( words.size() );

		for ( Word word : words ) {
			wordList.add( word.word );
		}

		return getAnagramFromWords( wordList );
	}

	private String getAnagramFromWords( List<String> wordList ) {
		StringBuilder buffer = new StringBuilder( 128 );
		Collections.sort( wordList );

		for ( int i = 0, len = wordList.size(); i < len; ++i ) {
			buffer.append( wordList.get( i ) );

			if ( i < len - 1 ) {
				buffer.append( ' ' );
			}
		}

		return buffer.toString();
	}

	private Dictionary readDictionary() throws IOException {
		Dictionary dictionary = new Dictionary();
		String word = null;

		while ( ( word = readNextNonEmptyLine() ) != null ) {
			word = word.trim();

			if ( word.startsWith( "#" ) ) {
				return dictionary;
			}

			dictionary.addWord( word );
		}

		return dictionary;
	}

	private static class Dictionary {
		private List<Word> words = new LinkedList<Word>();

		public Dictionary() {

		}

		public Dictionary( Dictionary other ) {
			words.addAll( other.words );
		}

		public Dictionary( List<Word> words ) {
			this.words = words;
		}

		public void removeWord( Word word ) {
			words.remove( word );
		}

		public void addWord( String word ) {
			words.add( new Word( word ) );
		}

		public Dictionary getWordMatches( CharCount phrase ) {
			List<Word> matches = new LinkedList<Word>();

			for ( Word word : words ) {
				if ( word.count.fitsIn( phrase ) ) {
					matches.add( word );
				}
			}

			return new Dictionary( matches );
		}
	}

	private static class Word {
		private final String word;
		private final CharCount count;

		public Word( String word ) {
			this.word = word;
			this.count = new CharCount( word );
		}

	}

	private static class CharCount {
		private int[] counts = new int[ 26 ];
		private int numChars;

		public CharCount( String word ) {
			init( word );
		}

		public CharCount( List<String> phrase ) {
			for ( String word : phrase ) {
				init( word );
			}
		}

		public CharCount( CharCount other ) {
			for ( int i = 0; i < other.counts.length; ++i ) {
				counts[i] = other.counts[i];
				numChars += other.counts[i];
			}
		}

		public boolean isEmpty() {
			return numChars == 0;
		}

		public void removeChars( CharCount charsToRemove ) {
			for ( int i = 0; i < charsToRemove.counts.length; ++i ) {
				if ( charsToRemove.counts[i] > 0 ) {
					this.counts[i] -= charsToRemove.counts[i];
				}
			}

			numChars -= charsToRemove.numChars;
		}

		public boolean fitsIn( CharCount other ) {
			for ( int i = 0; i < counts.length; ++i ) {
				if ( counts[i] > other.counts[i] ) {
					return false;
				}
			}

			return true;
		}

		private void init( String word ) {
			for ( char c : word.toCharArray() ) {
				++counts[c - 'A'];
				++numChars;
			}
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
