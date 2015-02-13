package com.kempf.uva139;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final String LOCAL = "Local";

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		List<Locale> locales = new ArrayList<Locale>();
		boolean loadPhoneBook = true;

		while ( ( input = Main.readln() ) != null ) {
			if ( loadPhoneBook ) {
				input = input.trim();
				if ( "000000".equals( input ) ) {
					loadPhoneBook = false;
				} else {
					locales.add( new Locale( input ) );
				}
			} else {
				data = new StringTokenizer( input );
				processCall( data.nextToken(), Integer.parseInt( data.nextToken() ), locales );
			}
		}
	}

	private void processCall( String number, int duration, List<Locale> locales ) {
		if ( !number.startsWith( "0" ) ) {
			printRecord( number, LOCAL, number, duration, 0 );
		}
	}

	private void printRecord( String areaCode, String name, String number, int duration, int costPerMin ) {
		double totalCost = (double) ( duration * costPerMin ) / 100.0;
		double costPerMinute = costPerMin / 100.0;
		System.out.println( String.format( "%-16s%-25s%9s%5d%5.2f%7.2f", areaCode, name, number, duration, costPerMinute, totalCost ) );
	}

	private Locale findLongestThatMatches( String number, List<Locale> locales ) {
		return null;
	}

	private static class Locale {
		private String numberPrefix;
		private String name;
		private int cost;

		public Locale( String entry ) {
			String[] locale = entry.split( " " );
			numberPrefix = locale[0];

			String[] nameAndCost = locale[1].split( "\\$" );
			name = nameAndCost[0];
			cost = Integer.parseInt( nameAndCost[1] );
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
