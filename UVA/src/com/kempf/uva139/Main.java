package com.kempf.uva139;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final String LOCAL = "Local";
	private static final String UNKNOWN = "Unknown";

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		List<Locale> locales = loadLocales();
		List<String> callInformation = new LinkedList<String>();

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				callInformation.add( data.nextToken() );

				if ( callInformation.size() == 2 ) {
					processCall( callInformation.get( 0 ), Integer.parseInt( callInformation.get( 1 ) ), locales );
					callInformation.clear();
				}
			}
		}
	}

	private List<Locale> loadLocales() throws IOException {
		String input;
		List<Locale> locales = new ArrayList<Locale>();

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			input = input.trim();
			if ( "000000".equals( input ) ) {
				break;
			} else {
				Locale locale = new Locale( input );

				if ( locale.isValid() ) {
					locales.add( locale );
				}
			}
		}

		return locales;
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private void processCall( String number, int duration, List<Locale> locales ) {
		if ( isntValidAtBasicLevel( number ) ) {
			printUnknown( number, duration );
			return;
		}

		if ( !number.startsWith( "0" ) ) {
			if ( number.length() <= 15 ) {
				printRecord( number, LOCAL, number, duration, 0 );
			} else {
				printUnknown( number, duration );
			}
		} else {
			Locale locale = findLongestThatMatches( number, locales );

			if ( locale == null ) {
				printUnknown( number, duration );
			} else {
				if ( valid( number, locale ) ) {
					printRecord( locale.numberPrefix, locale.name, number.substring( locale.numberPrefix.length() ), duration, locale.cost );
				} else {
					printUnknown( number, duration );
				}
			}
		}
	}

	private boolean isntValidAtBasicLevel( String num ) {
		if ( num.length() > 15 ) {
			return true;
		}

		for ( int i = 0; i < num.length(); ++i ) {
			if ( !Character.isDigit( num.charAt( i ) ) ) {
				return true;
			}
		}

		return false;
	}

	private boolean valid( String number, Locale locale ) {
		if ( locale.numberPrefix.equals( "00" ) ) {
			int numLength = number.length() - 2;
			return numLength >= 4 && numLength <= 7;
		}

		if ( number.startsWith( "00" ) ) {
			return isInternational( number );
		}

		if ( number.startsWith( "0" ) ) {
			return isNational( number );
		}

		return true;
	}

	private boolean isNational( String number ) {
		int numLength = number.length();
		return number.startsWith( "0" ) && !number.startsWith( "00" ) && numLength >= 6 && numLength <= 13;
	}

	private boolean isInternational( String number ) {
		int numLength = number.length();
		return number.startsWith( "00" ) && numLength >= 7 && numLength <= 15;
	}

	private void printUnknown( String number, int duration ) {
		System.out.println( String.format( "%-16s%-25s%10s%5d%6s%4d.%02d", number, UNKNOWN, "", duration, "", -1, 0 ) );
	}

	private void printRecord( String areaCode, String name, String number, int duration, int costPerMin ) {
		int totalCostDollars = duration * costPerMin / 100;
		int totalCostCents = duration * costPerMin % 100;
		int costPerMinuteDollars = costPerMin / 100;
		int costPerminuteCents = costPerMin % 100;

		System.out.println( String.format( "%-16s%-25s%10s%5d%3d.%02d%4d.%02d", areaCode, name, number, duration, costPerMinuteDollars,
				costPerminuteCents, totalCostDollars, totalCostCents ) );
	}

	private Locale findLongestThatMatches( String number, List<Locale> locales ) {
		Locale bestMatch = null;

		for ( Locale locale : locales ) {
			if ( locale.matches( number ) ) {
				if ( bestMatch == null || bestMatch.numberPrefix.length() < locale.numberPrefix.length() ) {
					bestMatch = locale;
				}
			}
		}

		return bestMatch;
	}

	private static class Locale {
		private String numberPrefix;
		private String name;
		private int cost;

		public Locale( String entry ) {
			init( entry );
		}

		public boolean isValid() {
			if ( !allDigits( numberPrefix ) ) {
				return false;
			}

			if ( numberPrefix.equals( "00" ) ) {
				return true;
			}

			if ( numberPrefix.startsWith( "00" ) ) {
				return numberPrefix.length() >= 3 && numberPrefix.length() <= 5;
			} else if ( numberPrefix.startsWith( "0" ) ) {
				return numberPrefix.length() >= 2 && numberPrefix.length() <= 6;
			}

			return false;
		}

		private boolean allDigits( String prefix ) {
			for ( int i = 0; i < prefix.length(); ++i ) {
				if ( !Character.isDigit( prefix.charAt( i ) ) ) {
					return false;
				}
			}

			return true;
		}

		public boolean matches( String number ) {
			int numberLength = number.length() - numberPrefix.length();

			if ( numberPrefix.equals( "00" ) ) {
				return numberLength >= 4 && numberLength <= 7;
			}

			if ( number.startsWith( numberPrefix ) ) {
				if ( numberPrefix.startsWith( "00" ) ) {
					return numberLength >= 4 && numberLength <= 10;
				}

				if ( numberPrefix.startsWith( "0" ) ) {
					return numberLength >= 4 && numberLength <= 7;
				}
			}

			return false;
		}

		private void init( String entry ) {
			entry = entry.trim();

			int splitIdx = entry.indexOf( ' ' );
			numberPrefix = entry.substring( 0, splitIdx );
			entry = entry.substring( splitIdx + 1 );

			splitIdx = entry.indexOf( '$' );

			if ( splitIdx == -1 ) {
				name = entry;
			} else {
				name = entry.substring( 0, splitIdx );
				cost = Integer.parseInt( entry.substring( splitIdx + 1 ).trim() );
			}
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
