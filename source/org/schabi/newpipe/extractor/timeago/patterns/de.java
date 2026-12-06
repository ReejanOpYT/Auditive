package org.schabi.newpipe.extractor.timeago.patterns;

import org.schabi.newpipe.extractor.timeago.PatternsHolder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class de extends PatternsHolder {
    private static final String WORD_SEPARATOR = " ";
    private static final String[] SECONDS = {"Sekunde", "Sekunden"};
    private static final String[] MINUTES = {"Minute", "Minuten"};
    private static final String[] HOURS = {"Stunde", "Stunden"};
    private static final String[] DAYS = {"Tag", "Tagen"};
    private static final String[] WEEKS = {"Woche", "Wochen"};
    private static final String[] MONTHS = {"Monat", "Monaten"};
    private static final String[] YEARS = {"Jahr", "Jahren"};
    private static final de INSTANCE = new de();

    private de() {
        super(" ", SECONDS, MINUTES, HOURS, DAYS, WEEKS, MONTHS, YEARS);
    }

    public static de getInstance() {
        return INSTANCE;
    }
}
