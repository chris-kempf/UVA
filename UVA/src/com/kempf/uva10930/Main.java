package com.kempf.uva10930;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;
		int len;
		Set<Integer> sums = new HashSet<Integer>();
		Set<Integer> aux = new HashSet<Integer>();

		while ( ( len = reader.nextInt() ) != -1 ) {
			sums.clear();
			buffer.append( "Case #" ).append( serial++ ).append( ':' );
			boolean isA = true;

			int an = reader.nextInt();
			if ( an < 1 ) {
				isA = false;
			}

			sums.add( an );
			buffer.append( ' ' ).append( an );

			for ( int i = 1; i < len; ++i ) {
				int an1 = reader.nextInt();
				buffer.append( ' ' ).append( an1 );

				if ( an1 <= an || sums.contains( an1 ) ) {
					isA = false;
				}

				an = an1;
				aux.clear();
				for ( int sum : sums ) {
					aux.add( sum + an1 );
				}

				sums.add( an1 );
				sums.addAll( aux );
			}

			buffer.append( '\n' );
			if ( isA ) {
				buffer.append( "This is an A-sequence.\n" );
			} else {
				buffer.append( "This is not an A-sequence.\n" );
			}
		}

		System.out.print( buffer );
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
