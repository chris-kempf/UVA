package com.kempf.uva11291;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		SmeechInterpreter smeech = new SmeechInterpreter();
		String exp;

		while ( ( exp = reader.readln() ) != null ) {
			exp = exp.trim();

			if ( "()".equals( exp ) ) {
				break;
			}

			System.out.println( String.format( "%.2f", smeech.evaluate( exp ) ) );
		}
	}

	private static class SmeechInterpreter {
		private int idx;
		private char[] smeech;

		public double evaluate( String exp ) {
			idx = 0;
			smeech = exp.toCharArray();

			if ( exp.indexOf( '(' ) == -1 ) {
				return Double.parseDouble( exp );
			}

			return parseSmeech();
		}

		private double parseSmeech() {
			//extend past opening '('
			while ( smeech[idx] != '(' ) {
				++idx;
			}

			++idx;
			double p = nextDouble();
			double e1 = nextDouble();
			double e2 = nextDouble();

			//extend past closing ')' 
			while ( smeech[idx] != ')' ) {
				++idx;
			}

			++idx;
			return p * ( e1 + e2 ) + ( 1.0 - p ) * ( e1 - e2 );
		}

		private double nextDouble() {
			while ( smeech[idx] == ' ' ) {
				++idx;
			}

			if ( smeech[idx] == '(' ) {
				return parseSmeech();
			}

			String num = "";
			while ( true ) {
				char next = smeech[idx];
				if ( next == ')' ) {
					--idx;
					break;
				}

				if ( next == ' ' ) {
					break;
				}

				num += next;
				++idx;
			}

			return Double.parseDouble( num );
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
