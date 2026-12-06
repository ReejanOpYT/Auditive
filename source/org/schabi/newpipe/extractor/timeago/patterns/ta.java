package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class ta extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"வினாடி", "வினாடிகளுக்கு"};
    private static final String[] MINUTES = {"நிமிடங்கள்", "நிமிடம்"};
    private static final String[] HOURS = {"மணிநேரத்திற்கு"};
    private static final String[] DAYS = {"நாட்களுக்கு", "நாளுக்கு"};
    private static final String[] WEEKS = {"வாரங்களுக்கு", "வாரம்"};
    private static final String[] MONTHS = {"மாதங்கள்", "மாதம்"};
    private static final String[] YEARS = {"ஆண்டு", "ஆண்டுகளுக்கு"};
    private static final ta INSTANCE = new ta();

    private ta() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static ta getInstance() {
        return INSTANCE;
    }
}
