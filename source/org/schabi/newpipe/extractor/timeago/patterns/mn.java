package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class mn extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"секундын"};
    private static final String[] MINUTES = {"минутын"};
    private static final String[] HOURS = {"цагийн"};
    private static final String[] DAYS = {"өдрийн"};
    private static final String[] WEEKS = {"долоо", "хоногийн"};
    private static final String[] MONTHS = {"сарын"};
    private static final String[] YEARS = {"жилийн"};
    private static final mn INSTANCE = new mn();

    private mn() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static mn getInstance() {
        return INSTANCE;
    }
}
