package com.kempf.uva150;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		long t = System.currentTimeMillis();
		DateFixer fixer = new DateFixer();

		System.out.println( System.currentTimeMillis() - t );
		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			String date = input.trim();

			if ( fixer.isNewStyle( date ) ) {
				System.out.println( fixer.newStyleToOld.get( date ) );
			} else {
				System.out.println( fixer.oldStyleToNew.get( date ) );
			}
		}
	}

	private static class DateFixer {
		private Map<String, String> oldStyleToNew = new HashMap<String, String>();
		private Map<String, String> newStyleToOld = new HashMap<String, String>();
		private Map<Date, Date> oldStyleToNewObj = new HashMap<Date, Date>();
		private Map<Date, Date> newStyleToOldObj = new HashMap<Date, Date>();

		public DateFixer() {
			init();
		}

		public boolean isNewStyle( String date ) {
			return newStyleToOld.containsKey( date );

		}

		public boolean isOldStyle( String date ) {
			return oldStyleToNew.containsKey( date );
		}

		//	//Thursday 4 October 1582 was Friday 15 October 1582
		private void init() {
			DateRoller oldStyle = new DateRoller( DayOfWeek.Thursday, 1582, 9, 4, false );
			DateRoller newStyle = new DateRoller( DayOfWeek.Thursday, 1582, 9, 14, true );

			while ( oldStyle.year < 2101 ) {
				Date oldDate = oldStyle.getDateObj();
				Date newDate = newStyle.getDateObj();

				oldStyleToNewObj.put( oldDate, newDate );
				newStyleToOldObj.put( newDate, oldDate );

				oldStyle.roll();
				newStyle.roll();
			}
		}
	}

	private static class Date {
		private static final String[] MONTH_NAMES = new String[] { "January", "February", "March", "April", "May", "June", "July", "August",
				"September", "October", "November", "December" };

		private DayOfWeek day;
		private int year;
		private int month;
		private int date;

		public Date( DayOfWeek day, int year, int month, int date ) {
			this.day = day;
			this.year = year;
			this.month = month;
			this.date = date;
		}

		public String getAsteriskedDate() {
			return String.format( "%s %d* %s %d", day.toString(), date, MONTH_NAMES[month], year );
		}

		public String getDate() {
			return String.format( "%s %d %s %d", day.toString(), date, MONTH_NAMES[month], year );
		}

	}

	private static class DateRoller {

		private static final int[] DAYS_IN_MONTH = new int[] { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

		private DayOfWeek day;
		private int year;
		private int month;
		private int date;
		private boolean leapsOnlyBy400;

		public DateRoller( DayOfWeek day, int year, int month, int date, boolean leapsOnlyBy400 ) {
			this.day = day;
			this.year = year;
			this.month = month;
			this.date = date;
			this.leapsOnlyBy400 = leapsOnlyBy400;
		}

		public void roll() {
			day = DayOfWeek.next( day );

			++date;
			if ( month == 1 ) {
				if ( isLeapYear() ) {
					if ( date == 30 ) {
						date = 1;
						month = 2;
					}
				} else {
					if ( date == 29 ) {
						date = 1;
						month = 2;
					}
				}
			} else {
				int daysForMonth = DAYS_IN_MONTH[month];
				if ( date > daysForMonth ) {
					date = 1;
					++month;

					if ( month == 12 ) {
						month = 0;
						++year;
					}
				}
			}
		}

		private boolean isLeapYear() {
			if ( leapsOnlyBy400 ) {
				return year % 4 == 0 && year % 400 == 0;
			} else {
				return year % 4 == 0;
			}
		}

		public Date getDateObj() {
			return new Date( day, year, month, date );
		}

	}

	private static enum DayOfWeek {
		Sunday, Monday, Tuesday, Wednesday, Thursday, Friday, Saturday;

		public static DayOfWeek next( DayOfWeek day ) {
			switch ( day ) {
				case Sunday :
					return Monday;
				case Monday :
					return Tuesday;
				case Tuesday :
					return Wednesday;
				case Wednesday :
					return Thursday;
				case Thursday :
					return Friday;
				case Friday :
					return Saturday;
				default:
					return Sunday;
			}
		}
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

	private static class ByteReader {
		private static final int DEFAULT_SIZE = 65536;

		private ReadableByteChannel in;
		private ByteBuffer buffer;
		private byte[] bytes;

		public ByteReader() {
			this( DEFAULT_SIZE );
		}

		public ByteReader( int size ) {
			in = Channels.newChannel( System.in );
			buffer = ByteBuffer.allocateDirect( DEFAULT_SIZE );
			buffer.flip();
			bytes = new byte[ DEFAULT_SIZE ];
		}

		private int fillBuffer() throws IOException {
			buffer.clear();
			int bytesRead = in.read( buffer );
			buffer.flip();
			return bytesRead;
		}

		public String readLine() throws IOException {
			int idx = 0;

			if ( !buffer.hasRemaining() ) {
				int read = fillBuffer();

				if ( read == -1 ) {
					return null;
				}
			}

			while ( buffer.hasRemaining() ) {
				byte next = buffer.get();

				if ( next != 10 && next != 13 ) {
					bytes[idx++] = next;
				}

				if ( next == 13 ) {
					return new String( bytes, 0, idx );
				}

				if ( !buffer.hasRemaining() ) {
					int read = fillBuffer();

					if ( read == -1 ) {
						return null;
					}
				}
			}

			return "";
		}

	}

}
