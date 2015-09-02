package com.kempf.uva12439;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 8096 );
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			Date first = new Date( reader.readln() );
			Date second = new Date( reader.readln() );

			buffer.append( "Case " ).append( i ).append( ": " ).append( first.numLeaps( second ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Date {
		private Month month;
		private int day;
		private int year;

		public Date( Month month, int day, int year ) {
			this.month = month;
			this.day = day;
			this.year = year;
		}

		public Date( String date ) {
			String[] dateComps = date.split( " " );

			month = Month.valueOf( dateComps[0] );
			day = Integer.parseInt( dateComps[1].replaceAll( ",", "" ) );
			year = Integer.parseInt( dateComps[2] );
		}

		public int numLeaps( Date later ) {
			Date start = leapAfter( this );
			Date end = leapBefore( later );

			if ( start.year > end.year ) {
				return 0;
			}

			if ( start.year == end.year ) {
				return 1;
			}

			if ( end.year - start.year < 1000 ) {
				return leapBetweenYears( start.year, end.year );
			}

			int next400 = next400Leap( start.year, 1 );
			int leaps = leapBetweenYears( start.year, next400 );
			int prev400 = next400Leap( end.year, -1 );
			leaps += leapBetweenYears( prev400, end.year );

			int yearsBy400 = ( prev400 - next400 );
		    return leaps + yearsBy400 / 4 - yearsBy400 / 100 + yearsBy400 / 400 - 1;
		}

		private int next400Leap( int year, int shift ) {
			int del = 4 * shift;

			while ( year % 400 != 0 ) {
				year += del;
			}

			return year;
		}

		private int leapBetweenYears( int start, int end ) {
			int total = 0;

			for ( int y = start; y <= end; y += 4 ) {
				if ( isLeap( y ) ) {
					++total;
				}
			}

			return total;
		}

		private Date leapBefore( Date date ) {
			if ( isLeap( date.year ) ) {
				if ( date.month.ordinal() > 1 ) {
					return new Date( Month.February, 29, date.year );
				} else if ( date.month == Month.February && date.day == 29 ) {
					return date;
				}
			}

			return new Date( Month.February, 29, nextLeapYear( date.year - 1, -1 ) );
		}

		private Date leapAfter( Date date ) {
			if ( isLeap( date.year ) ) {
				if ( date.month == Month.January || date.month == Month.February ) {
					return new Date( Month.February, 29, date.year );
				}
			}

			return new Date( Month.February, 29, nextLeapYear( date.year + 1, 1 ) );
		}

		private int nextLeapYear( int year, int delta ) {
			int leap = year;

			while ( !isLeap( leap ) ) {
				leap += delta;
			}

			return leap;
		}

		private boolean isLeap( int year ) {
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

	private static enum Month {
		January,
		February,
		March,
		April,
		May,
		June,
		July,
		August,
		September,
		October,
		November,
		December;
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
