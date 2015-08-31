package com.kempf.uva11356;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
	}

	private static enum Month {
		January(
				31 ),
		February(
				28 ),
		March(
				31 ),
		April(
				30 ),
		May(
				31 ),
		June(
				30 ),
		July(
				31 ),
		August(
				31 ),
		September(
				30 ),
		October(
				31 ),
		November(
				30 ),
		December(
				31 );

		private int days;

		private Month( int days ) {
			this.days = days;
		}
	}

	protected static class Date {
		private Month month;
		private int year;
		private int day;

		public Date( Month month, int year, int day ) {
			this.month = month;
			this.year = year;
			this.day = day;
		}

		public Date( String date ) {
			String[] dcs = date.split( "-" );

			year = Integer.parseInt( dcs[0] );
			month = Month.valueOf( dcs[1] );
			day = Integer.parseInt( dcs[2] );
		}

		public Date roll( int days ) {
			Month rollingMonth = month;

			while ( days > 0 ) {
				int daysInMonth = rollingMonth.days;

				if ( rollingMonth == Month.February ) {
					if ( isLeapYear() ) {
						daysInMonth = 29;
					}
				}

				
			}

			return null;
		}

		protected boolean isLeapYear() {
			if ( year % 4 == 0 ) {
				if ( year % 100 == 0 ) {
					return year % 400 == 0;
				} else {
					return true;
				}
			} else {
				return false;
			}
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
