package com.kempf.uva1727;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private static Map<String, Integer> mToD;

	static {
		mToD = new HashMap<String, Integer>();
		mToD.put( "JAN", 31 );
		mToD.put( "FEB", 28 );
		mToD.put( "MAR", 31 );
		mToD.put( "APR", 30 );
		mToD.put( "MAY", 31 );
		mToD.put( "JUN", 30 );
		mToD.put( "JUL", 31 );
		mToD.put( "AUG", 31 );
		mToD.put( "SEP", 30 );
		mToD.put( "OCT", 31 );
		mToD.put( "NOV", 30 );
		mToD.put( "DEC", 31 );
	}

	private static String[] days = new String[] { "SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT" };

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int dm = mToD.get( reader.next() );
			String day = reader.next();
			int date = 1;

			int dayIdx = 0;
			for ( ; dayIdx < days.length; ++dayIdx ) {
				if ( days[dayIdx].equals( day ) ) {
					break;
				}
			}

			int ends = 0;
			while ( date <= dm ) {
				String cur = days[dayIdx % 7];

				if ( cur.equals( "FRI" ) || cur.equals( "SAT" ) ) {
					++ends;
				}

				++date;
				++dayIdx;
			}

			buffer.append( ends ).append( '\n' );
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
