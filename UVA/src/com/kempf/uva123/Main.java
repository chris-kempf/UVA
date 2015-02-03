package com.kempf.uva123;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		Set<String> ignoreWords = new HashSet<String>();
		List<String> titles = new ArrayList<String>();
		boolean loadingIgnore = true;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( loadingIgnore ) {
				String word = input.toLowerCase().trim();

				if ( "::".equals( word ) ) {
					loadingIgnore = false;
				} else {
					ignoreWords.add( word );
				}
			} else {
				titles.add( input.toLowerCase().trim() );
			}
		}

		computeKwic( ignoreWords, titles );
	}

	private void computeKwic( Set<String> ignore, List<String> titles ) {
		List<KWIC> kwics = new ArrayList<KWIC>();

		for ( int idx = 0; idx < titles.size(); ++idx ) {
			String title = titles.get( idx );
			Set<String> processedKeyWords = new HashSet<String>();

			for ( String keyword : getKeywords( title, ignore ) ) {
				if ( processedKeyWords.contains( keyword ) ) {
					continue;
				}

				String capitalKeyWord = keyword.toUpperCase();
				int kwicIdx = 0;

				while ( kwicIdx != -1 ) {
					kwicIdx = title.indexOf( keyword, kwicIdx );

					if ( kwicIdx != -1 ) {
						if ( fullWord( keyword, title, kwicIdx ) ) {
							String kwicTitle = title.substring( 0, kwicIdx ) + capitalKeyWord + title.substring( kwicIdx + capitalKeyWord.length() );
							kwics.add( new KWIC( kwicTitle, capitalKeyWord, idx ) );
						}
						
						++kwicIdx;
					}
				}

				processedKeyWords.add( keyword );
			}
		}

		Collections.sort( kwics );
		for ( KWIC kwic : kwics ) {
			System.out.println( kwic.title );
		}
	}

	private boolean fullWord( String keyword, String title, int idx ) {
		int charBeforeWordIdx = idx - 1;
		int charAfterWordIdx = idx + keyword.length();

		if ( idx == 0 ) {
			if ( idx + keyword.length() == title.length() ) {
				return true;
			} else {
				return Character.isWhitespace( title.charAt( charAfterWordIdx ) );
			}
		}

		if ( idx + keyword.length() == title.length() ) {
			return Character.isWhitespace( title.charAt( charBeforeWordIdx ) );
		}

		return Character.isWhitespace( title.charAt( charAfterWordIdx ) ) && Character.isWhitespace( title.charAt( charBeforeWordIdx ) );
	}

	private List<String> getKeywords( String title, Set<String> ignore ) {
		List<String> keywords = new ArrayList<String>();
		StringTokenizer data = new StringTokenizer( title );

		while ( data.hasMoreElements() ) {
			String word = data.nextToken();

			if ( !ignore.contains( word ) ) {
				keywords.add( word );
			}
		}

		return keywords;
	}

	private static class KWIC implements Comparable<KWIC> {
		private String title;
		private String keyWord;
		private int idx;

		public KWIC( String title, String keyWord, int idx ) {
			this.title = title;
			this.keyWord = keyWord;
			this.idx = idx;
		}

		@Override
		public int compareTo( KWIC o ) {
			int kwicDiff = keyWord.compareTo( o.keyWord );

			if ( kwicDiff != 0 ) {
				return kwicDiff;
			}

			if ( title.equals( o.title ) ) {
				return title.indexOf( keyWord ) - o.title.indexOf( o.keyWord );
			}

			return idx - o.idx;
		}
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
