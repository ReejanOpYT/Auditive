package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class my extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"စက္ကန့်"};
    private static final String[] MINUTES = {"မိနစ်"};
    private static final String[] HOURS = {"နာရီ"};
    private static final String[] DAYS = {"ရက်"};
    private static final String[] WEEKS = {"ပတ်"};
    private static final String[] MONTHS = {"လ"};
    private static final String[] YEARS = {"နှစ်"};
    private static final my INSTANCE = new my();

    private my() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static my getInstance() {
        return INSTANCE;
    }
}
