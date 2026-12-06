package org.schabi.newpipe.extractor.utils.jsextractor;

import defpackage.hs6;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.ScriptRuntime;
import org.schabi.newpipe.extractor.exceptions.ParsingException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
class EcmaScriptTokenStream {
    private static final char BYTE_ORDER_MARK = 65279;
    private static final int EOF_CHAR = -1;
    private static final char NUMERIC_SEPARATOR = '_';
    private static final int REPORT_NUMBER_FORMAT_ERROR = -2;
    private boolean dirtyLine;
    int lineno;
    private final String sourceString;
    private final boolean strictMode;
    private int stringBufferTop;
    int tokenBeg;
    int tokenEnd;
    private int ungetCursor;
    private char[] stringBuffer = new char[org.mozilla.javascript.Token.CASE];
    private final int[] ungetBuffer = new int[3];
    private int lineEndChar = -1;
    private int sourceCursor = 0;
    private int cursor = 0;

    public EcmaScriptTokenStream(String str, int i, boolean z) {
        this.sourceString = str;
        this.lineno = i;
        this.strictMode = z;
    }

    private void addToString(int i) {
        int i2 = this.stringBufferTop;
        char[] cArr = this.stringBuffer;
        if (i2 == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            this.stringBuffer = cArr2;
            cArr = cArr2;
        }
        cArr[i2] = (char) i;
        this.stringBufferTop = i2 + 1;
    }

