package org.jsoup.parser;

import org.jsoup.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements CharacterReader.CharPredicate {
    public final /* synthetic */ byte a;

    public /* synthetic */ a(byte b) {
        this.a = b;
    }

    @Override // org.jsoup.parser.CharacterReader.CharPredicate
    public final boolean test(char c) {
        switch (this.a) {
            case 0:
                return Character.isLetter(c);
            case 1:
                return CharacterReader.lambda$consumeRawData$6(c);
            case 2:
                return CharacterReader.lambda$consumeTagName$7(c);
            case 3:
                return CharacterReader.lambda$consumeData$4(c);
            case 4:
                return CharacterReader.lambda$consumeDigitSequence$8(c);
            case 5:
                return StringUtil.isHexDigit(c);
            case 6:
                return TokenQueue.isIdent(c);
            default:
                return StringUtil.isWhitespace(c);
        }
    }
}
