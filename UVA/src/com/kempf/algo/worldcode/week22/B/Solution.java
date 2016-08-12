package com.kempf.algo.worldcode.week22.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		List<Double> ns = new ArrayList<Double>( N );

		double perimeter = 0;
		for ( int n = 0; n < N; ++n ) {
			double nextSide = reader.nextInt();
			perimeter += nextSide;
			ns.add( nextSide );
		}

		Collections.sort( ns );
		int cuts = 0;
		while ( true ) {
			double biggest = ns.remove( ns.size() - 1 );
			
			if ( biggest < perimeter - biggest ) {
				break;
			}

			biggest /= 2.0;
			ns.add( biggest );
			ns.add( biggest );
			++cuts;
			Collections.sort( ns );
		}

		System.out.println( cuts );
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
