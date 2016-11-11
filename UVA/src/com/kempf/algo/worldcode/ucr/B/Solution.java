package com.kempf.algo.worldcode.ucr.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int K = reader.nextInt();
		Set<Integer> xs = new HashSet<Integer>();

		for ( int n = 0; n < N; ++n ) {
			xs.add( reader.nextInt() );
		}

		int idx = 0;
		int[] houses = new int[ xs.size() ];
		for ( int x : xs ) {
			houses[idx++] = x;
		}

		Arrays.sort( houses );
		int radios = 0;
		int radio = -100000000;

		for ( int i = 0; i < houses.length; ++i ) {
			if ( !covered( houses[i], radio, K ) ) {
				radio = nextRadio( i, houses, K );
				++radios;
			}
		}

		System.out.println( radios );
	}

	private int nextRadio( int i, int[] houses, int K ) {
		int loc = houses[i];
		boolean atLeastOne = false;

		while ( i < houses.length && houses[i] - K <= loc ) {
			++i;
			atLeastOne = true;
		}

		if ( atLeastOne ) {
			--i;
		}
		
		return houses[i];
	}

	private boolean covered( int loc, int radio, int K ) {
		return radio >= loc - K && radio <= loc + K;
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
