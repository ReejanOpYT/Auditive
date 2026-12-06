package com.metrolist.innertubex.sabr;

import defpackage.gn4;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ProtoTag {
    private final int field;
    private final int wireType;

    public ProtoTag(int i, int i2) {
        this.field = i;
        this.wireType = i2;
    }

    public static /* synthetic */ ProtoTag copy$default(ProtoTag protoTag, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = protoTag.field;
        }
        if ((i3 & 2) != 0) {
            i2 = protoTag.wireType;
        }
        return protoTag.copy(i, i2);
    }

    public final int component1() {
        return this.field;
    }

    public final int component2() {
        return this.wireType;
    }

    public final ProtoTag copy(int i, int i2) {
        return new ProtoTag(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProtoTag)) {
            return false;
        }
        ProtoTag protoTag = (ProtoTag) obj;
        return this.field == protoTag.field && this.wireType == protoTag.wireType;
    }

    public final int getField() {
        return this.field;
    }

    public final int getWireType() {
        return this.wireType;
    }

    public int hashCode() {
        return Integer.hashCode(this.wireType) + (Integer.hashCode(this.field) * 31);
    }

    public String toString() {
        return gn4.k(this.field, this.wireType, "ProtoTag(field=", ", wireType=", ")");
    }
}
