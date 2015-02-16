package com.kempf.uva145;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );

			ChargingStep step = ChargingStep.valueOf( data.nextToken() );
			String number = data.nextToken();
			PhoneTime start = new PhoneTime( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			PhoneTime end = new PhoneTime( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			Call call = new Call( step, number, start, end );

			int callDollars = call.getTotalCost() / 100;
			int callCents = call.getTotalCost() % 100;
			System.out.println( String.format( "%10s%6d%6d%6d%3s%5d.%02d", call.number, call.getDayMins(), call.getEveMins(), call.getNightMins(),
					step.toString(), callDollars, callCents ) );
		}
	}

	private static class PhoneTime {
		private int hour;
		private int minute;

		public PhoneTime( int hour, int minute ) {
			this.hour = hour;
			this.minute = minute;
		}

		public boolean isDayRate() {
			return hour >= 8 && hour < 18;
		}

		public boolean isEveRate() {
			return hour >= 18 && hour < 22;
		}

		public boolean isNightRate() {
			return hour >= 22 || hour < 8;
		}

		public void moveOneMinute() {
			++minute;

			if ( minute == 60 ) {
				minute = 0;
				++hour;

				if ( hour == 24 ) {
					hour = 0;
				}
			}
		}

		public int getHour() {
			return hour;
		}

		public int getMinute() {
			return minute;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + hour;
			result = prime * result + minute;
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
			PhoneTime other = (PhoneTime) obj;
			if ( hour != other.hour )
				return false;
			if ( minute != other.minute )
				return false;
			return true;
		}

	}

	private static class Cost {
		private int dayMins;
		private int eveMins;
		private int nightMins;
		private ChargingStep step;

		public Cost( ChargingStep step ) {
			this.step = step;
		}

		public void addDayMinute() {
			++dayMins;
		}

		public void addEveMinute() {
			++eveMins;
		}

		public void addNightMinute() {
			++nightMins;
		}

		public int getTotalCost() {
			return step.getDayRate() * dayMins + step.getEveningRate() * eveMins + step.getNightRate() * nightMins;
		}
	}

	private static class Call {
		private ChargingStep step;
		private String number;
		private PhoneTime start;
		private PhoneTime end;
		private Cost cost;

		public Call( ChargingStep step, String number, PhoneTime start, PhoneTime end ) {
			this.step = step;
			this.number = number;
			this.start = start;
			this.end = end;

			calcCosts();
		}

		public int getDayMins() {
			return cost.dayMins;
		}

		public int getEveMins() {
			return cost.eveMins;
		}

		public int getNightMins() {
			return cost.nightMins;
		}

		public int getTotalCost() {
			return cost.getTotalCost();
		}

		private void calcCosts() {
			cost = new Cost( step );

			if ( start.equals( end ) ) {
				addMinuteAtProperRate();
				start.moveOneMinute();
			}

			while ( !start.equals( end ) ) {
				addMinuteAtProperRate();
				start.moveOneMinute();
			}
		}

		private void addMinuteAtProperRate() {
			if ( start.isDayRate() ) {
				cost.addDayMinute();
			} else if ( start.isEveRate() ) {
				cost.addEveMinute();
			} else {
				cost.addNightMinute();
			}
		}
	}

	private static enum ChargingStep {
		A( 10, 6, 2 ), B( 25, 15, 5 ), C( 53, 33, 13 ), D( 87, 47, 17 ), E( 144, 80, 30 );

		private int dayRate;
		private int eveningRate;
		private int nightRate;

		public int getDayRate() {
			return dayRate;
		}

		public int getEveningRate() {
			return eveningRate;
		}

		public int getNightRate() {
			return nightRate;
		}

		private ChargingStep( int dayRate, int eveningRate, int nightRate ) {
			this.dayRate = dayRate;
			this.eveningRate = eveningRate;
			this.nightRate = nightRate;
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
