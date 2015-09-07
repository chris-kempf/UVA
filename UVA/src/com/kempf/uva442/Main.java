package com.kempf.uva442;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int matrices = reader.nextInt();
		MatrixManager manager = new MatrixManager();

		for ( int i = 0; i < matrices; ++i ) {
			manager.addMatrix( reader.next().toUpperCase().charAt( 0 ), new Matrix( reader.nextInt(), reader.nextInt() ) );
		}

		String exp;
		while ( ( exp = reader.readln() ) != null ) {
			if ( "xyz".equals( exp ) ) {
				break;
			}

			multiply( exp.toUpperCase(), manager );
		}

		System.out.print( buffer );
	}

	private void multiply( String exp, MatrixManager manager ) {
		Stack<Matrix> mats = new Stack<Matrix>();
		long totalOps = 0;

		for ( char ch : exp.toCharArray() ) {
			if ( ch >= 'A' && ch <= 'Z' ) {
				Matrix next = manager.getMatrix( ch );

				if ( next == null ) {
					buffer.append( "error\n" );
					return;
				} else {
					mats.push( next );
				}
			} else if ( ch == ')' ) {
				if ( mats.size() < 2 ) {
					buffer.append( "error\n" );
					return;
				} else {
					Matrix b = mats.pop();
					Matrix a = mats.pop();

					if ( !a.canMultiply( b ) ) {
						buffer.append( "error\n" );
						return;
					} else {
						totalOps += a.cost( b );
						mats.push( new Matrix( a.rows, b.cols ) );
					}
				}
			}
		}

		buffer.append( totalOps ).append( '\n' );
	}

	private static class MatrixManager {
		private Map<Character, Matrix> nameToMatrix = new HashMap<Character, Matrix>();

		public void addMatrix( Character name, Matrix matrix ) {
			nameToMatrix.put( name, matrix );
		}

		public Matrix getMatrix( Character name ) {
			return nameToMatrix.get( name );
		}
	}

	protected static class Matrix {
		private int rows;
		private int cols;

		public Matrix( int rows, int cols ) {
			this.rows = rows;
			this.cols = cols;
		}

		public int cost( Matrix other ) {
			return elements() * other.cols;
		}

		public boolean canMultiply( Matrix other ) {
			return cols == other.rows;
		}

		private int elements() {
			return rows * cols;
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
