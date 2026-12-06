package kotlinx.serialization.internal;

import defpackage.d83;
import defpackage.ed0;
import defpackage.gk5;
import defpackage.oj5;
import defpackage.r04;
import defpackage.zc1;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class MapLikeSerializer<Key, Value, Collection, Builder extends Map<Key, Value>> extends AbstractCollectionSerializer<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {
    private final KSerializer keySerializer;
    private final KSerializer valueSerializer;

    private MapLikeSerializer(KSerializer kSerializer, KSerializer kSerializer2) {
        super(null);
        this.keySerializer = kSerializer;
        this.valueSerializer = kSerializer2;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public abstract SerialDescriptor getDescriptor();

    public final KSerializer getKeySerializer() {
        return this.keySerializer;
    }

    public final KSerializer getValueSerializer() {
        return this.valueSerializer;
    }

    public abstract void insertKeyValuePair(Builder builder, int i, Key key, Value value);

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final void readAll(CompositeDecoder compositeDecoder, Builder builder, int i, int i2) {
        compositeDecoder.getClass();
        builder.getClass();
        if (i2 < 0) {
            ed0.j("Size must be known in advance when using READ_ALL");
            return;
        }
        d83 d83VarR = zc1.R(2, zc1.S(0, i2 * 2));
        int i3 = d83VarR.i;
        int i4 = d83VarR.m;
        int i5 = d83VarR.n;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return;
        }
        while (true) {
            readElement(compositeDecoder, i + i3, (Map) builder, false);
            if (i3 == i4) {
                return;
            } else {
                i3 += i5;
            }
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final void readElement(CompositeDecoder compositeDecoder, int i, Builder builder, boolean z) {
        int iW;
        compositeDecoder.getClass();
        builder.getClass();
        Object objM = compositeDecoder.m(getDescriptor(), i, this.keySerializer, null);
        if (z) {
            iW = compositeDecoder.w(getDescriptor());
            if (iW != i + 1) {
                ed0.d(oj5.k("Value must follow key in a map, index for key: ", i, ", returned index for value: ", iW));
                return;
            }
        } else {
            iW = i + 1;
        }
        builder.put(objM, (!builder.containsKey(objM) || (this.valueSerializer.getDescriptor().e() instanceof gk5)) ? compositeDecoder.m(getDescriptor(), iW, this.valueSerializer, null) : compositeDecoder.m(getDescriptor(), iW, this.valueSerializer, r04.I(objM, builder)));
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer, kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, Collection collection) {
        encoder.getClass();
        collectionSize(collection);
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderY = encoder.y(descriptor);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itCollectionIterator = collectionIterator(collection);
        int i = 0;
        while (itCollectionIterator.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itCollectionIterator.next();
            Key key = next.getKey();
            Value value = next.getValue();
            int i2 = i + 1;
            compositeEncoderY.x(getDescriptor(), i, getKeySerializer(), key);
            i += 2;
            compositeEncoderY.x(getDescriptor(), i2, getValueSerializer(), value);
        }
        compositeEncoderY.b(descriptor);
    }

    public /* synthetic */ MapLikeSerializer(KSerializer kSerializer, KSerializer kSerializer2, DefaultConstructorMarker defaultConstructorMarker) {
        this(kSerializer, kSerializer2);
    }
}
