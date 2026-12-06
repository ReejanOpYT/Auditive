package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class lv extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"sekundes", "sekundēm"};
    private static final String[] MINUTES = {"minūtes", "minūtēm", "minūtes"};
    private static final String[] HOURS = {"stundas", "stundām"};
    private static final String[] DAYS = {"dienas", "dienām"};
    private static final String[] WEEKS = {"nedēļas", "nedēļām"};
    private static final String[] MONTHS = {"mēneša", "mēnešiem"};
    private static final String[] YEARS = {"gada", "gadiem"};
    private static final lv INSTANCE = new lv();

    private lv() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static lv getInstance() {
        return INSTANCE;
    }
}
