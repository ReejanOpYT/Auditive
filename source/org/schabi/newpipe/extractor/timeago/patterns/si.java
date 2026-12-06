package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class si extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"තත්පර"};
    private static final String[] MINUTES = {"මිනිත්තු"};
    private static final String[] HOURS = {"පැය"};
    private static final String[] DAYS = {"දින"};
    private static final String[] WEEKS = {"සති"};
    private static final String[] MONTHS = {"මාස"};
    private static final String[] YEARS = {"වසර"};
    private static final si INSTANCE = new si();

    private si() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static si getInstance() {
        return INSTANCE;
    }
}
