package com.kempf.uva158;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		int year = Integer.parseInt( new StringTokenizer( readNextNonEmptyLine() ).nextToken() );
		List<Anniversary> annis = new ArrayList<Anniversary>();
		int anniIdx = 0;
		boolean handledOne = false;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			if ( input.startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );
			String typeIndicator = data.nextToken();

			if ( "A".equals( typeIndicator ) ) {
				int idx = 0;
				String date = data.nextToken();
				idx = input.indexOf( date, 0 ) + date.length() + 1;
				String month = data.nextToken();
				idx = input.indexOf( month, idx ) + month.length() + 1;
				String importance = data.nextToken();
				idx = input.indexOf( importance, idx ) + importance.length() + 1;
				idx = input.indexOf( data.nextToken(), idx );
				String desc = input.substring( idx );

				annis.add( new Anniversary( new Date( Integer.parseInt( date ), Integer.parseInt( month ) - 1, year ),
						Integer.parseInt( importance ), desc, anniIdx++ ) );
			} else {
				if ( handledOne ) {
					System.out.println();
				}

				Date today = new Date( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) - 1, year );
				displayReminders( today, annis );
				handledOne = true;
			}
		}
	}

	private void displayReminders( Date today, List<Anniversary> annis ) {
		List<Reminder> reminders = getReminders( today, annis );
		System.out.println( "Today is:" + formatDate( today ) );

		for ( Reminder reminder : reminders ) {
			Date anniDate = reminder.anni.date;
			System.out.print( formatDate( anniDate ) + " " );

			if ( today.equals( anniDate ) ) {
				System.out.print( "*TODAY*" );
			} else {
				for ( int i = 0; i < 7; ++i ) {
					if ( i < reminder.adjustedImp ) {
						System.out.print( "*" );
					} else {
						System.out.print( " " );
					}
				}
			}

			System.out.println( " " + reminder.anni.desc );
		}
	}

	private String formatDate( Date date ) {
		return String.format( "%3d%3d", date.date, date.month + 1 );
	}

	private List<Reminder> getReminders( Date date, List<Anniversary> annis ) {
		List<Reminder> reminders = new ArrayList<Reminder>();
		Date current = date;
		DateRoller roller = new DateRoller( date );
		int rolls = 0;
		ReminderByAppearanceComparator byAppearanceComparator = new ReminderByAppearanceComparator();

		while ( rolls <= 7 ) {
			List<Reminder> remindersForCurrent = new ArrayList<Reminder>();

			for ( Anniversary anni : annis ) {
				if ( anni.date.equals( current ) ) {
					int adjImportance = anni.importance - rolls + 1;

					if ( adjImportance >= 1 ) {
						remindersForCurrent.add( new Reminder( anni, adjImportance ) );
					}
				}
			}

			if ( date.equals( current ) ) {
				Collections.sort( remindersForCurrent, byAppearanceComparator );
			} else {
				Collections.sort( remindersForCurrent );
			}

			for ( Reminder reminder : remindersForCurrent ) {
				reminders.add( reminder );
			}

			roller.roll();
			current = roller.getDateObj();
			++rolls;
		}

		return reminders;
	}

	private static class Reminder implements Comparable<Reminder> {
		private Anniversary anni;
		private int adjustedImp;

		public Reminder( Anniversary anni, int adjustedImp ) {
			this.anni = anni;
			this.adjustedImp = adjustedImp;
		}

		@Override
		public int compareTo( Reminder o ) {
			int dif = o.adjustedImp - adjustedImp;

			if ( dif != 0 ) {
				return dif;
			}

			return anni.idx - o.anni.idx;
		}

	}

	private static class ReminderByAppearanceComparator implements Comparator<Reminder> {

		@Override
		public int compare( Reminder o1, Reminder o2 ) {
			return o1.anni.idx - o2.anni.idx;
		}

	}

	private static class Anniversary {
		private Date date;
		private int importance;
		private String desc;
		private int idx;

		public Anniversary( Date date, int importance, String desc, int idx ) {
			this.date = date;
			this.importance = importance;
			this.desc = desc;
			this.idx = idx;
		}

	}

	private static class Date {
		private int date;
		private int month;
		private int year;

		public Date( int date, int month, int year ) {
			this.date = date;
			this.month = month;
			this.year = year;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + date;
			result = prime * result + month;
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
			if ( month != other.month )
				return false;
			return true;
		}

	}

	private static class DateRoller {
		private static final int[] DAYS_IN_MONTH = new int[] { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

		private int year;
		private int month;
		private int date;
		private boolean leapsOnlyBy400;

		public DateRoller( Date dateObj ) {
			this( dateObj, true );
		}

		public DateRoller( Date dateObj, boolean leapsOnlyBy400 ) {
			this.year = dateObj.year;
			this.month = dateObj.month;
			this.date = dateObj.date;
			this.leapsOnlyBy400 = leapsOnlyBy400;
		}

		public void roll() {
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
			return new Date( date, month, year );
		}

	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
