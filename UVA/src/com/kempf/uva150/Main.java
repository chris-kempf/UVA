package com.kempf.uva150;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		DateFixer fixer = new DateFixer();

		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			Date date = Date.fromString( input.trim() );

			if ( fixer.isNewStyle( date ) ) {
				System.out.println( fixer.newStyleToOld.get( date ).getAsteriskedDate() );
			} else if ( fixer.isOldStyle( date ) ) {
				System.out.println( fixer.oldStyleToNew.get( date ).getDate() );
			} else {
				System.out.println( "outta luck" );
			}
		}
	}

	private static class DateFixer {
		private Map<Date, Date> oldStyleToNew = new HashMap<Date, Date>();
		private Map<Date, Date> newStyleToOld = new HashMap<Date, Date>();

		public DateFixer() {
			init();
		}

		public boolean isNewStyle( Date date ) {
			return newStyleToOld.containsKey( date );

		}

		public boolean isOldStyle( Date date ) {
			return oldStyleToNew.containsKey( date );
		}

		private void init() {
			DateRoller oldStyle = new DateRoller( DayOfWeek.Friday, 1582, 9, 5, false );
			DateRoller newStyle = new DateRoller( DayOfWeek.Friday, 1582, 9, 15, true );

			while ( oldStyle.year < 2101 ) {
				Date oldDate = oldStyle.getDateObj();
				Date newDate = newStyle.getDateObj();

				oldStyleToNew.put( oldDate, newDate );
				newStyleToOld.put( newDate, oldDate );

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

		public static Date fromString( String dateString ) {
			StringTokenizer data = new StringTokenizer( dateString );

			DayOfWeek day = DayOfWeek.valueOf( data.nextToken() );
			int date = Integer.parseInt( data.nextToken() );

			String month = data.nextToken();
			int monthNum = -1;

			for ( int i = 0; i < MONTH_NAMES.length; ++i ) {
				if ( month.equals( MONTH_NAMES[i] ) ) {
					monthNum = i;
					break;
				}
			}

			return new Date( day, Integer.parseInt( data.nextToken() ), monthNum, date );
		}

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

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + date;
			result = prime * result + ( ( day == null ) ? 0 : day.hashCode() );
			result = prime * result + month;
			result = prime * result + year;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Date other = (Date) obj;
			if ( date != other.date )
				return false;
			if ( day != other.day )
				return false;
			if ( month != other.month )
				return false;
			if ( year != other.year )
				return false;
			return true;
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
				if ( year % 100 == 0 ) {
					return year % 400 == 0;
				}

				return year % 4 == 0;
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

}
