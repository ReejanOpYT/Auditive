package defpackage;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: loaded from: classes.dex */
public final class be3 {
    public static final char[] n = {'r', 'u', 'e'};
    public static final char[] o = {'a', 'l', 's', 'e'};
    public static final char[] p = {'u', 'l', 'l'};
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public final Reader h;
    public final char[] i;
    public int j;
    public final boolean k;
    public final StringBuilder l;
    public boolean m;

    public be3(InputStream inputStream) throws wd3 {
        Charset charsetForName;
        this.a = 1;
        this.i = new char[32768];
        this.l = new StringBuilder();
        if (!(inputStream instanceof BufferedInputStream) && !(inputStream instanceof ByteArrayInputStream)) {
            inputStream = new BufferedInputStream(inputStream);
        }
        inputStream.mark(4);
        try {
            int[] iArr = {inputStream.read(), inputStream.read(), inputStream.read(), inputStream.read()};
            int i = iArr[0];
            if (i != 239 || iArr[1] != 187 || iArr[2] != 191) {
                if (i == 0 && iArr[1] == 0 && iArr[2] == 254 && iArr[3] == 255) {
                    charsetForName = Charset.forName("UTF-32BE");
                } else if (i == 255 && iArr[1] == 254 && iArr[2] == 0 && iArr[3] == 0) {
                    charsetForName = Charset.forName("UTF-32LE");
                } else {
                    if (i == 254 && iArr[1] == 255) {
                        charsetForName = StandardCharsets.UTF_16BE;
                        inputStream.reset();
                    } else if (i == 255 && iArr[1] == 254) {
                        charsetForName = StandardCharsets.UTF_16LE;
                        inputStream.reset();
                    } else {
                        if (i == 0 && iArr[1] == 0 && iArr[2] == 0 && iArr[3] != 0) {
                            charsetForName = Charset.forName("UTF-32BE");
                        } else if (i != 0 && iArr[1] == 0 && iArr[2] == 0 && iArr[3] == 0) {
                            charsetForName = Charset.forName("UTF-32LE");
                        } else if (i == 0 && iArr[1] != 0 && iArr[2] == 0 && iArr[3] != 0) {
                            charsetForName = StandardCharsets.UTF_16BE;
                        } else if (i == 0 || iArr[1] != 0 || iArr[2] == 0 || iArr[3] != 0) {
                            inputStream.reset();
                            this.h = new ae3(inputStream);
                        } else {
                            charsetForName = StandardCharsets.UTF_16LE;
                        }
                        inputStream.reset();
                    }
                    inputStream.read();
                    inputStream.read();
                }
                this.h = new InputStreamReader(inputStream, charsetForName);
                this.k = false;
                i();
            }
            inputStream.reset();
            inputStream.read();
            inputStream.read();
            inputStream.read();
            this.h = new ae3(inputStream);
            this.k = true;
            i();
        } catch (IOException e) {
            throw new wd3("IOException while detecting charset", e);
        }
    }

    public static boolean j(int i) {
        return i == 32 || i == 10 || i == 13 || i == 9;
    }

    public final int a() {
        if (this.f) {
            return -1;
        }
        int i = this.g;
        char c = this.i[i];
        if (c == '\n') {
            this.a++;
            this.b = i + 1 + this.c;
            this.d = 0;
        }
        int i2 = i + 1;
        this.g = i2;
        if (i2 >= this.j) {
            this.f = k();
        }
        return c;
    }

    public final void b(char[] cArr, char c) throws wd3 {
        int i = 0;
        if (g(cArr.length) < cArr.length) {
            throw e(c, cArr, 0);
        }
        while (true) {
            int length = cArr.length;
            char[] cArr2 = this.i;
            if (i >= length) {
                h();
                byte b = this.f ? (byte) -1 : cArr2[this.g];
                if (b != 9 && b != 10 && b != 13 && b != 32 && b != 44 && b != 58 && b != 91 && b != 93 && b != 123 && b != 125) {
                    throw e(c, cArr, cArr.length);
                }
                return;
            }
            int i2 = this.g;
            this.g = i2 + 1;
            if (cArr2[i2] != cArr[i]) {
                throw e(c, cArr, i);
            }
            i++;
        }
    }

