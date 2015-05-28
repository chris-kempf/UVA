package com.kempf.uva11239;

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
		String input;
		List<SignUpSheet> sheets = new ArrayList<SignUpSheet>( 100 );
		SignUpSheet active = null;
		
		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();

			if ( input.isEmpty() ) {
				continue;
			}

			if ( "0".equals( input ) ) {
				break;
			} else if ( "1".equals( input ) ) {
				processSignUps( sheets );
			} else if ( Character.isUpperCase( input.charAt( 0 ) ) ) {
				active = new SignUpSheet( input );
				sheets.add( active );
			} else {
				active.signUp( input );
			}
		}
	}

	private void processSignUps( List<SignUpSheet> sheets ) {
          
	}
	
	private static class SignUpSheet implements Comparable<SignUpSheet> {
		private String project;
		private Set<String> names = new HashSet<String>();

		public SignUpSheet( String project ) {
			this.project = project;
		}

		public void signUp( String name ) {
			names.add( name );
		}

		@Override
		public int compareTo( SignUpSheet o ) {
			int dif = o.names.size() - names.size();

			if ( dif != 0 ) {
				return dif;
			}

			return project.compareTo( o.project );
		}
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
