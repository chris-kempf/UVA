package com.kempf.uva10374;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		Map<String, String> nameToParty = new HashMap<String, String>();
		Map<String, Integer> nameToVotes = new HashMap<String, Integer>();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			nameToParty.clear();
			nameToVotes.clear();
			int n = reader.nextInt();

			for ( int j = 0; j < n; ++j ) {
				nameToParty.put( reader.readln().trim(), reader.readln().trim() );
			}

			int votes = reader.nextInt();
			for ( int j = 0; j < votes; ++j ) {
				String vote = reader.readln().trim();

				if ( nameToParty.containsKey( vote ) ) {
					Integer count = nameToVotes.get( vote );

					if ( count == null ) {
						count = 0;
					}

					++count;
					nameToVotes.put( vote, count );
				}
			}

			checkWinner( nameToParty, nameToVotes );
		}
	}

	private void checkWinner( Map<String, String> nameToParty, Map<String, Integer> nameToVotes ) {
		int max = 0;
		boolean dup = false;
		String winner = null;

		for ( String cand : nameToVotes.keySet() ) {
			int total = nameToVotes.get( cand );

			if ( total > max ) {
				max = total;
				dup = false;
				winner = cand;
			} else if ( total == max ) {
				dup = true;
			}
		}

		if ( dup || winner == null ) {
			System.out.println( "tie" );
		} else {
			System.out.println( nameToParty.get( winner ) );
		}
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
