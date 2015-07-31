package com.kempf.uva11935;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<DesertEvent> events = new ArrayList<DesertEvent>();
		String event;
		int leakCount = 0;

		while ( !( event = reader.readln() ).equals( "0 Fuel consumption 0" ) ) {
			DesertEvent de = DesertEvent.create( event );
			events.add( de );

			if ( de.isGoal() ) {
				desertRun( events, leakCount == 0 ? de.mile : de.mile * leakCount );
				events.clear();
				leakCount = 0;
			} else if ( de.type == EventType.Leak ) {
				++leakCount;
			}
		}
	}

	private void desertRun( List<DesertEvent> events, long maxTank ) {
		double left = 0;
		double right = maxTank;

		while ( left < right ) {
			double tank = ( left + right ) / 2.0;

			if ( makeIt( events, tank ) ) {
				right = tank - 0.0001;
			} else {
				left = tank + 0.0001;
			}
		}

		System.out.println( String.format( "%.3f", left ) );
	}

	@SuppressWarnings("incomplete-switch")
	private boolean makeIt( List<DesertEvent> events, double tankCap ) {
		double mileage = 100.0 / events.get( 0 ).mileage;
		int lastMileMarker = 0;
		int numLeaks = 0;
		double tank = tankCap;

		for ( int i = 1, limit = events.size(); i < limit; ++i ) {
			DesertEvent next = events.get( i );
			double miles = next.mile - lastMileMarker;
			double leakLoss = numLeaks * miles;
			double litresUsed = miles / mileage + leakLoss;

			tank -= litresUsed;

			if ( tank < 0.0 ) {
				return false;
			}

			switch ( next.type ) {
				case Fuel :
					mileage = 100.0 / next.mileage;
					break;
				case Gas :
					tank = tankCap;
					break;
				case Leak :
					++numLeaks;
					break;
				case Mechanic :
					numLeaks = 0;
					break;
			}

			lastMileMarker = next.mile;
		}

		return true;
	}

	private static class DesertEvent {
		private static final String FUEL_CONS = "Fuel consumption";
		private static final String GOAL = "Goal";
		private static final String LEAK = "Leak";
		private static final String GAS = "Gas station";
		private static final String MECH = "Mechanic";

		public static DesertEvent create( String event ) {
			String[] ec = event.split( "\\s+" );

			if ( event.contains( FUEL_CONS ) ) {
				return new DesertEvent( Integer.parseInt( ec[0] ), EventType.Fuel, Integer.parseInt( ec[3] ) );
			} else if ( event.contains( GOAL ) ) {
				return new DesertEvent( Integer.parseInt( ec[0] ), EventType.Goal );
			} else if ( event.contains( LEAK ) ) {
				return new DesertEvent( Integer.parseInt( ec[0] ), EventType.Leak );
			} else if ( event.contains( GAS ) ) {
				return new DesertEvent( Integer.parseInt( ec[0] ), EventType.Gas );
			} else if ( event.contains( MECH ) ) {
				return new DesertEvent( Integer.parseInt( ec[0] ), EventType.Mechanic );
			}

			return null;
		}

		private static final int NA = -1;
		private int mile;
		private EventType type;
		private int mileage;

		public DesertEvent( int mile, EventType type ) {
			this( mile, type, NA );
		}

		public boolean isGoal() {
			return type == EventType.Goal;
		}

		public DesertEvent( int mile, EventType type, int mileage ) {
			this.mile = mile;
			this.type = type;
			this.mileage = mileage;
		}

	}

	private static enum EventType {
		Fuel,
		Leak,
		Gas,
		Mechanic,
		Goal;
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
