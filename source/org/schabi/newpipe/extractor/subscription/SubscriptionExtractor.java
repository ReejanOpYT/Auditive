package org.schabi.newpipe.extractor.subscription;

import defpackage.g21;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.StreamingService;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SubscriptionExtractor {
    protected final StreamingService service;
    private final List<ContentSource> supportedSources;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public enum ContentSource {
        CHANNEL_URL,
        INPUT_STREAM
    }

    public SubscriptionExtractor(StreamingService streamingService, List<ContentSource> list) {
        this.service = streamingService;
        this.supportedSources = Collections.unmodifiableList(list);
    }

    public List<SubscriptionItem> fromChannelUrl(String str) {
        throw new UnsupportedOperationException(g21.o("Service ", this.service.getServiceInfo().getName(), " doesn't support extracting from a channel url"));
    }

    public List<SubscriptionItem> fromInputStream(InputStream inputStream) {
        throw new UnsupportedOperationException(g21.o("Service ", this.service.getServiceInfo().getName(), " doesn't support extracting from an InputStream"));
    }

    public abstract String getRelatedUrl();

    public List<ContentSource> getSupportedSources() {
        return this.supportedSources;
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class InvalidSourceException extends ParsingException {
        public InvalidSourceException(String str, Throwable th) {
            super("Not a valid source".concat(str == null ? VideoStream.RESOLUTION_UNKNOWN : g21.o(" (", str, ")")), th);
        }

        public InvalidSourceException(String str) {
            this(str, null);
        }

        public InvalidSourceException(Throwable th) {
            this(null, th);
        }

        public InvalidSourceException() {
            this(null, null);
        }
    }

    public List<SubscriptionItem> fromInputStream(InputStream inputStream, String str) {
        throw new UnsupportedOperationException(g21.o("Service ", this.service.getServiceInfo().getName(), " doesn't support extracting from an InputStream"));
    }
}
