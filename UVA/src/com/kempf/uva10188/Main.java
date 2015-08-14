package com.kempf.uva10188;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder cleanBuffer = new StringBuilder( 256 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int setId = 1;
		StringBuilder buffer = new StringBuilder( 8096 );
		List<String> correct = new ArrayList<String>();
		List<String> submission = new ArrayList<String>();

		while ( true ) {
			correct.clear();
			submission.clear();

			int n = reader.nextInt();

			if ( n == 0 ) {
				break;
			}

			for ( int i = 0; i < n; ++i ) {
				correct.add( reader.readln() );
			}

			int m = reader.nextInt();
			for ( int i = 0; i < m; ++i ) {
				submission.add( reader.readln() );
			}

			systest( setId++, correct, submission, buffer );
		}

		System.out.print( buffer );
	}

	private void systest( int setId, List<String> correct, List<String> submission, StringBuilder buffer ) {
		buffer.append( "Run #" ).append( setId ).append( ": " );

		if ( accepted( correct, submission ) ) {
			buffer.append( "Accepted" );
		} else if ( pe( correct, submission ) ) {
			buffer.append( "Presentation Error" );
		} else {
			buffer.append( "Wrong Answer" );
		}

		buffer.append( '\n' );
	}

	private boolean pe( List<String> correct, List<String> submission ) {
		String corStr = clean( correct );
		String subStr = clean( submission );

		return corStr.equals( subStr );
	}

	private String clean( List<String> unclean ) {
		cleanBuffer.setLength( 0 );

		for ( String uncle : unclean ) {
			strip( uncle );
		}

		return cleanBuffer.toString();
	}

	private void strip( String str ) {
		for ( char ch : str.toCharArray() ) {
			if ( ch >= '0' && ch <= '9' ) {
				cleanBuffer.append( ch );
			}
		}
	}

	private boolean accepted( List<String> correct, List<String> submission ) {
		if ( correct.size() != submission.size() ) {
			return false;
		}

		for ( int i = 0, lim = correct.size(); i < lim; ++i ) {
			if ( !correct.get( i ).equals( submission.get( i ) ) ) {
				return false;
			}
		}

		return true;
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
