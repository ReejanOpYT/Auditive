package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class ne extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"सेकेन्ड"};
    private static final String[] MINUTES = {"मिनेट"};
    private static final String[] HOURS = {"घन्टा"};
    private static final String[] DAYS = {"दिन"};
    private static final String[] WEEKS = {"हप्ता"};
    private static final String[] MONTHS = {"महिना"};
    private static final String[] YEARS = {"वर्ष"};
    private static final ne INSTANCE = new ne();

    private ne() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static ne getInstance() {
        return INSTANCE;
    }
}
