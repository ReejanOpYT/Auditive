package com.auditive.app.data.lyrics;

import defpackage.gn4;
import defpackage.ta6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
final class MxmHeader {
    public static final Companion Companion = new Companion();
    private final int statusCode;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return MxmHeader$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ MxmHeader(int i, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.statusCode = 0;
        } else {
            this.statusCode = i2;
        }
    }

    public static /* synthetic */ MxmHeader copy$default(MxmHeader mxmHeader, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mxmHeader.statusCode;
        }
        return mxmHeader.copy(i);
    }

    public static /* synthetic */ void getStatusCode$annotations() {
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(MxmHeader mxmHeader, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (!compositeEncoder.D(serialDescriptor) && mxmHeader.statusCode == 0) {
            return;
        }
        compositeEncoder.o(0, mxmHeader.statusCode, serialDescriptor);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final MxmHeader copy(int i) {
        return new MxmHeader(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MxmHeader) && this.statusCode == ((MxmHeader) obj).statusCode;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return Integer.hashCode(this.statusCode);
    }

    public String toString() {
        return gn4.m(this.statusCode, "MxmHeader(statusCode=", ")");
    }

    public MxmHeader(int i) {
        this.statusCode = i;
    }

    public MxmHeader() {
        this(0, 1, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ MxmHeader(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
