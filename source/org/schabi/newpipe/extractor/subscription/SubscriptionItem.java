package org.schabi.newpipe.extractor.subscription;

import defpackage.g21;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class SubscriptionItem implements Serializable {
    private final String name;
    private final int serviceId;
    private final String url;

    public SubscriptionItem(int i, String str, String str2) {
        this.serviceId = i;
        this.url = str;
        this.name = str2;
    }

    public String getName() {
        return this.name;
    }

    public int getServiceId() {
        return this.serviceId;
    }

    public String getUrl() {
        return this.url;
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        String hexString = Integer.toHexString(hashCode());
        String str = this.name;
        int i = this.serviceId;
        String str2 = this.url;
        StringBuilder sbU = g21.u(simpleName, "@", hexString, "[name=", str);
        sbU.append(" > ");
        sbU.append(i);
        sbU.append(":");
        sbU.append(str2);
        sbU.append("]");
        return sbU.toString();
    }
}
