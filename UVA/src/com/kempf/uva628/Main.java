package com.kempf.uva628;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int dictSize;

		while ( ( dictSize = reader.nextInt() ) != -1 ) {
			System.out.println( "--" );
			Dictionary dict = new Dictionary( dictSize );
			for ( int i = 0; i < dictSize; ++i ) {
				dict.add( reader.next() );
			}

			int numRules = reader.nextInt();
			StringBuilder buffer = new StringBuilder( 16000 );

			for ( int i = 0; i < numRules; ++i ) {
				buffer.setLength( 0 );
				Rule rule = new Rule( reader.next() );
				String[] exps = new String[ rule.getNumSubs() ];
				expand( rule, dict, buffer, exps, 0 );
				System.out.print( buffer );
			}
		}
	}

	private void expand( Rule rule, Dictionary dict, StringBuilder buffer, String[] exps, int expIdx ) {
		SubstitutionType nextExpansion = rule.getSub( expIdx );

		if ( nextExpansion == SubstitutionType.None ) {
			for ( String str : exps ) {
				buffer.append( str );
			}

			buffer.append( '\n' );
		} else if ( nextExpansion == SubstitutionType.Const ) {
			exps[expIdx] = rule.getConst( expIdx );
			expand( rule, dict, buffer, exps, expIdx + 1 );
		} else if ( nextExpansion == SubstitutionType.Digit ) {
			for ( int d = 0; d < 10; ++d ) {
				exps[expIdx] = String.valueOf( d );
				expand( rule, dict, buffer, exps, expIdx + 1 );
			}
		} else if ( nextExpansion == SubstitutionType.Word ) {
			for ( String word : dict.words ) {
				exps[expIdx] = word;
				expand( rule, dict, buffer, exps, expIdx + 1 );
			}
		}
	}

	private static class Rule {
		private List<String> consts = new ArrayList<String>();
		private List<SubstitutionType> subs = new ArrayList<SubstitutionType>();
		private int numSubs = -1;

		public Rule( String rule ) {
			init( rule );
		}

		public String getConst( int idx ) {
			return consts.get( idx );
		}

		public int getNumSubs() {
			if ( numSubs == -1 ) {
				numSubs = subs.size();
			}

			return numSubs;
		}

		public SubstitutionType getSub( int idx ) {
			if ( idx >= getNumSubs() ) {
				return SubstitutionType.None;
			}

			return subs.get( idx );
		}

		private void init( String rule ) {
			StringBuilder buffer = new StringBuilder( 256 );

			for ( char ch : rule.toCharArray() ) {
				if ( ch == '0' ) {
					extractConstants( buffer );
					subs.add( SubstitutionType.Digit );
				} else if ( ch == '#' ) {
					extractConstants( buffer );
					subs.add( SubstitutionType.Word );
				} else {
					buffer.append( ch );
				}
			}

			extractConstants( buffer );
		}

		private void extractConstants( StringBuilder buffer ) {
			consts.add( buffer.toString() );

			if ( buffer.length() > 0 ) {
				subs.add( SubstitutionType.Const );
			}

			buffer.setLength( 0 );
		}

	}

	private static enum SubstitutionType {
		None,
		Const,
		Word,
		Digit;
	}

	private static class Dictionary {
		private String[] words;
		private int idx;

		public Dictionary( int size ) {
			words = new String[ size ];
		}

		public void add( String word ) {
			words[idx++] = word;
		}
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
