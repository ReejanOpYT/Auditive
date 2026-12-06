package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class ml extends PatternsHolder {
    private static final String WORD_SEPARATOR = "";
    private static final String[] SECONDS = {"സെക്കന്റ്", "സെക്കൻഡ്"};
    private static final String[] MINUTES = {"മിനിറ്റ്"};
    private static final String[] HOURS = {"മണിക്കൂർ"};
    private static final String[] DAYS = {"ദിവസം"};
    private static final String[] WEEKS = {"ആഴ്ച", "ആഴ്\u200cച"};
    private static final String[] MONTHS = {"മാസം"};
    private static final String[] YEARS = {"വർഷം"};
    private static final ml INSTANCE = new ml();

    private ml() {
        super("", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static ml getInstance() {
        return INSTANCE;
    }
}
