package com.kempf.uva169;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Main {

	void solve() throws IOException {
		String message;
		AlienInterpreter interpreter = new AlienInterpreter();

		while ( ( message = readNextNonEmptyLine() ) != null ) {
			if ( message.startsWith( "#" ) ) {
				break;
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
	}

	private static class AlienInterpreter {
		private static final char[] LETTERS = "abcdefghijklmnopqrstuvwxyz".toCharArray();

		private StringBuilder buffer = new StringBuilder( 256 );
		private boolean complete;
		private List<String> alienWords;
		private Map<WordKey, Set<WordLocation>> possibleWords;

		public void addMessagePiece( String piece ) {
			buffer.append( piece );

			if ( !piece.endsWith( "-" ) ) {
				complete = true;
			}
		}

		public void reset() {
			complete = false;
			possibleWords = null;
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
			buildAllPossibleWordKeys( message );
			alienWords = processWords( extractPossibilities( message ) );
		}

		private void buildAllPossibleWordKeys( String message ) {
			possibleWords = new HashMap<WordKey, Set<WordLocation>>();
			int messLen = message.length();

			for ( int len = 2; len <= 250; ++len ) {
				for ( int i = 0; i <= messLen - len; ++i ) {
					getLocationsForKey( new WordKey( message.substring( i, i + len ) ) ).add( new WordLocation( i, i + len - 1 ) );
				}
			}
		}

		private Set<WordLocation> getLocationsForKey( WordKey key ) {
			Set<WordLocation> locationSet = possibleWords.get( key );

			if ( locationSet == null ) {
				locationSet = new HashSet<WordLocation>();
				possibleWords.put( key, locationSet );
			}

			return locationSet;
		}

		private List<AlienWord> extractPossibilities( String message ) {
			List<AlienWord> pos = new ArrayList<AlienWord>();
			pos.addAll( fromFront( message ) );
			pos.addAll( fromBack( message ) );

			for ( char wildcard : LETTERS ) {
				int idx = message.indexOf( wildcard );

				do {
					int nextIdx = message.indexOf( wildcard, idx + 1 );

					if ( nextIdx != -1 ) {
						if ( nextIdx - idx > 2 ) {
							String word = message.substring( idx + 1, nextIdx );

							if ( word.length() >= 2 ) {
								pos.add( new AlienWord( idx + 1, nextIdx - 1, word ) );
							}
						}
					}

					idx = nextIdx;
				} while ( idx != -1 );
			}

			return pos;
		}

		private List<String> processWords( List<AlienWord> pos ) {
			List<String> alienWords = new ArrayList<String>();
			List<AlienWord> occursTwice = getWordsThatOccurAtLeastTwice( pos );

			Set<AlienWord> wordSet = new HashSet<AlienWord>();
			int count = occursTwice.size();

			for ( int i = 0; i < count; ++i ) {
				AlienWord one = occursTwice.get( i );

				for ( int j = i + 1; j < count; ++j ) {
					AlienWord two = occursTwice.get( j );

					if ( one.key.equals( two.key ) ) {
						continue;
					}
					
					if ( one.text.equals( "jdy" ) ) {
						System.out.println( "" );
					}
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

			for ( AlienWord word : wordSet ) {
				System.out.println( word );
			}

			return alienWords;
		}

		private List<AlienWord> getWordsThatOccurAtLeastTwice( List<AlienWord> pos ) {
			int count = pos.size();
			List<AlienWord> occursTwice = new ArrayList<AlienWord>();

			for ( int i = 0; i < count; ++i ) {
				AlienWord current = pos.get( i );

				Set<WordLocation> location = getLocationsForKey( current.key );
				List<WordLocation> locationList = new ArrayList<WordLocation>( location );

				boolean added = false;
				for ( int j = 0; j < locationList.size() && !added; ++j ) {
					for ( int k = j + 1; k < locationList.size() && !added; ++k ) {
						if ( !locationList.get( j ).overlaps( locationList.get( k ) ) ) {
							occursTwice.add( current );
							added = true;
						}
					}
				}
			}

			return occursTwice;
		}

		private List<AlienWord> fromBack( String message ) {
			List<AlienWord> words = new ArrayList<AlienWord>();
			int len = 2;
			int startIdx = message.length() - 2;
			int end = message.length() - 1;
			int endIdx = message.length() > 250 ? message.length() - 250 : 0;

			for ( ; startIdx >= endIdx; --startIdx ) {
				words.add( new AlienWord( startIdx, end, message.substring( startIdx, startIdx + len ) ) );
				++len;
			}

			return words;
		}

		private List<AlienWord> fromFront( String message ) {
			List<AlienWord> words = new ArrayList<AlienWord>();
			int messageLen = message.length();

			for ( int i = 2; i <= 250 && i <= messageLen; ++i ) {
				words.add( new AlienWord( 0, i - 1, message.substring( 0, i ) ) );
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
