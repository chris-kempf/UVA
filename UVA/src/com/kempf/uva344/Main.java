package com.kempf.uva344;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static NumeralCount[] counts;

	static {
		counts = new NumeralCount[ 101 ];
		NumeralCount runningCount = new NumeralCount();

		for ( int i = 1; i <= 100; ++i ) {
			runningCount.addRoman( RomanGenerator.generate( i ) );
			counts[i] = new NumeralCount( runningCount );
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int R;
		StringBuilder buffer = new StringBuilder( 1024 );

		while ( ( R = reader.nextInt() ) != 0 ) {
			buffer.append( R ).append( ':' ).append( counts[R].desc ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class NumeralCount {
		private int[] counts = new int[ Roman.values().length ];
		private String desc;

		public NumeralCount() {

		}

		public NumeralCount( NumeralCount other ) {
			System.arraycopy( other.counts, 0, counts, 0, Roman.values().length );
			initDesc();
		}

		private void initDesc() {
			StringBuilder buffer = new StringBuilder( 64 );
			boolean first = true;

			for ( Roman roman : Roman.values() ) {
				if ( !first ) {
					buffer.append( ',' );
				}

				buffer.append( ' ' ).append( counts[roman.ordinal()] ).append( ' ' ).append( roman );
				first = false;
			}

			desc = buffer.toString();
		}

		public void addRoman( String roman ) {
			for ( char ch : roman.toCharArray() ) {
				++counts[Roman.parse( ch ).ordinal()];
			}
		}

		public void addCount( NumeralCount other ) {
			for ( int i = 0; i < Roman.values().length; ++i ) {
				counts[i] += other.counts[i];
			}
		}
	}

	private static class RomanGenerator {
		private static final String[] singles = new String[] { "", "i", "ii", "iii", "iv", "v", "vi", "vii", "viii", "ix" };
		private static final String[] tens = new String[] { "", "x", "xx", "xxx", "xl", "l", "lx", "lxx", "lxxx", "xc", "c" };

		public static String generate( int n ) {
			if ( n < 10 ) {
				return singles[n];
			} else if ( n % 10 == 0 ) {
				return tens[n / 10];
			} else {
				return tens[n / 10] + singles[n % 10];
			}
		}
	}

	private static enum Roman {
		i,
		v,
		x,
		l,
		c;

		public static Roman parse( char ch ) {
			switch ( ch ) {
				case 'i' :
					return i;
				case 'v' :
					return v;
				case 'x' :
					return x;
				case 'l' :
					return l;
				default:
					return c;
			}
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
