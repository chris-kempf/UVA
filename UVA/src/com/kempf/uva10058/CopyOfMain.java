package com.kempf.uva10058;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String riddle;

		while ( ( riddle = reader.readln() ) != null ) {
			ridiculous( riddle );
		}
	}

	private void ridiculous( String exp ) {
		List<Token> tokens = new ArrayList<Token>();

		if ( !parse( exp, tokens ) ) {
			System.out.println( "NO I WON'T" );
			return;
		}

	}

	private boolean parse( String exp, List<Token> tokens ) {
		StringTokenizer tokes = new StringTokenizer( exp );

		while ( tokes.hasMoreTokens() ) {
			Token token = TokenFactory.parse( tokes.nextToken() );

			if ( token == InvalidToken.FuckYou ) {
				return false;
			}

			tokens.add( token );
		}

		return true;
	}

	private static class TokenFactory {

		public static Token parse( String token ) {
			if ( Punctuation.matches( token ) ) {
				return Punctuation.comma;
			} else if ( Article.matches( token ) ) {
				return Article.valueOf( token );
			} else if ( Noun.matches( token ) ) {
				return Noun.valueOf( token );
			} else if ( Verb.matches( token ) ) {
				return Verb.valueOf( token );
			} else if ( And.matches( token ) ) {
				return And.and;
			}

			return InvalidToken.FuckYou;
		}
	}

	private static interface Token {

		public boolean matchesTokenType( String token );

	}

	private static enum InvalidToken
			implements
			Token {
		FuckYou;

		@Override
		public boolean matchesTokenType( String fuckYou ) {
			return false;
		}
	}

	private static enum And
			implements
			Token {
		and;

		public static boolean matches( String token ) {
			return And.and.matchesTokenType( token );
		}

		@Override
		public boolean matchesTokenType( String token ) {
			return AND.equals( token );
		}

		private static final String AND = "and";
	}

	private static enum Punctuation
			implements
			Token {
		comma;

		public static boolean matches( String token ) {
			return Punctuation.comma.matchesTokenType( token );
		}

		@Override
		public boolean matchesTokenType( String token ) {
			return COMMA.equals( token );
		}

		private static final String COMMA = ",";
	}

	private static enum Article
			implements
			Token {
		a,
		the;

		public static boolean matches( String token ) {
			return Article.a.matchesTokenType( token );
		}

		@Override
		public boolean matchesTokenType( String token ) {
			return ARTICLES.indexOf( token ) != -1;
		}

		private static final String ARTICLES = "a,the";
	}

	private static enum Noun
			implements
			Token {
		tom,
		jerry,
		goofy,
		mickey,
		jimmy,
		dog,
		cat,
		mouse;

		public static boolean matches( String token ) {
			return Noun.tom.matchesTokenType( token );
		}

		@Override
		public boolean matchesTokenType( String token ) {
			return NOUNS.indexOf( token ) != -1;
		}

		private static final String NOUNS = "tom,jerry,goofy,mickey,jimmy,dog,cat,mouse";
	}

	private static enum Verb
			implements
			Token {
		hate,
		love,
		know,
		like,
		hates,
		loves,
		knows,
		likes;

		public static boolean matches( String token ) {
			return Verb.hate.matchesTokenType( token );
		}

		@Override
		public boolean matchesTokenType( String token ) {
			return VERB.indexOf( token ) != -1;
		}

		private static final String VERB = "hates,loves,knows,likes";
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
