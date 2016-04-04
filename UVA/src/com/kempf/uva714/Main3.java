package com.kempf.uva714;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main3 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int books = reader.nextInt();
			int scribes = reader.nextInt();
			long[] lens = new long[ books ];
			long total = 0;
			int shortest = Integer.MAX_VALUE;

			for ( int j = 0; j < lens.length; ++j ) {
				lens[j] = reader.nextInt();
				total += lens[j];

				if ( lens[j] < shortest ) {
					shortest = (int) lens[j];
				}
			}

			partition( lens, books, scribes, total, shortest, total );
		}

		System.out.print( buffer );
	}

	private void partition( long[] lens, int books, int scribes, long total, long left, long right ) {
		long opt = total / scribes;
		if ( total % scribes != 0 ) {
			++opt;
		}

		while ( left <= right ) {
			long mid = ( left + right ) / 2;
			long ldist = dist( left, assign( left, lens, scribes ) );
			long rdist = dist( right, assign( right, lens, scribes ) );

			if ( ldist < rdist ) {
				right = mid;
			} else if ( rdist < ldist ) {
				left = mid; 
			} else {
				left = mid;
				break;
			}
		}

		System.out.println( left );
	}

	private long[] assign( long part, long[] lens, int scribes ) {
		long[] parts = new long[ scribes ];
		long cur = 0;
		int sidx = 0;

		for ( int i = 0; i < lens.length; ++i ) {
			if ( cur + lens[i] > part && scribes > 1 ) {
				parts[sidx++] = cur;
				cur = lens[i];
				--scribes;
			} else {
				cur += lens[i];
			}
		}

		parts[sidx] = cur;
		return parts;
	}

	private long dist( long opt, long[] parts ) {
		long max = 0;

		for ( int i = 0; i < parts.length; ++i ) {
			long cur = Math.abs( parts[i] - opt );

			if ( cur > max ) {
				max = cur;
			}
		}

		return max;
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
		new Main3().solve();
	}

}
