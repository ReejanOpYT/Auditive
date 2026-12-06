package org.schabi.newpipe.extractor.services.youtube.extractors.kiosk;

import defpackage.ad3;
import defpackage.ed0;
import defpackage.g21;
import defpackage.td3;
import defpackage.wc3;
import defpackage.y91;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.schabi.newpipe.extractor.ListExtractor;
import org.schabi.newpipe.extractor.Page;
import org.schabi.newpipe.extractor.StreamingService;
import org.schabi.newpipe.extractor.downloader.Downloader;
import org.schabi.newpipe.extractor.kiosk.KioskExtractor;
import org.schabi.newpipe.extractor.linkhandler.ListLinkHandler;
import org.schabi.newpipe.extractor.localization.TimeAgoParser;
import org.schabi.newpipe.extractor.services.youtube.InnertubeClientRequestInfo;
import org.schabi.newpipe.extractor.services.youtube.YoutubeChannelHelper;
import org.schabi.newpipe.extractor.services.youtube.YoutubeParsingHelper;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamInfoItemExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamInfoItemLockupExtractor;
import org.schabi.newpipe.extractor.stream.StreamInfoItem;
import org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor;
import org.schabi.newpipe.extractor.stream.StreamInfoItemsCollector;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
abstract class YoutubeDesktopBaseKioskExtractor extends KioskExtractor<StreamInfoItem> {
    protected final String browseId;
    protected final String params;
    protected YoutubeChannelHelper.ChannelResponseData responseData;

    public YoutubeDesktopBaseKioskExtractor(StreamingService streamingService, ListLinkHandler listLinkHandler, String str, String str2, String str3) {
        super(streamingService, listLinkHandler, str);
        this.browseId = str2;
        this.params = str3;
    }

    private ListExtractor.InfoItemsPage<StreamInfoItem> collectStreamItems(wc3 wc3Var, String str) {
        final StreamInfoItemsCollector streamInfoItemsCollector = new StreamInfoItemsCollector(getServiceId());
        Page nextPageFrom = null;
        if (!wc3Var.isEmpty()) {
            final TimeAgoParser timeAgoParser = getTimeAgoParser();
            wc3Var.b().forEachOrdered(new Consumer() { // from class: org.schabi.newpipe.extractor.services.youtube.extractors.kiosk.b
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    YoutubeDesktopBaseKioskExtractor.lambda$collectStreamItems$2(streamInfoItemsCollector, timeAgoParser, (td3) obj);
                }
            });
            td3 td3VarA = wc3Var.a(wc3Var.size() - 1);
            if (td3VarA.containsKey("continuationItemRenderer")) {
                nextPageFrom = getNextPageFrom(td3VarA.e("continuationItemRenderer"), str);
            }
        }
        return new ListExtractor.InfoItemsPage<>(streamInfoItemsCollector, nextPageFrom);
    }

    private Page getNextPageFrom(td3 td3Var, String str) {
        if (Utils.isNullOrEmpty(td3Var)) {
            return null;
        }
        String strN = g21.n(td3Var, "continuationEndpoint", "continuationCommand", "token", null);
        InnertubeClientRequestInfo innertubeClientRequestInfoOfWebClient = InnertubeClientRequestInfo.ofWebClient();
        innertubeClientRequestInfoOfWebClient.clientInfo.clientVersion = YoutubeParsingHelper.getClientVersion();
        innertubeClientRequestInfoOfWebClient.clientInfo.visitorData = str;
        ad3 ad3VarPrepareJsonBuilder = YoutubeParsingHelper.prepareJsonBuilder(getExtractorLocalization(), getExtractorContentCountry(), innertubeClientRequestInfoOfWebClient, null);
        ad3VarPrepareJsonBuilder.d(strN, "continuation");
        return new Page("https://www.youtube.com/youtubei/v1/browse?prettyPrint=false", str, null, null, y91.R(ad3VarPrepareJsonBuilder.b).getBytes(StandardCharsets.UTF_8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$collectStreamItems$2(StreamInfoItemsCollector streamInfoItemsCollector, TimeAgoParser timeAgoParser, td3 td3Var) {
        if (td3Var.containsKey("richItemRenderer")) {
            td3 td3VarE = td3Var.e("richItemRenderer").e("content");
            if (td3VarE.containsKey("videoRenderer")) {
                streamInfoItemsCollector.commit((StreamInfoItemExtractor) new YoutubeStreamInfoItemExtractor(td3VarE.e("videoRenderer"), timeAgoParser));
                return;
            }
            return;
        }
        if (td3Var.containsKey("gridVideoRenderer")) {
            streamInfoItemsCollector.commit((StreamInfoItemExtractor) new YoutubeStreamInfoItemExtractor(td3Var.e("gridVideoRenderer"), timeAgoParser));
        } else if (td3Var.containsKey("lockupViewModel")) {
            td3 td3VarE2 = td3Var.e("lockupViewModel");
            if ("LOCKUP_CONTENT_TYPE_VIDEO".equals(td3VarE2.g("contentType", null))) {
                streamInfoItemsCollector.commit((StreamInfoItemExtractor) new YoutubeStreamInfoItemLockupExtractor(td3VarE2, timeAgoParser));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$getPage$0(td3 td3Var) {
        return td3Var.containsKey("appendContinuationItemsAction");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ td3 lambda$getPage$1(td3 td3Var) {
        return td3Var.e("appendContinuationItemsAction");
    }

    @Override // org.schabi.newpipe.extractor.ListExtractor
    public ListExtractor.InfoItemsPage<StreamInfoItem> getInitialPage() {
        wc3 wc3VarA;
        td3 td3VarE = this.responseData.jsonResponse.e("contents").e("twoColumnBrowseResultsRenderer").a("tabs").a(0).e("tabRenderer").e("content");
        if (td3VarE.containsKey("sectionListRenderer")) {
            wc3VarA = td3VarE.e("sectionListRenderer").a("contents").a(0).e("itemSectionRenderer").a("contents").a(0).e("shelfRenderer").e("content").e("gridRenderer").a("items");
        } else {
            wc3VarA = td3VarE.containsKey("richGridRenderer") ? td3VarE.e("richGridRenderer").a("contents") : new wc3();
        }
        return collectStreamItems(wc3VarA, this.responseData.jsonResponse.e("responseContext").g("visitorData", null));
    }

    @Override // org.schabi.newpipe.extractor.kiosk.KioskExtractor, org.schabi.newpipe.extractor.Extractor
    public String getName() {
        return YoutubeChannelHelper.getChannelName(YoutubeChannelHelper.getChannelHeader(this.responseData.jsonResponse), null, this.responseData.jsonResponse);
    }

    @Override // org.schabi.newpipe.extractor.ListExtractor
    public ListExtractor.InfoItemsPage<StreamInfoItem> getPage(Page page) {
        if (page != null && page.getBody() != null) {
            return collectStreamItems(((td3) YoutubeParsingHelper.getJsonPostResponse("browse", page.getBody(), getExtractorLocalization()).a("onResponseReceivedActions").b().filter(new c()).map(new d()).findFirst().orElse(new td3())).a("continuationItems"), page.getId());
        }
        ed0.j("Page is null or doesn't contain a body");
        return null;
    }

    @Override // org.schabi.newpipe.extractor.Extractor
    public void onFetchPage(Downloader downloader) {
        this.responseData = YoutubeChannelHelper.getChannelResponse(this.browseId, this.params, getExtractorLocalization(), getExtractorContentCountry());
    }
}
