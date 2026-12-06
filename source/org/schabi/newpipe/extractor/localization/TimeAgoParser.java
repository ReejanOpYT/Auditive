package org.schabi.newpipe.extractor.localization;

import defpackage.f34;
import defpackage.g21;
import defpackage.gn4;
import defpackage.m97;
import defpackage.oj5;
import defpackage.qs3;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.timeago.PatternsHolder;
import org.schabi.newpipe.extractor.utils.Parser;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class TimeAgoParser {
    private final LocalDateTime now;
    private final PatternsHolder patternsHolder;

    public TimeAgoParser(PatternsHolder patternsHolder, LocalDateTime localDateTime) {
        this.patternsHolder = patternsHolder;
        this.now = localDateTime;
    }

    private DateWrapper getResultFor(int i, ChronoUnit chronoUnit) {
        ChronoUnit chronoUnit2 = ChronoUnit.YEARS;
        LocalDateTime localDateTime = this.now;
        LocalDateTime localDateTimeMinusDays = chronoUnit == chronoUnit2 ? localDateTime.minusYears(i).minusDays(1L) : localDateTime.minus(i, (TemporalUnit) chronoUnit);
        boolean zIsDateBased = chronoUnit.isDateBased();
        if (zIsDateBased) {
            localDateTimeMinusDays = localDateTimeMinusDays.truncatedTo(ChronoUnit.DAYS);
        }
        return new DateWrapper(localDateTimeMinusDays, zIsDateBased);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$parseChronoUnit$1(String str, Map.Entry entry) {
        return ((Collection) entry.getValue()).stream().anyMatch(new m97(this, str, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ParsingException lambda$parseChronoUnit$2(String str) {
        return new ParsingException(gn4.p("Unable to parse the date: ", str));
    }

    private ChronoUnit parseChronoUnit(String str) {
        return (ChronoUnit) this.patternsHolder.asMap().entrySet().stream().filter(new m97(this, str, (byte) 1)).map(new f34((byte) 20)).findFirst().orElseThrow(new qs3(str, (byte) 5));
    }

    private int parseTimeAgoAmount(String str) {
        try {
            return Integer.parseInt(str.replaceAll("\\D+", VideoStream.RESOLUTION_UNKNOWN));
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: textualDateMatches, reason: merged with bridge method [inline-methods] */
    public boolean lambda$parseChronoUnit$0(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (this.patternsHolder.wordSeparator().isEmpty()) {
            return str.toLowerCase().contains(str2.toLowerCase());
        }
        String strQuote = Pattern.quote(str2.toLowerCase());
        String strQuote2 = this.patternsHolder.wordSeparator().equals(Stream.ID_UNKNOWN) ? "[ \\t\\xA0\\u1680\\u180e\\u2000-\\u200a\\u202f\\u205f\\u3000\\d]" : Pattern.quote(this.patternsHolder.wordSeparator());
        return Parser.isMatch(oj5.o(g21.u("(^|", strQuote2, ")", strQuote, "($|"), strQuote2, ")"), str.toLowerCase());
    }

    public DateWrapper parse(String str) {
        for (Map.Entry<ChronoUnit, Map<String, Integer>> entry : this.patternsHolder.specialCases().entrySet()) {
            ChronoUnit key = entry.getKey();
            for (Map.Entry<String, Integer> entry2 : entry.getValue().entrySet()) {
                String key2 = entry2.getKey();
                int iIntValue = entry2.getValue().intValue();
                if (lambda$parseChronoUnit$0(str, key2)) {
                    return getResultFor(iIntValue, key);
                }
            }
        }
        return getResultFor(parseTimeAgoAmount(str), parseChronoUnit(str));
    }
}
