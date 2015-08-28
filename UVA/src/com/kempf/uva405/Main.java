package com.kempf.uva405;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int M;
		int scenarioId = 1;
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( ( M = reader.nextInt() ) != -1 ) {
			buffer.append( "Scenario # " ).append( scenarioId ).append( '\n' );
			MTAManager manager = new MTAManager();
			for ( int i = 0; i < M; ++i ) {
				MTA mta = new MTA( reader.next() );
				int numRoutes = reader.nextInt();

				for ( int j = 0; j < numRoutes; ++j ) {
					mta.addRoute( new Route( reader.next(), reader.next(), reader.next(), reader.next(), reader.next() ) );
				}

				manager.addMTA( mta );
			}

			int parcels = reader.nextInt();
			for ( int parcelId = 1; parcelId <= parcels; ++parcelId ) {
				manager.route( new Route( reader.next(), reader.next(), reader.next(), reader.next(), reader.next() ), parcelId, buffer );
			}

			++scenarioId;
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class MTAManager {
		Set<String> mtasVisited = new HashSet<String>();
		private Map<String, MTA> nameToMTA = new HashMap<String, MTA>();

		public void addMTA( MTA mta ) {
			nameToMTA.put( mta.name, mta );
		}

		public void route( Route parcel, int parcelId, StringBuilder buffer ) {
			buffer.append( parcelId ).append( " -- " );
			boolean done = false;
			mtasVisited.clear();

			do {
				MTA nextMta = nameToMTA.get( parcel.name );

				if ( nextMta == null ) {
					buffer.append( "unable to route at " ).append( parcel.name ).append( '\n' );
				} else {
					Route nextStop = nextMta.nextStop( parcel );

					if ( nextStop == null ) {
						buffer.append( "unable to route at " ).append( parcel.name ).append( '\n' );
						done = true;
					} else if ( nextStop.name.equals( parcel.name ) ) {
						buffer.append( "delivered to " ).append( parcel.name ).append( '\n' );
						done = true;
					} else {
						if ( mtasVisited.contains( parcel.name ) ) {
							buffer.append( "circular routing detected by " ).append( parcel.name ).append( '\n' );
							done = true;
						} else {
							mtasVisited.add( parcel.name );
							parcel.name = nextStop.name;
						}
					}
				}
			} while ( !done );
		}
	}

	private static class MTA {
		private String name;
		private List<Route> routes = new ArrayList<Route>();

		public MTA( String name ) {
			this.name = name;
		}

		public void addRoute( Route route ) {
			routes.add( route );
		}

		public Route nextStop( Route parcel ) {
			for ( Route route : routes ) {
				if ( route.canRoute( parcel ) ) {
					return route;
				}
			}

			return null;
		}

	}

	private static class Route {
		private String name;
		private RoutingDetails details;

		public Route( String name, RoutingDetails details ) {
			this.name = name;
			this.details = details;
		}

		public Route( String name, String country, String admd, String prmd, String orgName ) {
			this.name = name;
			this.details = new RoutingDetails( country, admd, prmd, orgName );
		}

		public boolean finalDest( Route target ) {
			return details.finalDest( target.details );
		}

		public boolean canRoute( Route other ) {
			return details.canRoute( other.details );
		}

	}

	private static class RoutingDetails {
		private String[] details = new String[ 4 ];

		public RoutingDetails( String country, String admd, String prmd, String orgName ) {
			details[0] = country;
			details[1] = admd;
			details[2] = prmd;
			details[3] = orgName;
		}

		public boolean finalDest( RoutingDetails target ) {
			for ( int i = 0; i < details.length; ++i ) {
				if ( !details[i].equals( target.details[i] ) ) {
					return false;
				}
			}

			return true;
		}

		public boolean canRoute( RoutingDetails target ) {
			for ( int i = 0; i < details.length; ++i ) {
				if ( details[i].equals( "*" ) ) {
					continue;
				}

				if ( !details[i].equals( target.details[i] ) ) {
					return false;
				}
			}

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
