package com.kempf.uva162;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		Deck deck = new Deck();

		while ( ( input = Main.readln( 255 ) ) != null ) {
			input = input.trim();

			if ( input.startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );
			while ( data.hasMoreTokens() ) {
				String cardToken = data.nextToken();
				deck.addCard( CardFactory.getCard( "" + cardToken.charAt( 1 ) + cardToken.charAt( 0 ) ) );
			}

			if ( deck.fullDeck() ) {
				playBeggar( deck );
				deck.clear();
			}
		}
	}

	private void playBeggar( Deck deck ) {
		PlayerManager manager = new PlayerManager();
		deal( deck, manager.getPlayer( PlayerId.One ), manager.getPlayer( PlayerId.Two ) );

		GameState state = GameState.Start;
		while ( state != GameState.GameOver ) {
			state = manager.playRound();
		}

		Player winner = manager.getWinner();
		System.out.println( String.format( "%s%3d", winner.playerId.getPlayerName(), winner.getCardsInHand() ) );
		//		System.out.println( winner.playerId.getPlayerName() + " " + winner.getCardsInHand() );
	}

	private void deal( Deck deck, Player one, Player two ) {
		for ( int i = 0, limit = deck.cards.size(); i < limit; i += 2 ) {
			two.addCard( deck.cards.get( i ) );
			one.addCard( deck.cards.get( i + 1 ) );
		}
	}

	private static enum PlayerId {
		One( 0, "1" ), Two( 1, "2" ), Unset( 2, "3" );

		private int idx;
		private String playerName;

		public int getIdx() {
			return idx;
		}

		public String getPlayerName() {
			return playerName;
		}

		public PlayerId nextPlayer() {
			if ( idx == 1 ) {
				return One;
			} else {
				return Two;
			}
		}

		private PlayerId( int idx, String playerName ) {
			this.idx = idx;
			this.playerName = playerName;
		}
	}

	private static enum GameState {
		Start, PlayedSingle, PlayedFace, RoundOver, GameOver
	}

	private static class PlayerManager {
		private Stack<Card> playedCards = new Stack<Card>();
		private Player[] players = new Player[ 2 ];
		private PlayerId lastToPlayFaceCard = PlayerId.Unset;
		private Player activePlayer;
		private Player winner = null;

		public PlayerManager() {
			players[0] = new Player( PlayerId.One );
			players[1] = new Player( PlayerId.Two );
			activePlayer = players[1];
		}

		public Player getWinner() {
			return winner;
		}

		public GameState playRound() {
			if ( !activePlayer.canPlay() ) {
				winner = getNextPlayer();
				return GameState.GameOver;
			}

			if ( lastToPlayFaceCard != PlayerId.Unset ) {
				Card top = playedCards.peek();
				int cardsToPlay = Card.getNumberCoverCards( top );
				int played = 0;

				while ( played < cardsToPlay && activePlayer.canPlay() ) {
					++played;
					Card nextPlay = activePlayer.play();
					playedCards.push( nextPlay );

					if ( nextPlay.isFaceCard() ) {
						lastToPlayFaceCard = activePlayer.playerId;
						activePlayer = getNextPlayer();
						return GameState.PlayedFace;
					}
				}

				if ( played == cardsToPlay ) {
					activePlayer = getNextPlayer();
					endRoundResetForNext();
					return GameState.RoundOver;
				} else {
					winner = getNextPlayer();
					return GameState.GameOver;
				}
			} else {
				Card nextPlay = activePlayer.play();

				if ( nextPlay.isFaceCard() ) {
					lastToPlayFaceCard = activePlayer.playerId;
				}

				activePlayer = getNextPlayer();
				playedCards.push( nextPlay );
			}

			return GameState.PlayedSingle;
		}

		private void endRoundResetForNext() {
			lastToPlayFaceCard = PlayerId.Unset;

			for ( Card rc : playedCards ) {
				activePlayer.addCard( 0, rc );
			}

			playedCards.clear();
		}

		private Player getNextPlayer() {
			return getPlayer( activePlayer.playerId.nextPlayer() );
		}

		private Player getPlayer( PlayerId id ) {
			return players[id.getIdx()];
		}
	}

	private static class Player {
		private Stack<Card> cards = new Stack<Card>();
		private PlayerId playerId;

		public Player( PlayerId playerId ) {
			this.playerId = playerId;
		}

		public void addCard( Card card ) {
			cards.push( card );
		}

		public void addCard( int idx, Card card ) {
			cards.add( idx, card );
		}

		public boolean canPlay() {
			return !cards.isEmpty();
		}

		public Card play() {
			return cards.pop();
		}

		public int getCardsInHand() {
			return cards.size();
		}

		public String toString() {
			StringBuilder buffer = new StringBuilder( 32 );

			for ( int i = 0; i < cards.size(); ++i ) {
				buffer.append( cards.get( i ).getCard() ).append( " " );
			}

			return buffer.toString();
		}
	}

	private static class Deck {
		private static final int DEFAULT_DECK_SIZE = 52;

		private List<Card> cards = new ArrayList<Card>();
		private int deckSize;

		public Deck() {
			this( DEFAULT_DECK_SIZE );
		}

		public Deck( int deckSize ) {
			this.deckSize = deckSize;
		}

		public void clear() {
			cards.clear();
		}

		public void addCard( Card card ) {
			cards.add( card );
		}

		public boolean fullDeck() {
			return cards.size() == deckSize;
		}

	}

	private static class CardFactory {
		private static Map<String, Card> cardMap = new HashMap<String, Card>();

		static {
			String deckIds = "AC 2C 3C 4C 5C 6C 7C 8C 9C TC JC QC KC AD 2D 3D 4D 5D 6D 7D 8D TD 9D JD QD KD"
					+ " AH 2H 3H 4H 5H 6H 7H 8H 9H KH 6S QH TH AS 2S 3S 4S 5S JH 7S 8S 9S TS JS QS KS";
			StringTokenizer tokenizer = new StringTokenizer( deckIds );

			while ( tokenizer.hasMoreTokens() ) {
				String cardIdentifier = tokenizer.nextToken();
				cardMap.put( cardIdentifier, new Card( cardIdentifier ) );
			}
		}

		public static Card getCard( String cardIdentifier ) {
			return cardMap.get( cardIdentifier );
		}
	}

	private static class Card {
		private Suit suit;
		private Rank rank;
		private String card;

		public Card( String card ) {
			this.card = card;
			rank = Rank.fromChar( card.charAt( 0 ) );
			suit = Suit.fromChar( card.charAt( 1 ) );
		}

		public boolean isFaceCard() {
			return rank == Rank.Jack || rank == Rank.Queen || rank == Rank.King || rank == Rank.Ace;
		}

		public static int getNumberCoverCards( Card top ) {
			switch ( top.rank ) {
				case Jack :
					return 1;
				case Queen :
					return 2;
				case King :
					return 3;
				default:
					return 4;
			}
		}

		public String getCard() {
			return card;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( rank == null ) ? 0 : rank.hashCode() );
			result = prime * result + ( ( suit == null ) ? 0 : suit.hashCode() );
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
			Card other = (Card) obj;
			if ( rank != other.rank )
				return false;
			if ( suit != other.suit )
				return false;
			return true;
		}

	}

	private static enum Suit {
		Clubs, Diamonds, Hearts, Spades;

		public static Suit fromChar( char suite ) {
			switch ( suite ) {
				case 'C' :
					return Clubs;
				case 'D' :
					return Diamonds;
				case 'H' :
					return Hearts;
				default:
					return Spades;
			}
		}

	}

	private static enum Rank {
		Two( 2 ), Three( 3 ), Four( 4 ), Five( 5 ), Six( 6 ), Seven( 7 ), Eight( 8 ), Nine( 9 ), Ten( 10 ), Jack( 11 ), Queen( 12 ), King( 13 ), Ace(
				14 );

		private int value;

		public static Rank fromChar( char rank ) {
			switch ( rank ) {
				case '2' :
					return Two;
				case '3' :
					return Three;
				case '4' :
					return Four;
				case '5' :
					return Five;
				case '6' :
					return Six;
				case '7' :
					return Seven;
				case '8' :
					return Eight;
				case '9' :
					return Nine;
				case 'T' :
					return Ten;
				case 'J' :
					return Jack;
				case 'Q' :
					return Queen;
				case 'K' :
					return King;
				default:
					return Ace;
			}
		}

		public int getValue() {
			return value;
		}

		private Rank( int value ) {
			this.value = value;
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
