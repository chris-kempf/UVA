package com.kempf.uva175;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;

		List<Profile> profiles = new ArrayList<Profile>();
		List<Title> titles = new ArrayList<Title>();
		int profileIdx = 1;
		int titleIdx = 1;

		while ( ( input = Main.readln( 512 ) ) != null ) {
			if ( input.startsWith( "#" ) ) {
				break;
			}

			if ( input.startsWith( "P:" ) ) {
				profiles.add( loadProfile( input, profileIdx++ ) );
			} else {
				String title = input.trim();

				while ( title.charAt( title.length() - 1 ) != '|' ) {
					title += " ";
					title += Main.readln( 512 ).trim();
				}

				titles.add( new Title( title.substring( 0, title.length() - 1 ), titleIdx++ ) );
			}
		}

		processProfiles( profiles, titles );
	}

	private void processProfiles( List<Profile> profiles, List<Title> titles ) {
		for ( Profile profile : profiles ) {
			List<Integer> matches = new ArrayList<Integer>();

			for ( Title title : titles ) {
				if ( profile.matches( title ) ) {
					matches.add( title.getTitleIdx() );
				}
			}

			StringBuilder buffer = new StringBuilder( 128 );
			buffer.append( profile.getProfileIdx() ).append( ": " );

			for ( int i = 0; i < matches.size(); ++i ) {
				buffer.append( matches.get( i ) );

				if ( i < matches.size() - 1 ) {
					buffer.append( ',' );
				}
			}

			System.out.println( buffer.toString() );
		}
	}

	private Profile loadProfile( String profile, int idx ) {
		StringTokenizer data = new StringTokenizer( profile );
		data.nextToken();
		int threshold = Integer.parseInt( data.nextToken() );
		List<String> keywords = new ArrayList<String>();

		while ( data.hasMoreTokens() ) {
			keywords.add( data.nextToken().toLowerCase() );
		}

		return new Profile( idx, threshold, keywords );
	}

	private static class Title {
		private int titleIdx;
		private Map<String, List<Integer>> wordToLocationsInTitle = new HashMap<String, List<Integer>>();

		public Title( String title, int titleIdx ) {
			this.titleIdx = titleIdx;

			init( title );
		}

		public int getTitleIdx() {
			return titleIdx;
		}

		public boolean contains( String word ) {
			return wordToLocationsInTitle.containsKey( word );
		}

		public List<Integer> getLocations( String word ) {
			return wordToLocationsInTitle.get( word );
		}

		private void init( String title ) {
			StringTokenizer data = new StringTokenizer( title );
			data.nextToken();

			int wordIdx = 1;
			while ( data.hasMoreTokens() ) {
				String token = data.nextToken();
				StringBuilder buffer = new StringBuilder( 32 );

				for ( char c : token.toCharArray() ) {
					if ( Character.isAlphabetic( c ) ) {
						buffer.append( c );
					}
				}

				String word = buffer.toString().toLowerCase();
				if ( !word.isEmpty() ) {
					addWord( word, wordIdx++ );
				}
			}
		}

		private void addWord( String word, int location ) {
			List<Integer> locations = wordToLocationsInTitle.get( word );

			if ( locations == null ) {
				locations = new ArrayList<Integer>();
				wordToLocationsInTitle.put( word, locations );
			}

			locations.add( location );
		}
	}

	private static class Profile {
		private final int profileIdx;
		private final int threshold;
		private final List<String> keywords;

		public Profile( int profileIdx, int threshold, List<String> keywords ) {
			this.profileIdx = profileIdx;
			this.threshold = threshold;
			this.keywords = keywords;
		}

		public int getProfileIdx() {
			return profileIdx;
		}

		public boolean matches( Title title ) {
			for ( int i = 0, limit = keywords.size(); i < limit; ++i ) {
				for ( int j = i + 1; j < limit; ++j ) {
					String first = keywords.get( i );
					String second = keywords.get( j );

					if ( title.contains( first ) && title.contains( second ) ) {
						List<Integer> firstLocations = title.getLocations( first );
						List<Integer> secondLocations = title.getLocations( second );

						for ( int m = 0; m < firstLocations.size(); ++m ) {
							for ( int n = 0; n < secondLocations.size(); ++n ) {
								if ( Math.abs( firstLocations.get( m ) - secondLocations.get( n ) ) - 1 <= threshold ) {
									if ( first.equals( second ) && firstLocations.get( m ) == secondLocations.get( n ) ) {
										continue;
									}

									return true;
								}
							}
						}
					}
				}
			}

			return false;
		}

	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
