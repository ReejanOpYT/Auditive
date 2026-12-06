package org.schabi.newpipe.extractor.comments;

import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.InfoItemExtractor;
import org.schabi.newpipe.extractor.Page;
import org.schabi.newpipe.extractor.localization.DateWrapper;
import org.schabi.newpipe.extractor.stream.Description;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public interface CommentsInfoItemExtractor extends InfoItemExtractor {
    default String getCommentId() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    default Description getCommentText() {
        return Description.EMPTY_DESCRIPTION;
    }

    default int getLikeCount() {
        return -1;
    }

    default Page getReplies() {
        return null;
    }

    default int getReplyCount() {
        return -1;
    }

    default int getStreamPosition() {
        return -1;
    }

    default String getTextualLikeCount() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    default String getTextualUploadDate() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    default DateWrapper getUploadDate() {
        return null;
    }

    default List<Image> getUploaderAvatars() {
        return Collections.EMPTY_LIST;
    }

    default String getUploaderName() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    default String getUploaderUrl() {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    default boolean hasCreatorReply() {
        return false;
    }

    default boolean isChannelOwner() {
        return false;
    }

    default boolean isEdited() {
        return false;
    }

    default boolean isHeartedByUploader() {
        return false;
    }

    default boolean isPinned() {
        return false;
    }

    default boolean isUploaderVerified() {
        return false;
    }
}
