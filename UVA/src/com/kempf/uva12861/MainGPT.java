package com.kempf.uva12861;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

class MainGPT {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			int[] timeZones = new int[ N ];

			for ( int n = 0; n < N; ++n ) {
				timeZones[n] = reader.nextInt();
			}

			Arrays.sort( timeZones );

			int minTotalTimeDifference = 0;
			for ( int i = 0, j = timeZones.length - 1; i < j; i++, j-- ) {
				minTotalTimeDifference += Math.min( Math.abs( timeZones[i] - timeZones[j] ), 24 - Math.abs( timeZones[i] - timeZones[j] ) );
			}

			buffer.append( minTotalTimeDifference ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class ZoneComparator<Integer> implements Comparator<Integer> {

		@Override
		public int compare( Integer o1, Integer o2 ) {
			// TODO Auto-generated method stub
			return 0;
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new MainGPT().solve();
	}

}
