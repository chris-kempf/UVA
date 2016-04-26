package com.kempf.uva11262;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int posts = reader.nextInt();
			int fences = reader.nextInt();

			List<Post> ps = new ArrayList<Post>();
			for ( int j = 0; j < posts; ++j ) {
				ps.add( new Post( new Point( reader.nextInt(), reader.nextInt() ), Color.valueOf( reader.next() ) ) );
			}

			List<Fence> flist = new ArrayList<Fence>();

			for ( int k = 0; k < posts; ++k ) {
				Post kp = ps.get( k );

				for ( int m = k + 1; m < posts; ++m ) {
					if ( kp.color != ps.get( m ).color ) {
						flist.add( new Fence( k, m, kp.dist( ps.get( m ) ) ) );
					}
				}
			}

			Collections.sort( flist );
			int ct = 0;
			int len = 0;
			boolean[] used = new boolean[ posts ];
			for ( Fence f : flist ) {
				if ( ct == fences ) {
					break;
				}

				if ( !used[f.p1] && !used[f.p2] ) {
					++ct;
					used[f.p1] = true;
					used[f.p2] = true;
					len = f.len;
				}
			}

			if ( ct == fences ) {
				buffer.append( (int) Math.ceil( Math.sqrt( len ) ) ).append( '\n' );
			} else {
				buffer.append( "Impossible\n" );
			}
		}

		System.out.print( buffer );
	}

	private static class Fence implements Comparable<Fence> {
		private int p1;
		private int p2;
		private int len;

		public Fence( int p1, int p2, int len ) {
			this.p1 = p1;
			this.p2 = p2;
			this.len = len;
		}

		@Override
		public int compareTo( Fence o ) {
			return len - o.len;
		}

	}

	private static class Post {
		private Point p;
		private Color color;

		public Post( Point p, Color color ) {
			this.p = p;
			this.color = color;
		}

		public int dist( Post o ) {
			return p.dist( o.p );
		}

	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public int dist( Point o ) {
			return ( o.x - x ) * ( o.x - x ) + ( o.y - y ) * ( o.y - y );
		}
	}

	private static enum Color {
		red, blue;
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
