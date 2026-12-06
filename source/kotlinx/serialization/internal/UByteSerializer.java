package kotlinx.serialization.internal;

import defpackage.ei7;
import defpackage.y81;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class UByteSerializer implements KSerializer {
    public static final UByteSerializer INSTANCE = new UByteSerializer();
    private static final SerialDescriptor descriptor = y81.l("kotlin.UByte", ByteSerializer.INSTANCE);

    private UByteSerializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* synthetic */ Object deserialize(Decoder decoder) {
        return new ei7(m163deserializeWa3L5BU(decoder));
    }

    /* JADX INFO: renamed from: deserialize-Wa3L5BU, reason: not valid java name */
    public byte m163deserializeWa3L5BU(Decoder decoder) {
        decoder.getClass();
        return decoder.x(getDescriptor()).A();
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* synthetic */ void serialize(Encoder encoder, Object obj) {
        m164serializeEK6454(encoder, ((ei7) obj).i);
    }

    /* JADX INFO: renamed from: serialize-EK-6454, reason: not valid java name */
    public void m164serializeEK6454(Encoder encoder, byte b) {
        encoder.getClass();
        encoder.w(getDescriptor()).k(b);
    }
}
