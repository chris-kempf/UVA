package com.kempf.uva10054;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<List<String>> beads = new ArrayList<>();

		for ( int c = 1; c <= cases; ++c ) {
			if ( c > 1 ) {
				buffer.append( '\n' );
			}

			buffer.append( "Case #" ).append( c ).append( '\n' );

			beads.clear();
			int N = reader.nextInt();
			for ( int n = 0; n < N; ++n ) {
				beads.add( Arrays.asList( reader.next(), reader.next() ) );
			}

			List<Edge> necklace = makeNecklace( beads, beads.get( 0 ).get( 0 ) );
			if ( necklace.size() != N || necklace.get( 0 ).dep != necklace.get( necklace.size() - 1 ).arr ) {
				buffer.append( "some beads may be lost\n" );
			} else {
				for ( Edge e : necklace ) {
					buffer.append( e.dep ).append( ' ' ).append( e.arr ).append( '\n' );
				}
			}

		}

		System.out.print( buffer );
	}

	public List<Edge> makeNecklace( List<List<String>> beads, String cur ) {
		List<Edge> it = new ArrayList<>();
		Map<String, LinkedList<Edge>> G = graph( beads );

		Edge next = null;

		while ( !G.isEmpty() ) {
			LinkedList<Edge> es = G.get( cur );
			if ( es == null ) {
				break;
			}

			next = es.removeFirst();
			it.add( next );

			if ( es.isEmpty() ) {
				G.remove( cur );
			}

			cur = next.arr;
		}

		return it;
	}

	private Map<String, LinkedList<Edge>> graph( List<List<String>> tickets ) {
		Map<String, LinkedList<Edge>> depToEdges = new HashMap<>();

		for ( List<String> ticket : tickets ) {
			Edge cur = new Edge( ticket.get( 0 ), ticket.get( 1 ) );

			LinkedList<Edge> es = depToEdges.getOrDefault( cur.dep, new LinkedList<Edge>() );
			es.add( cur );

			depToEdges.put( cur.dep, es );
		}

		for ( String dep : depToEdges.keySet() ) {
			List<Edge> es = depToEdges.get( dep );
			Collections.sort( es );
		}

		return depToEdges;
	}

	private static class Edge implements Comparable<Edge> {
		private String dep;
		private String arr;

		public Edge( String dep, String arr ) {
			this.dep = dep;
			this.arr = arr;
		}

		@Override
		public int compareTo( Edge o ) {
			return arr.compareTo( o.arr );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( arr == null ) ? 0 : arr.hashCode() );
			result = prime * result + ( ( dep == null ) ? 0 : dep.hashCode() );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Edge other = (Edge) obj;
			if ( arr == null ) {
				if ( other.arr != null )
					return false;
			} else if ( !arr.equals( other.arr ) )
				return false;
			if ( dep == null ) {
				if ( other.dep != null )
					return false;
			} else if ( !dep.equals( other.dep ) )
				return false;
			return true;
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
