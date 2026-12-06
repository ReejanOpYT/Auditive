package org.schabi.newpipe.extractor.linkhandler;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class SearchQueryHandler extends ListLinkHandler {
    public SearchQueryHandler(ListLinkHandler listLinkHandler) {
        this(listLinkHandler.originalUrl, listLinkHandler.url, listLinkHandler.id, listLinkHandler.contentFilters, listLinkHandler.sortFilter);
    }

    public String getSearchString() {
        return getId();
    }

    public SearchQueryHandler(String str, String str2, String str3, List<String> list, String str4) {
        super(str, str2, str3, list, str4);
    }
}
