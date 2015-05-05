package com.kempf.uva10132;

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
		String input;
		int cases = Integer.parseInt( Main.readln().trim() );
		Main.readln();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			int totalLen = 0;
			List<String> frags = new ArrayList<String>();

			while ( ( input = Main.readln() ) != null ) {
				input = input.trim();

				if ( input.isEmpty() ) {
					break;
				}

				totalLen += input.length();
				frags.add( input );
			}

			process( frags, totalLen );
		}
	}

	private void process( List<String> frags, int totalLen ) {
		int fragCount = frags.size();
		int files = fragCount / 2;
		int fileLen = totalLen / files;
		Map<String, Integer> fileToCount = new HashMap<String, Integer>();

		for ( int i = 0; i < fragCount; ++i ) {
			String iFrag = frags.get( i );
			int iLen = iFrag.length();

			for ( int j = i + 1; j < fragCount; ++j ) {
				String jFrag = frags.get( j );

				if ( jFrag.length() + iLen == fileLen ) {
					addFile( iFrag, jFrag, fileToCount );
					addFile( jFrag, iFrag, fileToCount );
				}
			}
		}

		int max = 0;
		String bestMatch = "";
		for ( String file : fileToCount.keySet() ) {
			if ( fileToCount.get( file ) > max ) {
				max = fileToCount.get( file );
				bestMatch = file;
			}
		}

		System.out.println( bestMatch );
	}

	private void addFile( String iFrag, String jFrag, Map<String, Integer> fileToCount ) {
		String ij = iFrag + jFrag;
		Integer count = fileToCount.get( ij );
		if ( count == null ) {
			count = 0;
		}

		++count;
		fileToCount.put( ij, count );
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
