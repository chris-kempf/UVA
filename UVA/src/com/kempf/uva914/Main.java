package com.kempf.uva914;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static int MIL = 2000100;
	private static int[] ps;

	static {
		boolean sieve[] = new boolean[ MIL ];
		int lim = (int) Math.ceil( Math.sqrt( MIL ) );
		Set<Integer> pset = new HashSet<Integer>();

		for ( int inc = 2; inc <= lim; inc += 2 ) {
			for ( int i = inc + inc; i < sieve.length; i += inc ) {
				sieve[i] = true;
			}

			if ( inc == 2 ) {
				--inc;
			}
		}

		for ( int i = 2; i < sieve.length; ++i ) {
			if ( !sieve[i] ) {
				pset.add( i );
			}
		}

		ps = new int[ pset.size() ];
		int idx = 0;
		for ( int p : pset ) {
			ps[idx++] = p;
		}

		Arrays.sort( ps );
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		Map<Integer, Integer> jtoc = new HashMap<Integer, Integer>();

		for ( int i = 0; i < cases; ++i ) {
			jtoc.clear();
			int low = reader.nextInt();
			int high = reader.nextInt();

			int sidx = Arrays.binarySearch( ps, low );
			if ( sidx < 0 ) {
				sidx = -( sidx + 1 );
			}

			int max = -1;
			int maxJ = 0;

			for ( int j = sidx;; ++j ) {
				int a = ps[j];
				int b = ps[j + 1];

				if ( b <= high ) {
					int jump = b - a;
					Integer oc = jtoc.get( jump );
					if ( oc == null ) {
						oc = 0;
					}

					++oc;
					jtoc.put( jump, oc );

					if ( oc > max ) {
						max = oc;
						maxJ = jump;
					}
				} else {
					break;
				}
			}

			boolean found = max != -1;
			for ( int key : jtoc.keySet() ) {
				if ( jtoc.get( key ) == max && key != maxJ ) {
					found = false;
				}
			}

			if ( found ) {
				buffer.append( "The jumping champion is " ).append( maxJ ).append( '\n' );
			} else {
				buffer.append( "No jumping champion\n" );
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
