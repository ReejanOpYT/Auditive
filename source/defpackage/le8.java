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
public final class le8 {
    public static final le8 m;
    public static final le8 n;
    public static final le8[] o;
    public static final /* synthetic */ le8[] p;
    public final byte i;

    /* JADX INFO: Fake field, exist only in values array */
    le8 EF0;

    static {
        we8 we8Var = we8.DOUBLE;
        le8 le8Var = new le8("DOUBLE", 0, 0, 1, we8Var);
        we8 we8Var2 = we8.FLOAT;
        le8 le8Var2 = new le8("FLOAT", 1, 1, 1, we8Var2);
        we8 we8Var3 = we8.LONG;
        le8 le8Var3 = new le8("INT64", 2, 2, 1, we8Var3);
        le8 le8Var4 = new le8("UINT64", 3, 3, 1, we8Var3);
        we8 we8Var4 = we8.INT;
        le8 le8Var5 = new le8("INT32", 4, 4, 1, we8Var4);
        le8 le8Var6 = new le8("FIXED64", 5, 5, 1, we8Var3);
        le8 le8Var7 = new le8("FIXED32", 6, 6, 1, we8Var4);
        we8 we8Var5 = we8.BOOLEAN;
        le8 le8Var8 = new le8("BOOL", 7, 7, 1, we8Var5);
        we8 we8Var6 = we8.STRING;
        le8 le8Var9 = new le8("STRING", 8, 8, 1, we8Var6);
        we8 we8Var7 = we8.MESSAGE;
        le8 le8Var10 = new le8("MESSAGE", 9, 9, 1, we8Var7);
        we8 we8Var8 = we8.BYTE_STRING;
        le8 le8Var11 = new le8("BYTES", 10, 10, 1, we8Var8);
        le8 le8Var12 = new le8("UINT32", 11, 11, 1, we8Var4);
        we8 we8Var9 = we8.ENUM;
        le8 le8Var13 = new le8("ENUM", 12, 12, 1, we8Var9);
        le8 le8Var14 = new le8("SFIXED32", 13, 13, 1, we8Var4);
        le8 le8Var15 = new le8("SFIXED64", 14, 14, 1, we8Var3);
        le8 le8Var16 = new le8("SINT32", 15, 15, 1, we8Var4);
        le8 le8Var17 = new le8("SINT64", 16, 16, 1, we8Var3);
        le8 le8Var18 = new le8("GROUP", 17, 17, 1, we8Var7);
        le8 le8Var19 = new le8("DOUBLE_LIST", 18, 18, 2, we8Var);
        le8 le8Var20 = new le8("FLOAT_LIST", 19, 19, 2, we8Var2);
        le8 le8Var21 = new le8("INT64_LIST", 20, 20, 2, we8Var3);
        le8 le8Var22 = new le8("UINT64_LIST", 21, 21, 2, we8Var3);
        le8 le8Var23 = new le8("INT32_LIST", 22, 22, 2, we8Var4);
        le8 le8Var24 = new le8("FIXED64_LIST", 23, 23, 2, we8Var3);
        le8 le8Var25 = new le8("FIXED32_LIST", 24, 24, 2, we8Var4);
        le8 le8Var26 = new le8("BOOL_LIST", 25, 25, 2, we8Var5);
        le8 le8Var27 = new le8("STRING_LIST", 26, 26, 2, we8Var6);
        le8 le8Var28 = new le8("MESSAGE_LIST", 27, 27, 2, we8Var7);
        le8 le8Var29 = new le8("BYTES_LIST", 28, 28, 2, we8Var8);
        le8 le8Var30 = new le8("UINT32_LIST", 29, 29, 2, we8Var4);
        le8 le8Var31 = new le8("ENUM_LIST", 30, 30, 2, we8Var9);
        le8 le8Var32 = new le8("SFIXED32_LIST", 31, 31, 2, we8Var4);
        le8 le8Var33 = new le8("SFIXED64_LIST", 32, 32, 2, we8Var3);
        le8 le8Var34 = new le8("SINT32_LIST", 33, 33, 2, we8Var4);
        le8 le8Var35 = new le8("SINT64_LIST", 34, 34, 2, we8Var3);
        le8 le8Var36 = new le8("DOUBLE_LIST_PACKED", 35, 35, 3, we8Var);
        m = le8Var36;
        le8 le8Var37 = new le8("FLOAT_LIST_PACKED", 36, 36, 3, we8Var2);
        le8 le8Var38 = new le8("INT64_LIST_PACKED", 37, 37, 3, we8Var3);
        le8 le8Var39 = new le8("UINT64_LIST_PACKED", 38, 38, 3, we8Var3);
        le8 le8Var40 = new le8("INT32_LIST_PACKED", 39, 39, 3, we8Var4);
        le8 le8Var41 = new le8("FIXED64_LIST_PACKED", 40, 40, 3, we8Var3);
        le8 le8Var42 = new le8("FIXED32_LIST_PACKED", 41, 41, 3, we8Var4);
        le8 le8Var43 = new le8("BOOL_LIST_PACKED", 42, 42, 3, we8Var5);
        le8 le8Var44 = new le8("UINT32_LIST_PACKED", 43, 43, 3, we8Var4);
        le8 le8Var45 = new le8("ENUM_LIST_PACKED", 44, 44, 3, we8Var9);
        le8 le8Var46 = new le8("SFIXED32_LIST_PACKED", 45, 45, 3, we8Var4);
        le8 le8Var47 = new le8("SFIXED64_LIST_PACKED", 46, 46, 3, we8Var3);
        le8 le8Var48 = new le8("SINT32_LIST_PACKED", 47, 47, 3, we8Var4);
        le8 le8Var49 = new le8("SINT64_LIST_PACKED", 48, 48, 3, we8Var3);
        n = le8Var49;
        p = new le8[]{le8Var, le8Var2, le8Var3, le8Var4, le8Var5, le8Var6, le8Var7, le8Var8, le8Var9, le8Var10, le8Var11, le8Var12, le8Var13, le8Var14, le8Var15, le8Var16, le8Var17, le8Var18, le8Var19, le8Var20, le8Var21, le8Var22, le8Var23, le8Var24, le8Var25, le8Var26, le8Var27, le8Var28, le8Var29, le8Var30, le8Var31, le8Var32, le8Var33, le8Var34, le8Var35, le8Var36, le8Var37, le8Var38, le8Var39, le8Var40, le8Var41, le8Var42, le8Var43, le8Var44, le8Var45, le8Var46, le8Var47, le8Var48, le8Var49, new le8("GROUP_LIST", 49, 49, 2, we8Var7), new le8("MAP", 50, 50, 4, we8.VOID)};
        le8[] le8VarArrValues = values();
        o = new le8[le8VarArrValues.length];
        for (le8 le8Var50 : le8VarArrValues) {
            o[le8Var50.i] = le8Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public le8(String str, int i, int i2, int i3, we8 we8Var) {
        super(str, i);
        this.i = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            Class cls = we8Var.i;
        }
        if (i3 == 1) {
            we8 we8Var2 = we8.VOID;
            we8Var.ordinal();
        }
    }

    public static le8[] values() {
        return (le8[]) p.clone();
    }
}
