package com.kempf.uva486;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Copy_2_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String num;
		StringTokenizer tokes;

		while ( ( num = reader.readln() ) != null ) {
			tokes = new StringTokenizer( num );
			int neg = 1;
			int overallTotal = 0;
			int runningTotal = 0;
			NumName last = NumName.unset;
			NumName max = NumName.unset;
			boolean first = true;

			while ( tokes.hasMoreTokens() ) {
				NumName name = NumName.valueOf( tokes.nextToken() );

				if ( name == NumName.negative ) {
					neg = -1;
					continue;
				}

				if ( name.ordinal() > last.ordinal() && !first ) {
					if ( name.ordinal() > max.ordinal() ) {
						overallTotal *= name.val;
					} else {
						overallTotal += name.val;
					}
				} else {
					overallTotal += name.val;
				}

				first = false;
				last = name;
				if ( name.ordinal() > max.ordinal() ) {
					max = name;
				}
			}

			overallTotal *= neg;
			System.out.println( overallTotal );
		}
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
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
