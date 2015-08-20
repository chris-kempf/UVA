package com.kempf.uva11048;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		Dictionary dict = readDictionary( reader );
		int wordsToCheck = reader.nextInt();

		for ( int i = 0; i < wordsToCheck; ++i ) {
			String word = reader.next();

			if ( dict.isProperWord( word ) ) {
				buffer.append( word ).append( " is correct\n" );
			} else {
				List<String> pos = dict.getPossibleWords( word );

				if ( pos.isEmpty() ) {
					buffer.append( word ).append( " is unknown\n" );
				} else {
					buffer.append( word ).append( " is a misspelling of " ).append( pos.get( 0 ) ).append( '\n' );
				}
			}
		}

		System.out.print( buffer );
	}

	private Dictionary readDictionary( InputReader reader ) {
		Dictionary dict = new Dictionary();
		int words = reader.nextInt();

		for ( int i = 0; i < words; ++i ) {
			dict.add( reader.next(), i );
		}

		return dict;
	}

	private static class Word implements Comparable<Word> {
		private String s;
		private int order;

		public Word( String s, int order ) {
			this.s = s;
			this.order = order;
		}

		@Override
		public int compareTo( Word o ) {
			return order - o.order;
		}

	}

	private static class Dictionary {
		@SuppressWarnings("rawtypes")
		private Set[] properWords = new Set[ 30 ];
		private Map<String, Word> wordToOrder = new HashMap<String, Word>();

		public Dictionary() {
			for ( int i = 0; i < properWords.length; ++i ) {
				properWords[i] = new HashSet<String>();
			}
		}

		@SuppressWarnings("unchecked")
		public void add( String word, int i ) {
			wordToOrder.put( word, new Word( word, i ) );
			properWords[word.length()].add( word );
		}

		public boolean isProperWord( String word ) {
			return properWords[word.length()].contains( word );
		}

		public List<String> getPossibleWords( String miss ) {
			Set<String> possible = new HashSet<String>();

			checkExtraChar( miss, possible );
			checkMissingChar( miss, possible );
			checkChangedChar( miss, possible );
			checkTransposition( miss, possible );

			return getPossibleMispellingsInOrder( possible );
		}

		private List<String> getPossibleMispellingsInOrder( Set<String> pos ) {
			List<Word> words = new ArrayList<Word>();

			for ( String s : pos ) {
				words.add( wordToOrder.get( s ) );
			}

			Collections.sort( words );
			List<String> ans = new ArrayList<String>( words.size() );
			for ( Word w : words ) {
				ans.add( w.s );
			}

			return ans;
		}

		@SuppressWarnings("unchecked")
		private void checkTransposition( String word, Set<String> possible ) {
			int len = word.length();
			char[] wcs = word.toCharArray();
			Set<String> propers = properWords[len];

			for ( int i = 0; i < len - 1; ++i ) {
				swap( wcs, i, i + 1 );
				String pos = new String( wcs );

				if ( propers.contains( pos ) ) {
					possible.add( pos );
				}

				swap( wcs, i, i + 1 );
			}
		}

		private void swap( char[] cs, int i, int j ) {
			char temp = cs[i];
			cs[i] = cs[j];
			cs[j] = temp;
		}

		@SuppressWarnings("unchecked")
		private void checkChangedChar( String word, Set<String> possible ) {
			int len = word.length();
			char[] wcs = word.toCharArray();
			Set<String> propers = properWords[len];

			for ( String cand : propers ) {
				char[] ccs = cand.toCharArray();
				int difs = 0;

				for ( int idx = 0; idx < len; ++idx ) {
					if ( wcs[idx] != ccs[idx] ) {
						++difs;
					}
				}

				if ( difs == 1 ) {
					possible.add( cand );
				}
			}
		}

		@SuppressWarnings("unchecked")
		private void checkMissingChar( String word, Set<String> possible ) {
			int len = word.length();
			char[] wcs = word.toCharArray();
			Set<String> propers = properWords[len + 1];

			for ( String cand : propers ) {
				int cidx = 0;
				char[] ccs = cand.toCharArray();

				for ( int widx = 0; widx < len + 1; ++widx ) {
					if ( wcs[cidx] == ccs[widx] ) {
						++cidx;
					}

					if ( cidx == len ) {
						break;
					}
				}

				if ( cidx == len ) {
					possible.add( cand );
				}
			}
		}

		private void checkExtraChar( String word, Set<String> possible ) {
			for ( int i = 0, len = word.length(); i < len; ++i ) {
				String elited = word.substring( 0, i ) + word.substring( i + 1 );

				if ( elited.length() > 0 && isProperWord( elited ) ) {
					possible.add( elited );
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
