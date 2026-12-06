package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class th extends PatternsHolder {
    private static final String WORD_SEPARATOR = "";
    private static final String[] SECONDS = {"วินาทีที่ผ่านมา"};
    private static final String[] MINUTES = {"นาทีที่ผ่านมา"};
    private static final String[] HOURS = {"ชั่วโมงที่ผ่านมา"};
    private static final String[] DAYS = {"วันที่ผ่านมา"};
    private static final String[] WEEKS = {"สัปดาห์ที่ผ่านมา"};
    private static final String[] MONTHS = {"เดือนที่ผ่านมา"};
    private static final String[] YEARS = {"ปีที่ผ่านมา"};
    private static final th INSTANCE = new th();

    private th() {
        super("", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static th getInstance() {
        return INSTANCE;
    }
}
