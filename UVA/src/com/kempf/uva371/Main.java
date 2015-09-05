package com.kempf.uva371;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private Map<Long, Long> ackerman = new HashMap<Long, Long>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( true ) {
			int start = reader.nextInt();
			int end = reader.nextInt();

			if ( start > end ) {
				int temp = start;
				start = end;
				end = temp;
			}

			if ( start == 0 && end == 0 ) {
				break;
			}

			int best = 0;
			long len = 0;
			for ( int n = start; n <= end; ++n ) {
				long ack = ackerman( n );

				if ( ack > len ) {
					best = n;
					len = ack;
				}
			}

			buffer.append( "Between " ).append( start ).append( " and " ).append( end ).append( ", " ).append( best )
					.append( " generates the longest sequence of " ).append( len ).append( " values.\n" );
		}

		System.out.print( buffer );
	}

	protected long ackerman( long n ) {
		long start = n;
		if ( ackerman.containsKey( n ) ) {
			return ackerman.get( n );
		}

		long len = 0;
		do {
			if ( n % 2 == 0 ) {
				n /= 2;
			} else {
				n = 3 * n + 1;
			}

			++len;
			if ( n != 1 ) {
				if ( ackerman.containsKey( n ) ) {
					len += ackerman.get( n );
					n = 1;
				}
			}
		} while ( n != 1 );

		ackerman.put( start, len );
		return len;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
