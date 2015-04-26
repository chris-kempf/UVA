package com.kempf.uva755;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	private static int[] numMap = new int[] { 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 9, 9, 9, 9 };

	void solve() throws IOException {
		int datasets = Integer.parseInt( Main.readln().trim() );

		for ( int i = 0; i < datasets; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			Main.readln();
			int nums = Integer.parseInt( Main.readln().trim() );
			Map<String, Integer> numToCount = new HashMap<String, Integer>();
			Set<String> mults = new HashSet<String>();

			for ( int j = 0; j < nums; ++j ) {
				String canonical = canonical( Main.readln() );

				Integer occs = numToCount.get( canonical );
				if ( occs == null ) {
					occs = 0;
				}

				++occs;
				numToCount.put( canonical, occs );

				if ( occs > 1 ) {
					mults.add( canonical );
				}
			}

			processSet( numToCount, mults );
		}
	}

	private void processSet( Map<String, Integer> numToCount, Set<String> mults ) {
		StringBuilder buffer = new StringBuilder( 8096 );
		List<String> nums = new ArrayList<String>( mults );
		Collections.sort( nums );

		if ( nums.isEmpty() ) {
			buffer.append( "No duplicates." ).append( '\n' );
		} else {
			for ( String num : nums ) {
				buffer.append( num ).append( ' ' ).append( numToCount.get( num ) ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private String canonical( String num ) {
		StringBuilder buffer = new StringBuilder( 8 );

		for ( int i = 0, lim = num.length(); i < lim; ++i ) {
			char c = num.charAt( i );
			if ( c >= '0' && c <= '9' ) {
				buffer.append( c );
			}

			if ( c >= 'A' && c <= 'Z' ) {
				buffer.append( numMap[c - 'A'] );
			}

			if ( buffer.length() == 3 ) {
				buffer.append( '-' );
			}
		}

		return buffer.toString();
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
