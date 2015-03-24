package com.kempf.uva169;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Main {

	void solve() throws IOException {
		String message;
		AlienInterpreter interpreter = new AlienInterpreter();
		boolean expectingCont = false;
		
		while ( ( message = Main.readln() ) != null ) {
			message = message.trim();
			
			if ( message.startsWith( "#" ) && message.length() == 1 && !expectingCont ) {
				break;
			}

			if ( message.endsWith( "-" ) ) {
				expectingCont = true;	
			} else {
				expectingCont = false;
			}
			interpreter.addMessagePiece( message );

			if ( interpreter.isComplete() ) {
				printLexicon( interpreter.getAlienLexicon() );
				interpreter.reset();
			}
		}
	}

	private void printLexicon( List<String> words ) {
		for ( String word : words ) {
			System.out.println( word );
		}

		System.out.println( "*" );
	}

	private static class AlienInterpreter {
		private static final char[] LETTERS = "abcdefghijklmnopqrstuvwxyz".toCharArray();

		private StringBuilder buffer = new StringBuilder( 256 );
		private boolean complete;
		private List<String> alienWords;
		private Map<WordKey, Set<WordLocation>> possibleWords = new HashMap<WordKey, Set<WordLocation>>();

		public void addMessagePiece( String piece ) {
			buffer.append( piece );

			if ( !piece.endsWith( "-" ) ) {
				complete = true;
			}
		}

		public void reset() {
			complete = false;
			possibleWords = new HashMap<WordKey, Set<WordLocation>>();
			alienWords = null;
			buffer.setLength( 0 );
		}

		public boolean isComplete() {
			return complete;
		}

		public List<String> getAlienLexicon() {
			if ( alienWords == null ) {
				processWords();
			}

			return alienWords;
		}

		private void processWords() {
			String message = cleanMessage();
			List<AlienWord> uniqueWords = extractUniqueWords( message );
			alienWords = processWords( uniqueWords );
		}

		private Set<WordLocation> getLocationsForKey( WordKey key ) {
			Set<WordLocation> locationSet = possibleWords.get( key );

			if ( locationSet == null ) {
				locationSet = new HashSet<WordLocation>();
				possibleWords.put( key, locationSet );
			}

			return locationSet;
		}

		private List<AlienWord> extractUniqueWords( String message ) {
			List<AlienWord> uniqueWords = new ArrayList<AlienWord>();
			addFromList( fromFront( message ), uniqueWords );

			for ( char wildcard : LETTERS ) {
				int idx = message.indexOf( wildcard );

				do {
					int nextIdx = message.indexOf( wildcard, idx + 1 );

					if ( nextIdx != -1 ) {
						if ( nextIdx - idx > 2 ) {
							String word = message.substring( idx + 1, nextIdx );

							if ( word.length() >= 2 && word.length() <= 250 ) {
								addWords( new AlienWord( idx + 1, nextIdx - 1, word ), uniqueWords );
							}
						}
					}

					idx = nextIdx;
				} while ( idx != -1 );
			}

			addFromList( fromBack( message ), uniqueWords );
			return uniqueWords;
		}

		private void addFromList( List<AlienWord> words, List<AlienWord> uniqueWords ) {
			for ( AlienWord word : words ) {
				addWords( word, uniqueWords );
			}
		}

		private void addWords( AlienWord word, List<AlienWord> unique ) {
			if ( unique.contains( word ) ) {
				AlienWord existing = unique.get( unique.indexOf( word ) );

				if ( word.location.start < existing.location.start ) {
					unique.remove( existing );
					unique.add( word );
				}
			} else {
				unique.add( word );
			}
			
			addLocationForDistinctWord( word );
		}

		private void addLocationForDistinctWord( AlienWord word ) {
			WordLocation currentLocation = word.location;
			boolean overlaps = false;
			Set<WordLocation> locations = getLocationsForKey( word.key );

			for ( WordLocation location : locations ) {
				if ( currentLocation.overlaps( location ) ) {
					overlaps = true;
				}
			}

			if ( !overlaps ) {
				locations.add( currentLocation );
			}
		}

		private List<String> processWords( List<AlienWord> uniqueWords ) {
			List<AlienWord> occursTwice = getWordsThatOccurAtLeastTwice( uniqueWords );

			Set<AlienWord> wordSet = new HashSet<AlienWord>();
			int count = occursTwice.size();

			for ( int i = 0; i < count; ++i ) {
				AlienWord one = occursTwice.get( i );

				for ( int j = i + 1; j < count; ++j ) {
					AlienWord two = occursTwice.get( j );

					for ( WordLocation locOne : this.getLocationsForKey( one.key ) ) {
						for ( WordLocation locTwo : this.getLocationsForKey( two.key ) ) {
							if ( locOne.overlaps( locTwo ) ) {
								wordSet.add( one );
								wordSet.add( two );
							}
						}
					}
				}
			}

			return getSortedWords( wordSet );
		}

		private List<String> getSortedWords( Set<AlienWord> wordSet ) {
			List<String> alienWords = new ArrayList<String>();
			List<SortableWord> sortable = new ArrayList<SortableWord>();

			for ( AlienWord word : wordSet ) {
				sortable.add( new SortableWord( word ) );
			}

			Collections.sort( sortable );
			for ( SortableWord sorted : sortable ) {
				alienWords.add( sorted.alien.text );
			}

			return alienWords;
		}

		private List<AlienWord> getWordsThatOccurAtLeastTwice( List<AlienWord> pos ) {
			int count = pos.size();
			List<AlienWord> occursTwice = new ArrayList<AlienWord>();

			for ( int i = 0; i < count; ++i ) {
				AlienWord current = pos.get( i );

				if ( getLocationsForKey( current.key ).size() > 1 ) {
					occursTwice.add( current );
				}
			}

			return occursTwice;
		}

		private List<AlienWord> fromBack( String message ) {
			List<AlienWord> words = new ArrayList<AlienWord>();

			int len = message.length();
			for ( char wildcard : LETTERS ) {
				int lastOcc = -1;

				for ( int idx = 0; idx < len; ++idx ) {
					int next = message.indexOf( wildcard, idx );

					if ( next != -1 ) {
						lastOcc = next;
					}
				}

				if ( lastOcc != -1 ) {
					String text = message.substring( lastOcc + 1, len );

					if ( text.length() >= 2 && text.length() <= 250 ) {
						words.add( new AlienWord( lastOcc + 1, len - 1, text ) );
					}
				}
			}

			return words;
		}

		private List<AlienWord> fromFront( String message ) {
			List<AlienWord> words = new ArrayList<AlienWord>();

			for ( char wildcard : LETTERS ) {
				int nextDelimitedByWC = message.indexOf( wildcard );

				if ( nextDelimitedByWC != -1 && nextDelimitedByWC >= 2 ) {
					String text = message.substring( 0, nextDelimitedByWC );

					if ( text.length() >= 2 && text.length() <= 250 ) {
						words.add( new AlienWord( 0, nextDelimitedByWC - 1, text ) );
					}
				}
			}
			
			return words;
		}

		private String cleanMessage() {
			StringBuilder cleanBuffer = new StringBuilder( buffer.length() );

			for ( int i = 0; i < buffer.length(); ++i ) {
				char cur = buffer.charAt( i );

				if ( Character.isLetter( cur ) && Character.isLowerCase( cur ) ) {
					cleanBuffer.append( cur );
				}
			}

			return cleanBuffer.toString();
		}
	}

	protected static class WordLocation {
		private int start;
		private int end;

		public WordLocation( int start, int end ) {
			this.start = start;
			this.end = end;
		}

		public boolean overlaps( WordLocation other ) {
			return other.start >= start && other.start <= end || start >= other.start && start <= other.end;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + end;
			result = prime * result + start;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			WordLocation other = (WordLocation) obj;
			if ( end != other.end )
				return false;
			if ( start != other.start )
				return false;
			return true;
		}

	}

	private static class WordKey {
		private short[] count;

		public WordKey( String text ) {
			count( text );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( count );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			WordKey other = (WordKey) obj;
			if ( !Arrays.equals( count, other.count ) )
				return false;
			return true;
		}

		private void count( String text ) {
			count = new short[ 26 ];

			for ( int i = 0; i < text.length(); ++i ) {
				++count[text.charAt( i ) - 'a'];
			}
		}

	}

	private static class SortableWord implements Comparable<SortableWord> {
		private AlienWord alien;

		public SortableWord( AlienWord alien ) {
			this.alien = alien;
		}

		@Override
		public int compareTo( SortableWord o ) {
			return this.alien.location.end - o.alien.location.end;
		}

	}

	private static class AlienWord {
		private String text;
		private WordKey key;
		private WordLocation location;

		public AlienWord( int wordStart, int wordEnd, String text ) {
			this.text = text;

			key = new WordKey( text );
			location = new WordLocation( wordStart, wordEnd );
		}

		@Override
		public String toString() {
			return text;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( key == null ) ? 0 : key.hashCode() );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			AlienWord other = (AlienWord) obj;
			if ( key == null ) {
				if ( other.key != null )
					return false;
			} else if ( !key.equals( other.key ) )
				return false;
			return true;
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
