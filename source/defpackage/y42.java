package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y42 {
    public static final y42 m;
    public static final y42 n;
    public static final y42[] o;
    public static final /* synthetic */ y42[] p;
    public final byte i;

    /* JADX INFO: Fake field, exist only in values array */
    y42 EF0;

    static {
        ac3 ac3Var = ac3.DOUBLE;
        y42 y42Var = new y42("DOUBLE", 0, 0, 1, ac3Var);
        ac3 ac3Var2 = ac3.FLOAT;
        y42 y42Var2 = new y42("FLOAT", 1, 1, 1, ac3Var2);
        ac3 ac3Var3 = ac3.LONG;
        y42 y42Var3 = new y42("INT64", 2, 2, 1, ac3Var3);
        y42 y42Var4 = new y42("UINT64", 3, 3, 1, ac3Var3);
        ac3 ac3Var4 = ac3.INT;
        y42 y42Var5 = new y42("INT32", 4, 4, 1, ac3Var4);
        y42 y42Var6 = new y42("FIXED64", 5, 5, 1, ac3Var3);
        y42 y42Var7 = new y42("FIXED32", 6, 6, 1, ac3Var4);
        ac3 ac3Var5 = ac3.BOOLEAN;
        y42 y42Var8 = new y42("BOOL", 7, 7, 1, ac3Var5);
        ac3 ac3Var6 = ac3.STRING;
        y42 y42Var9 = new y42("STRING", 8, 8, 1, ac3Var6);
        ac3 ac3Var7 = ac3.MESSAGE;
        y42 y42Var10 = new y42("MESSAGE", 9, 9, 1, ac3Var7);
        ac3 ac3Var8 = ac3.BYTE_STRING;
        y42 y42Var11 = new y42("BYTES", 10, 10, 1, ac3Var8);
        y42 y42Var12 = new y42("UINT32", 11, 11, 1, ac3Var4);
        ac3 ac3Var9 = ac3.ENUM;
        y42 y42Var13 = new y42("ENUM", 12, 12, 1, ac3Var9);
        y42 y42Var14 = new y42("SFIXED32", 13, 13, 1, ac3Var4);
        y42 y42Var15 = new y42("SFIXED64", 14, 14, 1, ac3Var3);
        y42 y42Var16 = new y42("SINT32", 15, 15, 1, ac3Var4);
        y42 y42Var17 = new y42("SINT64", 16, 16, 1, ac3Var3);
        y42 y42Var18 = new y42("GROUP", 17, 17, 1, ac3Var7);
        y42 y42Var19 = new y42("DOUBLE_LIST", 18, 18, 2, ac3Var);
        y42 y42Var20 = new y42("FLOAT_LIST", 19, 19, 2, ac3Var2);
        y42 y42Var21 = new y42("INT64_LIST", 20, 20, 2, ac3Var3);
        y42 y42Var22 = new y42("UINT64_LIST", 21, 21, 2, ac3Var3);
        y42 y42Var23 = new y42("INT32_LIST", 22, 22, 2, ac3Var4);
        y42 y42Var24 = new y42("FIXED64_LIST", 23, 23, 2, ac3Var3);
        y42 y42Var25 = new y42("FIXED32_LIST", 24, 24, 2, ac3Var4);
        y42 y42Var26 = new y42("BOOL_LIST", 25, 25, 2, ac3Var5);
        y42 y42Var27 = new y42("STRING_LIST", 26, 26, 2, ac3Var6);
        y42 y42Var28 = new y42("MESSAGE_LIST", 27, 27, 2, ac3Var7);
        y42 y42Var29 = new y42("BYTES_LIST", 28, 28, 2, ac3Var8);
        y42 y42Var30 = new y42("UINT32_LIST", 29, 29, 2, ac3Var4);
        y42 y42Var31 = new y42("ENUM_LIST", 30, 30, 2, ac3Var9);
        y42 y42Var32 = new y42("SFIXED32_LIST", 31, 31, 2, ac3Var4);
        y42 y42Var33 = new y42("SFIXED64_LIST", 32, 32, 2, ac3Var3);
        y42 y42Var34 = new y42("SINT32_LIST", 33, 33, 2, ac3Var4);
        y42 y42Var35 = new y42("SINT64_LIST", 34, 34, 2, ac3Var3);
        y42 y42Var36 = new y42("DOUBLE_LIST_PACKED", 35, 35, 3, ac3Var);
        m = y42Var36;
        y42 y42Var37 = new y42("FLOAT_LIST_PACKED", 36, 36, 3, ac3Var2);
        y42 y42Var38 = new y42("INT64_LIST_PACKED", 37, 37, 3, ac3Var3);
        y42 y42Var39 = new y42("UINT64_LIST_PACKED", 38, 38, 3, ac3Var3);
        y42 y42Var40 = new y42("INT32_LIST_PACKED", 39, 39, 3, ac3Var4);
        y42 y42Var41 = new y42("FIXED64_LIST_PACKED", 40, 40, 3, ac3Var3);
        y42 y42Var42 = new y42("FIXED32_LIST_PACKED", 41, 41, 3, ac3Var4);
        y42 y42Var43 = new y42("BOOL_LIST_PACKED", 42, 42, 3, ac3Var5);
        y42 y42Var44 = new y42("UINT32_LIST_PACKED", 43, 43, 3, ac3Var4);
        y42 y42Var45 = new y42("ENUM_LIST_PACKED", 44, 44, 3, ac3Var9);
        y42 y42Var46 = new y42("SFIXED32_LIST_PACKED", 45, 45, 3, ac3Var4);
        y42 y42Var47 = new y42("SFIXED64_LIST_PACKED", 46, 46, 3, ac3Var3);
        y42 y42Var48 = new y42("SINT32_LIST_PACKED", 47, 47, 3, ac3Var4);
        y42 y42Var49 = new y42("SINT64_LIST_PACKED", 48, 48, 3, ac3Var3);
        n = y42Var49;
        p = new y42[]{y42Var, y42Var2, y42Var3, y42Var4, y42Var5, y42Var6, y42Var7, y42Var8, y42Var9, y42Var10, y42Var11, y42Var12, y42Var13, y42Var14, y42Var15, y42Var16, y42Var17, y42Var18, y42Var19, y42Var20, y42Var21, y42Var22, y42Var23, y42Var24, y42Var25, y42Var26, y42Var27, y42Var28, y42Var29, y42Var30, y42Var31, y42Var32, y42Var33, y42Var34, y42Var35, y42Var36, y42Var37, y42Var38, y42Var39, y42Var40, y42Var41, y42Var42, y42Var43, y42Var44, y42Var45, y42Var46, y42Var47, y42Var48, y42Var49, new y42("GROUP_LIST", 49, 49, 2, ac3Var7), new y42("MAP", 50, 50, 4, ac3.VOID)};
        y42[] y42VarArrValues = values();
        o = new y42[y42VarArrValues.length];
        for (y42 y42Var50 : y42VarArrValues) {
            o[y42Var50.i] = y42Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y42(String str, int i, int i2, int i3, ac3 ac3Var) {
        super(str, i);
        this.i = i2;
        int iC = oj5.C(i3);
        if (iC == 1 || iC == 3) {
            Class cls = ac3Var.i;
        }
        if (i3 == 1) {
            ac3Var.ordinal();
        }
    }

    public static y42 valueOf(String str) {
        return (y42) Enum.valueOf(y42.class, str);
    }

    public static y42[] values() {
        return (y42[]) p.clone();
    }
}
