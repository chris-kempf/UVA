package com.kempf.uva11548;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		String[] words = new String[ 70 ];

		for ( int i = 0; i < cases; ++i ) {
			int wordCount = reader.nextInt();

			for ( int j = 0; j < wordCount; ++j ) {
				words[j] = reader.next();
			}

			score( words, wordCount );
		}
	}

	private void score( String[] words, int count ) {
		int maxScore = 0;

		for ( int i = 0; i < count; ++i ) {
			for ( int j = i + 1; j < count; ++j ) {
				int score = bestPairScore( words[i], words[j] );

				if ( score > maxScore ) {
					maxScore = score;
				}
			}
		}

		System.out.println( maxScore );
	}

	private int bestPairScore( String a, String b ) {
		int len = a.length() + 2 * b.length();
		StringBuilder bufferA = new StringBuilder( len );
		appendSpaces( b.length(), bufferA );
		bufferA.append( a );
		appendSpaces( b.length(), bufferA );

		StringBuilder bufferB = new StringBuilder( len );
		bufferB.append( b );
		int bestScore = 0;

		while ( bufferB.length() != bufferA.length() ) {
			int curScore = scoreBuffer( bufferA, bufferB );

			if ( curScore > bestScore ) {
				bestScore = curScore;
			}

			bufferB.insert( 0, ' ' );
		}

		return bestScore;
	}

	private int scoreBuffer( StringBuilder bufferA, StringBuilder bufferB ) {
		int matches = 0;
		int max = Math.min( bufferA.length(), bufferB.length() );

		for ( int i = 0; i < max; ++i ) {
			char a = bufferA.charAt( i );
			if ( a == ' ' ) {
				continue;
			}

			char b = bufferB.charAt( i );
			if ( b == ' ' ) {
				continue;
			}

			if ( a == b ) {
				++matches;
			}
		}

		return matches;
	}

	private void appendSpaces( int sp, StringBuilder buffer ) {
		for ( int i = 0; i < sp; ++i ) {
			buffer.append( ' ' );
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
