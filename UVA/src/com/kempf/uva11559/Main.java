package com.kempf.uva11559;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			int participants = Integer.parseInt( data.nextToken() );
			int budget = Integer.parseInt( data.nextToken() );
			int hotelCount = Integer.parseInt( data.nextToken() );
			int weekendCount = Integer.parseInt( data.nextToken() );
			List<Hotel> hotels = new ArrayList<Hotel>();

			for ( int i = 0; i < hotelCount; ++i ) {
				int cost = Integer.parseInt( Main.readln() );
				data = new StringTokenizer( Main.readln()  );

				Hotel hotel = new Hotel( cost, weekendCount );
				hotels.add( hotel );
				for ( int w = 0; w < weekendCount; ++w ) {
					hotel.addAvailability( Integer.parseInt( data.nextToken() ) );
				}
			}

			getBestRate( hotels, participants, budget );
		}
	}

	private void getBestRate( List<Hotel> hotels, int participants, int budget ) {
		int best = Integer.MAX_VALUE;

		for ( Hotel hotel : hotels ) {
			int cost = participants * hotel.price;

			if ( cost <= budget ) {
				for ( int i = 0; i < hotel.availability.length; ++i ) {
					if ( hotel.availability[i] >= participants ) {
						if ( cost < best ) {
							best = cost;
							break;
						}
					}
				}
			}
		}

		if ( best == Integer.MAX_VALUE ) {
			System.out.println( "stay home" );
		} else {
			System.out.println( best );
		}
	}

	private static class Hotel {
		private int price;
		private int[] availability;
		private int idx;

		public Hotel( int price, int weekends ) {
			this.price = price;
			this.availability = new int[ weekends ];
		}

		public void addAvailability( int availability ) {
			this.availability[idx++] = availability;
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
