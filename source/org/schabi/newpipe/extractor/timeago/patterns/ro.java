package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class ro extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"secunde", "secundă"};
    private static final String[] MINUTES = {"minut", "minute"};
    private static final String[] HOURS = {"ore", "oră"};
    private static final String[] DAYS = {"zi", "zile"};
    private static final String[] WEEKS = {"săptămâni", "săptămână"};
    private static final String[] MONTHS = {"luni", "lună"};
    private static final String[] YEARS = {"an", "ani"};
    private static final ro INSTANCE = new ro();

    private ro() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static ro getInstance() {
        return INSTANCE;
    }
}
