package com.kempf.uva945;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cs;
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( ( cs = reader.nextInt() ) != -1 ) {
			if ( buffer.length() > 0 ) {
				buffer.append( '\n' );
			}

			PriorityQueue<Container> cq = loadQueue( cs, reader );
			int packages = reader.nextInt();
			boolean loading = true;
			int loaded = 0;
			int totalPackageWeight = 0;

			for ( int i = 0; i < packages; ++i ) {
				int weight = reader.nextInt();
				totalPackageWeight += weight;

				if ( loading ) {
					Container nextCont = cq.remove();

					if ( nextCont.canLoadPackage( weight ) ) {
						nextCont.loadPackage( weight );
						loaded += weight;
					} else {
						loading = false;
					}

					cq.add( nextCont );
				}
			}

			appendCargoResults( cs, cq, loaded, totalPackageWeight - loaded, buffer );
		}

		System.out.print( buffer );
	}

	private void appendCargoResults( int cs, PriorityQueue<Container> cq, int loaded, int unloaded, StringBuilder buffer ) {
		int maxPackages = 0;
		int unused = 0;
		List<Container> cl = new ArrayList<Container>();
		while ( !cq.isEmpty() ) {
			Container cont = cq.remove();

			if ( cont.packages > maxPackages ) {
				maxPackages = cont.packages;
			}

			unused += cont.remainingCap();
			cl.add( cont );
		}

		Collections.sort( cl, new IdComparator() );
		for ( int p = maxPackages; p > 0; --p ) {
			for ( int i = 0; i < cs; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}
				int weight = cl.get( i ).getNthPackage( p );

				if ( weight != Container.EMPTY ) {
					buffer.append( weight );
				} else {
					buffer.append( ':' );
				}
			}

			buffer.append( '\n' );
		}

		for ( int j = 0; j < cs * 2 - 1; ++j ) {
			buffer.append( '=' );
		}

		buffer.append( '\n' );

		for ( int j = 0; j < cs; ++j ) {
			if ( j > 0 ) {
				buffer.append( ' ' );
			}

			buffer.append( j + 1 );
		}
		buffer.append( "\n\n" );

		buffer.append( "cargo weight: " ).append( loaded ).append( '\n' );
		buffer.append( "unused weight: " ).append( unused ).append( '\n' );
		buffer.append( "unloaded weight: " ).append( unloaded ).append( '\n' );
	}

	private PriorityQueue<Container> loadQueue( int cs, InputReader reader ) {
		PriorityQueue<Container> q = new PriorityQueue<Container>();

		for ( int i = 0; i < cs; ++i ) {
			q.add( new Container( i, reader.nextInt() ) );
		}

		return q;
	}

	private static class IdComparator implements Comparator<Container> {

		@Override
		public int compare( Container o1, Container o2 ) {
			return o1.id - o2.id;
		}

	}

	private static class Container implements Comparable<Container> {
		private static final int EMPTY = -1;

		private int id;
		private int capacity;
		private int weightLoaded;
		private int packages;
		private List<Integer> weights = new ArrayList<Integer>();

		public Container( int id, int capacity ) {
			this.id = id;
			this.capacity = capacity;
		}

		public boolean canLoadPackage( int weight ) {
			return weightLoaded + weight <= capacity;
		}

		public int getNthPackage( int n ) {
			if ( n <= packages ) {
				return weights.get( n - 1 );
			}

			return EMPTY;
		}

		public void loadPackage( int weight ) {
			weightLoaded += weight;
			++packages;
			weights.add( weight );
		}

		public int remainingCap() {
			return capacity - weightLoaded;
		}

		@Override
		public int compareTo( Container o ) {
			int packageDif = packages - o.packages;

			if ( packageDif != 0 ) {
				return packageDif;
			}

			int weightDif = o.remainingCap() - remainingCap();
			if ( weightDif != 0 ) {
				return weightDif;
			}

			return id - o.id;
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
