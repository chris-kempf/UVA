package com.kempf.algo.codeforces.c300;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class C {

	public void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int days = reader.nextInt();
		int notes = reader.nextInt();

		int dayOfNote = reader.nextInt();
		int height = reader.nextInt();
		int maxH = backOutStartHeight( dayOfNote, height );
		boolean pos = true;

		for ( int i = 1; i < notes; ++i ) {
			int lastNoteDay = dayOfNote;
			int lastHeight = height;

			dayOfNote = reader.nextInt();
			height = reader.nextInt();

			int maxChange = dayOfNote - lastNoteDay;
			int dif = Math.abs( lastHeight - height );
			if ( dif > maxChange ) {
				pos = false;
			} else {
				int maxInRange = maxInRange( lastNoteDay, lastHeight, dayOfNote, height );

				if ( maxInRange > maxH ) {
					maxH = maxInRange;
				}
			}
		}

		if ( dayOfNote != days ) {
			int maxLastDayH = backOutEndHeight( dayOfNote, days, height );

			if ( maxLastDayH > maxH ) {
				maxH = maxLastDayH;
			}
		}

		if ( pos ) {
			System.out.println( maxH );
		} else {
			System.out.println( "IMPOSSIBLE" );
		}
	}

	private int maxInRange( int d1, int h1, int d2, int h2 ) {
		if ( h2 > h1 ) {
			int daysToLevel = h2 - h1;
			int daysOfPlay = d2 - daysToLevel - d1;
			return h2 + daysOfPlay / 2;
		} else if ( h1 > h2 ) {
			int daysToLevel = h1 - h2;
			int daysOfPlay = d2 - daysToLevel - d1;
			return h1 + daysOfPlay / 2;
		} else {
			return h2 + ( d2 - d1 ) / 2;
		}
	}

	private int backOutEndHeight( int lastNoteDay, int days, int h ) {
		return h + days - lastNoteDay;
	}

	private int backOutStartHeight( int day, int h ) {
		if ( day == 1 ) {
			return h;
		}

		return h + day - 1;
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
		C solver = new C();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
