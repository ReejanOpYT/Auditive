package com.metrolist.innertubex.sabr;

import defpackage.gn4;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SabrContext {
    private final boolean sendByDefault;
    private final int type;
    private final byte[] value;
    private final int writePolicy;

    public SabrContext(int i, byte[] bArr, boolean z, int i2) {
        bArr.getClass();
        this.type = i;
        this.value = bArr;
        this.sendByDefault = z;
        this.writePolicy = i2;
    }

    public static /* synthetic */ SabrContext copy$default(SabrContext sabrContext, int i, byte[] bArr, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sabrContext.type;
        }
        if ((i3 & 2) != 0) {
            bArr = sabrContext.value;
        }
        if ((i3 & 4) != 0) {
            z = sabrContext.sendByDefault;
        }
        if ((i3 & 8) != 0) {
            i2 = sabrContext.writePolicy;
        }
        return sabrContext.copy(i, bArr, z, i2);
    }

    public final int component1() {
        return this.type;
    }

    public final byte[] component2() {
        return this.value;
    }

    public final boolean component3() {
        return this.sendByDefault;
    }

    public final int component4() {
        return this.writePolicy;
    }

    public final SabrContext copy(int i, byte[] bArr, boolean z, int i2) {
        bArr.getClass();
        return new SabrContext(i, bArr, z, i2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SabrContext)) {
            return false;
        }
        SabrContext sabrContext = (SabrContext) obj;
        return this.type == sabrContext.type && Arrays.equals(this.value, sabrContext.value) && this.sendByDefault == sabrContext.sendByDefault && this.writePolicy == sabrContext.writePolicy;
    }

    public final boolean getSendByDefault() {
        return this.sendByDefault;
    }

    public final int getType() {
        return this.type;
    }

    public final byte[] getValue() {
        return this.value;
    }

    public final int getWritePolicy() {
        return this.writePolicy;
    }

    public int hashCode() {
        return gn4.e((Arrays.hashCode(this.value) + (this.type * 31)) * 31, 31, this.sendByDefault) + this.writePolicy;
    }

    public String toString() {
        return "SabrContext(type=" + this.type + ", value=" + Arrays.toString(this.value) + ", sendByDefault=" + this.sendByDefault + ", writePolicy=" + this.writePolicy + ")";
    }
}
