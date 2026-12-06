package org.schabi.newpipe.extractor.services.youtube.linkHandler;

import defpackage.g21;
import defpackage.gn4;
import java.util.List;
import org.schabi.newpipe.extractor.linkhandler.SearchQueryHandlerFactory;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class YoutubeSearchQueryHandlerFactory extends SearchQueryHandlerFactory {
    public static final String ALL = "all";
    public static final String CHANNELS = "channels";
    private static final YoutubeSearchQueryHandlerFactory INSTANCE = new YoutubeSearchQueryHandlerFactory();
    public static final String MUSIC_ALBUMS = "music_albums";
    public static final String MUSIC_ARTISTS = "music_artists";
    public static final String MUSIC_PLAYLISTS = "music_playlists";
    private static final String MUSIC_SEARCH_URL = "https://music.youtube.com/search?q=";
    public static final String MUSIC_SONGS = "music_songs";
    public static final String MUSIC_VIDEOS = "music_videos";
    public static final String PLAYLISTS = "playlists";
    private static final String SEARCH_URL = "https://www.youtube.com/results?search_query=";
    public static final String VIDEOS = "videos";

    public static YoutubeSearchQueryHandlerFactory getInstance() {
        return INSTANCE;
    }

    public static String getSearchParameter(String str) {
        if (Utils.isNullOrEmpty(str)) {
            return "8AEB";
        }
        str.getClass();
        switch (str) {
            case "playlists":
                return "EgIQA_ABAQ%3D%3D";
            case "music_playlists":
            case "music_artists":
            case "music_albums":
            case "music_songs":
            case "music_videos":
                return VideoStream.RESOLUTION_UNKNOWN;
            case "videos":
                return "EgIQAfABAQ%3D%3D";
            case "channels":
                return "EgIQAvABAQ%3D%3D";
            default:
                return "8AEB";
        }
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.ListLinkHandlerFactory
    public String[] getAvailableContentFilter() {
        return new String[]{"all", "videos", "channels", "playlists", MUSIC_SONGS, MUSIC_VIDEOS, MUSIC_ALBUMS, MUSIC_PLAYLISTS};
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.SearchQueryHandlerFactory, org.schabi.newpipe.extractor.linkhandler.ListLinkHandlerFactory
    public String getUrl(String str, List<String> list, String str2) {
        String str3 = !list.isEmpty() ? list.get(0) : VideoStream.RESOLUTION_UNKNOWN;
        str3.getClass();
        switch (str3) {
            case "playlists":
                return g21.o(SEARCH_URL, Utils.encodeUrlUtf8(str), "&sp=EgIQA_ABAQ%253D%253D");
            case "music_playlists":
            case "music_artists":
            case "music_albums":
            case "music_songs":
            case "music_videos":
                return gn4.p(MUSIC_SEARCH_URL, Utils.encodeUrlUtf8(str));
            case "videos":
                return g21.o(SEARCH_URL, Utils.encodeUrlUtf8(str), "&sp=EgIQAfABAQ%253D%253D");
            case "channels":
                return g21.o(SEARCH_URL, Utils.encodeUrlUtf8(str), "&sp=EgIQAvABAQ%253D%253D");
            default:
                return g21.o(SEARCH_URL, Utils.encodeUrlUtf8(str), "&sp=8AEB");
        }
    }
}
