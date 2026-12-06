package org.jsoup.parser;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements CharacterReader.CharPredicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ char[] b;

    public /* synthetic */ b(char[] cArr, byte b) {
        this.a = b;
        this.b = cArr;
    }

    @Override // org.jsoup.parser.CharacterReader.CharPredicate
    public final boolean test(char c) {
        byte b = this.a;
        char[] cArr = this.b;
        switch (b) {
            case 0:
                return CharacterReader.lambda$consumeToAny$2(cArr, c);
            default:
                return CharacterReader.lambda$consumeToAnySorted$3(cArr, c);
        }
    }
}
