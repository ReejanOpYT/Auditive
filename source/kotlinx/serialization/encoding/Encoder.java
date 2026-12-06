package kotlinx.serialization.encoding;

import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface Encoder {
    void B(long j);

    void F(String str);

    SerializersModule a();

    CompositeEncoder c(SerialDescriptor serialDescriptor);

    default void e(SerializationStrategy serializationStrategy, Object obj) {
        serializationStrategy.getClass();
        serializationStrategy.serialize(this, obj);
    }

    void f();

    void i(double d);

    void j(short s);

    void k(byte b);

    void l(boolean z);

    void p(float f);

    void q(char c);

    void t(SerialDescriptor serialDescriptor, int i);

    void v(int i);

    Encoder w(SerialDescriptor serialDescriptor);

    default CompositeEncoder y(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return c(serialDescriptor);
    }
}
