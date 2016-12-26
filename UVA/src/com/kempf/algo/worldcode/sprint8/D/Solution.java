package com.kempf.algo.worldcode.sprint8.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private static Set<Integer> p = ps();
	private StringBuilder buffer = new StringBuilder( 16384 );
	private static final int ans[] = new int[] { 0, 0, 0, 0, 0, 218, 95, 396, 513 };

	void solve() throws IOException {
		gen();
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int n = reader.nextInt();
			if ( n < 9 ) {
				buffer.append( ans[n] ).append( '\n' );
			} else {
				buffer.append( '\n' );
			}
		}
		System.out.print( buffer );
	}

	private void gen() {
		Set<Integer> p = ps();
		int[] cts = new int[ 40 ];

		for ( long i = 1000000; i < 10000000; ++i ) {
			char[] cs = String.valueOf( i ).toCharArray();

			if ( special( cs ) ) {
				System.out.println( i + "\t" + sum( i ) );
				++cts[last5( i )];
			}
		}

		for ( int i = 0; i < cts.length; ++i ) {
			if ( cts[i] > 0 ) {
				System.out.println( i + "\t" + cts[i] );
			}
		}
	}

	private int last5( long n ) {
		int s = 0;
		char[] cs = String.valueOf( n ).toCharArray();
		int idx = cs.length - 1;
		int added = 0;

		while ( added < 5 ) {
			s += cs[idx--] - '0';
			++added;
		}

		return s;
	}

	private int sum( long num ) {
		int s = 0;

		while ( num > 0 ) {
			s += num % 10;
			num /= 10;
		}

		return s;
	}

	private boolean special( char[] cs ) {
		return pass( cs, 3 ) && pass( cs, 4 ) && pass( cs, 5 );
	}

	private boolean pass( char[] cs, int len ) {
		for ( int start = 0; start <= cs.length - len; ++start ) {
			int num = 0;

			for ( int i = 0; i < len; ++i ) {
				num += cs[i + start] - '0';
			}

			if ( !p.contains( num ) ) {
				return false;
			}
		}

		return true;
	}

	private static Set<Integer> ps() {
		Set<Integer> p = new HashSet<Integer>();

		for ( int i = 2; i < 45; ++i ) {
			boolean prime = true;

			for ( int j = 2; j * j <= i; ++j ) {
				if ( i % j == 0 ) {
					prime = false;
					break;
				}
			}

			if ( prime ) {
				p.add( i );
			}
		}

		return p;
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
