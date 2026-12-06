package org.schabi.newpipe.extractor.localization;

import java.time.LocalDateTime;
import org.schabi.newpipe.extractor.timeago.PatternsHolder;
import org.schabi.newpipe.extractor.timeago.PatternsManager;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class TimeAgoPatternsManager {
    private TimeAgoPatternsManager() {
    }

    private static PatternsHolder getPatternsFor(Localization localization) {
        return PatternsManager.getPatterns(localization.getLanguageCode(), localization.getCountryCode());
    }

    public static TimeAgoParser getTimeAgoParserFor(Localization localization, LocalDateTime localDateTime) {
        PatternsHolder patternsFor = getPatternsFor(localization);
        if (patternsFor == null) {
            return null;
        }
        return new TimeAgoParser(patternsFor, localDateTime);
    }

    public static TimeAgoParser getTimeAgoParserFor(Localization localization) {
        return getTimeAgoParserFor(localization, LocalDateTime.now());
    }
}
