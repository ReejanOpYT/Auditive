package org.mozilla.classfile;

import defpackage.cr4;
import defpackage.ed0;
import defpackage.fl0;
import defpackage.gl0;
import defpackage.gl7;
import defpackage.gn4;
import defpackage.hl0;
import defpackage.il0;
import defpackage.jl0;
import defpackage.kl0;
import defpackage.mx6;
import defpackage.oj5;
import defpackage.ow1;
import defpackage.vv0;
import defpackage.w42;
import defpackage.wv0;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ClassFileWriter {
    public static final short ACC_ABSTRACT = 1024;
    public static final short ACC_FINAL = 16;
    public static final short ACC_NATIVE = 256;
    public static final short ACC_PRIVATE = 2;
    public static final short ACC_PROTECTED = 4;
    public static final short ACC_PUBLIC = 1;
    public static final short ACC_STATIC = 8;
    public static final short ACC_SUPER = 32;
    public static final short ACC_SYNCHRONIZED = 32;
    public static final short ACC_TRANSIENT = 128;
    public static final short ACC_VOLATILE = 64;
    private static final boolean DEBUGCODE = false;
    private static final boolean DEBUGLABELS = false;
    private static final boolean DEBUGSTACK = false;
    private static final int ExceptionTableSize = 4;
    private static final int FileHeaderConstant = -889275714;
    private static final boolean GenerateStackMap;
    private static final int LineNumberTableSize = 16;
    private static final int MIN_FIXUP_TABLE_SIZE = 40;
    private static final int MIN_LABEL_TABLE_SIZE = 32;
    private static final int MajorVersion;
    private static final int MinorVersion;
    private static final int SuperBlockStartsSize = 4;
    private String generatedClassName;
    private ArrayList<hl0> itsBootstrapMethods;
    private int itsCodeBufferTop;
    private wv0 itsConstantPool;
    private gl0 itsCurrentMethod;
    private ow1[] itsExceptionTable;
    private int itsExceptionTableTop;
    private long[] itsFixupTable;
    private int itsFixupTableTop;
    private int itsFlags;
    private int[] itsLabelTable;
    private int itsLabelTableTop;
    private int[] itsLineNumberTable;
    private int itsLineNumberTableTop;
    private int itsMaxLocals;
    private int itsMaxStack;
    private int itsSourceFileNameIndex;
    private int itsStackTop;
    private int itsSuperClassIndex;
    private int itsThisClassIndex;
    private ArrayList<int[]> itsVarDescriptors;
    private int[] itsSuperBlockStarts = null;
    private int itsSuperBlockStartsTop = 0;
    private HashMap<Integer, Integer> itsJumpFroms = null;
    private byte[] itsCodeBuffer = new byte[256];
    private ArrayList<gl0> itsMethods = new ArrayList<>();
    private ArrayList<fl0> itsFields = new ArrayList<>();
    private ArrayList<Short> itsInterfaces = new ArrayList<>();
    private int itsBootstrapMethodsLength = 0;
    private char[] tmpCharBuffer = new char[64];

    /* JADX WARN: Code duplicated, block: B:48:0x0077  */
    static {
        int i;
        int i2 = 48;
        try {
            try {
                InputStream classFile = readClassFile();
                try {
                    try {
                        if (classFile != null) {
                            byte[] bArr = new byte[8];
                            int i3 = 0;
                            while (i3 < 8) {
                                int i4 = classFile.read(bArr, i3, 8 - i3);
                                if (i4 < 0) {
                                    throw new IOException();
                                }
                                i3 += i4;
                            }
                            i = (bArr[4] << 8) | (bArr[5] & 255);
                            try {
                                i2 = (bArr[7] & 255) | (bArr[6] << 8);
                            } catch (Throwable th) {
                                th = th;
                                if (classFile != null) {
                                    try {
                                        classFile.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } else {
                            System.err.println("Warning: Unable to read ClassFileWriter.class, using default bytecode version");
                            i = 0;
                        }
                        if (classFile != null) {
                            classFile.close();
                        }
                        MinorVersion = i;
                        MajorVersion = i2;
                        GenerateStackMap = i2 >= 50;
                    } catch (IOException unused) {
                        throw new AssertionError("Can't read ClassFileWriter.class to get bytecode version");
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                MinorVersion = 0;
                MajorVersion = 48;
                GenerateStackMap = 48 >= 50;
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th5) {
            th = th5;
            MinorVersion = 0;
            MajorVersion = 48;
            GenerateStackMap = 48 >= 50;
            throw th;
        }
    }

    public ClassFileWriter(String str, String str2, String str3) {
        this.generatedClassName = str;
        wv0 wv0Var = new wv0(this);
        this.itsConstantPool = wv0Var;
        this.itsThisClassIndex = wv0Var.a(str);
        this.itsSuperClassIndex = this.itsConstantPool.a(str2);
        if (str3 != null) {
            this.itsSourceFileNameIndex = this.itsConstantPool.j(str3);
        }
        this.itsFlags = 33;
    }

    private void addLabelFixup(int i, int i2) {
        if (i >= 0) {
            ed0.j("Bad label, no biscuit");
            return;
        }
        int i3 = i & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        if (i3 >= this.itsLabelTableTop) {
            ed0.j("Bad label");
            return;
        }
        int i4 = this.itsFixupTableTop;
        long[] jArr = this.itsFixupTable;
        if (jArr == null || i4 == jArr.length) {
            if (jArr == null) {
                jArr = new long[40];
                this.itsFixupTable = jArr;
            } else {
                long[] jArr2 = new long[jArr.length * 2];
                System.arraycopy(jArr, 0, jArr2, 0, i4);
                this.itsFixupTable = jArr2;
                jArr = jArr2;
            }
        }
        this.itsFixupTableTop = i4 + 1;
        jArr[i4] = (((long) i3) << 32) | ((long) i2);
    }

    private int addReservedCodeSpace(int i) {
        if (this.itsCurrentMethod == null) {
            ed0.j("No method to add to");
            return 0;
        }
        int i2 = this.itsCodeBufferTop;
        int i3 = i + i2;
        byte[] bArr = this.itsCodeBuffer;
        if (i3 > bArr.length) {
            int length = bArr.length * 2;
            if (i3 > length) {
                length = i3;
            }
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.itsCodeBuffer = bArr2;
        }
        this.itsCodeBufferTop = i3;
        return i2;
    }

    private void addSuperBlockStart(int i) {
        if (GenerateStackMap) {
            int[] iArr = this.itsSuperBlockStarts;
            if (iArr == null) {
                iArr = new int[4];
                this.itsSuperBlockStarts = iArr;
            } else {
                int length = iArr.length;
                int i2 = this.itsSuperBlockStartsTop;
                if (length == i2) {
                    int[] iArr2 = new int[i2 * 2];
                    System.arraycopy(iArr, 0, iArr2, 0, i2);
                    this.itsSuperBlockStarts = iArr2;
                    iArr = iArr2;
                }
            }
            int i3 = this.itsSuperBlockStartsTop;
            this.itsSuperBlockStartsTop = i3 + 1;
            iArr[i3] = i;
        }
    }

    private void addToCodeBuffer(int i) {
        this.itsCodeBuffer[addReservedCodeSpace(1)] = (byte) i;
    }

    private void addToCodeInt16(int i) {
        putInt16(i, this.itsCodeBuffer, addReservedCodeSpace(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static char arrayTypeToName(int i) {
        switch (i) {
            case 4:
                return 'Z';
            case 5:
                return 'C';
            case 6:
                return 'F';
            case 7:
                return 'D';
            case 8:
                return 'B';
            case 9:
                return 'S';
            case 10:
                return 'I';
            case 11:
                return 'J';
            default:
                ed0.j("bad operand");
                return (char) 0;
        }
    }

    private static void badStack(int i) {
        throw new IllegalStateException(i < 0 ? gn4.l(i, "Stack underflow: ") : gn4.l(i, "Too big stack: "));
    }

    private static String bytecodeStr(int i) {
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    private static String classDescriptorToInternalName(String str) {
        return str.substring(1, str.length() - 1);
    }

    public static String classNameToSignature(String str) {
        int length = str.length();
        int i = length + 1;
        int i2 = length + 2;
        char[] cArr = new char[i2];
        cArr[0] = 'L';
        cArr[i] = ';';
        str.getChars(0, length, cArr, 1);
        for (int i3 = 1; i3 != i; i3++) {
            if (cArr[i3] == '.') {
                cArr[i3] = '/';
            }
        }
        return new String(cArr, 0, i2);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    private int[] createInitialLocals() {
        int i;
        int iG;
        int i2;
        int[] iArr = new int[this.itsMaxLocals];
        gl0 gl0Var = this.itsCurrentMethod;
        if ((gl0Var.e & 8) == 0) {
            if ("<init>".equals(gl0Var.a)) {
                iArr[0] = 6;
            } else {
                iArr[0] = gl7.c(this.itsThisClassIndex);
            }
            i = 1;
        } else {
            i = 0;
        }
        String str = this.itsCurrentMethod.b;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(41);
        if (iIndexOf != 0 || iIndexOf2 < 0) {
            ed0.j("bad method type");
            return null;
        }
        int i3 = iIndexOf + 1;
        StringBuilder sb = new StringBuilder();
        while (i3 < iIndexOf2) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != 'F') {
                if (cCharAt == 'L') {
                    int iIndexOf3 = str.indexOf(59, i3) + 1;
                    sb.append(str.substring(i3, iIndexOf3));
                    i3 = iIndexOf3;
                } else if (cCharAt != 'S' && cCharAt != 'I' && cCharAt != 'J' && cCharAt != 'Z') {
                    if (cCharAt != '[') {
                        switch (cCharAt) {
                        }
                    } else {
                        sb.append('[');
                        i3++;
                    }
                }
                iG = gl7.g(descriptorToInternalName(sb.toString()), this.itsConstantPool);
                i2 = i + 1;
                iArr[i] = iG;
                if (gl7.k(iG)) {
                    i += 2;
                } else {
                    i = i2;
                }
                sb.setLength(0);
            }
            sb.append(str.charAt(i3));
            i3++;
            iG = gl7.g(descriptorToInternalName(sb.toString()), this.itsConstantPool);
            i2 = i + 1;
            iArr[i] = iG;
            if (gl7.k(iG)) {
                i += 2;
            } else {
                i = i2;
            }
            sb.setLength(0);
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String descriptorToInternalName(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 'F') {
            return str;
        }
        if (cCharAt == 'L') {
            return classDescriptorToInternalName(str);
        }
        if (cCharAt == 'S' || cCharAt == 'V' || cCharAt == 'I' || cCharAt == 'J' || cCharAt == 'Z' || cCharAt == '[') {
            return str;
        }
        switch (cCharAt) {
            case Token.ENUM_INIT_VALUES_IN_ORDER /* 66 */:
            case Token.ENUM_NEXT /* 67 */:
            case Token.ENUM_ID /* 68 */:
                return str;
            default:
                ed0.j("bad descriptor:".concat(str));
                return null;
        }
    }

    private void finalizeSuperBlockStarts() {
        if (GenerateStackMap) {
            for (int i = 0; i < this.itsExceptionTableTop; i++) {
                addSuperBlockStart(getLabelPC(this.itsExceptionTable[i].c));
            }
            Arrays.sort(this.itsSuperBlockStarts, 0, this.itsSuperBlockStartsTop);
            int i2 = this.itsSuperBlockStarts[0];
            int i3 = 1;
            for (int i4 = 1; i4 < this.itsSuperBlockStartsTop; i4++) {
                int[] iArr = this.itsSuperBlockStarts;
                int i5 = iArr[i4];
                if (i2 != i5) {
                    if (i3 != i4) {
                        iArr[i3] = i5;
                    }
                    i3++;
                    i2 = i5;
                }
            }
            this.itsSuperBlockStartsTop = i3;
            if (this.itsSuperBlockStarts[i3 - 1] == this.itsCodeBufferTop) {
                this.itsSuperBlockStartsTop = i3 - 1;
            }
        }
    }

    private void fixLabelGotos() {
        byte[] bArr = this.itsCodeBuffer;
        for (int i = 0; i < this.itsFixupTableTop; i++) {
            long j = this.itsFixupTable[i];
            int i2 = (int) (j >> 32);
            int i3 = (int) j;
            int i4 = this.itsLabelTable[i2];
            if (i4 == -1) {
                cr4.h("unlocated label");
                return;
            }
            addSuperBlockStart(i4);
            int i5 = i3 - 1;
            this.itsJumpFroms.put(Integer.valueOf(i4), Integer.valueOf(i5));
            int i6 = i4 - i5;
            if (((short) i6) != i6) {
                throw new il0("Program too complex: too big jump offset");
            }
            bArr[i3] = (byte) (i6 >> 8);
            bArr[i3 + 1] = (byte) i6;
        }
        this.itsFixupTableTop = 0;
    }

    public static String getSlashedForm(String str) {
        return str.replace('.', '/');
    }

    private int getWriteSize() {
        if (this.itsSourceFileNameIndex != 0) {
            this.itsConstantPool.j("SourceFile");
        }
        int size = (this.itsInterfaces.size() * 2) + this.itsConstantPool.h + 18 + 2;
        int i = 0;
        while (true) {
            int i2 = 8;
            if (i >= this.itsFields.size()) {
                break;
            }
            if (this.itsFields.get(i).d) {
                i2 = 16;
            }
            size += i2;
            i++;
        }
        int length = size + 2;
        for (int i3 = 0; i3 < this.itsMethods.size(); i3++) {
            length += this.itsMethods.get(i3).f.length + 8;
        }
        int i4 = length + 2;
        if (this.itsSourceFileNameIndex != 0) {
            i4 = length + 10;
        }
        return this.itsBootstrapMethods != null ? i4 + 8 + this.itsBootstrapMethodsLength : i4;
    }

    private static int opcodeCount(int i) {
        if (i == 254 || i == 255) {
            return 0;
        }
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case Token.GETPROP /* 33 */:
            case Token.GETPROPNOWARN /* 34 */:
            case 35:
            case Token.GETPROPNOWARN_SUPER /* 36 */:
            case Token.SETPROP /* 37 */:
            case Token.SETPROP_SUPER /* 38 */:
            case Token.GETELEM /* 39 */:
            case 40:
            case Token.SETELEM /* 41 */:
            case 42:
            case 43:
            case 44:
            case Token.NUMBER /* 45 */:
            case 46:
            case Token.NULL /* 47 */:
            case Token.THIS /* 48 */:
            case Token.FALSE /* 49 */:
            case Token.TRUE /* 50 */:
            case Token.SHEQ /* 51 */:
            case Token.SHNE /* 52 */:
            case Token.REGEXP /* 53 */:
            case 59:
            case Token.GETVAR /* 60 */:
            case Token.SETVAR /* 61 */:
            case 62:
            case Token.ENUM_INIT_KEYS /* 63 */:
            case 64:
            case Token.ENUM_INIT_ARRAY /* 65 */:
            case Token.ENUM_INIT_VALUES_IN_ORDER /* 66 */:
            case Token.ENUM_NEXT /* 67 */:
            case Token.ENUM_ID /* 68 */:
            case Token.THISFN /* 69 */:
            case Token.RETURN_RESULT /* 70 */:
            case Token.ARRAYLIT /* 71 */:
            case Token.OBJECTLIT /* 72 */:
            case Token.GET_REF /* 73 */:
            case Token.SET_REF /* 74 */:
            case Token.DEL_REF /* 75 */:
            case Token.REF_CALL /* 76 */:
            case Token.REF_SPECIAL /* 77 */:
            case Token.YIELD /* 78 */:
            case Token.SUPER /* 79 */:
            case Token.STRICT_SETNAME /* 80 */:
            case Token.EXP /* 81 */:
            case Token.DEFAULTNAMESPACE /* 82 */:
            case Token.ESCXMLATTR /* 83 */:
            case Token.ESCXMLTEXT /* 84 */:
            case Token.REF_MEMBER /* 85 */:
            case Token.REF_NS_MEMBER /* 86 */:
            case Token.REF_NAME /* 87 */:
            case Token.REF_NS_NAME /* 88 */:
            case 89:
            case Token.TRY /* 90 */:
            case Token.SEMI /* 91 */:
            case Token.LB /* 92 */:
            case Token.RB /* 93 */:
            case Token.LC /* 94 */:
            case Token.RC /* 95 */:
            case Token.LP /* 96 */:
            case Token.RP /* 97 */:
            case Token.COMMA /* 98 */:
            case 99:
            case 100:
            case Token.ASSIGN_LOGICAL_OR /* 101 */:
            case Token.ASSIGN_BITXOR /* 102 */:
            case Token.ASSIGN_BITAND /* 103 */:
            case Token.ASSIGN_LOGICAL_AND /* 104 */:
            case Token.ASSIGN_LSH /* 105 */:
            case Token.ASSIGN_RSH /* 106 */:
            case Token.ASSIGN_URSH /* 107 */:
            case Token.ASSIGN_ADD /* 108 */:
            case Token.ASSIGN_SUB /* 109 */:
            case 110:
            case Token.ASSIGN_DIV /* 111 */:
            case Token.ASSIGN_MOD /* 112 */:
            case Token.ASSIGN_EXP /* 113 */:
            case 114:
            case Token.HOOK /* 115 */:
            case Token.COLON /* 116 */:
            case Token.OR /* 117 */:
            case Token.AND /* 118 */:
            case Token.INC /* 119 */:
            case 120:
            case Token.DOT /* 121 */:
            case Token.FUNCTION /* 122 */:
            case Token.EXPORT /* 123 */:
            case Token.IMPORT /* 124 */:
            case Token.IF /* 125 */:
            case Token.ELSE /* 126 */:
            case Token.SWITCH /* 127 */:
            case Token.CASE /* 128 */:
            case Token.DEFAULT /* 129 */:
            case 130:
            case Token.DO /* 131 */:
            case Token.BREAK /* 133 */:
            case Token.CONTINUE /* 134 */:
            case Token.VAR /* 135 */:
            case Token.WITH /* 136 */:
            case Token.CATCH /* 137 */:
            case Token.FINALLY /* 138 */:
            case Token.VOID /* 139 */:
            case 140:
            case Token.EMPTY /* 141 */:
            case Token.COMPUTED_PROPERTY /* 142 */:
            case Token.BLOCK /* 143 */:
            case Token.LABEL /* 144 */:
            case Token.TARGET /* 145 */:
            case Token.LOOP /* 146 */:
            case Token.EXPR_VOID /* 147 */:
            case Token.EXPR_RESULT /* 148 */:
            case Token.JSR /* 149 */:
            case 150:
            case Token.TYPEOFNAME /* 151 */:
            case Token.USE_STACK /* 152 */:
            case Token.LETEXPR /* 172 */:
            case Token.WITHEXPR /* 173 */:
            case Token.DEBUGGER /* 174 */:
            case Token.COMMENT /* 175 */:
            case Token.GENEXPR /* 176 */:
            case Token.METHOD /* 177 */:
                return 0;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case Token.BINDNAME /* 54 */:
            case Token.THROW /* 55 */:
            case Token.RETHROW /* 56 */:
            case 57:
            case 58:
            case Token.SETPROP_OP /* 153 */:
            case Token.SETELEM_OP /* 154 */:
            case Token.LOCAL_BLOCK /* 155 */:
            case Token.SET_REF_OP /* 156 */:
            case Token.DOTDOT /* 157 */:
            case Token.COLONCOLON /* 158 */:
            case Token.XML /* 159 */:
            case 160:
            case Token.XMLATTR /* 161 */:
            case Token.XMLEND /* 162 */:
            case Token.TO_OBJECT /* 163 */:
            case Token.TO_DOUBLE /* 164 */:
            case Token.GET /* 165 */:
            case Token.SET /* 166 */:
            case Token.LET /* 167 */:
            case Token.CONST /* 168 */:
            case Token.SETCONST /* 169 */:
            case Token.ARROW /* 178 */:
            case Token.YIELD_STAR /* 179 */:
            case 180:
            case Token.TEMPLATE_CHARS /* 181 */:
            case Token.TEMPLATE_LITERAL_SUBST /* 182 */:
            case Token.TAGGED_TEMPLATE_LITERAL /* 183 */:
            case Token.DOTDOTDOT /* 184 */:
            case Token.NULLISH_COALESCING /* 185 */:
                return 1;
            case Token.FOR /* 132 */:
                return 2;
            case 170:
            case Token.ARRAYCOMP /* 171 */:
                return -1;
            default:
                switch (i) {
                    case Token.LAST_TOKEN /* 187 */:
                    case 188:
                    case 189:
                    case 192:
                    case 193:
                    case 198:
                    case 199:
                    case Context.VERSION_ES6 /* 200 */:
                    case 201:
                        return 1;
                    case 190:
                    case 191:
                    case 194:
                    case 195:
                    case 196:
                    case 202:
                        return 0;
                    case 197:
                        return 2;
                    default:
                        ed0.j(gn4.l(i, "Bad opcode: "));
                        return 0;
                }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0028 A[RETURN] */
    public static int opcodeLength(int i, boolean z) {
        if (i == 254 || i == 255) {
            return 1;
        }
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case Token.GETPROP /* 33 */:
            case Token.GETPROPNOWARN /* 34 */:
            case 35:
            case Token.GETPROPNOWARN_SUPER /* 36 */:
            case Token.SETPROP /* 37 */:
            case Token.SETPROP_SUPER /* 38 */:
            case Token.GETELEM /* 39 */:
            case 40:
            case Token.SETELEM /* 41 */:
            case 42:
            case 43:
            case 44:
            case Token.NUMBER /* 45 */:
            case 46:
            case Token.NULL /* 47 */:
            case Token.THIS /* 48 */:
            case Token.FALSE /* 49 */:
            case Token.TRUE /* 50 */:
            case Token.SHEQ /* 51 */:
            case Token.SHNE /* 52 */:
            case Token.REGEXP /* 53 */:
            case 59:
            case Token.GETVAR /* 60 */:
            case Token.SETVAR /* 61 */:
            case 62:
            case Token.ENUM_INIT_KEYS /* 63 */:
            case 64:
            case Token.ENUM_INIT_ARRAY /* 65 */:
            case Token.ENUM_INIT_VALUES_IN_ORDER /* 66 */:
            case Token.ENUM_NEXT /* 67 */:
            case Token.ENUM_ID /* 68 */:
            case Token.THISFN /* 69 */:
            case Token.RETURN_RESULT /* 70 */:
            case Token.ARRAYLIT /* 71 */:
            case Token.OBJECTLIT /* 72 */:
            case Token.GET_REF /* 73 */:
            case Token.SET_REF /* 74 */:
            case Token.DEL_REF /* 75 */:
            case Token.REF_CALL /* 76 */:
            case Token.REF_SPECIAL /* 77 */:
            case Token.YIELD /* 78 */:
            case Token.SUPER /* 79 */:
            case Token.STRICT_SETNAME /* 80 */:
            case Token.EXP /* 81 */:
            case Token.DEFAULTNAMESPACE /* 82 */:
            case Token.ESCXMLATTR /* 83 */:
            case Token.ESCXMLTEXT /* 84 */:
            case Token.REF_MEMBER /* 85 */:
            case Token.REF_NS_MEMBER /* 86 */:
            case Token.REF_NAME /* 87 */:
            case Token.REF_NS_NAME /* 88 */:
            case 89:
            case Token.TRY /* 90 */:
            case Token.SEMI /* 91 */:
            case Token.LB /* 92 */:
            case Token.RB /* 93 */:
            case Token.LC /* 94 */:
            case Token.RC /* 95 */:
            case Token.LP /* 96 */:
            case Token.RP /* 97 */:
            case Token.COMMA /* 98 */:
            case 99:
            case 100:
            case Token.ASSIGN_LOGICAL_OR /* 101 */:
            case Token.ASSIGN_BITXOR /* 102 */:
            case Token.ASSIGN_BITAND /* 103 */:
            case Token.ASSIGN_LOGICAL_AND /* 104 */:
            case Token.ASSIGN_LSH /* 105 */:
            case Token.ASSIGN_RSH /* 106 */:
            case Token.ASSIGN_URSH /* 107 */:
            case Token.ASSIGN_ADD /* 108 */:
            case Token.ASSIGN_SUB /* 109 */:
            case 110:
            case Token.ASSIGN_DIV /* 111 */:
            case Token.ASSIGN_MOD /* 112 */:
            case Token.ASSIGN_EXP /* 113 */:
            case 114:
            case Token.HOOK /* 115 */:
            case Token.COLON /* 116 */:
            case Token.OR /* 117 */:
            case Token.AND /* 118 */:
            case Token.INC /* 119 */:
            case 120:
            case Token.DOT /* 121 */:
            case Token.FUNCTION /* 122 */:
            case Token.EXPORT /* 123 */:
            case Token.IMPORT /* 124 */:
            case Token.IF /* 125 */:
            case Token.ELSE /* 126 */:
            case Token.SWITCH /* 127 */:
            case Token.CASE /* 128 */:
            case Token.DEFAULT /* 129 */:
            case 130:
            case Token.DO /* 131 */:
            case Token.BREAK /* 133 */:
            case Token.CONTINUE /* 134 */:
            case Token.VAR /* 135 */:
            case Token.WITH /* 136 */:
            case Token.CATCH /* 137 */:
            case Token.FINALLY /* 138 */:
            case Token.VOID /* 139 */:
            case 140:
            case Token.EMPTY /* 141 */:
            case Token.COMPUTED_PROPERTY /* 142 */:
            case Token.BLOCK /* 143 */:
            case Token.LABEL /* 144 */:
            case Token.TARGET /* 145 */:
            case Token.LOOP /* 146 */:
            case Token.EXPR_VOID /* 147 */:
            case Token.EXPR_RESULT /* 148 */:
            case Token.JSR /* 149 */:
            case 150:
            case Token.TYPEOFNAME /* 151 */:
            case Token.USE_STACK /* 152 */:
                return 1;
            case 16:
            case 18:
                return 2;
            case 17:
            case 19:
            case 20:
            case Token.SETPROP_OP /* 153 */:
            case Token.SETELEM_OP /* 154 */:
            case Token.LOCAL_BLOCK /* 155 */:
            case Token.SET_REF_OP /* 156 */:
            case Token.DOTDOT /* 157 */:
            case Token.COLONCOLON /* 158 */:
            case Token.XML /* 159 */:
            case 160:
            case Token.XMLATTR /* 161 */:
            case Token.XMLEND /* 162 */:
            case Token.TO_OBJECT /* 163 */:
            case Token.TO_DOUBLE /* 164 */:
            case Token.GET /* 165 */:
            case Token.SET /* 166 */:
            case Token.LET /* 167 */:
            case Token.CONST /* 168 */:
                return 3;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case Token.BINDNAME /* 54 */:
            case Token.THROW /* 55 */:
            case Token.RETHROW /* 56 */:
            case 57:
            case 58:
            case Token.SETCONST /* 169 */:
                return z ? 3 : 2;
            case Token.FOR /* 132 */:
                return z ? 5 : 3;
            default:
                switch (i) {
                    case Token.LETEXPR /* 172 */:
                    case Token.WITHEXPR /* 173 */:
                    case Token.DEBUGGER /* 174 */:
                    case Token.COMMENT /* 175 */:
                    case Token.GENEXPR /* 176 */:
                    case Token.METHOD /* 177 */:
                    case 190:
                    case 191:
                    case 194:
                    case 195:
                    case 196:
                    case 202:
                        return 1;
                    case Token.ARROW /* 178 */:
                    case Token.YIELD_STAR /* 179 */:
                    case 180:
                    case Token.TEMPLATE_CHARS /* 181 */:
                    case Token.TEMPLATE_LITERAL_SUBST /* 182 */:
                    case Token.TAGGED_TEMPLATE_LITERAL /* 183 */:
                    case Token.DOTDOTDOT /* 184 */:
                    case Token.LAST_TOKEN /* 187 */:
                    case 189:
                    case 192:
                    case 193:
                    case 198:
                    case 199:
                        return 3;
                    case Token.NULLISH_COALESCING /* 185 */:
                    case Token.QUESTION_DOT /* 186 */:
                    case Context.VERSION_ES6 /* 200 */:
                    case 201:
                        return 5;
                    case 188:
                        return 2;
                    case 197:
                        return 4;
                    default:
                        ed0.j(gn4.l(i, "Bad opcode: "));
                        return 0;
                }
        }
    }

    public static int putInt16(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >>> 8);
        bArr[i2 + 1] = (byte) i;
        return i2 + 2;
    }

    public static int putInt32(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
        return i2 + 4;
    }

    public static int putInt64(long j, byte[] bArr, int i) {
        return putInt32((int) j, bArr, putInt32((int) (j >>> 32), bArr, i));
    }

    public static InputStream readClassFile() {
        InputStream resourceAsStream = ClassFileWriter.class.getResourceAsStream("ClassFileWriter.class");
        return resourceAsStream == null ? ClassLoader.getSystemResourceAsStream("org/mozilla/classfile/ClassFileWriter.class") : resourceAsStream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba A[PHI: r6
      0x00ba: PHI (r6v3 int) = (r6v2 int), (r6v2 int), (r6v2 int), (r6v2 int), (r6v6 int), (r6v2 int), (r6v2 int), (r6v2 int) binds: [B:48:0x00a1, B:49:0x00a3, B:50:0x00a5, B:53:0x00ab, B:59:0x00b8, B:55:0x00af, B:56:0x00b1, B:57:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0044. Please report as an issue. */
    public static int sizeOfParameters(String str) {
        int i;
        boolean z;
        int length = str.length();
        int iLastIndexOf = str.lastIndexOf(41);
        if (3 <= length && str.charAt(0) == '(') {
            boolean z2 = true;
            if (1 <= iLastIndexOf && (i = iLastIndexOf + 1) < length) {
                int i2 = 1;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i2 != iLastIndexOf) {
                        char cCharAt = str.charAt(i2);
                        if (cCharAt != 'F') {
                            if (cCharAt != 'L') {
                                if (cCharAt != 'S' && cCharAt != 'I') {
                                    if (cCharAt != 'J') {
                                        if (cCharAt != 'Z') {
                                            if (cCharAt != '[') {
                                                switch (cCharAt) {
                                                    case Token.ENUM_ID /* 68 */:
                                                        break;
                                                    case Token.ENUM_INIT_VALUES_IN_ORDER /* 66 */:
                                                    case Token.ENUM_NEXT /* 67 */:
                                                        break;
                                                    default:
                                                        break;
                                                }
                                            } else {
                                                i2++;
                                                char cCharAt2 = str.charAt(i2);
                                                while (cCharAt2 == '[') {
                                                    i2++;
                                                    cCharAt2 = str.charAt(i2);
                                                }
                                                if (cCharAt2 != 'F') {
                                                    if (cCharAt2 != 'L') {
                                                        if (cCharAt2 != 'S' && cCharAt2 != 'Z' && cCharAt2 != 'I' && cCharAt2 != 'J') {
                                                            switch (cCharAt2) {
                                                            }
                                                        }
                                                    }
                                                }
                                                i3--;
                                                i4++;
                                                i2++;
                                                continue;
                                            }
                                            z = false;
                                        }
                                    }
                                    i3--;
                                }
                            }
                            i3--;
                            i4++;
                            int iIndexOf = str.indexOf(59, i2 + 1);
                            if (i2 + 2 > iIndexOf || iIndexOf >= iLastIndexOf) {
                                z = false;
                            } else {
                                i2 = iIndexOf + 1;
                                z2 = z2;
                            }
                        }
                        i3--;
                        i4++;
                        i2++;
                        z2 = z2;
                    } else {
                        z = z2;
                    }
                    if (z) {
                        char cCharAt3 = str.charAt(i);
                        if (cCharAt3 != 'F' && cCharAt3 != 'L' && cCharAt3 != 'S') {
                            if (cCharAt3 != 'V') {
                                if (cCharAt3 != 'I') {
                                    if (cCharAt3 != 'J') {
                                        if (cCharAt3 != 'Z' && cCharAt3 != '[') {
                                            switch (cCharAt3) {
                                                case Token.ENUM_ID /* 68 */:
                                                    i3++;
                                                case Token.ENUM_INIT_VALUES_IN_ORDER /* 66 */:
                                                case Token.ENUM_NEXT /* 67 */:
                                                    i3++;
                                                    break;
                                                default:
                                                    z = false;
                                                    break;
                                            }
                                        } else {
                                            i3++;
                                        }
                                    } else {
                                        i3++;
                                        i3++;
                                    }
                                } else {
                                    i3++;
                                }
                            }
                        } else {
                            i3++;
                        }
                        if (z) {
                            return (i4 << 16) | (65535 & i3);
                        }
                    }
                }
            }
        }
        ed0.j("Bad parameter signature: ".concat(str));
        return 0;
    }

    private static int stackChange(int i) {
        if (i == 254 || i == 255) {
            return 0;
        }
        switch (i) {
            case 0:
            case Token.NULL /* 47 */:
            case Token.FALSE /* 49 */:
            case Token.RC /* 95 */:
            case Token.COLON /* 116 */:
            case Token.OR /* 117 */:
            case Token.AND /* 118 */:
            case Token.INC /* 119 */:
            case Token.FOR /* 132 */:
            case Token.CONTINUE /* 134 */:
            case Token.FINALLY /* 138 */:
            case Token.VOID /* 139 */:
            case Token.BLOCK /* 143 */:
            case Token.TARGET /* 145 */:
            case Token.LOOP /* 146 */:
            case Token.EXPR_VOID /* 147 */:
            case Token.LET /* 167 */:
            case Token.SETCONST /* 169 */:
            case Token.METHOD /* 177 */:
            case Token.ARROW /* 178 */:
            case Token.YIELD_STAR /* 179 */:
            case Token.DOTDOTDOT /* 184 */:
            case Token.QUESTION_DOT /* 186 */:
            case 188:
            case 189:
            case 190:
            case 192:
            case 193:
            case 196:
            case Context.VERSION_ES6 /* 200 */:
            case 202:
                return 0;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 12:
            case 13:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 23:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case Token.GETPROPNOWARN /* 34 */:
            case 35:
            case Token.GETPROPNOWARN_SUPER /* 36 */:
            case Token.SETPROP /* 37 */:
            case 42:
            case 43:
            case 44:
            case Token.NUMBER /* 45 */:
            case 89:
            case Token.TRY /* 90 */:
            case Token.SEMI /* 91 */:
            case Token.BREAK /* 133 */:
            case Token.VAR /* 135 */:
            case 140:
            case Token.EMPTY /* 141 */:
            case Token.CONST /* 168 */:
            case Token.LAST_TOKEN /* 187 */:
            case 197:
            case 201:
                return 1;
            case 9:
            case 10:
            case 14:
            case 15:
            case 20:
            case 22:
            case 24:
            case 30:
            case 31:
            case 32:
            case Token.GETPROP /* 33 */:
            case Token.SETPROP_SUPER /* 38 */:
            case Token.GETELEM /* 39 */:
            case 40:
            case Token.SETELEM /* 41 */:
            case Token.LB /* 92 */:
            case Token.RB /* 93 */:
            case Token.LC /* 94 */:
                return 2;
            case 46:
            case Token.THIS /* 48 */:
            case Token.TRUE /* 50 */:
            case Token.SHEQ /* 51 */:
            case Token.SHNE /* 52 */:
            case Token.REGEXP /* 53 */:
            case Token.BINDNAME /* 54 */:
            case Token.RETHROW /* 56 */:
            case 58:
            case 59:
            case Token.GETVAR /* 60 */:
            case Token.SETVAR /* 61 */:
            case 62:
            case Token.ENUM_NEXT /* 67 */:
            case Token.ENUM_ID /* 68 */:
            case Token.THISFN /* 69 */:
            case Token.RETURN_RESULT /* 70 */:
            case Token.DEL_REF /* 75 */:
            case Token.REF_CALL /* 76 */:
            case Token.REF_SPECIAL /* 77 */:
            case Token.YIELD /* 78 */:
            case Token.REF_NAME /* 87 */:
            case Token.LP /* 96 */:
            case Token.COMMA /* 98 */:
            case 100:
            case Token.ASSIGN_BITXOR /* 102 */:
            case Token.ASSIGN_LOGICAL_AND /* 104 */:
            case Token.ASSIGN_RSH /* 106 */:
            case Token.ASSIGN_ADD /* 108 */:
            case 110:
            case Token.ASSIGN_MOD /* 112 */:
            case 114:
            case 120:
            case Token.DOT /* 121 */:
            case Token.FUNCTION /* 122 */:
            case Token.EXPORT /* 123 */:
            case Token.IMPORT /* 124 */:
            case Token.IF /* 125 */:
            case Token.ELSE /* 126 */:
            case Token.CASE /* 128 */:
            case 130:
            case Token.WITH /* 136 */:
            case Token.CATCH /* 137 */:
            case Token.COMPUTED_PROPERTY /* 142 */:
            case Token.LABEL /* 144 */:
            case Token.JSR /* 149 */:
            case 150:
            case Token.SETPROP_OP /* 153 */:
            case Token.SETELEM_OP /* 154 */:
            case Token.LOCAL_BLOCK /* 155 */:
            case Token.SET_REF_OP /* 156 */:
            case Token.DOTDOT /* 157 */:
            case Token.COLONCOLON /* 158 */:
            case 170:
            case Token.ARRAYCOMP /* 171 */:
            case Token.LETEXPR /* 172 */:
            case Token.DEBUGGER /* 174 */:
            case Token.GENEXPR /* 176 */:
            case 180:
            case Token.TEMPLATE_CHARS /* 181 */:
            case Token.TEMPLATE_LITERAL_SUBST /* 182 */:
            case Token.TAGGED_TEMPLATE_LITERAL /* 183 */:
            case Token.NULLISH_COALESCING /* 185 */:
            case 191:
            case 194:
            case 195:
            case 198:
            case 199:
                return -1;
            case Token.THROW /* 55 */:
            case 57:
            case Token.ENUM_INIT_KEYS /* 63 */:
            case 64:
            case Token.ENUM_INIT_ARRAY /* 65 */:
            case Token.ENUM_INIT_VALUES_IN_ORDER /* 66 */:
            case Token.ARRAYLIT /* 71 */:
            case Token.OBJECTLIT /* 72 */:
            case Token.GET_REF /* 73 */:
            case Token.SET_REF /* 74 */:
            case Token.REF_NS_NAME /* 88 */:
            case Token.RP /* 97 */:
            case 99:
            case Token.ASSIGN_LOGICAL_OR /* 101 */:
            case Token.ASSIGN_BITAND /* 103 */:
            case Token.ASSIGN_LSH /* 105 */:
            case Token.ASSIGN_URSH /* 107 */:
            case Token.ASSIGN_SUB /* 109 */:
            case Token.ASSIGN_DIV /* 111 */:
            case Token.ASSIGN_EXP /* 113 */:
            case Token.HOOK /* 115 */:
            case Token.SWITCH /* 127 */:
            case Token.DEFAULT /* 129 */:
            case Token.DO /* 131 */:
            case Token.XML /* 159 */:
            case 160:
            case Token.XMLATTR /* 161 */:
            case Token.XMLEND /* 162 */:
            case Token.TO_OBJECT /* 163 */:
            case Token.TO_DOUBLE /* 164 */:
            case Token.GET /* 165 */:
            case Token.SET /* 166 */:
            case Token.WITHEXPR /* 173 */:
            case Token.COMMENT /* 175 */:
                return -2;
            case Token.SUPER /* 79 */:
            case Token.EXP /* 81 */:
            case Token.ESCXMLATTR /* 83 */:
            case Token.ESCXMLTEXT /* 84 */:
            case Token.REF_MEMBER /* 85 */:
            case Token.REF_NS_MEMBER /* 86 */:
            case Token.EXPR_RESULT /* 148 */:
            case Token.TYPEOFNAME /* 151 */:
            case Token.USE_STACK /* 152 */:
                return -3;
            case Token.STRICT_SETNAME /* 80 */:
            case Token.DEFAULTNAMESPACE /* 82 */:
                return -4;
            default:
                ed0.j(gn4.l(i, "Bad opcode: "));
                return 0;
        }
    }

    private void xop(int i, int i2, int i3) {
        if (i3 == 0) {
            add(i);
            return;
        }
        if (i3 == 1) {
            add(i + 1);
            return;
        }
        if (i3 == 2) {
            add(i + 2);
        } else if (i3 != 3) {
            add(i2, i3);
        } else {
            add(i + 3);
        }
    }

    public int acquireLabel() {
        int i = this.itsLabelTableTop;
        int[] iArr = this.itsLabelTable;
        if (iArr == null || i == iArr.length) {
            if (iArr == null) {
                iArr = new int[32];
                this.itsLabelTable = iArr;
            } else {
                int[] iArr2 = new int[iArr.length * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                this.itsLabelTable = iArr2;
                iArr = iArr2;
            }
        }
        this.itsLabelTableTop = i + 1;
        iArr[i] = -1;
        return Integer.MIN_VALUE | i;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:66:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x0101  */
    public void add(int i, int i2) {
        int i3;
        int i4;
        int labelPC;
        int iStackChange = this.itsStackTop + stackChange(i);
        if (iStackChange < 0 || 32767 < iStackChange) {
            badStack(iStackChange);
        }
        if (i == 180 || i == 181) {
            if (i2 < 0 || i2 >= 65536) {
                ed0.j("out of range field");
                return;
            } else {
                addToCodeBuffer(i);
                addToCodeInt16(i2);
            }
        } else if (i != 188) {
            if (i == 198 || i == 199) {
                i3 = i2 & Integer.MIN_VALUE;
                if (i3 == Integer.MIN_VALUE && (i2 < 0 || i2 > 65535)) {
                    ed0.j("Bad label for branch");
                    return;
                }
                i4 = this.itsCodeBufferTop;
                addToCodeBuffer(i);
                if (i3 == Integer.MIN_VALUE) {
                    addToCodeInt16(i2);
                    int i5 = i2 + i4;
                    addSuperBlockStart(i5);
                    this.itsJumpFroms.put(Integer.valueOf(i5), Integer.valueOf(i4));
                } else {
                    labelPC = getLabelPC(i2);
                    if (labelPC == -1) {
                        addToCodeInt16(labelPC - i4);
                        addSuperBlockStart(labelPC);
                        this.itsJumpFroms.put(Integer.valueOf(labelPC), Integer.valueOf(i4));
                    } else {
                        addLabelFixup(i2, i4 + 1);
                        addToCodeInt16(0);
                    }
                }
            } else {
                switch (i) {
                    case 16:
                        byte b = (byte) i2;
                        if (b != i2) {
                            ed0.j("out of range byte");
                            return;
                        } else {
                            addToCodeBuffer(i);
                            addToCodeBuffer(b);
                        }
                        break;
                    case 17:
                        if (((short) i2) != i2) {
                            ed0.j("out of range short");
                            return;
                        } else {
                            addToCodeBuffer(i);
                            addToCodeInt16(i2);
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                        if (i2 < 0 || i2 >= 65536) {
                            throw new il0("out of range index");
                        }
                        if (i2 >= 256 || i == 19 || i == 20) {
                            if (i == 18) {
                                addToCodeBuffer(19);
                            } else {
                                addToCodeBuffer(i);
                            }
                            addToCodeInt16(i2);
                        } else {
                            addToCodeBuffer(i);
                            addToCodeBuffer(i2);
                        }
                        break;
                    default:
                        switch (i) {
                            default:
                                switch (i) {
                                    case Token.LET /* 167 */:
                                        addSuperBlockStart(this.itsCodeBufferTop + 3);
                                    case Token.SETPROP_OP /* 153 */:
                                    case Token.SETELEM_OP /* 154 */:
                                    case Token.LOCAL_BLOCK /* 155 */:
                                    case Token.SET_REF_OP /* 156 */:
                                    case Token.DOTDOT /* 157 */:
                                    case Token.COLONCOLON /* 158 */:
                                    case Token.XML /* 159 */:
                                    case 160:
                                    case Token.XMLATTR /* 161 */:
                                    case Token.XMLEND /* 162 */:
                                    case Token.TO_OBJECT /* 163 */:
                                    case Token.TO_DOUBLE /* 164 */:
                                    case Token.GET /* 165 */:
                                    case Token.SET /* 166 */:
                                    case Token.CONST /* 168 */:
                                        i3 = i2 & Integer.MIN_VALUE;
                                        if (i3 == Integer.MIN_VALUE) {
                                        }
                                        i4 = this.itsCodeBufferTop;
                                        addToCodeBuffer(i);
                                        if (i3 == Integer.MIN_VALUE) {
                                            labelPC = getLabelPC(i2);
                                            if (labelPC == -1) {
                                                addLabelFixup(i2, i4 + 1);
                                                addToCodeInt16(0);
                                            } else {
                                                addToCodeInt16(labelPC - i4);
                                                addSuperBlockStart(labelPC);
                                                this.itsJumpFroms.put(Integer.valueOf(labelPC), Integer.valueOf(i4));
                                            }
                                        } else {
                                            addToCodeInt16(i2);
                                            int i6 = i2 + i4;
                                            addSuperBlockStart(i6);
                                            this.itsJumpFroms.put(Integer.valueOf(i6), Integer.valueOf(i4));
                                        }
                                        break;
                                    case Token.SETCONST /* 169 */:
                                        break;
                                    default:
                                        ed0.j("Unexpected opcode for 1 operand");
                                        return;
                                }
                            case Token.BINDNAME /* 54 */:
                            case Token.THROW /* 55 */:
                            case Token.RETHROW /* 56 */:
                            case 57:
                            case 58:
                                if (i2 >= 0 || 65536 <= i2) {
                                    throw new il0("out of range variable");
                                }
                                if (i2 < 256) {
                                    addToCodeBuffer(i);
                                    addToCodeBuffer(i2);
                                } else {
                                    addToCodeBuffer(196);
                                    addToCodeBuffer(i);
                                    addToCodeInt16(i2);
                                }
                                break;
                        }
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                        if (i2 >= 0) {
                        }
                        throw new il0("out of range variable");
                }
            }
        } else if (i2 < 0 || i2 >= 256) {
            ed0.j("out of range index");
            return;
        } else {
            addToCodeBuffer(i);
            addToCodeBuffer(i2);
        }
        short s = (short) iStackChange;
        this.itsStackTop = s;
        if (iStackChange > this.itsMaxStack) {
            this.itsMaxStack = s;
        }
    }

    public void addALoad(int i) {
        xop(42, 25, i);
    }

    public void addAStore(int i) {
        xop(75, 58, i);
    }

    public void addDLoad(int i) {
        xop(38, 24, i);
    }

    public void addDStore(int i) {
        xop(71, 57, i);
    }

    public void addExceptionHandler(int i, int i2, int i3, String str) {
        ow1[] ow1VarArr;
        if ((i & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
            ed0.j("Bad startLabel");
            return;
        }
        if ((i2 & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
            ed0.j("Bad endLabel");
            return;
        }
        if ((i3 & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
            ed0.j("Bad handlerLabel");
            return;
        }
        short sA = str == null ? (short) 0 : this.itsConstantPool.a(str);
        ow1 ow1Var = new ow1();
        ow1Var.a = i;
        ow1Var.b = i2;
        ow1Var.c = i3;
        ow1Var.d = sA;
        int i4 = this.itsExceptionTableTop;
        if (i4 == 0) {
            ow1VarArr = new ow1[4];
            this.itsExceptionTable = ow1VarArr;
        } else {
            ow1VarArr = this.itsExceptionTable;
            if (i4 == ow1VarArr.length) {
                ow1[] ow1VarArr2 = new ow1[i4 * 2];
                System.arraycopy(ow1VarArr, 0, ow1VarArr2, 0, i4);
                this.itsExceptionTable = ow1VarArr2;
                ow1VarArr = ow1VarArr2;
            }
        }
        ow1VarArr[i4] = ow1Var;
        this.itsExceptionTableTop = i4 + 1;
    }

    public void addFLoad(int i) {
        xop(34, 23, i);
    }

    public void addFStore(int i) {
        xop(67, 56, i);
    }

    public void addField(String str, String str2, short s, int i) {
        fl0 fl0Var = new fl0(this.itsConstantPool.j(str), this.itsConstantPool.j(str2), s);
        short sJ = this.itsConstantPool.j("ConstantValue");
        int iD = this.itsConstantPool.d(i);
        fl0Var.d = true;
        fl0Var.e = sJ;
        fl0Var.f = (byte) 0;
        fl0Var.g = iD;
        this.itsFields.add(fl0Var);
    }

    public void addILoad(int i) {
        xop(26, 21, i);
    }

    public void addIStore(int i) {
        xop(59, 54, i);
    }

    public void addInterface(String str) {
        this.itsInterfaces.add(Short.valueOf(this.itsConstantPool.a(str)));
    }

    public void addInvoke(int i, String str, String str2, String str3) {
        int iSizeOfParameters = sizeOfParameters(str3);
        int i2 = iSizeOfParameters >>> 16;
        int iStackChange = this.itsStackTop + ((short) iSizeOfParameters) + stackChange(i);
        if (iStackChange < 0 || 32767 < iStackChange) {
            badStack(iStackChange);
        }
        switch (i) {
            case Token.TEMPLATE_LITERAL_SUBST /* 182 */:
            case Token.TAGGED_TEMPLATE_LITERAL /* 183 */:
            case Token.DOTDOTDOT /* 184 */:
            case Token.NULLISH_COALESCING /* 185 */:
                addToCodeBuffer(i);
                wv0 wv0Var = this.itsConstantPool;
                if (i == 185) {
                    short sI = wv0Var.i(str2, str3);
                    short sA = wv0Var.a(str);
                    wv0Var.k(5);
                    byte[] bArr = wv0Var.l;
                    int i3 = wv0Var.h;
                    int i4 = i3 + 1;
                    wv0Var.h = i4;
                    bArr[i3] = 11;
                    int iPutInt16 = putInt16(sA, bArr, i4);
                    wv0Var.h = iPutInt16;
                    wv0Var.h = putInt16(sI, wv0Var.l, iPutInt16);
                    wv0Var.n(wv0Var.i, new w42(str, str2, str3));
                    wv0Var.k.put(Integer.valueOf(wv0Var.i), (byte) 11);
                    int i5 = wv0Var.i;
                    wv0Var.i = i5 + 1;
                    addToCodeInt16((short) i5);
                    addToCodeBuffer(i2 + 1);
                    addToCodeBuffer(0);
                } else {
                    addToCodeInt16(wv0Var.h(str, str2, str3));
                }
                short s = (short) iStackChange;
                this.itsStackTop = s;
                if (iStackChange > this.itsMaxStack) {
                    this.itsMaxStack = s;
                }
                break;
            default:
                ed0.j("bad opcode for method reference");
                break;
        }
    }

    public void addInvokeDynamic(String str, String str2, jl0 jl0Var, Object... objArr) {
        if (MajorVersion < 51) {
            cr4.h("Please build and run with JDK 1.7 for invokedynamic support");
            return;
        }
        int iSizeOfParameters = this.itsStackTop + ((short) sizeOfParameters(str2));
        if (iSizeOfParameters < 0 || 32767 < iSizeOfParameters) {
            badStack(iSizeOfParameters);
        }
        hl0 hl0Var = new hl0(this, jl0Var, objArr);
        ArrayList<hl0> arrayList = this.itsBootstrapMethods;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.itsBootstrapMethods = arrayList;
        }
        int iIndexOf = arrayList.indexOf(hl0Var);
        if (iIndexOf == -1) {
            iIndexOf = this.itsBootstrapMethods.size();
            this.itsBootstrapMethods.add(hl0Var);
            this.itsBootstrapMethodsLength += hl0Var.a.length;
        }
        wv0 wv0Var = this.itsConstantPool;
        wv0Var.getClass();
        vv0 vv0Var = new vv0();
        vv0Var.a = iIndexOf;
        vv0Var.b = str;
        vv0Var.c = str2;
        vv0Var.d = ((str2.hashCode() * str.hashCode()) + iIndexOf) ^ 18;
        HashMap map = wv0Var.g;
        int iIntValue = ((Integer) map.getOrDefault(vv0Var, -1)).intValue();
        if (iIntValue == -1) {
            short sI = wv0Var.i(str, str2);
            wv0Var.k(5);
            byte[] bArr = wv0Var.l;
            int i = wv0Var.h;
            int i2 = i + 1;
            wv0Var.h = i2;
            bArr[i] = 18;
            int iPutInt16 = putInt16(iIndexOf, bArr, i2);
            wv0Var.h = iPutInt16;
            wv0Var.h = putInt16(sI, wv0Var.l, iPutInt16);
            iIntValue = wv0Var.i;
            wv0Var.i = iIntValue + 1;
            map.put(vv0Var, Integer.valueOf(iIntValue));
            wv0Var.n(iIntValue, str2);
            wv0Var.k.put(Integer.valueOf(iIntValue), (byte) 18);
        }
        addToCodeBuffer(Token.QUESTION_DOT);
        addToCodeInt16((short) iIntValue);
        addToCodeInt16(0);
        short s = (short) iSizeOfParameters;
        this.itsStackTop = s;
        if (iSizeOfParameters > this.itsMaxStack) {
            this.itsMaxStack = s;
        }
    }

    public void addLLoad(int i) {
        xop(30, 22, i);
    }

    public void addLStore(int i) {
        xop(63, 55, i);
    }

    public void addLineNumberEntry(short s) {
        int[] iArr;
        if (this.itsCurrentMethod == null) {
            ed0.j("No method to stop");
            return;
        }
        int i = this.itsLineNumberTableTop;
        if (i == 0) {
            iArr = new int[16];
            this.itsLineNumberTable = iArr;
        } else {
            iArr = this.itsLineNumberTable;
            if (i == iArr.length) {
                int[] iArr2 = new int[i * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                this.itsLineNumberTable = iArr2;
                iArr = iArr2;
            }
        }
        iArr[i] = (this.itsCodeBufferTop << 16) + s;
        this.itsLineNumberTableTop = i + 1;
    }

    public void addLoadConstant(int i) {
        if (i == 0) {
            add(3);
            return;
        }
        if (i == 1) {
            add(4);
            return;
        }
        if (i == 2) {
            add(5);
            return;
        }
        if (i == 3) {
            add(6);
            return;
        }
        if (i == 4) {
            add(7);
        } else if (i != 5) {
            add(18, this.itsConstantPool.d(i));
        } else {
            add(8);
        }
    }

    public void addLoadThis() {
        add(42);
    }

    public void addPush(String str) {
        int length = str.length();
        this.itsConstantPool.getClass();
        int i = 0;
        int iM = wv0.m(0, length, str);
        if (iM == length) {
            addLoadConstant(str);
            return;
        }
        add(Token.LAST_TOKEN, "java/lang/StringBuilder");
        add(89);
        addPush(length);
        addInvoke(Token.TAGGED_TEMPLATE_LITERAL, "java/lang/StringBuilder", "<init>", "(I)V");
        while (true) {
            add(89);
            addLoadConstant(str.substring(i, iM));
            addInvoke(Token.TEMPLATE_LITERAL_SUBST, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
            add(87);
            if (iM == length) {
                addInvoke(Token.TEMPLATE_LITERAL_SUBST, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;");
                return;
            }
            this.itsConstantPool.getClass();
            int i2 = iM;
            iM = wv0.m(iM, length, str);
            i = i2;
        }
    }

    public int addTableSwitch(int i, int i2) {
        byte[] bArr;
        if (i > i2) {
            throw new il0(oj5.k("Bad bounds: ", i, Stream.ID_UNKNOWN, i2));
        }
        int iStackChange = this.itsStackTop + stackChange(170);
        if (iStackChange < 0 || 32767 < iStackChange) {
            badStack(iStackChange);
        }
        int i3 = (~this.itsCodeBufferTop) & 3;
        int iAddReservedCodeSpace = addReservedCodeSpace((((i2 - i) + 4) * 4) + i3 + 1);
        int i4 = iAddReservedCodeSpace + 1;
        this.itsCodeBuffer[iAddReservedCodeSpace] = -86;
        while (true) {
            bArr = this.itsCodeBuffer;
            if (i3 == 0) {
                break;
            }
            bArr[i4] = 0;
            i3--;
            i4++;
        }
        putInt32(i2, this.itsCodeBuffer, putInt32(i, bArr, i4 + 4));
        short s = (short) iStackChange;
        this.itsStackTop = s;
        if (iStackChange > this.itsMaxStack) {
            this.itsMaxStack = s;
        }
        return iAddReservedCodeSpace;
    }

    public void addVariableDescriptor(String str, String str2, int i, int i2) {
        int[] iArr = {this.itsConstantPool.j(str), this.itsConstantPool.j(str2), i, i2};
        ArrayList<int[]> arrayList = this.itsVarDescriptors;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.itsVarDescriptors = arrayList;
        }
        arrayList.add(iArr);
    }

    public void adjustStackTop(int i) {
        int i2 = this.itsStackTop + i;
        if (i2 < 0 || 32767 < i2) {
            badStack(i2);
        }
        short s = (short) i2;
        this.itsStackTop = s;
        if (i2 > this.itsMaxStack) {
            this.itsMaxStack = s;
        }
    }

    public final char[] getCharBuffer(int i) {
        char[] cArr = this.tmpCharBuffer;
        if (i <= cArr.length) {
            return cArr;
        }
        int length = cArr.length * 2;
        if (i <= length) {
            i = length;
        }
        char[] cArr2 = new char[i];
        this.tmpCharBuffer = cArr2;
        return cArr2;
    }

    public final String getClassName() {
        return this.generatedClassName;
    }

    public int getCurrentCodeOffset() {
        return this.itsCodeBufferTop;
    }

    public int getLabelPC(int i) {
        if (i >= 0) {
            ed0.j("Bad label, no biscuit");
            return 0;
        }
        int i2 = i & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        if (i2 < this.itsLabelTableTop) {
            return this.itsLabelTable[i2];
        }
        ed0.j("Bad label");
        return 0;
    }

    public int getStackTop() {
        return this.itsStackTop;
    }

    public boolean isUnderStringSizeLimit(String str) {
        this.itsConstantPool.getClass();
        int length = str.length();
        if (length * 3 <= 65535) {
            return true;
        }
        return length <= 65535 && length == wv0.m(0, length, str);
    }

    public void markHandler(int i) {
        this.itsStackTop = 1;
        markLabel(i);
    }

    public void markLabel(int i) {
        if (i >= 0) {
            ed0.j("Bad label, no biscuit");
            return;
        }
        int i2 = i & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        if (i2 > this.itsLabelTableTop) {
            ed0.j("Bad label");
            return;
        }
        int[] iArr = this.itsLabelTable;
        if (iArr[i2] == -1) {
            iArr[i2] = this.itsCodeBufferTop;
        } else {
            ed0.l("Can only mark label once");
        }
    }

    public final void markTableSwitchCase(int i, int i2, int i3) {
        if (i3 < 0 || i3 > this.itsMaxStack) {
            ed0.j(gn4.l(i3, "Bad stack index: "));
            return;
        }
        this.itsStackTop = (short) i3;
        addSuperBlockStart(this.itsCodeBufferTop);
        this.itsJumpFroms.put(Integer.valueOf(this.itsCodeBufferTop), Integer.valueOf(i));
        setTableSwitchJump(i, i2, this.itsCodeBufferTop);
    }

    public final void markTableSwitchDefault(int i) {
        addSuperBlockStart(this.itsCodeBufferTop);
        this.itsJumpFroms.put(Integer.valueOf(this.itsCodeBufferTop), Integer.valueOf(i));
        setTableSwitchJump(i, -1, this.itsCodeBufferTop);
    }

    public void setFlags(short s) {
        this.itsFlags = s;
    }

    public void setStackTop(short s) {
        this.itsStackTop = s;
    }

    public void setTableSwitchJump(int i, int i2, int i3) {
        int i4;
        if (i3 < 0 || (i4 = this.itsCodeBufferTop) < i3) {
            ed0.j(gn4.l(i3, "Bad jump target: "));
            return;
        }
        if (i2 < -1) {
            ed0.j(gn4.l(i2, "Bad case index: "));
            return;
        }
        int i5 = (~i) & 3;
        int i6 = i2 < 0 ? i + 1 + i5 : i + 1 + i5 + ((i2 + 3) * 4);
        if (i < 0 || ((i4 - 16) - i5) - 1 < i) {
            ed0.j(oj5.g(i, " is outside a possible range of tableswitch in already generated code"));
            return;
        }
        byte[] bArr = this.itsCodeBuffer;
        if ((bArr[i] & 255) != 170) {
            ed0.j(oj5.g(i, " is not offset of tableswitch statement"));
        } else {
            if (i6 < 0 || i4 < i6 + 4) {
                throw new il0(gn4.l(i2, "Too big case index: "));
            }
            putInt32(i3 - i, bArr, i6);
        }
    }

    public void startMethod(String str, String str2, short s) {
        short sJ = this.itsConstantPool.j(str);
        short sJ2 = this.itsConstantPool.j(str2);
        gl0 gl0Var = new gl0();
        gl0Var.a = str;
        gl0Var.c = sJ;
        gl0Var.b = str2;
        gl0Var.d = sJ2;
        gl0Var.e = s;
        this.itsCurrentMethod = gl0Var;
        this.itsJumpFroms = new HashMap<>();
        this.itsMethods.add(this.itsCurrentMethod);
        addSuperBlockStart(0);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x027a  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x02d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9 A[LOOP:8: B:118:0x02b6->B:124:0x02d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:134:0x0307  */
    /* JADX WARN: Code duplicated, block: B:135:0x0309  */
    /* JADX WARN: Code duplicated, block: B:138:0x030e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0312  */
    /* JADX WARN: Code duplicated, block: B:143:0x031c  */
    /* JADX WARN: Code duplicated, block: B:146:0x033c A[LOOP:9: B:144:0x0338->B:146:0x033c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x034b  */
    /* JADX WARN: Code duplicated, block: B:151:0x036b A[LOOP:10: B:150:0x0369->B:151:0x036b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x039d  */
    /* JADX WARN: Code duplicated, block: B:154:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x02ec A[SYNTHETIC] */
    public void stopMethod(int i) {
        kl0 kl0Var;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        int i5;
        int i6;
        int iPutInt16;
        int i7;
        int iPutInt17;
        int i8;
        int size;
        int i9;
        int i10;
        int i11;
        int labelPC;
        int labelPC2;
        int labelPC3;
        short s;
        int i12;
        int i13;
        if (this.itsCurrentMethod == null) {
            ed0.l("No method to stop");
            return;
        }
        fixLabelGotos();
        this.itsMaxLocals = i;
        int i14 = 1;
        int i15 = 0;
        if (GenerateStackMap) {
            finalizeSuperBlockStarts();
            kl0Var = new kl0(this);
            kl0Var.g = new mx6[this.itsSuperBlockStartsTop];
            int[] iArrCreateInitialLocals = createInitialLocals();
            int i16 = 0;
            while (true) {
                int i17 = this.itsSuperBlockStartsTop;
                if (i16 >= i17) {
                    break;
                }
                int[] iArr = this.itsSuperBlockStarts;
                int i18 = iArr[i16];
                int i19 = i16 == i17 + (-1) ? this.itsCodeBufferTop : iArr[i16 + 1];
                mx6[] mx6VarArr = kl0Var.g;
                mx6 mx6Var = new mx6();
                mx6Var.a = i16;
                mx6Var.b = i18;
                mx6Var.c = i19;
                int[] iArr2 = new int[iArrCreateInitialLocals.length];
                mx6Var.d = iArr2;
                System.arraycopy(iArrCreateInitialLocals, 0, iArr2, 0, iArrCreateInitialLocals.length);
                mx6Var.e = new int[0];
                mx6Var.f = false;
                mx6Var.g = false;
                mx6VarArr[i16] = mx6Var;
                i16++;
            }
            int[] iArrCreateInitialLocals2 = createInitialLocals();
            kl0Var.g[0].b(iArrCreateInitialLocals2, iArrCreateInitialLocals2.length, new int[0], 0, this.itsConstantPool);
            kl0Var.e = new mx6[]{kl0Var.g[0]};
            kl0Var.f = 1;
            kl0Var.d();
            for (mx6 mx6Var2 : kl0Var.g) {
                if (!mx6Var2.f) {
                    int[] iArr3 = new int[0];
                    int[] iArr4 = {gl7.c(this.itsConstantPool.a("java/lang/Throwable"))};
                    int i20 = mx6Var2.b;
                    int i21 = mx6Var2.c;
                    for (int i22 = 0; i22 < this.itsExceptionTableTop; i22++) {
                        ow1 ow1Var = this.itsExceptionTable[i22];
                        int i23 = ow1Var.a;
                        int i24 = ow1Var.c;
                        int labelPC4 = getLabelPC(i23);
                        if (i20 <= labelPC4 || i20 >= getLabelPC(ow1Var.b)) {
                            if (labelPC4 > i20 && labelPC4 < i21) {
                                mx6 mx6VarG = kl0Var.g(getLabelPC(i24));
                                if (mx6VarG.f) {
                                    int[] iArr5 = mx6VarG.d;
                                    iArr3 = new int[iArr5.length];
                                    System.arraycopy(iArr5, 0, iArr3, 0, iArr5.length);
                                    break;
                                }
                            }
                        } else {
                            mx6 mx6VarG2 = kl0Var.g(getLabelPC(i24));
                            int[] iArr6 = mx6VarG2.d;
                            int[] iArr7 = new int[iArr6.length];
                            System.arraycopy(iArr6, 0, iArr7, 0, iArr6.length);
                            iArr3 = iArr7;
                            if (mx6VarG2.f) {
                                break;
                            }
                        }
                    }
                    int i25 = 0;
                    while (i25 < this.itsExceptionTableTop) {
                        ow1 ow1Var2 = this.itsExceptionTable[i25];
                        if (getLabelPC(ow1Var2.a) == i20 || getLabelPC(ow1Var2.c) == i20) {
                            int i26 = i25 + 1;
                            while (true) {
                                i13 = this.itsExceptionTableTop;
                                if (i26 >= i13) {
                                    break;
                                }
                                ow1[] ow1VarArr = this.itsExceptionTable;
                                ow1VarArr[i26 - 1] = ow1VarArr[i26];
                                i26++;
                            }
                            this.itsExceptionTableTop = i13 - 1;
                            i25--;
                        }
                        i25++;
                    }
                    mx6Var2.b(iArr3, iArr3.length, iArr4, 1, this.itsConstantPool);
                    int i27 = i21 - 1;
                    this.itsCodeBuffer[i27] = -65;
                    while (i20 < i27) {
                        this.itsCodeBuffer[i20] = 0;
                        i20++;
                    }
                }
            }
            kl0Var.d();
        } else {
            kl0Var = null;
        }
        int i28 = this.itsLineNumberTable != null ? (this.itsLineNumberTableTop * 4) + 8 : 0;
        ArrayList<int[]> arrayList = this.itsVarDescriptors;
        int size2 = arrayList != null ? (arrayList.size() * 10) + 8 : 0;
        if (kl0Var != null) {
            mx6[] mx6VarArr2 = kl0Var.g;
            int length = mx6VarArr2.length - 1;
            ClassFileWriter classFileWriter = kl0Var.k;
            kl0Var.h = new byte[((classFileWriter.itsMaxStack * 3) + (classFileWriter.itsMaxLocals * 3) + 7) * length];
            int[] iArrA = mx6VarArr2[0].a();
            int i29 = 1;
            int i30 = -1;
            while (true) {
                mx6[] mx6VarArr3 = kl0Var.g;
                if (i29 >= mx6VarArr3.length) {
                    break;
                }
                mx6 mx6Var3 = mx6VarArr3[i29];
                int[] iArrA2 = mx6Var3.a();
                int i31 = mx6Var3.b;
                int[] iArr8 = mx6Var3.e;
                int length2 = iArr8.length;
                int[] iArr9 = new int[length2];
                System.arraycopy(iArr8, i15, iArr9, i15, iArr8.length);
                int i32 = i31 - i30;
                int i33 = i32 - 1;
                if (length2 == 0) {
                    int length3 = iArrA.length > iArrA2.length ? iArrA2.length : iArrA.length;
                    i12 = i15;
                    int iAbs = Math.abs(iArrA.length - iArrA2.length);
                    int i34 = i12;
                    while (i34 < length3 && iArrA[i34] == iArrA2[i34]) {
                        i34++;
                    }
                    if (i34 == iArrA2.length && iAbs == 0) {
                        byte[] bArr2 = kl0Var.h;
                        int i35 = kl0Var.i;
                        if (i33 <= 63) {
                            kl0Var.i = i35 + 1;
                            bArr2[i35] = (byte) i33;
                        } else {
                            int i36 = i35 + 1;
                            kl0Var.i = i36;
                            bArr2[i35] = -5;
                            kl0Var.i = putInt16(i33, bArr2, i36);
                        }
                    } else if (i34 == iArrA2.length && iAbs <= 3) {
                        byte[] bArr3 = kl0Var.h;
                        int i37 = kl0Var.i;
                        int i38 = i37 + 1;
                        kl0Var.i = i38;
                        bArr3[i37] = (byte) (251 - iAbs);
                        kl0Var.i = putInt16(i33, bArr3, i38);
                    } else if (i34 != iArrA.length || iAbs > 3) {
                        kl0Var.l(iArrA2, iArr9, i33);
                    } else {
                        int length4 = iArrA2.length - iAbs;
                        byte[] bArr4 = kl0Var.h;
                        int i39 = kl0Var.i;
                        int i40 = i39 + 1;
                        kl0Var.i = i40;
                        bArr4[i39] = (byte) (iAbs + 251);
                        kl0Var.i = putInt16(i33, bArr4, i40);
                        kl0Var.i = kl0Var.n(length4, iArrA2);
                    }
                } else {
                    i12 = i15;
                    if (length2 != i14) {
                        kl0Var.l(iArrA2, iArr9, i33);
                    } else if (Arrays.equals(iArrA, iArrA2)) {
                        byte[] bArr5 = kl0Var.h;
                        int i41 = kl0Var.i;
                        if (i33 <= 63) {
                            kl0Var.i = i41 + 1;
                            bArr5[i41] = (byte) (i32 + 63);
                        } else {
                            int i42 = i41 + 1;
                            kl0Var.i = i42;
                            bArr5[i41] = -9;
                            kl0Var.i = putInt16(i33, bArr5, i42);
                        }
                        kl0Var.m(iArr9[i12]);
                    } else {
                        kl0Var.l(iArrA2, iArr9, i33);
                    }
                }
                i29++;
                iArrA = iArrA2;
                i30 = i31;
                i15 = i12;
                i14 = 1;
            }
            i2 = i15;
            int i43 = kl0Var.i;
            if (i43 + 2 > 0) {
                i3 = i43 + 8;
            }
            i4 = (this.itsExceptionTableTop * 8) + this.itsCodeBufferTop + 16 + 2 + i28 + size2 + i3;
            if (i4 <= 65536) {
                throw new il0("generated bytecode for method exceeds 64K limit.");
            }
            bArr = new byte[i4];
            int iPutInt32 = putInt32(this.itsCodeBufferTop, bArr, putInt16(this.itsMaxLocals, bArr, putInt16(this.itsMaxStack, bArr, putInt32(i4 - 6, bArr, putInt16(this.itsConstantPool.j("Code"), bArr, i2)))));
            System.arraycopy(this.itsCodeBuffer, 0, bArr, iPutInt32, this.itsCodeBufferTop);
            i5 = iPutInt32 + this.itsCodeBufferTop;
            i6 = this.itsExceptionTableTop;
            if (i6 > 0) {
                iPutInt16 = putInt16(i6, bArr, i5);
                for (i11 = 0; i11 < this.itsExceptionTableTop; i11++) {
                    ow1 ow1Var3 = this.itsExceptionTable[i11];
                    labelPC = getLabelPC(ow1Var3.a);
                    labelPC2 = getLabelPC(ow1Var3.b);
                    labelPC3 = getLabelPC(ow1Var3.c);
                    s = ow1Var3.d;
                    if (labelPC != -1) {
                        ed0.l("start label not defined");
                        return;
                    }
                    if (labelPC2 != -1) {
                        ed0.l("end label not defined");
                        return;
                    } else {
                        if (labelPC3 != -1) {
                            ed0.l("handler label not defined");
                            return;
                        }
                        iPutInt16 = putInt16(s, bArr, putInt16(labelPC3, bArr, putInt16(labelPC2, bArr, putInt16(labelPC, bArr, iPutInt16))));
                    }
                }
            } else {
                iPutInt16 = putInt16(0, bArr, i5);
            }
            if (this.itsLineNumberTable != null) {
                i7 = 1;
            } else {
                i7 = 0;
            }
            if (this.itsVarDescriptors != null) {
                i7++;
            }
            if (i3 > 0) {
                i7++;
            }
            iPutInt17 = putInt16(i7, bArr, iPutInt16);
            if (this.itsLineNumberTable != null) {
                iPutInt17 = putInt16(this.itsLineNumberTableTop, bArr, putInt32((this.itsLineNumberTableTop * 4) + 2, bArr, putInt16(this.itsConstantPool.j("LineNumberTable"), bArr, iPutInt17)));
                for (i10 = 0; i10 < this.itsLineNumberTableTop; i10++) {
                    iPutInt17 = putInt32(this.itsLineNumberTable[i10], bArr, iPutInt17);
                }
            }
            if (this.itsVarDescriptors != null) {
                int iPutInt18 = putInt16(this.itsConstantPool.j("LocalVariableTable"), bArr, iPutInt17);
                size = this.itsVarDescriptors.size();
                iPutInt17 = putInt16(size, bArr, putInt32((size * 10) + 2, bArr, iPutInt18));
                for (i9 = 0; i9 < size; i9++) {
                    int[] iArr10 = this.itsVarDescriptors.get(i9);
                    int i44 = iArr10[0];
                    int i45 = iArr10[1];
                    int i46 = iArr10[2];
                    iPutInt17 = putInt16(iArr10[3], bArr, putInt16(i45, bArr, putInt16(i44, bArr, putInt16(this.itsCodeBufferTop - i46, bArr, putInt16(i46, bArr, iPutInt17)))));
                }
            }
            if (i3 > 0) {
                i8 = 0;
                System.arraycopy(kl0Var.h, 0, bArr, putInt16(kl0Var.g.length - 1, bArr, putInt32(kl0Var.i + 2, bArr, putInt16(this.itsConstantPool.j("StackMapTable"), bArr, iPutInt17))), kl0Var.i);
            } else {
                i8 = 0;
            }
            this.itsCurrentMethod.f = bArr;
            this.itsExceptionTable = null;
            this.itsExceptionTableTop = i8;
            this.itsLineNumberTableTop = i8;
            this.itsCodeBufferTop = i8;
            this.itsCurrentMethod = null;
            this.itsMaxStack = i8;
            this.itsStackTop = i8;
            this.itsLabelTableTop = i8;
            this.itsFixupTableTop = i8;
            this.itsVarDescriptors = null;
            this.itsSuperBlockStarts = null;
            this.itsSuperBlockStartsTop = i8;
            this.itsJumpFroms = null;
        }
        i2 = 0;
        i3 = i2;
        i4 = (this.itsExceptionTableTop * 8) + this.itsCodeBufferTop + 16 + 2 + i28 + size2 + i3;
        if (i4 <= 65536) {
            throw new il0("generated bytecode for method exceeds 64K limit.");
        }
        bArr = new byte[i4];
        int iPutInt33 = putInt32(this.itsCodeBufferTop, bArr, putInt16(this.itsMaxLocals, bArr, putInt16(this.itsMaxStack, bArr, putInt32(i4 - 6, bArr, putInt16(this.itsConstantPool.j("Code"), bArr, i2)))));
        System.arraycopy(this.itsCodeBuffer, 0, bArr, iPutInt33, this.itsCodeBufferTop);
        i5 = iPutInt33 + this.itsCodeBufferTop;
        i6 = this.itsExceptionTableTop;
        if (i6 > 0) {
            iPutInt16 = putInt16(i6, bArr, i5);
            while (i11 < this.itsExceptionTableTop) {
                ow1 ow1Var4 = this.itsExceptionTable[i11];
                labelPC = getLabelPC(ow1Var4.a);
                labelPC2 = getLabelPC(ow1Var4.b);
                labelPC3 = getLabelPC(ow1Var4.c);
                s = ow1Var4.d;
                if (labelPC != -1) {
                    ed0.l("start label not defined");
                    return;
                }
                if (labelPC2 != -1) {
                    ed0.l("end label not defined");
                    return;
                } else {
                    if (labelPC3 != -1) {
                        ed0.l("handler label not defined");
                        return;
                    }
                    iPutInt16 = putInt16(s, bArr, putInt16(labelPC3, bArr, putInt16(labelPC2, bArr, putInt16(labelPC, bArr, iPutInt16))));
                }
            }
        } else {
            iPutInt16 = putInt16(0, bArr, i5);
        }
        if (this.itsLineNumberTable != null) {
            i7 = 1;
        } else {
            i7 = 0;
        }
        if (this.itsVarDescriptors != null) {
            i7++;
        }
        if (i3 > 0) {
            i7++;
        }
        iPutInt17 = putInt16(i7, bArr, iPutInt16);
        if (this.itsLineNumberTable != null) {
            iPutInt17 = putInt16(this.itsLineNumberTableTop, bArr, putInt32((this.itsLineNumberTableTop * 4) + 2, bArr, putInt16(this.itsConstantPool.j("LineNumberTable"), bArr, iPutInt17)));
            while (i10 < this.itsLineNumberTableTop) {
                iPutInt17 = putInt32(this.itsLineNumberTable[i10], bArr, iPutInt17);
            }
        }
        if (this.itsVarDescriptors != null) {
            int iPutInt19 = putInt16(this.itsConstantPool.j("LocalVariableTable"), bArr, iPutInt17);
            size = this.itsVarDescriptors.size();
            iPutInt17 = putInt16(size, bArr, putInt32((size * 10) + 2, bArr, iPutInt19));
            while (i9 < size) {
                int[] iArr11 = this.itsVarDescriptors.get(i9);
                int i47 = iArr11[0];
                int i48 = iArr11[1];
                int i49 = iArr11[2];
                iPutInt17 = putInt16(iArr11[3], bArr, putInt16(i48, bArr, putInt16(i47, bArr, putInt16(this.itsCodeBufferTop - i49, bArr, putInt16(i49, bArr, iPutInt17)))));
            }
        }
        if (i3 > 0) {
            i8 = 0;
            System.arraycopy(kl0Var.h, 0, bArr, putInt16(kl0Var.g.length - 1, bArr, putInt32(kl0Var.i + 2, bArr, putInt16(this.itsConstantPool.j("StackMapTable"), bArr, iPutInt17))), kl0Var.i);
        } else {
            i8 = 0;
        }
        this.itsCurrentMethod.f = bArr;
        this.itsExceptionTable = null;
        this.itsExceptionTableTop = i8;
        this.itsLineNumberTableTop = i8;
        this.itsCodeBufferTop = i8;
        this.itsCurrentMethod = null;
        this.itsMaxStack = i8;
        this.itsStackTop = i8;
        this.itsLabelTableTop = i8;
        this.itsFixupTableTop = i8;
        this.itsVarDescriptors = null;
        this.itsSuperBlockStarts = null;
        this.itsSuperBlockStartsTop = i8;
        this.itsJumpFroms = null;
    }

    public byte[] toByteArray() {
        short sJ;
        int i;
        short sJ2;
        if (this.itsBootstrapMethods != null) {
            sJ = this.itsConstantPool.j("BootstrapMethods");
            i = 1;
        } else {
            sJ = 0;
            i = 0;
        }
        if (this.itsSourceFileNameIndex != 0) {
            i++;
            sJ2 = this.itsConstantPool.j("SourceFile");
        } else {
            sJ2 = 0;
        }
        int writeSize = getWriteSize();
        byte[] bArr = new byte[writeSize];
        int iPutInt16 = putInt16(MajorVersion, bArr, putInt16(MinorVersion, bArr, putInt32(FileHeaderConstant, bArr, 0)));
        wv0 wv0Var = this.itsConstantPool;
        int iPutInt17 = putInt16((short) wv0Var.i, bArr, iPutInt16);
        System.arraycopy(wv0Var.l, 0, bArr, iPutInt17, wv0Var.h);
        int iPutInt18 = putInt16(this.itsInterfaces.size(), bArr, putInt16(this.itsSuperClassIndex, bArr, putInt16(this.itsThisClassIndex, bArr, putInt16(this.itsFlags, bArr, iPutInt17 + wv0Var.h))));
        for (int i2 = 0; i2 < this.itsInterfaces.size(); i2++) {
            iPutInt18 = putInt16(this.itsInterfaces.get(i2).shortValue(), bArr, iPutInt18);
        }
        int iPutInt19 = putInt16(this.itsFields.size(), bArr, iPutInt18);
        for (int i3 = 0; i3 < this.itsFields.size(); i3++) {
            fl0 fl0Var = this.itsFields.get(i3);
            int iPutInt110 = putInt16(fl0Var.b, bArr, putInt16(fl0Var.a, bArr, putInt16(fl0Var.c, bArr, iPutInt19)));
            iPutInt19 = fl0Var.d ? putInt16(fl0Var.g, bArr, putInt16(fl0Var.f, bArr, putInt16(0, bArr, putInt16(fl0Var.e, bArr, putInt16(1, bArr, iPutInt110))))) : putInt16(0, bArr, iPutInt110);
        }
        int iPutInt111 = putInt16(this.itsMethods.size(), bArr, iPutInt19);
        for (int i4 = 0; i4 < this.itsMethods.size(); i4++) {
            gl0 gl0Var = this.itsMethods.get(i4);
            int iPutInt112 = putInt16(1, bArr, putInt16(gl0Var.d, bArr, putInt16(gl0Var.c, bArr, putInt16(gl0Var.e, bArr, iPutInt111))));
            byte[] bArr2 = gl0Var.f;
            System.arraycopy(bArr2, 0, bArr, iPutInt112, bArr2.length);
            iPutInt111 = iPutInt112 + gl0Var.f.length;
        }
        int iPutInt113 = putInt16(i, bArr, iPutInt111);
        if (this.itsBootstrapMethods != null) {
            iPutInt113 = putInt16(this.itsBootstrapMethods.size(), bArr, putInt32(this.itsBootstrapMethodsLength + 2, bArr, putInt16(sJ, bArr, iPutInt113)));
            for (int i5 = 0; i5 < this.itsBootstrapMethods.size(); i5++) {
                hl0 hl0Var = this.itsBootstrapMethods.get(i5);
                byte[] bArr3 = hl0Var.a;
                System.arraycopy(bArr3, 0, bArr, iPutInt113, bArr3.length);
                iPutInt113 += hl0Var.a.length;
            }
        }
        if (this.itsSourceFileNameIndex != 0) {
            iPutInt113 = putInt16(this.itsSourceFileNameIndex, bArr, putInt32(2, bArr, putInt16(sJ2, bArr, iPutInt113)));
        }
        if (iPutInt113 == writeSize) {
            return bArr;
        }
        throw new RuntimeException();
    }

    public void write(OutputStream outputStream) throws IOException {
        outputStream.write(toByteArray());
    }

    public void markLabel(int i, int i2) {
        markLabel(i);
        this.itsStackTop = i2;
    }

    public final void markTableSwitchCase(int i, int i2) {
        addSuperBlockStart(this.itsCodeBufferTop);
        this.itsJumpFroms.put(Integer.valueOf(this.itsCodeBufferTop), Integer.valueOf(i));
        setTableSwitchJump(i, i2, this.itsCodeBufferTop);
    }

    public void addField(String str, String str2, short s) {
        this.itsFields.add(new fl0(this.itsConstantPool.j(str), this.itsConstantPool.j(str2), s));
    }

    public void addField(String str, String str2, short s, long j) {
        fl0 fl0Var = new fl0(this.itsConstantPool.j(str), this.itsConstantPool.j(str2), s);
        short sJ = this.itsConstantPool.j("ConstantValue");
        int iE = this.itsConstantPool.e(j);
        fl0Var.d = true;
        fl0Var.e = sJ;
        fl0Var.f = (byte) 2;
        fl0Var.g = iE;
        this.itsFields.add(fl0Var);
    }

    public void addLoadConstant(long j) {
        add(20, this.itsConstantPool.e(j));
    }

    public void addLoadConstant(float f) {
        add(18, this.itsConstantPool.c(f));
    }

    public void addLoadConstant(double d) {
        add(20, this.itsConstantPool.b(d));
    }

    public void addLoadConstant(String str) {
        add(18, this.itsConstantPool.f(str));
    }

    public void addField(String str, String str2, short s, double d) {
        fl0 fl0Var = new fl0(this.itsConstantPool.j(str), this.itsConstantPool.j(str2), s);
        short sJ = this.itsConstantPool.j("ConstantValue");
        int iB = this.itsConstantPool.b(d);
        fl0Var.d = true;
        fl0Var.e = sJ;
        fl0Var.f = (byte) 2;
        fl0Var.g = iB;
        this.itsFields.add(fl0Var);
    }

    public void addPush(boolean z) {
        add(z ? 4 : 3);
    }

    public void addPush(long j) {
        int i = (int) j;
        if (i == j) {
            addPush(i);
            add(Token.BREAK);
        } else {
            addLoadConstant(j);
        }
    }

    public void addPush(double d) {
        if (d == 0.0d) {
            add(14);
            if (1.0d / d < 0.0d) {
                add(Token.INC);
                return;
            }
            return;
        }
        if (d != 1.0d && d != -1.0d) {
            addLoadConstant(d);
            return;
        }
        add(15);
        if (d < 0.0d) {
            add(Token.INC);
        }
    }

    public void addPush(int i) {
        byte b = (byte) i;
        if (b != i) {
            short s = (short) i;
            if (s == i) {
                add(17, s);
                return;
            } else {
                addLoadConstant(i);
                return;
            }
        }
        if (i == -1) {
            add(2);
        } else if (i >= 0 && i <= 5) {
            add((byte) (i + 3));
        } else {
            add(16, b);
        }
    }

    public void add(int i) {
        if (opcodeCount(i) == 0) {
            int iStackChange = this.itsStackTop + stackChange(i);
            if (iStackChange < 0 || 32767 < iStackChange) {
                badStack(iStackChange);
            }
            addToCodeBuffer(i);
            short s = (short) iStackChange;
            this.itsStackTop = s;
            if (iStackChange > this.itsMaxStack) {
                this.itsMaxStack = s;
            }
            if (i == 191) {
                addSuperBlockStart(this.itsCodeBufferTop);
                return;
            }
            return;
        }
        ed0.j("Unexpected operands");
    }

    public void add(int i, int i2, int i3) {
        int iStackChange = this.itsStackTop + stackChange(i);
        if (iStackChange < 0 || 32767 < iStackChange) {
            badStack(iStackChange);
        }
        if (i == 132) {
            if (i2 < 0 || 65536 <= i2) {
                throw new il0("out of range variable");
            }
            if (i3 < 0 || 65536 <= i3) {
                throw new il0("out of range increment");
            }
            if (i2 <= 255 && i3 <= 127) {
                addToCodeBuffer(Token.FOR);
                addToCodeBuffer(i2);
                addToCodeBuffer(i3);
            } else {
                addToCodeBuffer(196);
                addToCodeBuffer(Token.FOR);
                addToCodeInt16(i2);
                addToCodeInt16(i3);
            }
        } else {
            if (i != 197) {
                ed0.j("Unexpected opcode for 2 operands");
                return;
            }
            if (i2 < 0 || i2 >= 65536) {
                ed0.j("out of range index");
                return;
            } else if (i3 >= 0 && i3 < 256) {
                addToCodeBuffer(197);
                addToCodeInt16(i2);
                addToCodeBuffer(i3);
            } else {
                ed0.j("out of range dimensions");
                return;
            }
        }
        short s = (short) iStackChange;
        this.itsStackTop = s;
        if (iStackChange > this.itsMaxStack) {
            this.itsMaxStack = s;
        }
    }

    public void add(int i, String str) {
        int iStackChange = this.itsStackTop + stackChange(i);
        if (iStackChange < 0 || 32767 < iStackChange) {
            badStack(iStackChange);
        }
        if (i != 187 && i != 189 && i != 192 && i != 193) {
            ed0.j("bad opcode for class reference");
            return;
        }
        short sA = this.itsConstantPool.a(str);
        addToCodeBuffer(i);
        addToCodeInt16(sA);
        short s = (short) iStackChange;
        this.itsStackTop = s;
        if (iStackChange > this.itsMaxStack) {
            this.itsMaxStack = s;
        }
    }

    public void add(int i, String str, String str2, String str3) {
        int i2;
        int iStackChange = this.itsStackTop + stackChange(i);
        char cCharAt = str3.charAt(0);
        int i3 = (cCharAt == 'J' || cCharAt == 'D') ? 2 : 1;
        switch (i) {
            case Token.ARROW /* 178 */:
            case 180:
                i2 = iStackChange + i3;
                break;
            case Token.YIELD_STAR /* 179 */:
            case Token.TEMPLATE_CHARS /* 181 */:
                i2 = iStackChange - i3;
                break;
            default:
                ed0.j("bad opcode for field reference");
                return;
        }
        if (i2 < 0 || 32767 < i2) {
            badStack(i2);
        }
        wv0 wv0Var = this.itsConstantPool;
        wv0Var.getClass();
        w42 w42Var = new w42(str, str2, str3);
        HashMap map = wv0Var.d;
        int iIntValue = ((Integer) map.getOrDefault(w42Var, -1)).intValue();
        if (iIntValue == -1) {
            short sI = wv0Var.i(str2, str3);
            short sA = wv0Var.a(str);
            wv0Var.k(5);
            byte[] bArr = wv0Var.l;
            int i4 = wv0Var.h;
            int i5 = i4 + 1;
            wv0Var.h = i5;
            bArr[i4] = 9;
            int iPutInt16 = putInt16(sA, bArr, i5);
            wv0Var.h = iPutInt16;
            wv0Var.h = putInt16(sI, wv0Var.l, iPutInt16);
            iIntValue = wv0Var.i;
            wv0Var.i = iIntValue + 1;
            map.put(w42Var, Integer.valueOf(iIntValue));
        }
        wv0Var.n(iIntValue, w42Var);
        wv0Var.k.put(Integer.valueOf(iIntValue), (byte) 9);
        addToCodeBuffer(i);
        addToCodeInt16((short) iIntValue);
        short s = (short) i2;
        this.itsStackTop = s;
        if (i2 > this.itsMaxStack) {
            this.itsMaxStack = s;
        }
    }
}
