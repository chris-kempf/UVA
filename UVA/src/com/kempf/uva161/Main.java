package com.kempf.uva161;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		List<Integer> signals = new ArrayList<Integer>();
		int last = -1;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );

			while ( data.hasMoreElements() ) {
				int next = Integer.parseInt( data.nextToken() );

				if ( next == 0 && last == 0 ) {
					return;
				}

				if ( next == 0 ) {
					process( signals );
					signals.clear();
				}

				if ( next != 0 ) {
					signals.add( next );
				}

				last = next;
			}
		}
	}

	private void process( List<Integer> signals ) {
		List<Signal> lights = new ArrayList<Signal>( signals.size() );

		for ( int i : signals ) {
			lights.add( new Signal( i ) );
		}

		int fiveHours = 60 * 60 * 5;
		for ( int i = 0; i <= fiveHours; ++i ) {
			if ( allGreenAndChangedOnce( lights ) ) {
				formatTime( i );
				return;
			}

			for ( Signal signal : lights ) {
				signal.advanceTime();
			}
		}

		System.out.println( "Signals fail to synchronise in 5 hours" );
	}

	private void formatTime( int time ) {
		System.out.printf( "%02d:%02d:%02d", time / 3600, time % 3600 / 60, time % 60 );
		System.out.println();
	}

	private boolean allGreenAndChangedOnce( List<Signal> signals ) {
		int numChanged = 0;

		for ( Signal signal : signals ) {
			if ( !signal.isGreen() ) {
				return false;
			}

			if ( signal.changedOnce() ) {
				++numChanged;
			}
		}

		return numChanged > 0;
	}

	private static class Signal {
		private int cycle;
		private Color current;
		private int timeToNextChange;
		private int changes;

		public Signal( int cycle ) {
			this.cycle = cycle;
			current = Color.Green;
			timeToNextChange = cycle - 5;
		}

		public boolean isGreen() {
			return current == Color.Green;
		}

		public void advanceTime() {
			--timeToNextChange;

			if ( timeToNextChange == 0 ) {
				if ( current == Color.Green ) {
					current = Color.Orange;
					timeToNextChange = 5;
				} else if ( current == Color.Orange ) {
					current = Color.Red;
					timeToNextChange = cycle;
				} else {
					current = Color.Green;
					timeToNextChange = cycle - 5;
				}

				++changes;
			}
		}

		public boolean changedOnce() {
			return changes > 0;
		}
	}

	private static enum Color {
		Green, Orange, Red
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
