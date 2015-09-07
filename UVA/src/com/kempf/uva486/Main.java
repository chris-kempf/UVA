package com.kempf.uva486;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.StringTokenizer;

class Main {
	private int idx;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );
		LinkedList<ValueForNumberName> batch = new LinkedList<ValueForNumberName>();
		String num;

		while ( ( num = reader.readln() ) != null ) {
			if ( "xyz".equals( num ) ) {
				break;
			}

			idx = 0;
			LinkedList<ValueForNumberName> nums = parse( num );
			int neg = 1;

			if ( nums.getFirst() == ValueForNumberName.negative ) {
				neg = -1;
				idx = 1;
				nums.removeFirst();
			}

			int total = 0;
			for ( ValueForNumberName salient : ValueForNumberName.calcOrder() ) {
				batch.clear();
				int bsz = 0;

				for ( ValueForNumberName val : nums ) {
					batch.add( val );

					if ( val == salient ) {
						total += readNum( batch );
						bsz = batch.size();
						batch.clear();
						break;
					}
				}

				for ( int k = 0; k < bsz; ++k ) {
					nums.removeFirst();
				}
			}

			total += readNum( nums );
			total *= neg;
			buffer.append( total ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int readNum( LinkedList<ValueForNumberName> nums ) {
		if ( nums.size() == 0 ) {
			return 0;
		}

		ValueForNumberName prev = nums.get( 0 );
		int val = prev.val;

		for ( int i = 1; i < nums.size(); ++i ) {
			ValueForNumberName cur = nums.get( i );

			if ( cur.ordinal() > prev.ordinal() ) {
				val *= cur.val;
			} else {
				val += cur.val;
			}

			prev = cur;
		}

		return val;
	}

	private LinkedList<ValueForNumberName> parse( String name ) {
		LinkedList<ValueForNumberName> nums = new LinkedList<ValueForNumberName>();
		StringTokenizer tokes = new StringTokenizer( name );

		while ( tokes.hasMoreTokens() ) {
			nums.add( ValueForNumberName.valueOf( tokes.nextToken() ) );
		}

		return nums;
	}

	private static enum ValueForNumberName {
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

		public static ValueForNumberName[] calcOrder() {
			return ord;
		}

		private int val;

		private ValueForNumberName( int val ) {
			this.val = val;
		}

		private static ValueForNumberName[] ord = new ValueForNumberName[] { million, thousand };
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
