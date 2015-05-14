package com.kempf.uva10686;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int cases = Integer.parseInt( Main.readln().trim() );
		Category[] categeories = new Category[ 20 ];
		StringBuilder buffer = new StringBuilder( 256 );
		StringBuilder wordBuffer = new StringBuilder( 32 );
		List<String> problem = new ArrayList<String>();
		String desc;

		for ( int i = 0; i < cases; ++i ) {
			int cats = Integer.parseInt( Main.readln().trim() );

			for ( int j = 0; j < cats; ++j ) {
				categeories[j] = new Category( Main.readln() );

				for ( int k = 0; k < categeories[j].numKeywords; ++k ) {
					categeories[j].addKeyword( Main.readln().trim() );
				}
			}

			buffer.setLength( 0 );
			problem.clear();
			while ( ( desc = Main.readln() ) != null ) {
				if ( desc.isEmpty() ) {
					break;
				}

				wordBuffer.setLength( 0 );
				for ( char ch : desc.toCharArray() ) {
					if ( ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z' ) {
						wordBuffer.append( ch );
					} else if ( wordBuffer.length() > 0 ) {
						problem.add( wordBuffer.toString() );
						wordBuffer.setLength( 0 );
					}
				}

				if ( wordBuffer.length() > 0 ) {
					problem.add( wordBuffer.toString() );
				}
			}

			for ( int j = 0; j < cats; ++j ) {
				if ( categeories[j].matches( problem ) ) {
					if ( buffer.length() > 0 ) {
						buffer.append( ',' );
					}

					buffer.append( categeories[j].name );
				}
			}

			if ( buffer.length() == 0 ) {
				buffer.append( "SQF Problem." );
			}

			System.out.println( buffer );
		}
	}

	private static class Category {
		private String name;
		private int numKeywords;
		private int keywordsReq;
		private Map<String, Integer> keywords = new HashMap<String, Integer>();
		private Map<String, Integer> occCount = new HashMap<String, Integer>();

		public Category( String desc ) {
			StringTokenizer toke = new StringTokenizer( desc );
			name = toke.nextToken();
			numKeywords = Integer.parseInt( toke.nextToken() );
			keywordsReq = Integer.parseInt( toke.nextToken() );
		}

		public boolean matches( List<String> problem ) {
			occCount.clear();

			for ( String word : problem ) {
				if ( keywords.containsKey( word ) ) {
					inc( word, occCount );
				}
			}

			return countOccs() >= keywordsReq;
		}

		private int countOccs() {
			int count = 0;

			for ( String key : occCount.keySet() ) {
				count += Math.min( occCount.get( key ), keywords.get( key ) );
			}

			return count;
		}

		public void addKeyword( String keyword ) {
			inc( keyword, keywords );
		}

		private void inc( String word, Map<String, Integer> wordToOcc ) {
			Integer count = wordToOcc.get( word );

			if ( count == null ) {
				count = 0;
			}

			++count;
			wordToOcc.put( word, count );
		}

	}

	private static BufferedReader br;

	static String readln() throws IOException {
		if ( br == null ) {
			br = new BufferedReader( new InputStreamReader( System.in, "ISO-8859-1" ), 65536 );
		}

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
