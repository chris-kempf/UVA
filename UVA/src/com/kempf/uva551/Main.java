package com.kempf.uva551;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static final String OPEN = "([{<";
	private static final String CLOSE = ")]}>";

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String exp = reader.readln();

			if ( exp == null || exp.equals( "hw" ) ) {
				break;
			}

			process( exp.toCharArray() );
		}

		System.out.print( buffer );
	}

	private void process( char[] exp ) {
		Stack<String> braces = new Stack<String>();
		int idx = 0;
		int pos = 0;

		int bidx;
		while ( idx < exp.length ) {
			char next = exp[idx];
			++pos;

			if ( ( bidx = OPEN.indexOf( next ) ) >= 0 ) {
				if ( next == '(' && idx + 1 < exp.length && exp[idx + 1] == '*' ) {
					++idx;
					braces.push( "*)" );
				} else {
					braces.push( String.valueOf( CLOSE.charAt( bidx ) ) );
				}
			} else if ( CLOSE.indexOf( next ) >= 0 ) {
				if ( braces.isEmpty() ) {
					braces.push( "blech" );
					break;
				} else {
					String open = braces.peek();
					if ( !open.equals( String.valueOf( next ) ) ) {
						--pos;
						break;
					}
					braces.pop();
				}
			} else if ( next == '*' && idx + 1 < exp.length && exp[idx + 1] == ')' ) {
				++idx;
				if ( braces.isEmpty() ) {
					braces.push( "blech" );
					break;
				} else {
					String open = braces.peek();
					if ( !open.equals( "*)" ) ) {
						--pos;
						break;
					}
					braces.pop();
				}
			}

			++idx;
		}

		if ( braces.isEmpty() ) {
			buffer.append( "YES\n" );
		} else {
			if ( CLOSE.indexOf( braces.peek().charAt( braces.peek().length() - 1 ) ) >= 0 ) {
				++pos;
			}
			buffer.append( "NO " ).append( pos ).append( '\n' );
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
