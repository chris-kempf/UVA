package com.kempf.uva10138;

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
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			TollManager manager = new TollManager( reader );
		}
	}

	private static class DriveRecord {
		private TollDate date;
		private RoadTripType type;

		public DriveRecord( String dateTime, String type ) {
			date = new TollDate( dateTime );
			if ( "exit".equals( type ) ) {
				this.type = RoadTripType.Exit;
			} else {
				this.type = RoadTripType.Enter;
			}
		}
	}

	private static class TollDate implements Comparable<TollDate> {
		private int month;
		private int day;
		private int hour;
		private int minute;

		public TollDate( String desc ) {
			StringTokenizer tokey = new StringTokenizer( desc );

			month = Integer.parseInt( tokey.nextToken() );
			day = Integer.parseInt( tokey.nextToken() );
			hour = Integer.parseInt( tokey.nextToken() );
			minute = Integer.parseInt( tokey.nextToken() );
		}

		@Override
		public int compareTo( TollDate o ) {
			return dif( new int[] { month, day, hour, minute }, new int[] { o.month, o.day, o.hour, o.minute } );
		}

		private int dif( int[] thisFields, int[] oFields ) {
			for ( int i = 0; i < thisFields.length; ++i ) {
				int d = thisFields[i] - oFields[i];

				if ( d != 0 ) {
					return d;
				}
			}

			return 0;
		}
	}

	private static class Driver {
		private String plate;
		private List<DriveRecord> records = new ArrayList<DriveRecord>();

		public Driver( String plate ) {
			this.plate = plate;
		}

		public void addLeg( DriveRecord record ) {
			records.add( record );
		}
	}

	private static enum RoadTripType {
		Enter, Exit;
	}

	private static class TollManager {
		private int[] tolls = new int[ 24 ];

		public TollManager( InputReader reader ) {
			for ( int i = 0; i < tolls.length; ++i ) {
				tolls[i] = reader.nextInt();
			}
		}

		public int toll( int hour ) {
			return tolls[hour];
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					String next = reader.readLine();

					if ( next.isEmpty() ) {
						return "";
					}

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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
