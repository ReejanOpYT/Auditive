package kotlinx.serialization.internal;

import defpackage.li7;
import defpackage.y81;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class UShortSerializer implements KSerializer {
    public static final UShortSerializer INSTANCE = new UShortSerializer();
    private static final SerialDescriptor descriptor = y81.l("kotlin.UShort", ShortSerializer.INSTANCE);

    private UShortSerializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* synthetic */ Object deserialize(Decoder decoder) {
        return new li7(m181deserializeBwKQO78(decoder));
    }

    /* JADX INFO: renamed from: deserialize-BwKQO78, reason: not valid java name */
    public short m181deserializeBwKQO78(Decoder decoder) {
        decoder.getClass();
        return decoder.x(getDescriptor()).B();
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* synthetic */ void serialize(Encoder encoder, Object obj) {
        m182serializei8woANY(encoder, ((li7) obj).i);
    }

    /* JADX INFO: renamed from: serialize-i8woANY, reason: not valid java name */
    public void m182serializei8woANY(Encoder encoder, short s) {
        encoder.getClass();
        encoder.w(getDescriptor()).j(s);
    }
}
