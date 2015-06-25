package com.kempf.uva12207;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseId = 1;
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			int pop = reader.nextInt();
			int commands = reader.nextInt();

			if ( pop == 0 && commands == 0 ) {
				break;
			}

			buffer.setLength( 0 );
			processCase( reader, caseId, buffer, pop, commands );
			++caseId;
			System.out.print( buffer );
		}

	}

	private void processCase( InputReader reader, int caseId, StringBuilder buffer, int pop, int commands ) {
		buffer.append( "Case " ).append( caseId ).append( ":\n" );
		LinkedList<Integer> patients = preloadQueue( pop );

		for ( int i = 0; i < commands; ++i ) {
			String command = reader.next();

			if ( "N".equals( command ) ) {
				int next = patients.remove();
				buffer.append( next ).append( '\n' );
				patients.add( next );
			} else {
				Integer expedited = reader.nextInt();

				if ( patients.contains( expedited ) ) {
					patients.remove( expedited );
				}

				patients.addFirst( expedited );
			}
		}
	}

	private LinkedList<Integer> preloadQueue( int pop ) {
		LinkedList<Integer> patients = new LinkedList<Integer>();
		int maxPreload = pop > 1000 ? 1000 : pop;

		for ( int i = 1; i <= maxPreload; ++i ) {
			patients.add( i );
		}

		return patients;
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
