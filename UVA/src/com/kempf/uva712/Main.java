package com.kempf.uva712;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int n;
		int serial = 1;

		while ( ( n = reader.nextInt() ) != 0 ) {
			buffer.append( "S-Tree #" ).append( serial++ ).append( ":\n" );
			String[] vars = new String[ n ];

			for ( int i = 0; i < n; ++i ) {
				vars[i] = reader.next();
			}

			int totalNodes = ( (int) Math.pow( 2, n + 1 ) ) - 1;
			int adj = (int) ( totalNodes - Math.pow( 2, n ) );
			char[] leaves = reader.next().toCharArray();
			int nAss = reader.nextInt();
			for ( int i = 0; i < nAss; ++i ) {
				eval( vars, leaves, new Ass( reader.next() ), adj );
			}

			buffer.append( "\n\n" );
		}

		System.out.print( buffer );
	}

	private void eval( String[] vars, char[] leaves, Ass a, int adj ) {
		int node = 0;

		for ( String var : vars ) {
			if ( a.get( var ) == '1' ) {
				node = 2 * node + 2;
			} else {
				node = 2 * node + 1;
			}
		}

		buffer.append( leaves[node - adj] );
	}

	private static class Ass {
		private char[] a;

		public Ass( String a ) {
			this.a = a.toCharArray();
		}

		public char get( String var ) {
			return a[var.charAt( 1 ) - '1'];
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
