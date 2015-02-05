package com.kempf.algo.geometry;

import java.util.Comparator;

public class DeltaThetaWithPivotPointComparator implements Comparator<Point> {
	private Point pivot;

	public DeltaThetaWithPivotPointComparator( Point pivot ) {
		this.pivot = pivot;
	}

	@Override
	public int compare( Point one, Point two ) {
		if ( one.equals( pivot ) ) {
			return -1;
		}

		if ( two.equals( pivot ) ) {
			return 1;
		}

		double deltaOne = one.getTheta() - pivot.getTheta();
		double deltaTwo = two.getTheta() - pivot.getTheta();

		return deltaOne < deltaTwo ? -1 : 1;
	}

}