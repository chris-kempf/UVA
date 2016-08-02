package com.kempf.algo.worldcode.dojo.jimandorders;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		List<Order> os = new ArrayList<Order>( N );

		for ( int n = 1; n <= N; ++n ) {
			os.add( new Order( n, reader.nextInt(), reader.nextInt() ) );
		}

		Collections.sort( os );
		for ( int i = 0; i < N; ++i ) {
			if ( i != 0 ) {
				buffer.append( ' ' );
			}
			buffer.append( os.get( i ).id );
		}

		System.out.println( buffer );
	}

	private static class Order implements Comparable<Order> {
		private int id;
		private int start;
		private int end;

		public Order( int id, int start, int duration ) {
			this.id = id;
			this.start = start;
			this.end = start + duration;
		}

		@Override
		public int compareTo( Order o ) {
			int endDif = end - o.end;

			if ( endDif != 0 ) {
				return endDif;
			}

			return id - o.id;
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
		new Solution().solve();
	}

}
