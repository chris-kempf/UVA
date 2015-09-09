package com.kempf.uva12541;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int bdays = reader.nextInt();
		List<Person> people = new ArrayList<Person>();

		for ( int i = 0; i < bdays; ++i ) {
			people.add( new Person( reader.next(), new BDay( reader.nextInt(), reader.nextInt(), reader.nextInt() ) ) );
		}

		Collections.sort( people );
		System.out.println( people.get( bdays - 1 ).name );
		System.out.println( people.get( 0 ).name );
	}

	private static class Person implements Comparable<Person> {
		private String name;
		private BDay bday;

		public Person( String name, BDay bday ) {
			this.name = name;
			this.bday = bday;
		}

		@Override
		public int compareTo( Person o ) {
			return bday.compareTo( o.bday );
		}

	}

	private static class BDay implements Comparable<BDay> {
		private int day;
		private int month;
		private int year;

		public BDay( int day, int month, int year ) {
			this.day = day;
			this.month = month;
			this.year = year;
		}

		@Override
		public int compareTo( BDay o ) {
			int ydif = year - o.year;

			if ( ydif != 0 ) {
				return ydif;
			}

			int mdif = month - o.month;

			if ( mdif != 0 ) {
				return mdif;
			}

			return day - o.day;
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
