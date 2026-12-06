package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class CharArraySerializer extends PrimitiveArraySerializer<Character, char[], CharArrayBuilder> {
    public static final CharArraySerializer INSTANCE = new CharArraySerializer();

    private CharArraySerializer() {
        super(CharSerializer.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void readElement(CompositeDecoder compositeDecoder, int i, CharArrayBuilder charArrayBuilder, boolean z) {
        compositeDecoder.getClass();
        charArrayBuilder.getClass();
        char cO = compositeDecoder.o(getDescriptor(), i);
        charArrayBuilder.b(charArrayBuilder.d() + 1);
        char[] cArr = charArrayBuilder.a;
        int i2 = charArrayBuilder.b;
        charArrayBuilder.b = i2 + 1;
        cArr[i2] = cO;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public CharArrayBuilder toBuilder(char[] cArr) {
        cArr.getClass();
        CharArrayBuilder charArrayBuilder = new CharArrayBuilder();
        charArrayBuilder.a = cArr;
        charArrayBuilder.b = cArr.length;
        charArrayBuilder.b(10);
        return charArrayBuilder;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void writeContent(CompositeEncoder compositeEncoder, char[] cArr, int i) {
        compositeEncoder.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.E(getDescriptor(), i2, cArr[i2]);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public char[] empty() {
        return new char[0];
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public int collectionSize(char[] cArr) {
        cArr.getClass();
        return cArr.length;
    }
}
