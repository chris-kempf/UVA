package com.kempf.uva443;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static List<Long> hum;
	private static int[] hummult = new int[] { 2, 3, 5, 7 };

	static {
		Set<Long> humbles = new HashSet<Long>();
		humbles.add( 1l );
		humbles.add( 2l );
		humbles.add( 3l );
		humbles.add( 4l );
		humbles.add( 5l );
		humbles.add( 6l );
		humbles.add( 7l );
		humbles.add( 8l );
		humbles.add( 9l );
		humbles.add( 10l );

		Set<Long> next = new HashSet<Long>();
		while ( humbles.size() < 40000 ) {
			next.clear();

			for ( long h : humbles ) {
				for ( int mult : hummult ) {
					long humy = h * mult;

					if ( humy > 0 ) {
						next.add( humy );
					}
				}
			}

			humbles.addAll( next );
		}

		hum = new ArrayList<Long>( humbles );
		Collections.sort( hum );
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int id;

		while ( ( id = reader.nextInt() ) != 0 ) {
			buffer.append( "The " ).append( id ).append( getSuffix( id ) ).append( " humble number is " ).append( hum.get( id - 1 ) ).append( ".\n" );
		}

		System.out.print( buffer );
	}

	private String getSuffix( int id ) {
		int hundMod = id % 100;

		if ( hundMod > 3 && hundMod <= 20 ) {
			return "th";
		}

		if ( hundMod % 10 == 1 ) {
			return "st";
		}

		if ( hundMod % 10 == 2 ) {
			return "nd";
		}

		if ( hundMod % 10 == 3 ) {
			return "rd";
		}
		
		return "th";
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
