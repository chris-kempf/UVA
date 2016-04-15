package com.kempf.uva526;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		boolean first = true;

		while ( true ) {
			String a = reader.readln();

			if ( a == null || "-".equals( a ) ) {
				break;
			}

			if ( !first ) {
				buffer.append( '\n' );
			}
			String b = reader.readln();
			editDistance( a, b );
			first = false;
		}

		System.out.print( buffer );
	}

	private void editDistance( String a, String b ) {
		int M = a.length();
		int N = b.length();
		int[][] costs = new int[ M + 1 ][ N + 1 ];
		Transform[][] trans = new Transform[ M + 1 ][ N + 1 ];

		for ( int m = 1; m <= M; ++m ) {
			costs[m][0] = m;
			trans[m][0] = new Transform( TransformType.Delete, m - 1, 0 );
		}

		for ( int n = 1; n <= N; ++n ) {
			costs[0][n] = n;
			trans[0][n] = new Transform( TransformType.Insert, 0, n - 1 );
		}

		for ( int m = 1; m <= M; ++m ) {
			for ( int n = 1; n <= N; ++n ) {
				int penalty = a.charAt( m - 1 ) == b.charAt( n - 1 ) ? 0 : 1;

				int replace = costs[m - 1][n - 1] + penalty;
				int delete = costs[m - 1][n] + 1;
				int insert = costs[m][n - 1] + 1;
				costs[m][n] = Math.min( delete, Math.min( replace, insert ) );

				if ( costs[m][n] == replace ) {
					if ( penalty == 0 ) {
						trans[m][n] = new Transform( TransformType.None, m - 1, n - 1 );
					} else {
						trans[m][n] = new Transform( TransformType.Replace, m - 1, n - 1 );
					}
				} else if ( costs[m][n] == delete ) {
					trans[m][n] = new Transform( TransformType.Delete, m - 1, n );
				} else {
					trans[m][n] = new Transform( TransformType.Insert, m, n - 1 );
				}
			}
		}

		backtrack( costs[M][N], trans, a, b );
	}

	private void backtrack( int numTransforms, Transform[][] trans, String ms, String ns ) {
		int m = ms.length();
		int n = ns.length();
		Stack<String> transforms = new Stack<String>();

		while ( !( m == 0 && n == 0 ) ) {
			Transform cur = trans[m][n];

			if ( cur.type == TransformType.Delete ) {
				transforms.add( cur.type + " " + ( n + 1 ) );
			} else if ( cur.type == TransformType.Insert ) {
				transforms.add( cur.type + " " + String.valueOf( n ) + "," + ns.charAt( n - 1 ) );
			} else if ( cur.type == TransformType.Replace ) {
				transforms.add( cur.type + " " + String.valueOf( n ) + "," + ns.charAt( n - 1 ) );
			}

			m = cur.prevM;
			n = cur.prevN;
		}

		buffer.append( numTransforms ).append( '\n' );
		for ( int i = 1; !transforms.isEmpty(); ++i ) {
			buffer.append( i ).append( ' ' ).append( transforms.pop() ).append( '\n' );
		}
	}

	private static class Transform {
		private TransformType type;
		private int prevM;
		private int prevN;

		public Transform( TransformType type, int prevM, int prevN ) {
			this.type = type;
			this.prevM = prevM;
			this.prevN = prevN;
		}

	}

	private static enum TransformType {
		Delete, Insert, Replace, None;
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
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
