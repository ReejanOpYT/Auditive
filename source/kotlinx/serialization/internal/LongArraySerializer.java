package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class LongArraySerializer extends PrimitiveArraySerializer<Long, long[], LongArrayBuilder> {
    public static final LongArraySerializer INSTANCE = new LongArraySerializer();

    private LongArraySerializer() {
        super(LongSerializer.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void readElement(CompositeDecoder compositeDecoder, int i, LongArrayBuilder longArrayBuilder, boolean z) {
        compositeDecoder.getClass();
        longArrayBuilder.getClass();
        long jH = compositeDecoder.h(getDescriptor(), i);
        longArrayBuilder.b(longArrayBuilder.d() + 1);
        long[] jArr = longArrayBuilder.a;
        int i2 = longArrayBuilder.b;
        longArrayBuilder.b = i2 + 1;
        jArr[i2] = jH;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public LongArrayBuilder toBuilder(long[] jArr) {
        jArr.getClass();
        LongArrayBuilder longArrayBuilder = new LongArrayBuilder();
        longArrayBuilder.a = jArr;
        longArrayBuilder.b = jArr.length;
        longArrayBuilder.b(10);
        return longArrayBuilder;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void writeContent(CompositeEncoder compositeEncoder, long[] jArr, int i) {
        compositeEncoder.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.C(getDescriptor(), i2, jArr[i2]);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public long[] empty() {
        return new long[0];
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public int collectionSize(long[] jArr) {
        jArr.getClass();
        return jArr.length;
    }
}
