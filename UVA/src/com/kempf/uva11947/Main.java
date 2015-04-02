package com.kempf.uva11947;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {

	void solve() throws IOException {
		GestationRoller roller = new GestationRoller();

		int numDates = Integer.parseInt( Main.readln().trim() );
		for ( int i = 1; i <= numDates; ++i ) {
			String date = Main.readln().trim();
			String birth = roller.getExpectedBirthMMDDYYYY( date );
			int mmyy = Integer.parseInt( birth.substring( 0, 2 ) ) * 100;
			mmyy += Integer.parseInt( birth.substring( 3, 5 ) );

			System.out.println( i + " " + birth + " " + Zodiac.classify( mmyy ) );
		}
	}

	private static class GestationRoller {
		private static final int[] DAYS_IN_MONTH = new int[] { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

		public String getExpectedBirthMMDDYYYY( String start ) {
			int month = Integer.parseInt( start.substring( 0, 2 ) );
			int day = Integer.parseInt( start.substring( 2, 4 ) );
			int year = Integer.parseInt( start.substring( 4, 8 ) );

			int dayCount = 280;
			while ( dayCount != 0 ) {
				int daysInCurrentMonth = DAYS_IN_MONTH[month];

				if ( month == 2 && isLeapYear( year ) ) {
					daysInCurrentMonth = 29;
				}

				int daysLeftInMonth = daysInCurrentMonth - day + 1;

				if ( dayCount <= daysLeftInMonth ) {
					day = dayCount + 1;
					dayCount = 0;
				} else {
					dayCount -= daysLeftInMonth;
					day = 1;

					++month;
					if ( month > 12 ) {
						month = 1;

						++year;
					}
				}
			}

			return String.format( "%s/%s/%d", month < 10 ? "0" + month : String.valueOf( month ), day < 10 ? "0" + day : String.valueOf( day ), year );
		}

		private boolean isLeapYear( int year ) {
			if ( year % 100 == 0 ) {
				return year % 400 == 0;
			}

			return year % 4 == 0;
		}

	}

	private static enum Zodiac {
		aquarius, pisces, aries, taurus, gemini, cancer, leo, virgo, libra, scorpio, sagittarius, capricorn;

		public static Zodiac classify( int mmyy ) {
			if ( mmyy >= 121 && mmyy <= 219 ) {
				return aquarius;
			} else if ( mmyy >= 220 && mmyy <= 320 ) {
				return pisces;
			} else if ( mmyy >= 321 && mmyy <= 420 ) {
				return aries;
			} else if ( mmyy >= 421 && mmyy <= 521 ) {
				return taurus;
			} else if ( mmyy >= 522 && mmyy <= 621 ) {
				return gemini;
			} else if ( mmyy >= 622 && mmyy <= 722 ) {
				return cancer;
			} else if ( mmyy >= 723 && mmyy <= 821 ) {
				return leo;
			} else if ( mmyy >= 822 && mmyy <= 923 ) {
				return virgo;
			} else if ( mmyy >= 924 && mmyy <= 1023 ) {
				return libra;
			} else if ( mmyy >= 1024 && mmyy <= 1122 ) {
				return scorpio;
			} else if ( mmyy >= 1123 && mmyy <= 1222 ) {
				return sagittarius;
			} else {
				return capricorn;
			}
		}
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
