package org.schabi.newpipe.extractor.linkhandler;

import defpackage.ed0;
import java.util.Objects;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LinkHandlerFactory {
    public boolean acceptUrl(String str) {
        return onAcceptUrl(str);
    }

    public LinkHandler fromId(String str) {
        Objects.requireNonNull(str, "ID cannot be null");
        String url = getUrl(str);
        return new LinkHandler(url, url, str);
    }

    public LinkHandler fromUrl(String str, String str2) throws ParsingException {
        Objects.requireNonNull(str, "URL cannot be null");
        if (!acceptUrl(str)) {
            throw new ParsingException("URL not accepted: ".concat(str));
        }
        String id = getId(str);
        return new LinkHandler(str, getUrl(id, str2), id);
    }

    public abstract String getId(String str);

    public abstract String getUrl(String str);

    public String getUrl(String str, String str2) {
        return getUrl(str);
    }

    public abstract boolean onAcceptUrl(String str);

    public LinkHandler fromId(String str, String str2) {
        Objects.requireNonNull(str, "ID cannot be null");
        String url = getUrl(str, str2);
        return new LinkHandler(url, url, str);
    }

    public LinkHandler fromUrl(String str) {
        if (!Utils.isNullOrEmpty(str)) {
            String strFollowGoogleRedirectIfNeeded = Utils.followGoogleRedirectIfNeeded(str);
            return fromUrl(strFollowGoogleRedirectIfNeeded, Utils.getBaseUrl(strFollowGoogleRedirectIfNeeded));
        }
        ed0.j("The url is null or empty");
        return null;
    }
}
