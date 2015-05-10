package com.kempf.uva10191;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		int start = getTime( "10:00" );
		int end = getTime( "18:00" );
		int day = 1;

		while ( ( input = CopyOfMain.readln() ) != null ) {
			int records = Integer.parseInt( input.trim() );
			boolean[] occ = new boolean[ getTime( "23:59" ) + 1 ];
			for ( int i = 0; i < records; ++i ) {
				data = new StringTokenizer( CopyOfMain.readln() );
				Appt apt = new Appt( getTime( data.nextToken() ), getTime( data.nextToken() ) );

				for ( int j = apt.start; j <= apt.end; ++j ) {
					occ[j] = true;
				}
			}

			int napTime = start;
			int longest = 0;
			int cur = 0;

			for ( int t = start; t <= end; ++t ) {
				if ( occ[t] ) {
					if ( cur > 0 && cur + 1 > longest ) {
						longest = cur + 1;
						napTime = t - longest;

						if ( napTime < start ) {
							napTime = start;
							--longest;
						}
					}

					cur = 0;
				} else {
					++cur;
				}
			}

			if ( cur > longest ) {
				longest = cur;
				napTime = end - cur;

				if ( napTime < start ) {
					napTime = start;
					--longest;
				}
			}

			if ( longest >= 60 ) {
				System.out.println( String.format( "Day #%d: the longest nap starts at %s and will last for %d hours and %d minutes.", day,
						format( napTime ), longest / 60, longest % 60 ) );
			} else {
				System.out.println( String.format( "Day #%d: the longest nap starts at %s and will last for %d minutes.", day, format( napTime ),
						longest ) );
			}

			++day;
		}
	}

	private String format( int time ) {
		return String.format( "%d:%02d", time / 60, time % 60 );
	}

	private int getTime( String time ) {
		String[] t = time.split( ":" );
		return Integer.parseInt( t[0] ) * 60 + Integer.parseInt( t[1] );
	}

	private static class Appt {
		private int start;
		private int end;

		public Appt( int start, int end ) {
			this.start = start;
			this.end = end;
		}

		public boolean overlaps( int time ) {
			return time >= start && time <= end;
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
