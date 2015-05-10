package com.kempf.uva10191;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		int start = getTime( "10:00" );
		int end = getTime( "18:00" );
		int day = 1;

		while ( ( input = Main.readln() ) != null ) {
			int records = Integer.parseInt( input.trim() );

			ApptManager man = new ApptManager();
			man.addAppt( new Appt( start, start ) );
			man.addAppt( new Appt( end, end ) );

			for ( int i = 0; i < records; ++i ) {
				data = new StringTokenizer( Main.readln() );
				int curStart = getTime( data.nextToken() );
				if ( curStart < start ) {
					curStart = start;
				} else if ( curStart > end ) {
					curStart = end;
				}

				int curEnd = getTime( data.nextToken() );
				if ( curEnd < start ) {
					curEnd = start;
				} else if ( curEnd > end ) {
					curEnd = end;
				}

				man.addAppt( new Appt( curStart, curEnd ) );
			}

			int napTime = start;
			int longest = 0;
			List<Appt> apts = man.getAppts();
			for ( int i = 0, len = apts.size(); i < len - 1; ++i ) {
				int cur = apts.get( i + 1 ).getStart() - apts.get( i ).getEnd();

				if ( cur > longest ) {
					longest = cur;
					napTime = apts.get( i ).getEnd();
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

	protected static class ApptManager {
		private List<Appt> apts = new ArrayList<Appt>();

		public List<Appt> getAppts() {
			Collections.sort( apts );
			return apts;
		}

		public void addAppt( Appt apt ) {
			Iterator<Appt> listIt = apts.listIterator();
			Appt overlapped = null;

			while ( listIt.hasNext() ) {
				Appt next = listIt.next();

				if ( next.overlaps( apt ) ) {
					listIt.remove();
					overlapped = next;
				}
			}

			if ( overlapped != null ) {
				apts.add( apt.combine( overlapped ) );
			} else {
				apts.add( apt );
			}
		}
	}

	protected static class Appt implements Comparable<Appt> {
		private int start;
		private int end;

		public Appt( int start, int end ) {
			this.start = start;
			this.end = end;
		}

		public int getStart() {
			return start;
		}

		public int getEnd() {
			return end;
		}

		public Appt combine( Appt other ) {
			int earliestStart = start;

			if ( other.start < earliestStart ) {
				earliestStart = other.start;
			}

			int latestEnd = end;
			if ( other.end > latestEnd ) {
				latestEnd = other.end;
			}

			return new Appt( earliestStart, latestEnd );
		}

		public boolean overlaps( Appt other ) {
			if ( start < other.start ) {
				return overlapThisStartFirst( other );
			} else {
				return overlapOtherStartFirst( other );
			}
		}

		private boolean overlapOtherStartFirst( Appt other ) {
			return start < other.end;
		}

		private boolean overlapThisStartFirst( Appt other ) {
			return other.start <= this.end;
		}

		@Override
		public int compareTo( Appt o ) {
			return start - o.start;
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
