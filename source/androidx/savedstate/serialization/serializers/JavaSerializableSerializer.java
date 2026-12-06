package androidx.savedstate.serialization.serializers;

import defpackage.fd1;
import defpackage.fu4;
import java.io.Serializable;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class JavaSerializableSerializer<T extends Serializable> implements KSerializer {
    private final SerialDescriptor descriptor = fd1.i("java.io.Serializable", new SerialDescriptor[0]);

    @Override // kotlinx.serialization.DeserializationStrategy
    public final T deserialize(Decoder decoder) {
        decoder.getClass();
        throw new IllegalArgumentException(fu4.R(this.descriptor.a(), decoder).toString());
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, T t) {
        encoder.getClass();
        t.getClass();
        throw new IllegalArgumentException(fu4.S(encoder, this.descriptor.a()).toString());
    }
}
