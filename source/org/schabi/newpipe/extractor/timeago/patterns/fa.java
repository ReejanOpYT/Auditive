package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class fa extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"ثانیه"};
    private static final String[] MINUTES = {"دقیقه"};
    private static final String[] HOURS = {"ساعت"};
    private static final String[] DAYS = {"روز"};
    private static final String[] WEEKS = {"هفته"};
    private static final String[] MONTHS = {"ماه"};
    private static final String[] YEARS = {"سال"};
    private static final fa INSTANCE = new fa();

    private fa() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static fa getInstance() {
        return INSTANCE;
    }
}
