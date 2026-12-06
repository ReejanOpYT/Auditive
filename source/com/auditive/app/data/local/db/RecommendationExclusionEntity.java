package com.auditive.app.data.local.db;

import defpackage.g21;
import defpackage.gn4;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RecommendationExclusionEntity {
    public static final int $stable = 0;
    private final String artistName;
    private final long excludedAtMillis;
    private final String trackKey;
    private final String trackName;

    public RecommendationExclusionEntity(String str, long j, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.trackKey = str;
        this.excludedAtMillis = j;
        this.trackName = str2;
        this.artistName = str3;
    }

    public static /* synthetic */ RecommendationExclusionEntity copy$default(RecommendationExclusionEntity recommendationExclusionEntity, String str, long j, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommendationExclusionEntity.trackKey;
        }
        if ((i & 2) != 0) {
            j = recommendationExclusionEntity.excludedAtMillis;
        }
        if ((i & 4) != 0) {
            str2 = recommendationExclusionEntity.trackName;
        }
        if ((i & 8) != 0) {
            str3 = recommendationExclusionEntity.artistName;
        }
        return recommendationExclusionEntity.copy(str, j, str2, str3);
    }

    public final String component1() {
        return this.trackKey;
    }

    public final long component2() {
        return this.excludedAtMillis;
    }

    public final String component3() {
        return this.trackName;
    }

    public final String component4() {
        return this.artistName;
    }

    public final RecommendationExclusionEntity copy(String str, long j, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new RecommendationExclusionEntity(str, j, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendationExclusionEntity)) {
            return false;
        }
        RecommendationExclusionEntity recommendationExclusionEntity = (RecommendationExclusionEntity) obj;
        return ua3.m(this.trackKey, recommendationExclusionEntity.trackKey) && this.excludedAtMillis == recommendationExclusionEntity.excludedAtMillis && ua3.m(this.trackName, recommendationExclusionEntity.trackName) && ua3.m(this.artistName, recommendationExclusionEntity.artistName);
    }

    public final String getArtistName() {
        return this.artistName;
    }

    public final long getExcludedAtMillis() {
        return this.excludedAtMillis;
    }

    public final String getTrackKey() {
        return this.trackKey;
    }

    public final String getTrackName() {
        return this.trackName;
    }

    public int hashCode() {
        return this.artistName.hashCode() + gn4.d(gn4.c(this.trackKey.hashCode() * 31, 31, this.excludedAtMillis), 31, this.trackName);
    }

    public String toString() {
        String str = this.trackKey;
        long j = this.excludedAtMillis;
        String str2 = this.trackName;
        String str3 = this.artistName;
        StringBuilder sbT = g21.t("RecommendationExclusionEntity(trackKey=", str, ", excludedAtMillis=", j);
        g21.x(sbT, ", trackName=", str2, ", artistName=", str3);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ RecommendationExclusionEntity(String str, long j, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i & 4) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str2, (i & 8) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str3);
    }
}
