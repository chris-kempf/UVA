package com.kempf.uva10689;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int[] pisanoMods = new int[] { 0, 60, 300, 1500, 15000 };
	private static int[] seqMods = new int[] { 0, 10, 100, 1000, 10000 };
	private int[][] all = new int[][] { null, new int[ 60 ], new int[ 300 ], new int[ 1500 ], new int[ 15000 ] };

	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int a = reader.nextInt();
			int b = reader.nextInt();
			int n = reader.nextInt();
			int m = reader.nextInt();

			int[] seq = all[m];
			int idx = n % pisanoMods[m];
			calc( a, b, seq, pisanoMods[m], seqMods[m] );

			extractDigits( seq[idx], m );
		}

		System.out.print( buffer );
	}

	private void extractDigits( int num, int digs ) {
		aux.setLength( 0 );
		String nstr = String.valueOf( num );
		int nidx = nstr.length() - 1;

		while ( nidx >= 0 && digs > 0 ) {
			aux.insert( 0, nstr.charAt( nidx-- ) );
			--digs;
		}

		String lastm = aux.toString();
		while ( lastm.length() > 0 && lastm.charAt( 0 ) == '0' ) {
			lastm = lastm.substring( 1 );
		}

		if ( lastm.isEmpty() ) {
			buffer.append( "0\n" );
		} else {
			buffer.append( lastm ).append( '\n' );
		}
	}

	private void calc( int a, int b, int[] seq, int lim, int seqMod ) {
		seq[0] = a;
		seq[1] = b;

		for ( int i = 2; i < lim; ++i ) {
			seq[i] = ( seq[i - 1] + seq[i - 2] ) % seqMod;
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
