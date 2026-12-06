package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class nl extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"seconde", "seconden"};
    private static final String[] MINUTES = {"minuten", "minuut"};
    private static final String[] HOURS = {"uur"};
    private static final String[] DAYS = {"dag", "dagen"};
    private static final String[] WEEKS = {"week", "weken"};
    private static final String[] MONTHS = {"maand", "maanden"};
    private static final String[] YEARS = {"jaar"};
    private static final nl INSTANCE = new nl();

    private nl() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static nl getInstance() {
        return INSTANCE;
    }
}
