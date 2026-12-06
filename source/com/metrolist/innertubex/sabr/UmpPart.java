package com.metrolist.innertubex.sabr;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class UmpPart {
    private final byte[] data;
    private final int type;

    public UmpPart(int i, byte[] bArr) {
        bArr.getClass();
        this.type = i;
        this.data = bArr;
    }

    public static /* synthetic */ UmpPart copy$default(UmpPart umpPart, int i, byte[] bArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = umpPart.type;
        }
        if ((i2 & 2) != 0) {
            bArr = umpPart.data;
        }
        return umpPart.copy(i, bArr);
    }

    public final int component1() {
        return this.type;
    }

    public final byte[] component2() {
        return this.data;
    }

    public final UmpPart copy(int i, byte[] bArr) {
        bArr.getClass();
        return new UmpPart(i, bArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UmpPart)) {
            return false;
        }
        UmpPart umpPart = (UmpPart) obj;
        return this.type == umpPart.type && Arrays.equals(this.data, umpPart.data);
    }

    public final byte[] getData() {
        return this.data;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Arrays.hashCode(this.data) + (this.type * 31);
    }

    public String toString() {
        return "UmpPart(type=" + this.type + ", data=" + Arrays.toString(this.data) + ")";
    }
}
