package org.schabi.newpipe.extractor.services.youtube.extractors;

import defpackage.f20;
import defpackage.g21;
import defpackage.gc2;
import defpackage.gn4;
import defpackage.hs6;
import defpackage.ph7;
import defpackage.td3;
import java.util.List;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.Page;
import org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.localization.DateWrapper;
import org.schabi.newpipe.extractor.localization.TimeAgoParser;
import org.schabi.newpipe.extractor.services.youtube.YoutubeDescriptionHelper;
import org.schabi.newpipe.extractor.services.youtube.YoutubeParsingHelper;
import org.schabi.newpipe.extractor.stream.Description;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
class YoutubeCommentsEUVMInfoItemExtractor implements CommentsInfoItemExtractor {
    private static final String AUTHOR = "author";
    private static final String PROPERTIES = "properties";
    private static final String PUBLISHED_TIME = "publishedTime";
    private final td3 commentEntityPayload;
    private final td3 commentRepliesRenderer;
    private final td3 commentViewModel;
    private final td3 engagementToolbarStateEntityPayload;
    private final TimeAgoParser timeAgoParser;
    private final String videoUrl;

    public YoutubeCommentsEUVMInfoItemExtractor(td3 td3Var, td3 td3Var2, td3 td3Var3, td3 td3Var4, String str, TimeAgoParser timeAgoParser) {
        this.commentViewModel = td3Var;
        this.commentRepliesRenderer = td3Var2;
        this.commentEntityPayload = td3Var3;
        this.engagementToolbarStateEntityPayload = td3Var4;
        this.videoUrl = str;
        this.timeAgoParser = timeAgoParser;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ td3 lambda$getReplies$0(td3 td3Var) {
        return td3Var.f("continuationItemRenderer", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$getReplies$1(td3 td3Var) {
        return g21.n(td3Var, "continuationEndpoint", "continuationCommand", "token", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ParsingException lambda$getReplies$2() {
        return new ParsingException("Could not get comment replies continuation");
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public String getCommentId() throws ParsingException {
        String strG = this.commentEntityPayload.e(PROPERTIES).g("commentId", null);
        if (!Utils.isNullOrEmpty(strG)) {
            return strG;
        }
        String strG2 = this.commentViewModel.g("commentId", null);
        if (!Utils.isNullOrEmpty(strG2)) {
            return strG2;
        }
        hs6.n("Could not get comment ID");
        return null;
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public Description getCommentText() {
        return new Description(YoutubeDescriptionHelper.attributedDescriptionToHtml(this.commentEntityPayload.e(PROPERTIES).e("content")), 1);
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public int getLikeCount() throws ParsingException {
        String textualLikeCount = getTextualLikeCount();
        try {
            if (Utils.isBlank(textualLikeCount)) {
                return 0;
            }
            return (int) Utils.mixedNumberWordToLong(textualLikeCount);
        } catch (Exception e) {
            gc2.l("Unexpected error while converting textual like count to like count", e);
            return 0;
        }
    }

    @Override // org.schabi.newpipe.extractor.InfoItemExtractor
    public String getName() {
        return getUploaderName();
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public Page getReplies() {
        if (Utils.isNullOrEmpty(this.commentRepliesRenderer)) {
            return null;
        }
        return new Page(this.videoUrl, (String) this.commentRepliesRenderer.a("contents").b().map(new b((byte) 0)).filter(new f20((byte) 18)).findFirst().map(new b((byte) 1)).orElseThrow(new c()));
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public int getReplyCount() {
        String strG = this.commentEntityPayload.e("toolbar").g("replyCount", null);
        if (Utils.isNullOrEmpty(strG)) {
            return 0;
        }
        return (int) Utils.mixedNumberWordToLong(strG);
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public String getTextualLikeCount() {
        return this.commentEntityPayload.e("toolbar").g("likeCountNotliked", null);
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public String getTextualUploadDate() {
        return this.commentEntityPayload.e(PROPERTIES).g(PUBLISHED_TIME, null);
    }

    @Override // org.schabi.newpipe.extractor.InfoItemExtractor
    public List<Image> getThumbnails() {
        return getUploaderAvatars();
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public DateWrapper getUploadDate() {
        String textualUploadDate = getTextualUploadDate();
        if (Utils.isNullOrEmpty(textualUploadDate)) {
            return null;
        }
        return this.timeAgoParser.parse(textualUploadDate);
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public List<Image> getUploaderAvatars() {
        return YoutubeParsingHelper.getImagesFromThumbnailsArray(this.commentEntityPayload.e("avatar").e("image").a("sources"));
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public String getUploaderName() {
        return this.commentEntityPayload.e(AUTHOR).g("displayName", null);
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public String getUploaderUrl() throws ParsingException {
        td3 td3VarE = this.commentEntityPayload.e(AUTHOR);
        String strG = td3VarE.g("channelId", null);
        if (Utils.isNullOrEmpty(strG)) {
            strG = td3VarE.e("channelCommand").e("innertubeCommand").e("browseEndpoint").g("browseId", null);
            if (Utils.isNullOrEmpty(strG)) {
                strG = ph7.d(td3VarE, "avatar", "endpoint", "innertubeCommand", "browseEndpoint").g("browseId", null);
                if (Utils.isNullOrEmpty(strG)) {
                    hs6.n("Could not get channel ID");
                    return null;
                }
            }
        }
        return gn4.p("https://www.youtube.com/channel/", strG);
    }

    @Override // org.schabi.newpipe.extractor.InfoItemExtractor
    public String getUrl() {
        return this.videoUrl;
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public boolean hasCreatorReply() {
        td3 td3Var = this.commentRepliesRenderer;
        return td3Var != null && td3Var.containsKey("viewRepliesCreatorThumbnail");
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public boolean isChannelOwner() {
        return this.commentEntityPayload.e(AUTHOR).b("isCreator");
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public boolean isEdited() throws ParsingException {
        try {
            td3 td3VarE = this.commentEntityPayload.e(PROPERTIES);
            if (td3VarE != null && td3VarE.containsKey(PUBLISHED_TIME)) {
                String strG = td3VarE.g(PUBLISHED_TIME, VideoStream.RESOLUTION_UNKNOWN);
                if (strG.contains("(") && strG.contains(")")) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            gc2.l("Could not check whether the comment is edited", e);
            return false;
        }
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public boolean isHeartedByUploader() {
        return "TOOLBAR_HEART_STATE_HEARTED".equals(this.engagementToolbarStateEntityPayload.g("heartState", null));
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public boolean isPinned() {
        return this.commentViewModel.containsKey("pinnedText");
    }

    @Override // org.schabi.newpipe.extractor.comments.CommentsInfoItemExtractor
    public boolean isUploaderVerified() {
        td3 td3VarE = this.commentEntityPayload.e(AUTHOR);
        return td3VarE.b("isVerified") || td3VarE.b("isArtist");
    }
}