    private int getChar(boolean z, boolean z2) {
        int i;
        int i2 = this.ungetCursor;
        if (i2 != 0) {
            this.cursor++;
            int[] iArr = this.ungetBuffer;
            int i3 = i2 - 1;
            this.ungetCursor = i3;
            return iArr[i3];
        }
        while (this.sourceCursor != this.sourceString.length()) {
            this.cursor++;
            String str = this.sourceString;
            int i4 = this.sourceCursor;
            this.sourceCursor = i4 + 1;
            char cCharAt = str.charAt(i4);
            if (!z2 && (i = this.lineEndChar) >= 0) {
                if (i == 13 && cCharAt == '\n') {
                    this.lineEndChar = 10;
                } else {
                    this.lineEndChar = -1;
                    this.lineno++;
                }
            }
            if (cCharAt <= 127) {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    this.lineEndChar = cCharAt;
                    return 10;
                }
            } else if (cCharAt != 65279) {
                if (!z || !isJSFormatChar(cCharAt)) {
                    if (ScriptRuntime.isJSLineTerminator(cCharAt)) {
                        this.lineEndChar = cCharAt;
                        return 10;
                    }
                }
            }
            return cCharAt;
        }
        return -1;
    }

    private int getCharIgnoreLineEnd() {
        return getChar(true, true);
    }

    private String getStringFromBuffer() {
        this.tokenEnd = this.cursor;
        return new String(this.stringBuffer, 0, this.stringBufferTop);
    }

    private static boolean isAlpha(int i) {
        if (i <= 90) {
            return 65 <= i;
        }
        return 97 <= i && i <= 122;
    }

    private static boolean isDigit(int i, int i2) {
        if (i == 10 && isDigit(i2)) {
            return true;
        }
        if (i == 16 && isHexDigit(i2)) {
            return true;
        }
        if (i == 8 && isOctalDigit(i2)) {
            return true;
        }
        return i == 2 && isDualDigit(i2);
    }

    private static boolean isDualDigit(int i) {
        return 48 == i || i == 49;
    }

    private static boolean isHexDigit(int i) {
        if (48 <= i && i <= 57) {
            return true;
        }
        if (97 > i || i > 102) {
            return 65 <= i && i <= 70;
        }
        return true;
    }

    private static boolean isJSFormatChar(int i) {
        return i > 127 && Character.getType((char) i) == 16;
    }

    private static boolean isJSSpace(int i) {
        if (i <= 127) {
            return i == 32 || i == 9 || i == 12 || i == 11;
        }
        return i == 160 || i == 65279 || Character.getType((char) i) == 12;
    }

    private static boolean isOctalDigit(int i) {
        return 48 <= i && i <= 55;
    }

    private boolean matchChar(int i) {
        int charIgnoreLineEnd = getCharIgnoreLineEnd();
        if (charIgnoreLineEnd == i) {
            this.tokenEnd = this.cursor;
            return true;
        }
        ungetCharIgnoreLineEnd(charIgnoreLineEnd);
        return false;
    }

    private int peekChar() {
        int i = getChar();
        ungetChar(i);
        return i;
    }

    private int readDigits(int i, int i2) {
        if (isDigit(i, i2)) {
            addToString(i2);
            i2 = getChar();
            if (i2 == -1) {
                return -1;
            }
            while (true) {
                if (i2 == 95) {
                    i2 = getChar();
                    if (i2 == 10 || i2 == -1) {
                        return REPORT_NUMBER_FORMAT_ERROR;
                    }
                    if (!isDigit(i, i2)) {
                        ungetChar(i2);
                        return 95;
                    }
                    addToString(95);
                } else if (isDigit(i, i2)) {
                    addToString(i2);
                    i2 = getChar();
                    if (i2 == -1) {
                        return -1;
                    }
                }
            }
        }
        return i2;
    }

    private void skipLine() {
        int i;
        do {
            i = getChar();
            if (i == -1) {
                break;
            }
        } while (i != 10);
        ungetChar(i);
        this.tokenEnd = this.cursor;
    }

    private Token stringToKeyword(String str) {
        return stringToKeywordForES(str, this.strictMode);
    }

    private static Token stringToKeywordForES(String str, boolean z) {
        str.getClass();
        switch (str) {
            case "delete":
                return Token.DELPROP;
            case "extends":
            case "enum":
            case "await":
            case "class":
            case "super":
                return Token.RESERVED;
            case "export":
                return Token.EXPORT;
            case "import":
                return Token.IMPORT;
            case "public":
            case "implements":
            case "static":
            case "package":
            case "protected":
            case "private":
            case "interface":
                if (z) {
                    return Token.RESERVED;
                }
                break;
            case "return":
                return Token.RETURN;
            case "switch":
                return Token.SWITCH;
            case "typeof":
                return Token.TYPEOF;
            case "finally":
                return Token.FINALLY;
            case "continue":
                return Token.CONTINUE;
            case "do":
                return Token.DO;
            case "if":
                return Token.IF;
            case "in":
                return Token.IN;
            case "for":
                return Token.FOR;
            case "let":
                return Token.LET;
            case "new":
                return Token.NEW;
            case "try":
                return Token.TRY;
            case "var":
                return Token.VAR;
            case "case":
                return Token.CASE;
            case "else":
                return Token.ELSE;
            case "null":
                return Token.NULL;
            case "this":
                return Token.THIS;
            case "true":
                return Token.TRUE;
            case "void":
                return Token.VOID;
            case "with":
                return Token.WITH;
            case "break":
                return Token.BREAK;
            case "catch":
                return Token.CATCH;
            case "const":
                return Token.CONST;
            case "false":
                return Token.FALSE;
            case "throw":
                return Token.THROW;
            case "while":
                return Token.WHILE;
            case "yield":
                return Token.YIELD;
            case "debugger":
                return Token.DEBUGGER;
            case "instanceof":
                return Token.INSTANCEOF;
            case "function":
                return Token.FUNCTION;
            case "default":
                return Token.DEFAULT;
        }
        return Token.EOF;
    }

    private void ungetChar(int i) {
        int i2 = this.ungetCursor;
        if (i2 != 0 && this.ungetBuffer[i2 - 1] == 10) {
            Kit.codeBug();
        }
        int[] iArr = this.ungetBuffer;
        int i3 = this.ungetCursor;
        this.ungetCursor = i3 + 1;
        iArr[i3] = i;
        this.cursor--;
    }

    private void ungetCharIgnoreLineEnd(int i) {
        int[] iArr = this.ungetBuffer;
        int i2 = this.ungetCursor;
        this.ungetCursor = i2 + 1;
        iArr[i2] = i;
        this.cursor--;
    }

    /* JADX WARN: Code duplicated, block: B:185:0x0228 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x022b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x030b  */
    /* JADX WARN: Code duplicated, block: B:460:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x0236 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:185:0x0228 -> B:181:0x021f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final org.schabi.newpipe.extractor.utils.jsextractor.Token getToken() throws org.schabi.newpipe.extractor.exceptions.ParsingException {
        /*
            Method dump skipped, instruction units count: 1298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.schabi.newpipe.extractor.utils.jsextractor.EcmaScriptTokenStream.getToken():org.schabi.newpipe.extractor.utils.jsextractor.Token");
    }

    public Token nextToken() throws ParsingException {
        Token token = getToken();
        while (true) {
            if (token != Token.EOL && token != Token.COMMENT) {
                return token;
            }
            token = getToken();
        }
    }

    public void readRegExp(Token token) throws ParsingException {
        int charIgnoreLineEnd;
        int i = this.tokenBeg;
        this.stringBufferTop = 0;
        if (token == Token.ASSIGN_DIV) {
            addToString(61);
        } else {
            if (token != Token.DIV) {
                Kit.codeBug();
            }
            if (peekChar() == 42) {
                this.tokenEnd = this.cursor - 1;
                hs6.n("msg.unterminated.re.lit");
                return;
            }
        }
        boolean z = false;
        while (true) {
            int i2 = getChar();
            if (i2 == 47 && !z) {
                while (true) {
                    charIgnoreLineEnd = getCharIgnoreLineEnd();
                    if ("gimysu".indexOf(charIgnoreLineEnd) == -1) {
                        break;
                    } else {
                        addToString(charIgnoreLineEnd);
                    }
                }
                if (isAlpha(charIgnoreLineEnd)) {
                    hs6.n("msg.invalid.re.flag");
                    return;
                } else {
                    ungetCharIgnoreLineEnd(charIgnoreLineEnd);
                    this.tokenEnd = i + this.stringBufferTop + 2;
                    return;
                }
            }
            if (i2 == 10 || i2 == -1) {
                hs6.n("msg.unterminated.re.lit");
                return;
            }
            if (i2 == 92) {
                addToString(i2);
                i2 = getChar();
                if (i2 == 10 || i2 == -1) {
                    hs6.n("msg.unterminated.re.lit");
                    return;
                }
            } else if (i2 == 91) {
                z = true;
            } else if (i2 == 93) {
                z = false;
            }
            addToString(i2);
        }
    }

    private int getCharIgnoreLineEnd(boolean z) {
        return getChar(z, true);
    }

    private static boolean isDigit(int i) {
        return 48 <= i && i <= 57;
    }

    private int getChar(boolean z) {
        return getChar(z, false);
    }

    private int getChar() {
        return getChar(true, false);
    }
}
