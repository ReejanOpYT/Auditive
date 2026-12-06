package org.schabi.newpipe.extractor.services.media_ccc.extractors;

import defpackage.be3;
import defpackage.ie2;
import defpackage.ph7;
import defpackage.td3;
import defpackage.wc3;
import defpackage.wd3;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.downloader.Downloader;
import org.schabi.newpipe.extractor.exceptions.ExtractionException;
import org.schabi.newpipe.extractor.exceptions.ReCaptchaException;
import org.schabi.newpipe.extractor.localization.Localization;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class MediaCCCParsingHelper {
    private static final Pattern LIVE_STREAM_ID_PATTERN = Pattern.compile("\\w+/\\w+");
    private static wc3 liveStreams = null;

    private MediaCCCParsingHelper() {
    }

    public static List<Image> getImageListFromLogoImageUrl(String str) {
        if (Utils.isNullOrEmpty(str)) {
            return Collections.EMPTY_LIST;
        }
        Object[] objArr = {new Image(str, -1, -1, Image.ResolutionLevel.UNKNOWN)};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        return ph7.f(obj, arrayList, obj, arrayList);
    }

    public static wc3 getLiveStreams(Downloader downloader, Localization localization) {
        wc3 wc3Var = liveStreams;
        if (wc3Var != null) {
            return wc3Var;
        }
        try {
            wc3 wc3Var2 = (wc3) new ie2(new be3(new StringReader(downloader.get("https://streaming.media.ccc.de/streams/v2.json", localization).responseBody()))).O(wc3.class);
            liveStreams = wc3Var2;
            return wc3Var2;
        } catch (IOException | ReCaptchaException e) {
            throw new ExtractionException("Could not get live stream JSON.", e);
        } catch (wd3 e2) {
            throw new ExtractionException("Could not parse JSON.", e2);
        }
    }

    public static List<Image> getThumbnailsFromLiveStreamItem(td3 td3Var) {
        return getThumbnailsFromObject(td3Var, "thumb", "poster");
    }

    private static List<Image> getThumbnailsFromObject(td3 td3Var, String str, String str2) {
        ArrayList arrayList = new ArrayList(2);
        String strG = td3Var.g(str, null);
        if (!Utils.isNullOrEmpty(strG)) {
            arrayList.add(new Image(strG, -1, -1, Image.ResolutionLevel.MEDIUM));
        }
        String strG2 = td3Var.g(str2, null);
        if (!Utils.isNullOrEmpty(strG2)) {
            arrayList.add(new Image(strG2, -1, -1, Image.ResolutionLevel.HIGH));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<Image> getThumbnailsFromStreamItem(td3 td3Var) {
        return getThumbnailsFromObject(td3Var, "thumb_url", "poster_url");
    }

    public static boolean isLiveStreamId(String str) {
        return LIVE_STREAM_ID_PATTERN.matcher(str).find();
    }
}
