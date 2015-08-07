package com.kempf.uva11056;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int racers;
		List<Racer> r = new ArrayList<Racer>();
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( ( racers = reader.nextInt() ) != -1 ) {
			r.clear();
			for ( int i = 0; i < racers; ++i ) {
				r.add( new Racer( reader.readln() ) );
			}

			Collections.sort( r );
			int row = 1;
			int idx = 0;
			while ( idx < racers ) {
				buffer.append( "Row " ).append( row ).append( '\n' );
				buffer.append( r.get( idx++ ).name ).append( '\n' );

				if ( idx < racers ) {
					buffer.append( r.get( idx++ ).name ).append( '\n' );
				}

				++row;
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Racer implements Comparable<Racer> {
		private static Pattern timer = Pattern.compile( "^.*(\\d+).*(\\d+).*(\\d+).*$" );

		private String name;
		private int min;
		private int sec;
		private int ms;

		public Racer( String s ) {
			String[] t = s.split( ":" );
			name = t[0].trim();

			Matcher m = timer.matcher( t[1].trim() );
			if ( m.matches() ) {
				min = Integer.parseInt( m.group( 1 ) );
				sec = Integer.parseInt( m.group( 2 ) );
				ms = Integer.parseInt( m.group( 3 ) );
			}
		}

		@Override
		public int compareTo( Racer o ) {
			int[] me = new int[] { min, sec, ms };
			int[] them = new int[] { o.min, o.sec, o.ms };

			for ( int i = 0; i < me.length; ++i ) {
				int dif = me[i] - them[i];

				if ( dif != 0 ) {
					return dif;
				}
			}

			return name.toUpperCase().compareTo( o.name.toUpperCase() );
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
