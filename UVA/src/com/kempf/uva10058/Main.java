package com.kempf.uva10058;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String riddle;
		Riddler riddler = new Riddler();

		while ( ( riddle = reader.readln() ) != null ) {
			if ( riddler.isRiddle( riddle ) ) {
				System.out.println( "YES I WILL" );
			} else {
				System.out.println( "NO I WON'T" );
			}
		}

	}

	protected static class Riddler {
		protected static final String VERB = "(hate|love|know|like)s*";
		protected static final String NOUN = "tom|jerry|goofy|mickey|jimmy|dog|cat|mouse";
		protected static final String ARTICLE = "a|the";
		protected static final String ACTOR_RAW = "((NOUN)|((ARTICLE) (NOUN)))";
		protected static final String ACTOR = ACTOR_RAW.replaceAll( "NOUN", NOUN ).replaceAll( "ARTICLE", ARTICLE );
		protected static final String ACTIVE_LIST_RAW = "(ACTOR)( and (ACTOR))*";
		protected static final String ACTIVE_LIST = ACTIVE_LIST_RAW.replaceAll( "ACTOR", ACTOR );
		protected static final String ACTION_RAW = "((ACTIVE_LIST) (VERB) (ACTIVE_LIST))";
		protected static final String ACTION = ACTION_RAW.replaceAll( "ACTIVE_LIST", ACTIVE_LIST ).replaceAll( "VERB", VERB );
		protected static final String STATEMENT_RAW = "^(ACTION)( , (ACTION))*$";
		protected static final String STATEMENT = STATEMENT_RAW.replaceAll( "ACTION", ACTION );

		public boolean isRiddle( String exp ) {
			return exp.matches( STATEMENT );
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
