package kotlinx.serialization.internal;

import defpackage.fi7;
import defpackage.gi7;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class UIntArraySerializer extends PrimitiveArraySerializer<fi7, gi7, UIntArrayBuilder> {
    public static final UIntArraySerializer INSTANCE = new UIntArraySerializer();

    private UIntArraySerializer() {
        super(UIntSerializer.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* synthetic */ int collectionSize(Object obj) {
        return m165collectionSizeajY9A(((gi7) obj).i);
    }

    /* JADX INFO: renamed from: collectionSize--ajY-9A, reason: not valid java name */
    public int m165collectionSizeajY9A(int[] iArr) {
        iArr.getClass();
        return iArr.length;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public /* synthetic */ gi7 empty() {
        return new gi7(m166emptyhP7Qyg());
    }

    /* JADX INFO: renamed from: empty--hP7Qyg, reason: not valid java name */
    public int[] m166emptyhP7Qyg() {
        return new int[0];
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void readElement(CompositeDecoder compositeDecoder, int i, UIntArrayBuilder uIntArrayBuilder, boolean z) {
        compositeDecoder.getClass();
        uIntArrayBuilder.getClass();
        int iJ = compositeDecoder.z(getDescriptor(), i).j();
        uIntArrayBuilder.b(uIntArrayBuilder.d() + 1);
        int[] iArr = uIntArrayBuilder.a;
        int i2 = uIntArrayBuilder.b;
        uIntArrayBuilder.b = i2 + 1;
        iArr[i2] = iJ;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* synthetic */ Object toBuilder(Object obj) {
        return m167toBuilderajY9A(((gi7) obj).i);
    }

    /* JADX INFO: renamed from: toBuilder--ajY-9A, reason: not valid java name */
    public UIntArrayBuilder m167toBuilderajY9A(int[] iArr) {
        iArr.getClass();
        UIntArrayBuilder uIntArrayBuilder = new UIntArrayBuilder();
        uIntArrayBuilder.a = iArr;
        uIntArrayBuilder.b = iArr.length;
        uIntArrayBuilder.b(10);
        return uIntArrayBuilder;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public /* synthetic */ void writeContent(CompositeEncoder compositeEncoder, gi7 gi7Var, int i) {
        m168writeContentCPlH8fI(compositeEncoder, gi7Var.i, i);
    }

    /* JADX INFO: renamed from: writeContent-CPlH8fI, reason: not valid java name */
    public void m168writeContentCPlH8fI(CompositeEncoder compositeEncoder, int[] iArr, int i) {
        compositeEncoder.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.h(getDescriptor(), i2).v(iArr[i2]);
        }
    }
}
