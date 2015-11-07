package com.kempf.uva11225;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			if ( i > 1 ) {
				buffer.append( '\n' );
			}

			buffer.append( "Hand #" ).append( i ).append( '\n' );
			Hand hand = new Hand();
			int M = reader.nextInt();

			for ( int j = 0; j < M; ++j ) {
				hand.addCard( reader.readln().trim() );
			}

			String WL = "won";
			if ( !hand.won() ) {
				WL = "lost";
			}

			buffer.append( "Game " ).append( WL ).append( " by " ).append( hand.differential() ).append( " point(s).\n" );
		}

		System.out.print( buffer );
	}

	private static class Hand {
		private int oudlers;
		private double score;
		private int scoreNeeded;

		public void addCard( String card ) {
			if ( isOudler( card ) ) {
				++oudlers;
			}

			score += scoreCard( card );
		}

		public boolean won() {
			scoreNeeded = requiredScore();
			return score() >= scoreNeeded;
		}

		public int differential() {
			return Math.abs( scoreNeeded - score() );
		}

		private int score() {
			return (int) score;
		}

		private double scoreCard( String card ) {
			if ( isOudler( card ) || card.contains( "king" ) ) {
				return 4.5;
			}

			if ( card.contains( "queen" ) ) {
				return 3.5;
			}

			if ( card.contains( "knight" ) ) {
				return 2.5;
			}

			if ( card.contains( "jack" ) ) {
				return 1.5;
			}

			return 0.5;
		}

		private boolean isOudler( String card ) {
			return card.equals( "fool" ) || card.equals( "one of trumps" ) || card.equals( "twenty-one of trumps" );
		}

		public int requiredScore() {
			switch ( oudlers ) {
				case 3 :
					return 36;
				case 2 :
					return 41;
				case 1 :
					return 51;
				default:
					return 56;
			}
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
