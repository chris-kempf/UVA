package com.kempf.algo.worldcode.md;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		Map<Integer, List<Integer>> ocs = new HashMap<Integer, List<Integer>>();

		for ( int n = 0; n < N; ++n ) {
			int v = reader.nextInt();
			List<Integer> oc = ocs.get( v );

			if ( oc == null ) {
				oc = new ArrayList<Integer>();
				ocs.put( v, oc );
			}

			oc.add( n );
		}

		int min = Integer.MAX_VALUE;
		for ( int v : ocs.keySet() ) {
			List<Integer> vs = ocs.get( v );
			Collections.sort( vs );

			for ( int i = 0; i < vs.size() - 1; ++i ) {
				int d = vs.get( i + 1 ) - vs.get( i );

				if ( d < min ) {
					min = d;
				}
			}
		}

		System.out.println( min == Integer.MAX_VALUE ? -1 : min );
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
