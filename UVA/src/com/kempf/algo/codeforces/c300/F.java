package com.kempf.algo.codeforces.c300;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class F {

	public void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int n = reader.nextInt();
		int[] heap = new int[ n + 1 ];

		for ( int i = 1; i <= n; ++i ) {
			heap[i] = reader.nextInt();
		}

		for ( int k = 1; k < n; ++k ) {
			if ( k > 1 ) {
				System.out.print( " " );
			}

			System.out.print( violationsForKHeap( heap, k ) );
		}

		System.out.println();
	}

	private int violationsForKHeap( int[] n, int k ) {
		int v = 0;
		int pIdx = 1;

		for ( int lev = 0; lev < n.length; ++lev ) {
			if ( pIdx >= n.length ) {
				break;
			}

			int pVal = n[pIdx];
			for ( int i = 0; i < k; ++i ) {
				++pIdx;

				if ( pIdx >= n.length ) {
					continue;
				}

				if ( pVal > n[pIdx] ) {
					++v;
				}
			}

		}

		return v;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		F solver = new F();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
