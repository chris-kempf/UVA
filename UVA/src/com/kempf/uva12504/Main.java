package com.kempf.uva12504;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int cases = Integer.parseInt( Main.readln().trim() );
		StringBuilder buffer = new StringBuilder( 16000 );
		List<String> changes = new ArrayList<String>( 1000 );

		for ( int i = 0; i < cases; ++i ) {
			buffer.setLength( 0 );
			Map<String, String> before = loadDict();
			Map<String, String> after = loadDict();

			processAdds( before, after, buffer, changes );
			processDelete( before, after, buffer, changes );
			processChanges( before, after, buffer, changes );

			if ( buffer.length() == 0 ) {
				System.out.println( "No changes" );
			} else {
				System.out.print( buffer );
			}

			System.out.println();
		}
	}

	private void processAdds( Map<String, String> before, Map<String, String> after, StringBuilder buffer, List<String> changes ) {
		processMissing( before, after, changes );

		if ( changes.size() > 0 ) {
			buffer.append( '+' );
			addDeltas( buffer, changes );
		}
	}

	private void processDelete( Map<String, String> before, Map<String, String> after, StringBuilder buffer, List<String> changes ) {
		processMissing( after, before, changes );

		if ( changes.size() > 0 ) {
			buffer.append( '-' );
			addDeltas( buffer, changes );
		}
	}

	private void processChanges( Map<String, String> before, Map<String, String> after, StringBuilder buffer, List<String> changes ) {
		changes.clear();

		for ( String key : after.keySet() ) {
			if ( before.containsKey( key ) ) {
				if ( !before.get( key ).equals( after.get( key ) ) ) {
					changes.add( key );
				}
			}
		}

		if ( changes.size() > 0 ) {
			buffer.append( '*' );
			addDeltas( buffer, changes );
		}
	}

	private void addDeltas( StringBuilder buffer, List<String> changes ) {
		Collections.sort( changes );

		for ( int i = 0, limit = changes.size(); i < limit; ++i ) {
			buffer.append( changes.get( i ) );

			if ( i < limit - 1 ) {
				buffer.append( ',' );
			}
		}

		buffer.append( '\n' );
	}

	private void processMissing( Map<String, String> keysToLookup, Map<String, String> keysToCheck, List<String> changes ) {
		changes.clear();

		for ( String missingKey : keysToCheck.keySet() ) {
			if ( !keysToLookup.containsKey( missingKey ) ) {
				changes.add( missingKey );
			}
		}
	}

	private Map<String, String> loadDict() throws IOException {
		Map<String, String> dict = new HashMap<String, String>();
		StringBuilder buffer = new StringBuilder( 64 );
		ParseState state = ParseState.Start;
		String nextKey = null;

		for ( char ch : Main.readln().toCharArray() ) {
			if ( Character.isLowerCase( ch ) ) {
				buffer.append( ch );
				state = ParseState.Key;
			} else if ( Character.isDigit( ch ) ) {
				buffer.append( ch );
				state = ParseState.Value;
			} else {
				if ( state == ParseState.Start ) {
					continue;
				} else if ( state == ParseState.Key ) {
					nextKey = buffer.toString();
				} else {
					dict.put( nextKey, buffer.toString() );
				}

				buffer.setLength( 0 );
			}
		}

		return dict;
	}

	private static enum ParseState {
		Start, Key, Value;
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
