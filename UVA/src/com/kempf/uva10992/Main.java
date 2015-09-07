package com.kempf.uva10992;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	private static final String[] GS = new String[] { "Tanveer Ahsan", "Shahriar Manzoor", "Adrian Kugel", "Anton Maydell", "Derek Kisman",
			"Rezaul Alam Chowdhury", "Jimmy Mardell", "Monirul Hasan", "K. M. Iftekhar" };
	private static final int[] LAP = new int[] { 2, 5, 7, 11, 15, 20, 28, 36, 4 };
	private static final BigInteger FOUR = BigInteger.valueOf( 4 );
	private static final BigInteger HUN = BigInteger.valueOf( 100 );
	private static final BigInteger FOUR_H = BigInteger.valueOf( 400 );
	private static final BigInteger ALL_IN = BigInteger.valueOf( 2148 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		BigInteger[] mods = new BigInteger[ LAP.length ];
		for ( int i = 0; i < LAP.length; ++i ) {
			mods[i] = BigInteger.valueOf( LAP[i] );
		}

		boolean processedYear = false;
		while ( true ) {
			BigInteger year = new BigInteger( reader.next() );
			BigInteger offset = year.subtract( ALL_IN );

			if ( year.equals( BigInteger.ZERO ) ) {
				break;
			}

			if ( processedYear ) {
				buffer.append( '\n' );
			}

			boolean sawGhost = false;
			buffer.append( year ).append( '\n' );

			if ( year.compareTo( ALL_IN ) < 0 ) {
				buffer.append( "No ghost will come in this year\n" );
				continue;
			}

			for ( int i = 0; i < GS.length; ++i ) {
				if ( i == 8 ) {
					if ( isLeap( year ) ) {
						buffer.append( "Ghost of " ).append( GS[i] ).append( "!!!\n" );
						sawGhost = true;
					}
				} else {
					if ( offset.mod( mods[i] ).equals( BigInteger.ZERO ) ) {
						buffer.append( "Ghost of " ).append( GS[i] ).append( "!!!\n" );
						sawGhost = true;
					}
				}
			}

			if ( !sawGhost ) {
				buffer.append( "No ghost will come in this year\n" );
			}

			processedYear = true;
		}

		System.out.print( buffer );
	}

	private boolean isLeap( BigInteger year ) {
		if ( year.mod( FOUR ).equals( BigInteger.ZERO ) ) {
			if ( year.mod( HUN ).equals( BigInteger.ZERO ) ) {
				return year.mod( FOUR_H ).equals( BigInteger.ZERO );
			} else {
				return true;
			}
		} else {
			return false;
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
