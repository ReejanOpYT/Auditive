package com.metrolist.innertubex.sabr;

import defpackage.dw6;
import defpackage.ed0;
import defpackage.gn4;
import defpackage.qr;
import defpackage.sf2;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ProtoWriter {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int WIRE_FIXED32 = 5;

    @Deprecated
    public static final int WIRE_LENGTH_DELIMITED = 2;

    @Deprecated
    public static final int WIRE_VARINT = 0;
    private byte[] buffer;
    private int size;

    public ProtoWriter(int i) {
        this.buffer = new byte[i < 1 ? 1 : i];
    }

    private final void append(byte[] bArr) {
        ensureCapacity(bArr.length);
        qr.Q(bArr, this.buffer, this.size, 0, 0, 12);
        this.size += bArr.length;
    }

    private final void ensureCapacity(int i) {
        int i2 = this.size + i;
        byte[] bArr = this.buffer;
        if (i2 <= bArr.length) {
            return;
        }
        int length = bArr.length;
        while (length < i2) {
            length *= 2;
            if (length < i2) {
                length = i2;
            }
        }
        this.buffer = Arrays.copyOf(this.buffer, length);
    }

    private final void fixed32(int i) {
        append((byte) i);
        append((byte) (i >>> 8));
        append((byte) (i >>> 16));
        append((byte) (i >>> 24));
    }

    private final void tag(int i, int i2) {
        long j = i;
        if (!ProtoWireKt.isValidProtobufFieldNumber(j)) {
            ed0.d(gn4.l(i, "Invalid protobuf field number "));
        } else {
            varint(((long) i2) | (j << 3));
        }
    }

    private final void varint(long j) {
        while (((-128) & j) != 0) {
            append((byte) ((127 & j) | 128));
            j >>>= 7;
        }
        append((byte) j);
    }

    public final void bool(int i, boolean z) {
        int32(i, z ? 1 : 0);
    }

    public final void bytes(int i, byte[] bArr) {
        bArr.getClass();
        tag(i, 2);
        varint(bArr.length);
        append(bArr);
    }

    /* JADX INFO: renamed from: float, reason: not valid java name */
    public final void m146float(int i, float f) {
        tag(i, 5);
        fixed32(Float.floatToRawIntBits(f));
    }

    public final void int32(int i, int i2) {
        tag(i, 0);
        varint(i2);
    }

    public final void int64(int i, long j) {
        tag(i, 0);
        varint(j);
    }

    public final void message(int i, sf2 sf2Var) {
        sf2Var.getClass();
        ProtoWriter protoWriter = new ProtoWriter(0, 1, null);
        sf2Var.invoke(protoWriter);
        bytes(i, protoWriter.toByteArray());
    }

    public final void packedInt32(int i, Collection<Integer> collection) {
        collection.getClass();
        ProtoWriter protoWriter = new ProtoWriter(0, 1, null);
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            protoWriter.varint(((Number) it.next()).intValue());
        }
        bytes(i, protoWriter.toByteArray());
    }

    public final void string(int i, String str) {
        str.getClass();
        bytes(i, dw6.A(str));
    }

    public final byte[] toByteArray() {
        return Arrays.copyOf(this.buffer, this.size);
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ProtoWriter() {
        this(0, 1, null);
    }

    public /* synthetic */ ProtoWriter(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 256 : i);
    }

    private final void append(byte b) {
        ensureCapacity(1);
        byte[] bArr = this.buffer;
        int i = this.size;
        this.size = i + 1;
        bArr[i] = b;
    }
}
