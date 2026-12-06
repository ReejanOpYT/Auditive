package org.schabi.newpipe.extractor.stream;

import defpackage.oj5;
import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.InfoItem;
import org.schabi.newpipe.extractor.localization.DateWrapper;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class StreamInfoItem extends InfoItem {
    private ContentAvailability contentAvailability;
    private long duration;
    private String shortDescription;
    private boolean shortFormContent;
    private final StreamType streamType;
    private String textualUploadDate;
    private DateWrapper uploadDate;
    private List<Image> uploaderAvatars;
    private String uploaderName;
    private String uploaderUrl;
    private boolean uploaderVerified;
    private long viewCount;

    public StreamInfoItem(int i, String str, String str2, StreamType streamType) {
        super(InfoItem.InfoType.STREAM, i, str, str2);
        this.viewCount = -1L;
        this.duration = -1L;
        this.uploaderUrl = null;
        this.uploaderAvatars = Collections.EMPTY_LIST;
        this.uploaderVerified = false;
        this.shortFormContent = false;
        this.contentAvailability = ContentAvailability.AVAILABLE;
        this.streamType = streamType;
    }

    public ContentAvailability getContentAvailability() {
        return this.contentAvailability;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getShortDescription() {
        return this.shortDescription;
    }

    public StreamType getStreamType() {
        return this.streamType;
    }

    public String getTextualUploadDate() {
        return this.textualUploadDate;
    }

    public DateWrapper getUploadDate() {
        return this.uploadDate;
    }

    public List<Image> getUploaderAvatars() {
        return this.uploaderAvatars;
    }

    public String getUploaderName() {
        return this.uploaderName;
    }

    public String getUploaderUrl() {
        return this.uploaderUrl;
    }

    public long getViewCount() {
        return this.viewCount;
    }

    public boolean isShortFormContent() {
        return this.shortFormContent;
    }

    public boolean isUploaderVerified() {
        return this.uploaderVerified;
    }

    public void setContentAvailability(ContentAvailability contentAvailability) {
        this.contentAvailability = contentAvailability;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setShortDescription(String str) {
        this.shortDescription = str;
    }

    public void setShortFormContent(boolean z) {
        this.shortFormContent = z;
    }

    public void setTextualUploadDate(String str) {
        this.textualUploadDate = str;
    }

    public void setUploadDate(DateWrapper dateWrapper) {
        this.uploadDate = dateWrapper;
    }

    public void setUploaderAvatars(List<Image> list) {
        this.uploaderAvatars = list;
    }

    public void setUploaderName(String str) {
        this.uploaderName = str;
    }

    public void setUploaderUrl(String str) {
        this.uploaderUrl = str;
    }

    public void setUploaderVerified(boolean z) {
        this.uploaderVerified = z;
    }

    public void setViewCount(long j) {
        this.viewCount = j;
    }

    @Override // org.schabi.newpipe.extractor.InfoItem
    public String toString() {
        StreamType streamType = this.streamType;
        String str = this.uploaderName;
        String str2 = this.textualUploadDate;
        long j = this.viewCount;
        long j2 = this.duration;
        String str3 = this.uploaderUrl;
        InfoItem.InfoType infoType = getInfoType();
        int serviceId = getServiceId();
        String url = getUrl();
        String name = getName();
        List<Image> thumbnails = getThumbnails();
        boolean zIsUploaderVerified = isUploaderVerified();
        StringBuilder sb = new StringBuilder("StreamInfoItem{streamType=");
        sb.append(streamType);
        sb.append(", uploaderName='");
        sb.append(str);
        sb.append("', textualUploadDate='");
        sb.append(str2);
        sb.append("', viewCount=");
        sb.append(j);
        oj5.A(sb, ", duration=", j2, ", uploaderUrl='");
        sb.append(str3);
        sb.append("', infoType=");
        sb.append(infoType);
        sb.append(", serviceId=");
        sb.append(serviceId);
        sb.append(", url='");
        sb.append(url);
        sb.append("', name='");
        sb.append(name);
        sb.append("', thumbnails='");
        sb.append(thumbnails);
        sb.append("', uploaderVerified='");
        return oj5.m("'}", zIsUploaderVerified, sb);
    }
}
