package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class gu extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"સેકંડ"};
    private static final String[] MINUTES = {"મિનિટ"};
    private static final String[] HOURS = {"કલાક"};
    private static final String[] DAYS = {"દિવસ"};
    private static final String[] WEEKS = {"અઠવાડિયા"};
    private static final String[] MONTHS = {"મહિના"};
    private static final String[] YEARS = {"વર્ષ"};
    private static final gu INSTANCE = new gu();

    private gu() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static gu getInstance() {
        return INSTANCE;
    }
}
