package org.schabi.newpipe.extractor.services.media_ccc.extractors;

import defpackage.e34;
import defpackage.f20;
import defpackage.g21;
import defpackage.gn4;
import defpackage.i0;
import defpackage.i20;
import defpackage.m60;
import defpackage.td3;
import defpackage.wc3;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.MediaFormat;
import org.schabi.newpipe.extractor.StreamingService;
import org.schabi.newpipe.extractor.downloader.Downloader;
import org.schabi.newpipe.extractor.exceptions.ExtractionException;
import org.schabi.newpipe.extractor.linkhandler.LinkHandler;
import org.schabi.newpipe.extractor.stream.AudioStream;
import org.schabi.newpipe.extractor.stream.DeliveryMethod;
import org.schabi.newpipe.extractor.stream.Description;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.StreamExtractor;
import org.schabi.newpipe.extractor.stream.StreamType;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class MediaCCCLiveStreamExtractor extends StreamExtractor {
    private static final String STREAMS = "streams";
    private static final String URL = "url";
    private static final String URLS = "urls";
    private td3 conference;
    private String group;
    private td3 room;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class MediaCCCLiveStreamMapperDTO {
        final td3 streamJsonObj;
        final String urlKey;
        final td3 urlValue;

        public MediaCCCLiveStreamMapperDTO(td3 td3Var, String str, td3 td3Var2) {
            this.streamJsonObj = td3Var;
            this.urlKey = str;
            this.urlValue = td3Var2;
        }
    }

    public MediaCCCLiveStreamExtractor(StreamingService streamingService, LinkHandler linkHandler) {
        super(streamingService, linkHandler);
        this.conference = null;
        this.group = VideoStream.RESOLUTION_UNKNOWN;
        this.room = null;
    }

    private String getManifestOfDeliveryMethodWanted(String str) {
        return (String) this.room.a(STREAMS).b().map(new i0((byte) 25)).filter(new e34(str, (byte) 0)).map(new i20(str, (byte) 1)).findFirst().orElse(VideoStream.RESOLUTION_UNKNOWN);
    }

    private <T extends Stream> List<T> getStreams(String str, Function<MediaCCCLiveStreamMapperDTO, T> function) {
        return (List) this.room.a(STREAMS).stream().filter(new f20((byte) 3)).map(new i0((byte) 26)).filter(new e34(str, (byte) 1)).flatMap(new i0((byte) 27)).filter(new b()).map(function).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AudioStream lambda$getAudioStreams$3(MediaCCCLiveStreamMapperDTO mediaCCCLiveStreamMapperDTO) {
        AudioStream.Builder averageBitrate = new AudioStream.Builder().setId(mediaCCCLiveStreamMapperDTO.urlValue.g("tech", Stream.ID_UNKNOWN)).setContent(mediaCCCLiveStreamMapperDTO.urlValue.g(URL, null), true).setAverageBitrate(-1);
        return "hls".equals(mediaCCCLiveStreamMapperDTO.urlKey) ? averageBitrate.setDeliveryMethod(DeliveryMethod.HLS).build() : averageBitrate.setMediaFormat(MediaFormat.getFromSuffix(mediaCCCLiveStreamMapperDTO.urlKey)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ td3 lambda$getManifestOfDeliveryMethodWanted$0(td3 td3Var) {
        return td3Var.e(URLS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$getManifestOfDeliveryMethodWanted$1(String str, td3 td3Var) {
        return td3Var.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getManifestOfDeliveryMethodWanted$2(String str, td3 td3Var) {
        return td3Var.e(str).g(URL, VideoStream.RESOLUTION_UNKNOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$getStreams$5(String str, td3 td3Var) {
        return str.equals(td3Var.g("type", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getStreams$6(Map.Entry entry) {
        return entry.getValue() instanceof td3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MediaCCCLiveStreamMapperDTO lambda$getStreams$7(td3 td3Var, Map.Entry entry) {
        return new MediaCCCLiveStreamMapperDTO(td3Var, (String) entry.getKey(), (td3) entry.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ java.util.stream.Stream lambda$getStreams$8(td3 td3Var) {
        return td3Var.e(URLS).entrySet().stream().filter(new f20((byte) 4)).map(new m60(td3Var, (byte) 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getStreams$9(MediaCCCLiveStreamMapperDTO mediaCCCLiveStreamMapperDTO) {
        return !"dash".equals(mediaCCCLiveStreamMapperDTO.urlKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static VideoStream lambda$getVideoStreams$4(MediaCCCLiveStreamMapperDTO mediaCCCLiveStreamMapperDTO) {
        wc3 wc3VarA = mediaCCCLiveStreamMapperDTO.streamJsonObj.a("videoSize");
        VideoStream.Builder isVideoOnly = new VideoStream.Builder().setId(mediaCCCLiveStreamMapperDTO.urlValue.g("tech", Stream.ID_UNKNOWN)).setContent(mediaCCCLiveStreamMapperDTO.urlValue.g(URL, null), true).setIsVideoOnly(false);
        Object obj = wc3VarA.get(0);
        int iIntValue = obj instanceof Number ? ((Number) obj).intValue() : 0;
        Object obj2 = wc3VarA.get(1);
        VideoStream.Builder resolution = isVideoOnly.setResolution(iIntValue + "x" + (obj2 instanceof Number ? ((Number) obj2).intValue() : 0));
        return "hls".equals(mediaCCCLiveStreamMapperDTO.urlKey) ? resolution.setDeliveryMethod(DeliveryMethod.HLS).build() : resolution.setMediaFormat(MediaFormat.getFromSuffix(mediaCCCLiveStreamMapperDTO.urlKey)).build();
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public List<AudioStream> getAudioStreams() {
        return getStreams("audio", new a((byte) 0));
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public String getCategory() {
        return this.group;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public String getDashMpdUrl() {
        return getManifestOfDeliveryMethodWanted("dash");
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public Description getDescription() {
        return new Description(g21.A(this.conference.g("description", null), " - ", this.group), 3);
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public String getHlsUrl() {
        return getManifestOfDeliveryMethodWanted("hls");
    }

    @Override // org.schabi.newpipe.extractor.Extractor
    public String getName() {
        return this.room.g("display", null);
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public StreamType getStreamType() {
        return StreamType.LIVE_STREAM;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public List<Image> getThumbnails() {
        return MediaCCCParsingHelper.getThumbnailsFromLiveStreamItem(this.room);
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public String getUploaderName() {
        return this.conference.g("conference", null);
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public String getUploaderUrl() {
        return gn4.p("https://streaming.media.ccc.de/", this.conference.g("slug", null));
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public List<VideoStream> getVideoOnlyStreams() {
        return Collections.EMPTY_LIST;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public List<VideoStream> getVideoStreams() {
        return getStreams("video", new a((byte) 1));
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamExtractor
    public long getViewCount() {
        return -1L;
    }

    @Override // org.schabi.newpipe.extractor.Extractor
    public void onFetchPage(Downloader downloader) throws ExtractionException {
        wc3 liveStreams = MediaCCCParsingHelper.getLiveStreams(downloader, getExtractorLocalization());
        for (int i = 0; i < liveStreams.size(); i++) {
            td3 td3VarA = liveStreams.a(i);
            wc3 wc3VarA = td3VarA.a("groups");
            for (int i2 = 0; i2 < wc3VarA.size(); i2++) {
                String strG = wc3VarA.a(i2).g("group", null);
                wc3 wc3VarA2 = wc3VarA.a(i2).a("rooms");
                for (int i3 = 0; i3 < wc3VarA2.size(); i3++) {
                    td3 td3VarA2 = wc3VarA2.a(i3);
                    if (getId().equals(td3VarA.g("mandator", null) + "/" + td3VarA2.g("slug", null))) {
                        this.conference = td3VarA;
                        this.group = strG;
                        this.room = td3VarA2;
                        return;
                    }
                }
            }
        }
        throw new ExtractionException(g21.o("Could not find room matching id: '", getId(), "'"));
    }
}
