package org.schabi.newpipe.extractor.services.bandcamp.linkHandler;

import defpackage.gc2;
import defpackage.hs6;
import defpackage.td3;
import defpackage.wd3;
import java.io.IOException;
import java.util.List;
import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.exceptions.ReCaptchaException;
import org.schabi.newpipe.extractor.linkhandler.ListLinkHandlerFactory;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampExtractorHelper;
import org.schabi.newpipe.extractor.utils.JsonUtils;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class BandcampChannelLinkHandlerFactory extends ListLinkHandlerFactory {
    private static final BandcampChannelLinkHandlerFactory INSTANCE = new BandcampChannelLinkHandlerFactory();

    private BandcampChannelLinkHandlerFactory() {
    }

    public static BandcampChannelLinkHandlerFactory getInstance() {
        return INSTANCE;
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.LinkHandlerFactory
    public String getId(String str) throws ParsingException {
        try {
            return String.valueOf(JsonUtils.getJsonData(NewPipe.getDownloader().get(Utils.replaceHttpWithHttps(str)).responseBody(), "data-band").d(0L, "id"));
        } catch (IOException | ArrayIndexOutOfBoundsException | ReCaptchaException | wd3 e) {
            gc2.l("Download failed", e);
            return null;
        }
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.ListLinkHandlerFactory
    public String getUrl(String str, List<String> list, String str2) throws ParsingException {
        td3 artistDetails = BandcampExtractorHelper.getArtistDetails(str);
        if (!artistDetails.b("error")) {
            return Utils.replaceHttpWithHttps(artistDetails.g("bandcamp_url", null));
        }
        hs6.n("JSON does not contain a channel URL (invalid id?) or is otherwise invalid");
        return null;
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.LinkHandlerFactory
    public boolean onAcceptUrl(String str) {
        String lowerCase = str.toLowerCase();
        String[] strArrSplit = lowerCase.split("/");
        if (strArrSplit.length != 3 && strArrSplit.length != 4) {
            return false;
        }
        if ((strArrSplit.length != 4 || strArrSplit[3].equals("releases") || strArrSplit[3].equals("music") || strArrSplit[3].equals("album") || strArrSplit[3].equals("track")) && !strArrSplit[2].equals("daily.bandcamp.com")) {
            return BandcampExtractorHelper.isArtistDomain(lowerCase);
        }
        return false;
    }
}
