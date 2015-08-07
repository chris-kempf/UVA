package com.kempf.uva10602;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Copy_3_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );
		List<String> words = new ArrayList<String>();

		for ( int i = 0; i < cases; ++i ) {
			int w = reader.nextInt();
			String[] types = new String[ w ];
			String first = reader.next();
			String last = first;
			types[0] = first;
			int presses = last.length();

			for ( int j = 1; j < w; ++j ) {
				words.add( reader.next() );
			}

			int idx = 1;
			while ( !words.isEmpty() ) {
				String best = words.get( 0 );
				int cost = cheapest( last, best );

				for ( int k = 1, lim = words.size(); k < lim; ++k ) {
					String next = words.get( k );
					int cur = cheapest( last, next );

					if ( cur < cost || cur == next.length() && best.length() == cost && cur > best.length() ) {
						cost = cur;
						best = next;
					}
				}

				presses += cost;
				types[idx++] = best;
				last = best;
				words.remove( best );
			}

			buffer.append( presses ).append( '\n' );
			for ( String s : types ) {
				buffer.append( s ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private int cheapest( String last, String cur ) {
		int maxPress = cur.length();
		int copyCost = costWithVoice( last, cur );
		return Math.min( maxPress, copyCost );
	}

	private int costWithVoice( String last, String cur ) {
		int sameIdx = 0;
		int ll = last.length();
		int cl = cur.length();
		int maxSame = Math.min( ll, cl );

		while ( sameIdx < maxSame && last.charAt( sameIdx ) == cur.charAt( sameIdx ) ) {
			++sameIdx;
		}

		return cl - sameIdx;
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
		Copy_3_of_Main solver = new Copy_3_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