    public final void c() throws wd3 {
        char[] cArr;
        int i;
        StringBuilder sb = this.l;
        sb.setLength(0);
        while (true) {
            int i2 = 256;
            int iG = g(256);
            if (iG == 0) {
                throw f(null, "String was not terminated before end of input", true);
            }
            int i3 = 0;
            while (true) {
                cArr = this.i;
                if (i3 < iG) {
                    char cL = l();
                    if (j(cL) || cL == ':') {
                        sb.append(cArr, (this.g - i3) - 1, i3);
                        h();
                        return;
                    }
                    char c = ',';
                    char c2 = '}';
                    char c3 = '{';
                    boolean z = this.k;
                    if (cL == '\\' || (z && (cL & 128) != 0)) {
                        sb.append(cArr, (this.g - i3) - 1, i3);
                        this.g--;
                        while (true) {
                            int iG2 = g(i2);
                            if (iG2 == 0) {
                                throw f(null, "String was not terminated before end of input", true);
                            }
                            int i4 = this.g + iG2;
                            while (true) {
                                int i5 = this.g;
                                if (i5 >= i4) {
                                    int i6 = this.j;
                                    if (i5 > i6) {
                                        this.g = i6;
                                        throw f(null, "EOF encountered in the middle of a string escape", false);
                                    }
                                    i2 = 256;
                                    c = ',';
                                    c2 = '}';
                                    c3 = '{';
                                    break;
                                }
                                char cL2 = l();
                                if (z && (cL2 & 128) != 0) {
                                    d(cL2);
                                    break;
                                }
                                if (cL2 != '\t' && cL2 != '\n' && cL2 != '\r' && cL2 != ' ') {
                                    if (cL2 != c) {
                                        if (cL2 != ':') {
                                            if (cL2 != c3 && cL2 != c2) {
                                                switch (cL2) {
                                                    case Token.SEMI /* 91 */:
                                                    case Token.RB /* 93 */:
                                                        break;
                                                    case Token.LB /* 92 */:
                                                        int i7 = this.g;
                                                        if (i4 - i7 < 5) {
                                                            int iG3 = g(5);
                                                            i7 = this.g;
                                                            i4 = i7 + iG3;
                                                            if (cArr[i7] == 'u' && iG3 < 5) {
                                                                this.g = this.j;
                                                                throw f(null, "EOF encountered in the middle of a string escape", false);
                                                            }
                                                        }
                                                        this.g = i7 + 1;
                                                        char c4 = cArr[i7];
                                                        if (c4 != '\"' && c4 != '/') {
                                                            if (c4 != '\\') {
                                                                if (c4 == 'b') {
                                                                    c4 = '\b';
                                                                } else if (c4 == 'f') {
                                                                    c4 = '\f';
                                                                } else if (c4 == 'n') {
                                                                    c4 = '\n';
                                                                } else if (c4 == 'r') {
                                                                    c4 = '\r';
                                                                } else if (c4 == 't') {
                                                                    sb.append('\t');
                                                                } else {
                                                                    if (c4 != 'u') {
                                                                        throw f(null, "Invalid escape: \\" + c4, false);
                                                                    }
                                                                    int i8 = 0;
                                                                    for (int i9 = 0; i9 < 4; i9++) {
                                                                        int i10 = i8 << 4;
                                                                        int i11 = this.g;
                                                                        this.g = i11 + 1;
                                                                        char c5 = cArr[i11];
                                                                        if (c5 >= '0' && c5 <= '9') {
                                                                            i = c5 - '0';
                                                                        } else if (c5 >= 'A' && c5 <= 'F') {
                                                                            i = c5 - '7';
                                                                        } else {
                                                                            if (c5 < 'a' || c5 > 'f') {
                                                                                StringBuilder sb2 = new StringBuilder("Expected unicode hex escape character: ");
                                                                                sb2.append(c5);
                                                                                sb2.append(" (");
                                                                                sb2.append((int) c5);
                                                                                sb2.append(")");
                                                                                throw f(null, sb2.toString(), false);
                                                                            }
                                                                            i = c5 - 'W';
                                                                        }
                                                                        i8 = i10 | i;
                                                                    }
                                                                    c4 = (char) i8;
                                                                }
                                                            }
                                                            i2 = 256;
                                                            c = ',';
                                                            c2 = '}';
                                                            c3 = '{';
                                                            break;
                                                        }
                                                        sb.append(c4);
                                                        i2 = 256;
                                                        c = ',';
                                                        c2 = '}';
                                                        c3 = '{';
                                                        break;
                                                    default:
                                                        sb.append(cL2);
                                                        i2 = 256;
                                                        c = ',';
                                                        c2 = '}';
                                                        c3 = '{';
                                                        break;
                                                }
                                            }
                                        }
                                    }
                                    throw f(null, "Invalid character in semi-string: " + cL2, false);
                                }
                                h();
                                return;
                            }
                        }
                    }
                    if (cL == '[' || cL == ']' || cL == '{' || cL == '}' || cL == ',') {
                        throw f(null, "Invalid character in semi-string: " + cL, false);
                    }
                    i3++;
                }
            }
            sb.append(cArr, this.g - iG, iG);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0196 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0197  */
    public final void d(char c) throws wd3 {
        int i;
        g(5);
        int i2 = c & 240;
        if (i2 == 128 || i2 == 144 || i2 == 160 || i2 == 176) {
            throw f(null, "Illegal UTF-8 continuation byte: 0x" + Integer.toHexString(c & 255), false);
        }
        StringBuilder sb = this.l;
        char[] cArr = this.i;
        if (i2 != 192) {
            if (i2 != 208) {
                if (i2 == 224) {
                    int i3 = this.g;
                    int i4 = i3 + 1;
                    this.g = i4;
                    int i5 = ((c & 15) << 12) | ((cArr[i3] & '?') << 6);
                    this.g = i3 + 2;
                    char c2 = (char) (i5 | (cArr[i4] & '?'));
                    this.d += 2;
                    if ((c2 >= 55296 && c2 <= 56319) || (c2 >= 56320 && c2 <= 57343)) {
                        throw f(null, "Illegal UTF-8 codepoint: 0x" + Integer.toHexString(c2), false);
                    }
                    sb.append(c2);
                } else if (i2 == 240) {
                    if ((c & 15) >= 5) {
                        throw f(null, "Illegal UTF-8 byte: 0x" + Integer.toHexString(c & 255), false);
                    }
                    int i6 = (c & '\f') >> 2;
                    if (i6 == 0 || i6 == 1) {
                        int i7 = this.g;
                        int i8 = i7 + 1;
                        this.g = i8;
                        int i9 = ((c & 7) << 18) | ((cArr[i7] & '?') << 12);
                        int i10 = i7 + 2;
                        this.g = i10;
                        int i11 = i9 | ((cArr[i8] & '?') << 6);
                        this.g = i7 + 3;
                        sb.appendCodePoint(i11 | (cArr[i10] & '?'));
                        i = this.d + 3;
                    } else {
                        if (i6 == 2) {
                            int i12 = this.g;
                            int i13 = i12 + 1;
                            this.g = i13;
                            int i14 = ((c & 3) << 24) | ((cArr[i12] & '?') << 18);
                            int i15 = i12 + 2;
                            this.g = i15;
                            int i16 = i14 | ((cArr[i13] & '?') << 12);
                            int i17 = i12 + 3;
                            this.g = i17;
                            int i18 = i16 | ((cArr[i15] & '?') << 6);
                            this.g = i12 + 4;
                            throw f(null, "Unable to represent codepoint 0x" + Integer.toHexString(i18 | (cArr[i17] & '?')) + " in a Java string", false);
                        }
                        if (i6 == 3) {
                            int i19 = this.g;
                            int i20 = i19 + 1;
                            this.g = i20;
                            int i21 = ((c & 1) << 30) | ((cArr[i19] & '?') << 24);
                            int i22 = i19 + 2;
                            this.g = i22;
                            int i23 = i21 | ((cArr[i20] & '?') << 18);
                            int i24 = i19 + 3;
                            this.g = i24;
                            int i25 = i23 | ((cArr[i22] & '?') << 12);
                            int i26 = i19 + 4;
                            this.g = i26;
                            int i27 = i25 | ((cArr[i24] & '?') << 6);
                            this.g = i19 + 5;
                            throw f(null, "Unable to represent codepoint 0x" + Integer.toHexString(i27 | (cArr[i26] & '?')) + " in a Java string", false);
                        }
                    }
                }
                if (this.g > this.j) {
                    throw f(null, "UTF-8 codepoint was truncated", false);
                }
            }
            this.d = i;
            if (this.g > this.j) {
                throw f(null, "UTF-8 codepoint was truncated", false);
            }
        }
        if ((c & 14) == 0) {
            throw f(null, "Illegal UTF-8 byte: 0x" + Integer.toHexString(c & 255), false);
        }
        int i28 = this.g;
        this.g = i28 + 1;
        sb.append((char) (((c & 31) << 6) | (cArr[i28] & '?')));
        i = this.d + 1;
        this.d = i;
        if (this.g > this.j) {
            throw f(null, "UTF-8 codepoint was truncated", false);
        }
    }

    public final wd3 e(char c, char[] cArr, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        String str = VideoStream.RESOLUTION_UNKNOWN;
        sb.append(cArr == null ? VideoStream.RESOLUTION_UNKNOWN : new String(cArr, 0, i));
        StringBuilder sb2 = new StringBuilder(sb.toString());
        while (true) {
            byte b = this.f ? (byte) -1 : this.i[this.g];
            if (((b < 65 || b > 90) && (b < 97 || b > 122)) || sb2.length() >= 15) {
                break;
            }
            sb2.append((char) a());
        }
        StringBuilder sb3 = new StringBuilder("Unexpected token '");
        sb3.append((Object) sb2);
        sb3.append("'");
        if (cArr != null) {
            str = ". Did you mean '" + c + new String(cArr) + "'?";
        }
        sb3.append(str);
        return f(null, sb3.toString(), true);
    }

    public final wd3 f(Exception exc, String str, boolean z) {
        if (z) {
            return new wd3(str + " on line " + this.a + ", char " + this.e, exc);
        }
        return new wd3(str + " on line " + this.a + ", char " + Math.max(1, ((this.g + this.c) - this.b) - this.d), exc);
    }

    public final int g(int i) throws wd3 {
        int i2;
        int i3 = this.j;
        int i4 = i3 - i;
        int i5 = this.g;
        if (i4 >= i5) {
            return i;
        }
        char[] cArr = this.i;
        if (i5 > 0) {
            this.c += i5;
            int i6 = i3 - i5;
            this.j = i6;
            System.arraycopy(cArr, i5, cArr, 0, i6);
            this.g = 0;
        }
        do {
            try {
                int length = cArr.length;
                int i7 = this.j;
                if (length <= i7) {
                    throw new IOException("Unexpected internal error");
                }
                int i8 = this.h.read(cArr, i7, cArr.length - i7);
                int i9 = this.j;
                if (i8 <= 0) {
                    return i9 - this.g;
                }
                i2 = i9 + i8;
                this.j = i2;
            } catch (IOException e) {
                throw f(e, "IOException", true);
            }
        } while (i2 <= i);
        return i2 - this.g;
    }

    public final void h() {
        if (this.g >= this.j) {
            this.f = k();
        }
    }

    public final void i() throws wd3 {
        int iG;
        this.f = k();
        do {
            iG = g(256);
            for (int i = 0; i < iG; i++) {
                char c = this.i[this.g];
                if (!j(c)) {
                    h();
                    return;
                }
                if (c == '\n') {
                    this.a++;
                    this.b = this.g + 1 + this.c;
                    this.d = 0;
                }
                this.g++;
            }
        } while (iG > 0);
        this.f = true;
    }

    public final boolean k() throws wd3 {
        try {
            Reader reader = this.h;
            char[] cArr = this.i;
            int i = reader.read(cArr, 0, cArr.length);
            if (i <= 0) {
                return true;
            }
            this.c += this.j;
            this.g = 0;
            this.j = i;
            return false;
        } catch (IOException e) {
            throw f(e, "IOException", true);
        }
    }

    public final char l() throws wd3 {
        int i = this.g;
        this.g = i + 1;
        char c = this.i[i];
        if (c >= ' ') {
            return c;
        }
        if (c == '\n') {
            this.a++;
            this.b = i + 2 + this.c;
            this.d = 0;
        }
        throw f(null, "Strings may not contain control characters: 0x" + Integer.toString(c, 16), false);
    }

    public be3(StringReader stringReader) throws wd3 {
        this.a = 1;
        this.i = new char[32768];
        this.l = new StringBuilder();
        this.h = stringReader;
        this.k = false;
        i();
    }
}
