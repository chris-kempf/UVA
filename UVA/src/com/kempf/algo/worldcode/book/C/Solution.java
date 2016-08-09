package com.kempf.algo.worldcode.book.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<Review> rs;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int passions = reader.nextInt();
		int reviewers = reader.nextInt();

		String[] ps = new String[ passions ];
		for ( int p = 0; p < passions; ++p ) {
			ps[p] = reader.next().toLowerCase();
		}

		rs = new ArrayList<Review>();
		for ( int r = 0; r < reviewers; ++r ) {
			rs.add( new Review( reader.nextInt(), reader.nextLong(), reader.readln().toLowerCase() ) );
		}

		for ( String p : ps ) {
			score( p );
		}
		
		System.out.print( buffer );
	}

	private void score( String passion ) {
		int[] scores = new int[ 1001 ];

		for ( Review r : rs ) {
			scores[r.id] += r.score( passion );
		}

		int revId = -1;
		int score = 0;

		for ( int r = 0; r < scores.length; ++r ) {
			if ( scores[r] > score ) {
				score = scores[r];
				revId = r;
			}
		}

		buffer.append( revId ).append( '\n' );
	}

	private static class Review {
		private static long start;
		private static long end;

		static {
			SimpleDateFormat f = new SimpleDateFormat( "MM.dd.yyyy" );
			try {
				start = f.parse( "06.15.2016" ).getTime();
				end = f.parse( "07.15.2016" ).getTime();
			} catch ( ParseException e ) {

			}
		}

		private int id;
		private int pts;
		private String review;

		public Review( int id, long timestamp, String review ) {
			this.id = id;
			this.review = review;

			this.pts = 10;
			timestamp *= 1000;
			if ( timestamp >= start && timestamp <= end ) {
				this.pts = 20;
			}
		}

		public int score( String passion ) {
			int score = 0;

			if ( review.contains( passion ) ) {
				score = pts;

				if ( review.length() > 100 ) {
					score += 20;
				} else {
					score += 10;
				}
			}

			return score;
		}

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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
