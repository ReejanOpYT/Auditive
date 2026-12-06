package kotlinx.serialization.internal;

import defpackage.du4;
import defpackage.ua6;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class NothingSerializer implements KSerializer {
    public static final NothingSerializer INSTANCE = new NothingSerializer();
    private static final SerialDescriptor descriptor = du4.a;

    private NothingSerializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public Void deserialize(Decoder decoder) {
        decoder.getClass();
        throw new ua6("'kotlin.Nothing' does not have instances");
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, Void r2) {
        encoder.getClass();
        r2.getClass();
        throw new ua6("'kotlin.Nothing' cannot be serialized");
    }
}
