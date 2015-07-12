package com.kempf.uva486;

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
		String num;

		while ( ( num = reader.readln() ) != null ) {
			List<NumName> nums = parse( num );
			int neg = 1;
			int idx = 0;

			if ( nums.get( 0 ) == NumName.negative ) {
				neg = -1;
				idx = 1;
			}

			int maxIdx = getMaxNumIdx( nums );

			NumName prev = NumName.unset;
			int total = 0;
			int runningTotal = 0;
			for ( int limit = nums.size(); idx < limit; ++idx ) {
				NumName next = nums.get( idx );

				if ( idx == maxIdx ) {
					if ( runningTotal == 0 ) {
						runningTotal = 1;
					}
					
					runningTotal *= next.val;
					total = runningTotal;
					runningTotal = 0;
				} else if ( prev == NumName.unset ) {
					runningTotal = next.val;
				} else if ( next.ordinal() > prev.ordinal() ) {
					runningTotal *= next.val;
				} else {
					runningTotal += next.val;
				}

				prev = next;
			}

			total += runningTotal;
			total *= neg;
			System.out.println( total );
		}
	}

	private int getMaxNumIdx( List<NumName> nums ) {
		NumName max = nums.get( 0 );
		int maxIdx = 0;

		for ( int i = 1, limit = nums.size(); i < limit; ++i ) {
			if ( nums.get( i ).ordinal() > max.ordinal() ) {
				max = nums.get( i );
				maxIdx = i;
			}
		}

		return maxIdx;
	}

	private List<NumName> parse( String name ) {
		List<NumName> nums = new ArrayList<NumName>();
		StringTokenizer tokes = new StringTokenizer( name );

		while ( tokes.hasMoreTokens() ) {
			nums.add( NumName.valueOf( tokes.nextToken() ) );
		}

		return nums;
	}

	private static enum NumName {
		unset(
				2293 ),
		negative(
				-1 ),
		zero(
				0 ),
		one(
				1 ),
		two(
				2 ),
		three(
				3 ),
		four(
				4 ),
		five(
				5 ),
		six(
				6 ),
		seven(
				7 ),
		eight(
				8 ),
		nine(
				9 ),
		ten(
				10 ),
		eleven(
				11 ),
		twelve(
				12 ),
		thirteen(
				13 ),
		fourteen(
				14 ),
		fifteen(
				15 ),
		sixteen(
				16 ),
		seventeen(
				17 ),
		eighteen(
				18 ),
		nineteen(
				19 ),
		twenty(
				20 ),
		thirty(
				30 ),
		forty(
				40 ),
		fifty(
				50 ),
		sixty(
				60 ),
		seventy(
				70 ),
		eighty(
				80 ),
		ninety(
				90 ),
		hundred(
				100 ),
		thousand(
				1000 ),
		million(
				1000000 );

		private int val;

		private NumName( int val ) {
			this.val = val;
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
