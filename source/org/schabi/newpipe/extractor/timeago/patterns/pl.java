package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class pl extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"sekund", "sekundy", "sekundę"};
    private static final String[] MINUTES = {"minut", "minuty", "minutę"};
    private static final String[] HOURS = {"godzin", "godziny", "godzinę"};
    private static final String[] DAYS = {"dni", "dzień"};
    private static final String[] WEEKS = {"tydzień", "tygodnie"};
    private static final String[] MONTHS = {"miesiąc", "miesiące", "miesięcy"};
    private static final String[] YEARS = {"lat", "lata", "rok"};
    private static final pl INSTANCE = new pl();

    private pl() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static pl getInstance() {
        return INSTANCE;
    }
}
