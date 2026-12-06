package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class hi extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"सेकंड"};
    private static final String[] MINUTES = {"मिनट"};
    private static final String[] HOURS = {"घंटा", "घंटे"};
    private static final String[] DAYS = {"दिन"};
    private static final String[] WEEKS = {"सप्ताह", "हफ़्ते"};
    private static final String[] MONTHS = {"महीना", "महीने"};
    private static final String[] YEARS = {"वर्ष"};
    private static final hi INSTANCE = new hi();

    private hi() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static hi getInstance() {
        return INSTANCE;
    }
}
