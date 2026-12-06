package org.schabi.newpipe.extractor.utils.jsextractor;

import defpackage.hs6;
import org.schabi.newpipe.extractor.exceptions.ParsingException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaScriptExtractor {
    private JavaScriptExtractor() {
    }

    public static String matchToClosingBrace(String str, String str2) throws ParsingException {
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf < 0) {
            hs6.n("Start not found");
            return null;
        }
        String strSubstring = str.substring(str2.length() + iIndexOf);
        Lexer lexer = new Lexer(strSubstring);
        boolean z = false;
        while (true) {
            Lexer.ParsedToken nextToken = lexer.getNextToken();
            Token token = nextToken.token;
            if (token == Token.LC) {
                z = true;
            } else {
                if (z && lexer.isBalanced()) {
                    return strSubstring.substring(0, nextToken.end);
                }
                if (token == Token.EOF) {
                    hs6.n("Could not find matching braces");
                    return null;
                }
            }
        }
    }
}
