package com.kempf.algo.worldcode.book.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private Guest[] gs;
	private Dest[] ds;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int guests = reader.nextInt();
		ISymbolTable table = new SymbolTable();
		gs = new Guest[ guests ];

		for ( int g = 0; g < guests; ++g ) {
			gs[g] = new Guest( reader.nextInt() );

			for ( int p = 0; p < gs[g].np; ++p ) {
				gs[g].ps[p] = table.getIdForSymbol( reader.next().toLowerCase() );
			}
		}

		int dests = reader.nextInt();
		ds = new Dest[ dests ];
		for ( int d = 0; d < dests; ++d ) {
			ds[d] = new Dest();
			ds[d].name = reader.next();
			ds[d].latitude = reader.nextDouble();
			ds[d].longitude = reader.nextDouble();
			int np = reader.nextInt();

			for ( int p = 0; p < np; ++p ) {
				ds[d].ps.add( table.getIdForSymbol( reader.next().toLowerCase() ) );
			}
		}

		if ( dests == 1 ) {
			System.out.println( ds[0].name );
		} else {
			travel();
		}
	}

	private void travel() {
		int best = -1;
		String citya = null;
		String cityb = null;
		double curDist = Double.MAX_VALUE;

		for ( int c1 = 0; c1 < ds.length; ++c1 ) {
			for ( int c2 = c1 + 1; c2 < ds.length; ++c2 ) {
				Set<Integer> matchedP = new HashSet<Integer>();

				for ( int g = 0; g < gs.length; ++g ) {
					for ( int pidx = 0; pidx < gs[g].np; ++pidx ) {
						int p = gs[g].ps[pidx];

						if ( ds[c1].ps.contains( p ) || ds[c2].ps.contains( p ) ) {
							matchedP.add( p );
						}
					}
				}

				if ( matchedP.size() > best ) {
					best = matchedP.size();
					citya = ds[c1].name;
					cityb = ds[c2].name;
					curDist = ds[c1].dist( ds[c2] );
				} else if ( matchedP.size() == best ) {
					double candidateDist = ds[c1].dist( ds[c2] );

					if ( candidateDist < curDist ) {
						citya = ds[c1].name;
						cityb = ds[c2].name;
						curDist = candidateDist;
					}
				}
			}
		}

		if ( citya.compareTo( cityb ) < 0 ) {
			System.out.println( citya + " " + cityb );
		} else {
			System.out.println( cityb + " " + citya );
		}
	}

	private static class Guest {
		private int np;
		private int[] ps;

		public Guest( int np ) {
			this.np = np;
			ps = new int[ np ];
		}

	}

	private static class Dest {
		private static final double EARTH_RADIUS = 6371;//in km
		private static final double PI = 3.14159265359;

		private String name;
		private double latitude;
		private double longitude;
		private Set<Integer> ps = new HashSet<Integer>();

		public double dist( Dest other ) {
			double point1_lat_in_radians = degree2radians( latitude );
			double point2_lat_in_radians = degree2radians( other.latitude );
			double point1_long_in_radians = degree2radians( longitude );
			double point2_long_in_radians = degree2radians( other.longitude );

			return Math.acos( Math.sin( point1_lat_in_radians ) * Math.sin( point2_lat_in_radians ) + Math.cos( point1_lat_in_radians )
					* Math.cos( point2_lat_in_radians ) * Math.cos( point2_long_in_radians - point1_long_in_radians ) ) * EARTH_RADIUS;
		}

		private double degree2radians( double deg ) {
			return deg * PI * 180.0;
		}
	}

	protected static interface ISymbolTable {

		public int getSymbolCount();

		public String getSymbolForId( int id );

		public int getIdForSymbol( String symbol );

	}

	protected static class SymbolTable implements ISymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		@Override
		public int getSymbolCount() {
			return nameToId.size();
		}

		@Override
		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

		@Override
		public int getIdForSymbol( String symbol ) {
			Integer id = nameToId.get( symbol );

			if ( id == null ) {
				id = nextId;
				nameToId.put( symbol, id );
				idToName.put( id, symbol );
				++nextId;
			}

			return id;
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
		new Solution().solve();
	}

}
