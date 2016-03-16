package com.kempf.uva612;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<DNA> dna = new ArrayList<DNA>();

		for ( int i = 0; i < cases; ++i ) {
			dna.clear();
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			reader.nextInt();
			int n = reader.nextInt();

			for ( int j = 0; j < n; ++j ) {
				dna.add( new DNA( reader.next(), j ) );
			}

			Collections.sort( dna );
			for ( DNA s : dna ) {
				buffer.append( s.dna ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static class DNA implements Comparable<DNA> {
		private String dna;
		private int invs;
		private int idx;

		public DNA( String dna, int idx ) {
			this.dna = dna;
			this.idx = idx;

			invs();
		}

		private void invs() {
			int len = dna.length();

			for ( int i = 0; i < len; ++i ) {
				char c = dna.charAt( i );

				for ( int j = i + 1; j < len; ++j ) {
					if ( c > dna.charAt( j ) ) {
						++invs;
					}
				}
			}
		}

		@Override
		public int compareTo( DNA o ) {
			int dif = invs - o.invs;

			if ( dif != 0 ) {
				return dif;
			}

			return idx - o.idx;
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
