package kotlinx.serialization.internal;

import defpackage.ed0;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractCollectionSerializer<Element, Collection, Builder> implements KSerializer {
    public /* synthetic */ AbstractCollectionSerializer(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void readElement$default(AbstractCollectionSerializer abstractCollectionSerializer, CompositeDecoder compositeDecoder, int i, Object obj, boolean z, int i2, Object obj2) {
        if (obj2 != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: readElement");
            return;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        abstractCollectionSerializer.readElement(compositeDecoder, i, obj, z);
    }

    private final int readSize(CompositeDecoder compositeDecoder, Builder builder) {
        SerialDescriptor descriptor = getDescriptor();
        compositeDecoder.getClass();
        descriptor.getClass();
        checkCapacity(builder, -1);
        return -1;
    }

    public abstract Builder builder();

    public abstract int builderSize(Builder builder);

    public abstract void checkCapacity(Builder builder, int i);

    public abstract Iterator<Element> collectionIterator(Collection collection);

    public abstract int collectionSize(Collection collection);

    @Override // kotlinx.serialization.DeserializationStrategy
    public Collection deserialize(Decoder decoder) {
        decoder.getClass();
        return merge(decoder, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public abstract /* synthetic */ SerialDescriptor getDescriptor();

    public final Collection merge(Decoder decoder, Collection collection) {
        Builder builder;
        decoder.getClass();
        if (collection == null || (builder = toBuilder(collection)) == null) {
            builder = builder();
        }
        Builder builder2 = builder;
        int iBuilderSize = builderSize(builder2);
        CompositeDecoder compositeDecoderC = decoder.c(getDescriptor());
        while (true) {
            int iW = compositeDecoderC.w(getDescriptor());
            if (iW == -1) {
                compositeDecoderC.b(getDescriptor());
                return toResult(builder2);
            }
            readElement$default(this, compositeDecoderC, iBuilderSize + iW, builder2, false, 8, null);
        }
    }

    public abstract void readAll(CompositeDecoder compositeDecoder, Builder builder, int i, int i2);

    public abstract void readElement(CompositeDecoder compositeDecoder, int i, Builder builder, boolean z);

    @Override // kotlinx.serialization.SerializationStrategy
    public abstract void serialize(Encoder encoder, Collection collection);

    public abstract Builder toBuilder(Collection collection);

    public abstract Collection toResult(Builder builder);

    private AbstractCollectionSerializer() {
    }
}
