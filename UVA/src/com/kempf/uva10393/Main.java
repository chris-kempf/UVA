package com.kempf.uva10393;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( true ) {
			int disabled = reader.nextInt();
			int words = reader.nextInt();

			if ( disabled == -1 ) {
				break;
			}

			TypeManager manager = new TypeManager();
			Set<Integer> injured = new HashSet<Integer>();

			for ( int i = 0; i < disabled; ++i ) {
				injured.add( reader.nextInt() - 1 );
			}

			manager.addBadFingers( injured );
			int maxLen = 0;
			Set<String> typeable = new HashSet<String>();
			for ( int i = 0; i < words; ++i ) {
				String word = reader.readln();

				if ( manager.canType( word ) ) {
					if ( word.length() > maxLen ) {
						maxLen = word.length();
						typeable.clear();
						typeable.add( word );
					} else if ( word.length() == maxLen ) {
						typeable.add( word );
					}
				}
			}

			appendWords( typeable, buffer );
		}

		System.out.print( buffer );
	}

	private void appendWords( Set<String> words, StringBuilder buffer ) {
		List<String> wordList = new ArrayList<String>( words );
		Collections.sort( wordList );

		buffer.append( wordList.size() ).append( '\n' );

		for ( String w : wordList ) {
			buffer.append( w ).append( '\n' );
		}
	}

	private static class TypeManager {
		@SuppressWarnings("rawtypes")
		private static Set[] lettersByFinger;

		static {
			lettersByFinger = new Set[ 10 ];

			lettersByFinger[0] = setFromString( "qaz" );
			lettersByFinger[1] = setFromString( "wsx" );
			lettersByFinger[2] = setFromString( "edc" );
			lettersByFinger[3] = setFromString( "rfvtgb" );
			lettersByFinger[4] = setFromString( " " );
			lettersByFinger[5] = setFromString( " " );
			lettersByFinger[6] = setFromString( "yhnujm" );
			lettersByFinger[7] = setFromString( "ik," );
			lettersByFinger[8] = setFromString( "ol." );
			lettersByFinger[9] = setFromString( "p;/" );
		}

		private static Set<Character> setFromString( String s ) {
			Set<Character> set = new HashSet<Character>();

			for ( char ch : s.toCharArray() ) {
				set.add( ch );
			}

			return set;
		}

		private Set<Character> typeable = new HashSet<Character>();

		public boolean canType( String word ) {
			for ( char ch : word.toCharArray() ) {
				if ( !typeable.contains( ch ) ) {
					return false;
				}
			}

			return true;
		}

		@SuppressWarnings("unchecked")
		public void addBadFingers( Set<Integer> finger ) {
			for ( int i = 0; i < 10; ++i ) {
				if ( !finger.contains( i ) ) {
					typeable.addAll( lettersByFinger[i] );
				}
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
