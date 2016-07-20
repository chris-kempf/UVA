package com.kempf.algo.worldcode.dojo.cut;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int sticks = reader.nextInt();
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
		for ( int s = 0; s < sticks; ++s ) {
			pq.add( reader.nextInt() );
		}

		while ( !pq.isEmpty() ) {
			buffer.append( pq.size() ).append( '\n' );

			PriorityQueue<Integer> next = new PriorityQueue<Integer>();
			int cut = pq.remove();
			while ( !pq.isEmpty() ) {
				int ncut = pq.remove() - cut;

				if ( ncut > 0 ) {
					next.add( ncut );
				}
			}

			pq = next;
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
