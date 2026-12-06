package kotlinx.serialization.internal;

import defpackage.hi7;
import defpackage.ii7;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ULongArraySerializer extends PrimitiveArraySerializer<hi7, ii7, ULongArrayBuilder> {
    public static final ULongArraySerializer INSTANCE = new ULongArraySerializer();

    private ULongArraySerializer() {
        super(ULongSerializer.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* synthetic */ int collectionSize(Object obj) {
        return m171collectionSizeQwZRm1k(((ii7) obj).i);
    }

    /* JADX INFO: renamed from: collectionSize-QwZRm1k, reason: not valid java name */
    public int m171collectionSizeQwZRm1k(long[] jArr) {
        jArr.getClass();
        return jArr.length;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public /* synthetic */ ii7 empty() {
        return new ii7(m172emptyY2RjT0g());
    }

    /* JADX INFO: renamed from: empty-Y2RjT0g, reason: not valid java name */
    public long[] m172emptyY2RjT0g() {
        return new long[0];
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void readElement(CompositeDecoder compositeDecoder, int i, ULongArrayBuilder uLongArrayBuilder, boolean z) {
        compositeDecoder.getClass();
        uLongArrayBuilder.getClass();
        long jQ = compositeDecoder.z(getDescriptor(), i).q();
        uLongArrayBuilder.b(uLongArrayBuilder.d() + 1);
        long[] jArr = uLongArrayBuilder.a;
        int i2 = uLongArrayBuilder.b;
        uLongArrayBuilder.b = i2 + 1;
        jArr[i2] = jQ;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* synthetic */ Object toBuilder(Object obj) {
        return m173toBuilderQwZRm1k(((ii7) obj).i);
    }

    /* JADX INFO: renamed from: toBuilder-QwZRm1k, reason: not valid java name */
    public ULongArrayBuilder m173toBuilderQwZRm1k(long[] jArr) {
        jArr.getClass();
        ULongArrayBuilder uLongArrayBuilder = new ULongArrayBuilder();
        uLongArrayBuilder.a = jArr;
        uLongArrayBuilder.b = jArr.length;
        uLongArrayBuilder.b(10);
        return uLongArrayBuilder;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public /* synthetic */ void writeContent(CompositeEncoder compositeEncoder, ii7 ii7Var, int i) {
        m174writeContent0q3Fkuo(compositeEncoder, ii7Var.i, i);
    }

    /* JADX INFO: renamed from: writeContent-0q3Fkuo, reason: not valid java name */
    public void m174writeContent0q3Fkuo(CompositeEncoder compositeEncoder, long[] jArr, int i) {
        compositeEncoder.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.h(getDescriptor(), i2).B(jArr[i2]);
        }
    }
}
