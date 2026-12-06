package com.metrolist.innertubex.sabr;

import defpackage.gn4;
import defpackage.oj5;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SabrFormatId {
    private final int itag;
    private final long lastModified;
    private final String xtags;

    public /* synthetic */ SabrFormatId(int i, long j, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? 0L : j, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ SabrFormatId copy$default(SabrFormatId sabrFormatId, int i, long j, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sabrFormatId.itag;
        }
        if ((i2 & 2) != 0) {
            j = sabrFormatId.lastModified;
        }
        if ((i2 & 4) != 0) {
            str = sabrFormatId.xtags;
        }
        return sabrFormatId.copy(i, j, str);
    }

    public final int component1() {
        return this.itag;
    }

    public final long component2() {
        return this.lastModified;
    }

    public final String component3() {
        return this.xtags;
    }

    public final SabrFormatId copy(int i, long j, String str) {
        return new SabrFormatId(i, j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SabrFormatId)) {
            return false;
        }
        SabrFormatId sabrFormatId = (SabrFormatId) obj;
        return this.itag == sabrFormatId.itag && this.lastModified == sabrFormatId.lastModified && ua3.m(this.xtags, sabrFormatId.xtags);
    }

    public final int getItag() {
        return this.itag;
    }

    public final long getLastModified() {
        return this.lastModified;
    }

    public final String getXtags() {
        return this.xtags;
    }

    public int hashCode() {
        int iC = gn4.c(Integer.hashCode(this.itag) * 31, 31, this.lastModified);
        String str = this.xtags;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        int i = this.itag;
        long j = this.lastModified;
        String str = this.xtags;
        StringBuilder sb = new StringBuilder("SabrFormatId(itag=");
        sb.append(i);
        sb.append(", lastModified=");
        sb.append(j);
        return oj5.p(sb, ", xtags=", str, ")");
    }

    public SabrFormatId(int i, long j, String str) {
        this.itag = i;
        this.lastModified = j;
        this.xtags = str;
    }
}
