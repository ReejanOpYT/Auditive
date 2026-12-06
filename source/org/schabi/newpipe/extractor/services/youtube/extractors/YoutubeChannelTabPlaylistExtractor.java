package org.schabi.newpipe.extractor.services.youtube.extractors;

import defpackage.ed0;
import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.ListExtractor;
import org.schabi.newpipe.extractor.Page;
import org.schabi.newpipe.extractor.StreamingService;
import org.schabi.newpipe.extractor.channel.tabs.ChannelTabExtractor;
import org.schabi.newpipe.extractor.channel.tabs.ChannelTabs;
import org.schabi.newpipe.extractor.downloader.Downloader;
import org.schabi.newpipe.extractor.exceptions.ContentNotAvailableException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.linkhandler.ListLinkHandler;
import org.schabi.newpipe.extractor.playlist.PlaylistExtractor;
import org.schabi.newpipe.extractor.services.youtube.linkHandler.YoutubePlaylistLinkHandlerFactory;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class YoutubeChannelTabPlaylistExtractor extends ChannelTabExtractor {
    private boolean playlistExisting;
    private final PlaylistExtractor playlistExtractorInstance;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class SystemPlaylistUrlCreationException extends RuntimeException {
        public SystemPlaylistUrlCreationException(String str, Throwable th) {
            super(str, th);
        }
    }

    public YoutubeChannelTabPlaylistExtractor(StreamingService streamingService, ListLinkHandler listLinkHandler) {
        super(streamingService, listLinkHandler);
        this.playlistExtractorInstance = new YoutubePlaylistExtractor(streamingService, getPlaylistLinkHandler(listLinkHandler));
    }

    private ListLinkHandler getPlaylistLinkHandler(ListLinkHandler listLinkHandler) {
        String strConcat;
        List<String> contentFilters = listLinkHandler.getContentFilters();
        if (contentFilters.isEmpty()) {
            ed0.j("A content filter is required");
            return null;
        }
        String id = listLinkHandler.getId();
        if (Utils.isNullOrEmpty(id) || !id.startsWith("UC")) {
            ed0.j("Invalid channel ID");
            return null;
        }
        byte b = 2;
        String strSubstring = id.substring(2);
        String str = contentFilters.get(0);
        str.getClass();
        switch (str.hashCode()) {
            case -903148681:
                b = !str.equals(ChannelTabs.SHORTS) ? (byte) -1 : (byte) 0;
                break;
            case -816678056:
                b = !str.equals("videos") ? (byte) -1 : (byte) 1;
                break;
            case -439267705:
                if (!str.equals(ChannelTabs.LIVESTREAMS)) {
                    b = -1;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                strConcat = "UUSH".concat(strSubstring);
                break;
            case 1:
                strConcat = "UULF".concat(strSubstring);
                break;
            case 2:
                strConcat = "UULV".concat(strSubstring);
                break;
            default:
                ed0.j("Only Videos, Shorts and Livestreams tabs can extracted as playlists");
                return null;
        }
        String str2 = strConcat;
        try {
            String url = YoutubePlaylistLinkHandlerFactory.getInstance().getUrl(str2);
            return new ListLinkHandler(url, url, str2, Collections.EMPTY_LIST, VideoStream.RESOLUTION_UNKNOWN);
        } catch (ParsingException e) {
            throw new SystemPlaylistUrlCreationException("Could not create a YouTube playlist from a valid playlist ID", e);
        }
    }

    @Override // org.schabi.newpipe.extractor.ListExtractor
    public ListExtractor.InfoItemsPage getInitialPage() {
        return !this.playlistExisting ? ListExtractor.InfoItemsPage.emptyPage() : this.playlistExtractorInstance.getInitialPage();
    }

    @Override // org.schabi.newpipe.extractor.ListExtractor
    public ListExtractor.InfoItemsPage getPage(Page page) {
        return !this.playlistExisting ? ListExtractor.InfoItemsPage.emptyPage() : this.playlistExtractorInstance.getPage(page);
    }

    @Override // org.schabi.newpipe.extractor.Extractor
    public void onFetchPage(Downloader downloader) {
        try {
            this.playlistExtractorInstance.onFetchPage(downloader);
            if (this.playlistExisting) {
                return;
            }
            this.playlistExisting = true;
        } catch (ContentNotAvailableException unused) {
        }
    }
}
