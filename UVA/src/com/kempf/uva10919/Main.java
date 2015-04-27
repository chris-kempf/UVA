package com.kempf.uva10919;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int numCourses;
		int[] courses = new int[ 100 ];

		while ( ( numCourses = reader.nextInt() ) != 0 ) {
			int categories = reader.nextInt();

			for ( int i = 0; i < numCourses; ++i ) {
				courses[i] = reader.nextInt();
			}

			List<Category> cats = new ArrayList<Category>();
			for ( int i = 0; i < categories; ++i ) {
				int num = reader.nextInt();
				Category cat = new Category( reader.nextInt() );

				for ( int j = 0; j < num; ++j ) {
					cat.addCourse( reader.nextInt() );
				}

				cats.add( cat );
			}

			for ( int i = 0; i < numCourses; ++i ) {
				for ( Category cat : cats ) {
					if ( cat.classes.contains( courses[i] ) ) {
						--cat.numReqd;
					}
				}
			}

			boolean grad = true;
			for ( Category cat : cats ) {
				if ( cat.numReqd > 0 ) {
					grad = false;
					break;
				}
			}

			System.out.println( grad ? "yes" : "no" );
		}
	}

	private static class Category {
		private int numReqd;
		private int taken;
		private Set<Integer> classes = new HashSet<Integer>();

		public Category( int numReqd ) {
			this.numReqd = numReqd;
		}

		public void addCourse( int num ) {
			classes.add( num );
		}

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
