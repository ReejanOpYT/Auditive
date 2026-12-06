package com.auditive.app.data.lyrics;

import defpackage.ta6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
final class MxmSubtitleTime {
    public static final Companion Companion = new Companion();
    private final double total;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return MxmSubtitleTime$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ MxmSubtitleTime(int i, double d, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.total = 0.0d;
        } else {
            this.total = d;
        }
    }

    public static /* synthetic */ MxmSubtitleTime copy$default(MxmSubtitleTime mxmSubtitleTime, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = mxmSubtitleTime.total;
        }
        return mxmSubtitleTime.copy(d);
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(MxmSubtitleTime mxmSubtitleTime, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (!compositeEncoder.D(serialDescriptor) && Double.compare(mxmSubtitleTime.total, 0.0d) == 0) {
            return;
        }
        compositeEncoder.A(serialDescriptor, 0, mxmSubtitleTime.total);
    }

    public final double component1() {
        return this.total;
    }

    public final MxmSubtitleTime copy(double d) {
        return new MxmSubtitleTime(d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MxmSubtitleTime) && Double.compare(this.total, ((MxmSubtitleTime) obj).total) == 0;
    }

    public final double getTotal() {
        return this.total;
    }

    public int hashCode() {
        return Double.hashCode(this.total);
    }

    public String toString() {
        return "MxmSubtitleTime(total=" + this.total + ")";
    }

    public MxmSubtitleTime(double d) {
        this.total = d;
    }

    public MxmSubtitleTime() {
        this(0.0d, 1, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ MxmSubtitleTime(double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0d : d);
    }
}
