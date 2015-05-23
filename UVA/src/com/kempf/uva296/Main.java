package com.kempf.uva296;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int LEN = 10000;
	private static String[] codes;

	static {
		codes = new String[ LEN ];
		StringBuilder buffer = new StringBuilder();

		for ( int i = 0; i < LEN; ++i ) {
			getCode( i, buffer );
			codes[i] = buffer.toString();
		}
	}

	private static void getCode( int num, StringBuilder buffer ) {
		buffer.setLength( 0 );

		for ( int i = 0; i < 4; ++i ) {
			buffer.append( (char) ( ( num % 10 ) + '0' ) );
			num /= 10;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<MasterMindRound> rounds = new ArrayList<MasterMindRound>();

		for ( int i = 0; i < cases; ++i ) {
			rounds.clear();

			int numRounds = reader.nextInt();
			for ( int j = 0; j < numRounds; ++j ) {
				rounds.add( new MasterMindRound( reader.next(), new MasterMindScore( reader.next() ) ) );
			}

			processRounds( rounds );
		}
	}

	private void processRounds( List<MasterMindRound> rounds ) {
		String matchingGuess = "";
		int matches = 0;

		for ( int codeId = 0; codeId < LEN; ++codeId ) {
			boolean consistent = true;

			for ( MasterMindRound round : rounds ) {
				if ( !round.consistent( codes[codeId] ) ) {
					consistent = false;
					break;
				}
			}

			if ( consistent ) {
				++matches;
				matchingGuess = codes[codeId];
			}
		}

		printResult( matches, matchingGuess );
	}

	private void printResult( int matches, String matchingGuess ) {
		if ( matches == 1 ) {
			System.out.println( matchingGuess );
		} else if ( matches > 1 ) {
			System.out.println( "indeterminate" );
		} else {
			System.out.println( "impossible" );
		}
	}

	private static class MasterMindRound {
		private String guess;
		private MasterMindScore score;

		public MasterMindRound( String guess, MasterMindScore score ) {
			this.guess = guess;
			this.score = score;
		}

		public boolean consistent( String secretCode ) {
			return score.equals( scoreCode( secretCode ) );
		}

		private MasterMindScore scoreCode( String secretCode ) {
			int exact = 0;
			int misplaced = 0;
			Set<Integer> is = new HashSet<Integer>();

			for ( int i = 0, len = secretCode.length(); i < len; ++i ) {
				if ( guess.charAt( i ) == secretCode.charAt( i ) ) {
					++exact;
					is.add( i );
				}
			}

			Set<Integer> js = new HashSet<Integer>( is );
			for ( int i = 0, len = secretCode.length(); i < len; ++i ) {
				if ( !is.contains( i ) ) {
					for ( int j = 0; j < len; ++j ) {
						if ( i != j && !js.contains( j ) ) {
							if ( guess.charAt( j ) == secretCode.charAt( i ) ) {
								++misplaced;
								is.add( i );
								js.add( j );
								break;
							}
						}
					}
				}
			}

			return new MasterMindScore( exact, misplaced );
		}

	}

	private static class MasterMindScore {
		private int correct;
		private int misplaced;

		public MasterMindScore( String score ) {
			String[] scores = score.split( "/" );
			correct = Integer.parseInt( scores[0].trim() );
			misplaced = Integer.parseInt( scores[1].trim() );
		}

		public MasterMindScore( int correct, int misplaced ) {
			this.correct = correct;
			this.misplaced = misplaced;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + correct;
			result = prime * result + misplaced;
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
			MasterMindScore other = (MasterMindScore) obj;
			if ( correct != other.correct )
				return false;
			if ( misplaced != other.misplaced )
				return false;
			return true;
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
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
