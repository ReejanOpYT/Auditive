package com.auditive.app.data.local.db;

import defpackage.g21;
import defpackage.gn4;
import defpackage.ua3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ArtworkCacheEntity {
    public static final int $stable = 0;
    private final String cacheKey;
    private final String provider;
    private final long timestampMillis;
    private final String url;

    public ArtworkCacheEntity(String str, String str2, String str3, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.cacheKey = str;
        this.url = str2;
        this.provider = str3;
        this.timestampMillis = j;
    }

    public static /* synthetic */ ArtworkCacheEntity copy$default(ArtworkCacheEntity artworkCacheEntity, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = artworkCacheEntity.cacheKey;
        }
        if ((i & 2) != 0) {
            str2 = artworkCacheEntity.url;
        }
        if ((i & 4) != 0) {
            str3 = artworkCacheEntity.provider;
        }
        if ((i & 8) != 0) {
            j = artworkCacheEntity.timestampMillis;
        }
        String str4 = str3;
        return artworkCacheEntity.copy(str, str2, str4, j);
    }

    public final String component1() {
        return this.cacheKey;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.provider;
    }

    public final long component4() {
        return this.timestampMillis;
    }

    public final ArtworkCacheEntity copy(String str, String str2, String str3, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new ArtworkCacheEntity(str, str2, str3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArtworkCacheEntity)) {
            return false;
        }
        ArtworkCacheEntity artworkCacheEntity = (ArtworkCacheEntity) obj;
        return ua3.m(this.cacheKey, artworkCacheEntity.cacheKey) && ua3.m(this.url, artworkCacheEntity.url) && ua3.m(this.provider, artworkCacheEntity.provider) && this.timestampMillis == artworkCacheEntity.timestampMillis;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Long.hashCode(this.timestampMillis) + gn4.d(gn4.d(this.cacheKey.hashCode() * 31, 31, this.url), 31, this.provider);
    }

    public String toString() {
        String str = this.cacheKey;
        String str2 = this.url;
        String str3 = this.provider;
        long j = this.timestampMillis;
        StringBuilder sbU = g21.u("ArtworkCacheEntity(cacheKey=", str, ", url=", str2, ", provider=");
        sbU.append(str3);
        sbU.append(", timestampMillis=");
        sbU.append(j);
        sbU.append(")");
        return sbU.toString();
    }
}
