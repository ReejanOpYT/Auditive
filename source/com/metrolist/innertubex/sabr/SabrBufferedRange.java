package com.metrolist.innertubex.sabr;

import defpackage.g21;
import defpackage.gn4;
import defpackage.oj5;
import defpackage.ua3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SabrBufferedRange {
    private final long durationMs;
    private final int endSegmentIndex;
    private final SabrFormatId formatId;
    private final int startSegmentIndex;
    private final long startTimeMs;

    public SabrBufferedRange(SabrFormatId sabrFormatId, long j, long j2, int i, int i2) {
        sabrFormatId.getClass();
        this.formatId = sabrFormatId;
        this.startTimeMs = j;
        this.durationMs = j2;
        this.startSegmentIndex = i;
        this.endSegmentIndex = i2;
    }

    public static /* synthetic */ SabrBufferedRange copy$default(SabrBufferedRange sabrBufferedRange, SabrFormatId sabrFormatId, long j, long j2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            sabrFormatId = sabrBufferedRange.formatId;
        }
        if ((i3 & 2) != 0) {
            j = sabrBufferedRange.startTimeMs;
        }
        if ((i3 & 4) != 0) {
            j2 = sabrBufferedRange.durationMs;
        }
        if ((i3 & 8) != 0) {
            i = sabrBufferedRange.startSegmentIndex;
        }
        if ((i3 & 16) != 0) {
            i2 = sabrBufferedRange.endSegmentIndex;
        }
        long j3 = j2;
        return sabrBufferedRange.copy(sabrFormatId, j, j3, i, i2);
    }

    public final SabrFormatId component1() {
        return this.formatId;
    }

    public final long component2() {
        return this.startTimeMs;
    }

    public final long component3() {
        return this.durationMs;
    }

    public final int component4() {
        return this.startSegmentIndex;
    }

    public final int component5() {
        return this.endSegmentIndex;
    }

    public final SabrBufferedRange copy(SabrFormatId sabrFormatId, long j, long j2, int i, int i2) {
        sabrFormatId.getClass();
        return new SabrBufferedRange(sabrFormatId, j, j2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SabrBufferedRange)) {
            return false;
        }
        SabrBufferedRange sabrBufferedRange = (SabrBufferedRange) obj;
        return ua3.m(this.formatId, sabrBufferedRange.formatId) && this.startTimeMs == sabrBufferedRange.startTimeMs && this.durationMs == sabrBufferedRange.durationMs && this.startSegmentIndex == sabrBufferedRange.startSegmentIndex && this.endSegmentIndex == sabrBufferedRange.endSegmentIndex;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final int getEndSegmentIndex() {
        return this.endSegmentIndex;
    }

    public final SabrFormatId getFormatId() {
        return this.formatId;
    }

    public final int getStartSegmentIndex() {
        return this.startSegmentIndex;
    }

    public final long getStartTimeMs() {
        return this.startTimeMs;
    }

    public int hashCode() {
        return Integer.hashCode(this.endSegmentIndex) + g21.c(this.startSegmentIndex, gn4.c(gn4.c(this.formatId.hashCode() * 31, 31, this.startTimeMs), 31, this.durationMs), 31);
    }

    public String toString() {
        SabrFormatId sabrFormatId = this.formatId;
        long j = this.startTimeMs;
        long j2 = this.durationMs;
        int i = this.startSegmentIndex;
        int i2 = this.endSegmentIndex;
        StringBuilder sb = new StringBuilder("SabrBufferedRange(formatId=");
        sb.append(sabrFormatId);
        sb.append(", startTimeMs=");
        sb.append(j);
        oj5.A(sb, ", durationMs=", j2, ", startSegmentIndex=");
        sb.append(i);
        sb.append(", endSegmentIndex=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }
}
