package com.kempf.uva10100;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseid = 1;

		while ( true ) {
			String a1 = reader.readln();

			if ( a1 == null || "donedone".equals( a1 ) ) {
				break;
			}

			String a2 = reader.readln();
			longest( caseid++, a1, a2 );
		}

		System.out.print( buffer );
	}

	private void longest( int caseid, String a1, String a2 ) {
		buffer.append( caseid < 10 ? " " + caseid : caseid ).append( ". " );
		List<String> toks1 = tokens( a1 );
		List<String> toks2 = tokens( a2 );

		if ( a1.isEmpty() || a2.isEmpty() ) {
			buffer.append( "Blank!\n" );
		} else {
			buffer.append( "Length of longest match: " ).append( lcs( toks1, toks2 ) ).append( '\n' );
		}
	}

	private int lcs( List<String> toks1, List<String> toks2 ) {
		int M = toks1.size();
		int N = toks2.size();
		int[][] grid = new int[ M + 1 ][ N + 1 ];

		for ( int m = 1; m <= M; ++m ) {
			String mstr = toks1.get( m - 1 );

			for ( int n = 1; n <= N; ++n ) {
				String nstr = toks2.get( n - 1 );

				if ( mstr.equals( nstr ) ) {
					grid[m][n] = grid[m - 1][n - 1] + 1;
				} else {
					grid[m][n] = Math.max( grid[m - 1][n], grid[m][n - 1] );
				}
			}
		}

		return grid[M][N];
	}

	private List<String> tokens( String str ) {
		List<String> tokens = new ArrayList<String>();
		aux.setLength( 0 );

		for ( char c : str.toCharArray() ) {
			if ( Character.isAlphabetic( c ) || Character.isDigit( c ) ) {
				aux.append( c );
			} else {
				if ( aux.length() > 0 ) {
					tokens.add( aux.toString() );
				}

				aux.setLength( 0 );
			}
		}

		if ( aux.length() > 0 ) {
			tokens.add( aux.toString() );
		}

		return tokens;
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
