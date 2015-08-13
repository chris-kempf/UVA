package com.kempf.uva11961;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static char[] els = "AGCT".toCharArray();

	private Set<String> dna = new HashSet<String>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );
		Set<String> dnaBuffer = new HashSet<String>();

		for ( int i = 0; i < cases; ++i ) {
			dna.clear();
			int len = reader.nextInt();
			int mutations = reader.nextInt();
			dna.add( reader.next() );

			while ( mutations > 0 ) {
				dnaBuffer.clear();

				for ( String gene : dna ) {
					nextMutation( gene.toCharArray(), len, dnaBuffer );
				}

				dna.addAll( dnaBuffer );
				--mutations;
			}

			List<String> genes = new ArrayList<String>( dna );
			Collections.sort( genes );

			buffer.append( genes.size() ).append( '\n' );
			for ( String gene : genes ) {
				buffer.append( gene ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void nextMutation( char[] genome, int len, Set<String> dnaBuffer ) {
		for ( int i = 0; i < len; ++i ) {
			char orig = genome[i];

			for ( char rep : els ) {
				genome[i] = rep;
				dnaBuffer.add( new String( genome ) );
			}

			genome[i] = orig;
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
