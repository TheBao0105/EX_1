package util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public final class CurrencyFormatter {
	private static final DecimalFormat FORMATTER;

	static {
		DecimalFormatSymbols symbols = new DecimalFormatSymbols();
		symbols.setGroupingSeparator('.');
		FORMATTER = new DecimalFormat("#,##0", symbols);
	}

	private CurrencyFormatter() {
	}

	public static String format(double amount) {
		return FORMATTER.format(amount) + "đ";
	}
}
