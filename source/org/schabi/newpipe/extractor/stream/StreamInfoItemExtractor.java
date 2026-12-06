package org.schabi.newpipe.extractor.stream;

import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.InfoItemExtractor;
import org.schabi.newpipe.extractor.localization.DateWrapper;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public interface StreamInfoItemExtractor extends InfoItemExtractor {
    default ContentAvailability getContentAvailability() {
        return ContentAvailability.UNKNOWN;
    }

    long getDuration();

    default String getShortDescription() {
        return null;
    }

    StreamType getStreamType();

    String getTextualUploadDate();

    DateWrapper getUploadDate();

    default List<Image> getUploaderAvatars() {
        return Collections.EMPTY_LIST;
    }

    String getUploaderName();

    String getUploaderUrl();

    long getViewCount();

    boolean isAd();

    default boolean isShortFormContent() {
        return false;
    }

    boolean isUploaderVerified();
}
