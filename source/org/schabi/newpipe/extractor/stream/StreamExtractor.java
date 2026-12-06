package org.schabi.newpipe.extractor.stream;

import defpackage.gc2;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.schabi.newpipe.extractor.Extractor;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.InfoItem;
import org.schabi.newpipe.extractor.InfoItemExtractor;
import org.schabi.newpipe.extractor.InfoItemsCollector;
import org.schabi.newpipe.extractor.MediaFormat;
import org.schabi.newpipe.extractor.MetaInfo;
import org.schabi.newpipe.extractor.StreamingService;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.linkhandler.LinkHandler;
import org.schabi.newpipe.extractor.localization.DateWrapper;
import org.schabi.newpipe.extractor.utils.Parser;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class StreamExtractor extends Extractor {
    public static final int NO_AGE_LIMIT = 0;
    public static final long UNKNOWN_SUBSCRIBER_COUNT = -1;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public enum Privacy {
        PUBLIC,
        UNLISTED,
        PRIVATE,
        INTERNAL,
        OTHER
    }

    public StreamExtractor(StreamingService streamingService, LinkHandler linkHandler) {
        super(streamingService, linkHandler);
    }

    public int getAgeLimit() {
        return 0;
    }

    public abstract List<AudioStream> getAudioStreams();

    public String getCategory() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    public ContentAvailability getContentAvailability() {
        return ContentAvailability.UNKNOWN;
    }

    public String getDashMpdUrl() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    public Description getDescription() {
        return Description.EMPTY_DESCRIPTION;
    }

    public long getDislikeCount() {
        return -1L;
    }

    public String getErrorMessage() {
        return null;
    }

    public List<Frameset> getFrames() {
        return Collections.EMPTY_LIST;
    }

    public String getHlsUrl() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    public String getHost() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    public Locale getLanguageInfo() {
        return null;
    }

    public long getLength() {
        return 0L;
    }

    public String getLicence() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    public long getLikeCount() {
        return -1L;
    }

    public List<MetaInfo> getMetaInfo() {
        return Collections.EMPTY_LIST;
    }

    public Privacy getPrivacy() {
        return Privacy.PUBLIC;
    }

    public InfoItemsCollector<? extends InfoItem, ? extends InfoItemExtractor> getRelatedItems() {
        return null;
    }

    @Deprecated
    public StreamInfoItemsCollector getRelatedStreams() {
        InfoItemsCollector<? extends InfoItem, ? extends InfoItemExtractor> relatedItems = getRelatedItems();
        if (relatedItems instanceof StreamInfoItemsCollector) {
            return (StreamInfoItemsCollector) relatedItems;
        }
        return null;
    }

    public List<StreamSegment> getStreamSegments() {
        return Collections.EMPTY_LIST;
    }

    public abstract StreamType getStreamType();

    public List<Image> getSubChannelAvatars() {
        return Collections.EMPTY_LIST;
    }

    public String getSubChannelName() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    public String getSubChannelUrl() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    public List<SubtitlesStream> getSubtitles(MediaFormat mediaFormat) {
        return Collections.EMPTY_LIST;
    }

    public List<SubtitlesStream> getSubtitlesDefault() {
        return Collections.EMPTY_LIST;
    }

    public String getSupportInfo() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    public List<String> getTags() {
        return Collections.EMPTY_LIST;
    }

    public String getTextualUploadDate() {
        return null;
    }

    public abstract List<Image> getThumbnails();

    public long getTimeStamp() {
        return 0L;
    }

    public long getTimestampSeconds(String str) {
        String strMatchGroup1;
        String strMatchGroup2;
        String strMatchGroup3 = VideoStream.RESOLUTION_UNKNOWN;
        try {
            String strMatchGroup4 = Parser.matchGroup1(str, getOriginalUrl());
            if (!strMatchGroup4.isEmpty()) {
                try {
                    strMatchGroup1 = Parser.matchGroup1("(\\d+)s", strMatchGroup4);
                    try {
                        strMatchGroup2 = Parser.matchGroup1("(\\d+)m", strMatchGroup4);
                        try {
                            strMatchGroup3 = Parser.matchGroup1("(\\d+)h", strMatchGroup4);
                        } catch (Exception unused) {
                            try {
                                if (strMatchGroup1.isEmpty() && strMatchGroup2.isEmpty()) {
                                    strMatchGroup1 = Parser.matchGroup1("t=(\\d+)", strMatchGroup4);
                                }
                            } catch (ParsingException e) {
                                gc2.l("Could not get timestamp.", e);
                            }
                        }
                    } catch (Exception unused2) {
                        strMatchGroup2 = VideoStream.RESOLUTION_UNKNOWN;
                    }
                } catch (Exception unused3) {
                    strMatchGroup1 = VideoStream.RESOLUTION_UNKNOWN;
                    strMatchGroup2 = strMatchGroup1;
                }
                int i = 0;
                int i2 = strMatchGroup1.isEmpty() ? 0 : Integer.parseInt(strMatchGroup1);
                int i3 = strMatchGroup2.isEmpty() ? 0 : Integer.parseInt(strMatchGroup2);
                if (!strMatchGroup3.isEmpty()) {
                    i = Integer.parseInt(strMatchGroup3);
                }
                return (((long) i) * 3600) + (((long) i3) * 60) + ((long) i2);
            }
            return 0L;
        } catch (Parser.RegexException unused4) {
            return -2L;
        }
    }

    public DateWrapper getUploadDate() {
        return null;
    }

    public List<Image> getUploaderAvatars() {
        return Collections.EMPTY_LIST;
    }

    public abstract String getUploaderName();

    public long getUploaderSubscriberCount() {
        return -1L;
    }

    public abstract String getUploaderUrl();

    public abstract List<VideoStream> getVideoOnlyStreams();

    public abstract List<VideoStream> getVideoStreams();

    public long getViewCount() {
        return -1L;
    }

    public boolean isShortFormContent() {
        return false;
    }

    public boolean isUploaderVerified() {
        return false;
    }
}
