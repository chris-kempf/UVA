package com.kempf.uva974;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private int[] kaps;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		kaprekar();
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			if ( i > 1 ) {
				buffer.append( '\n' );
			}

			buffer.append( "case #" ).append( i ).append( '\n' );
			int start = reader.nextInt();
			int end = reader.nextInt();

			boolean appended = false;
			for ( int k : kaps ) {
				if ( k >= start && k <= end ) {
					buffer.append( k ).append( '\n' );
					appended = true;
				}

				if ( k > end ) {
					break;
				}
			}

			if ( !appended ) {
				buffer.append( "no kaprekar numbers\n" );
			}
		}

		System.out.print( buffer );
	}

	private void kaprekar() {
		Set<Integer> k = new HashSet<Integer>();

		for ( int i = 2; i <= 40000; ++i ) {
			if ( isKap( i ) ) {
				k.add( i );
			}
		}

		kaps = new int[ k.size() ];
		int idx = 0;
		for ( int kap : k ) {
			kaps[idx++] = kap;
		}

		Arrays.sort( kaps );
	}

	private boolean isKap( int n ) {
		int sq = n * n;
		String nstr = String.valueOf( sq );

		for ( int cut = 1, lim = nstr.length(); cut < lim; ++cut ) {
			int a = Integer.parseInt( nstr.substring( 0, cut ) );
			int b = Integer.parseInt( nstr.substring( cut ) );

			if ( b > 0 && ( a + b ) == n ) {
				return true;
			}
		}

		return false;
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
