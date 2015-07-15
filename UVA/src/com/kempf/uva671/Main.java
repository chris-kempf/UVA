package com.kempf.uva671;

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
		int cases = reader.nextInt();
		String word;
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 0; i < cases; ++i ) {
			Dictionary dict = new Dictionary();
			int idx = 0;

			while ( !( word = reader.next() ).equals( "#" ) ) {
				dict.add( word, idx++ );
			}

			while ( !( word = reader.next() ).equals( "#" ) ) {
				if ( dict.isProperWord( word ) ) {
					buffer.append( word ).append( " is correct\n" );
				} else {
					buffer.append( word ).append( ':' );
					List<String> pos = dict.getPossibleWords( word );

					if ( pos.isEmpty() ) {
						buffer.append( '\n' );
					} else {
						for ( String w : pos ) {
							buffer.append( ' ' ).append( w );
						}

						buffer.append( '\n' );
					}
				}
			}
		}

		System.out.print( buffer );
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
		private Map<String, Set<String>> missToWord = new HashMap<String, Set<String>>();
		@SuppressWarnings("rawtypes")
		private Set[] properWords = new Set[ 17 ];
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
			generateEllisions( word );
		}

		public boolean isProperWord( String word ) {
			return properWords[word.length()].contains( word );
		}

		@SuppressWarnings("unchecked")
		public List<String> getPossibleWords( String miss ) {
			byte missLen = (byte) miss.length();
			Set<String> possible = missToWord.get( miss );

			if ( possible == null ) {
				possible = new HashSet<String>();
			}

			match( properWords[missLen - 1], miss, (byte) ( missLen - 1 ), possible, (byte) ( missLen - 1 ) );
			match( properWords[missLen], miss, (byte) ( missLen - 1 ), possible, (byte) ( missLen ) );
			match( properWords[missLen + 1], miss, (byte) missLen, possible, (byte) ( missLen + 1 ) );

			return getPossible( possible );
		}

		private List<String> getPossible( Set<String> pos ) {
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

		private void match( Set<String> candidates, String miss, byte matchLen, Set<String> possible, byte candidateLen ) {
			int missLen = miss.length();

			for ( String cand : candidates ) {
				byte[][] dp = new byte[ missLen + 1 ][ candidateLen + 1 ];
				for ( int m = 1; m <= missLen; ++m ) {
					char mc = miss.charAt( m - 1 );

					for ( int n = 1; n <= candidateLen; ++n ) {
						if ( cand.charAt( n - 1 ) == mc ) {
							dp[m][n] = (byte) ( dp[m - 1][n - 1] + 1 );
						} else {
							dp[m][n] = (byte) Math.max( dp[m - 1][n], dp[m][n - 1] );
						}
					}
				}

				if ( dp[missLen][candidateLen] == matchLen ) {
					if ( matchLen != 1 ) {
						possible.add( cand );
					} else if ( candidateLen <= 2 && missLen <= 2 && miss.charAt( 0 ) == cand.charAt( 0 ) ) {
						possible.add( cand );
					}
				}
			}
		}

		private void generateEllisions( String word ) {
			for ( int i = 0, len = word.length(); i < len; ++i ) {
				String elited = word.substring( 0, i ) + word.substring( i + 1 );

				if ( elited.length() > 0 ) {
					getMisspelledWord( elited ).add( word );
				}
			}
		}

		private Set<String> getMisspelledWord( String misspelled ) {
			Set<String> miss = missToWord.get( misspelled );

			if ( miss == null ) {
				miss = new HashSet<String>();
				missToWord.put( misspelled, miss );
			}

			return miss;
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
