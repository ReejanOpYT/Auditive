package com.metrolist.innertubex.cipher;

import defpackage.cy0;
import defpackage.dw6;
import defpackage.dy0;
import defpackage.e51;
import defpackage.ed0;
import defpackage.g21;
import defpackage.gn4;
import defpackage.gt5;
import defpackage.mt;
import defpackage.vz0;
import defpackage.wv6;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ZemerCipherSolver {
    private static final String N_PROBE_INPUT = "KdrqFlzJXl9EcCwlmEy";
    private static final String PLAYER_IIFE_TRAILER = "})(_yt_player);";
    private final QuickJsEngine engine;
    public static final Companion Companion = new Companion(null);
    private static final gt5 VALID_N_RESULT = new gt5("^[A-Za-z0-9_-]+$");

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.ZemerCipherSolver$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.ZemerCipherSolver", f = "ZemerCipherSolver.kt", l = {Token.GET_REF}, m = "call", v = 2)
    public static final class AnonymousClass1 extends dy0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(cy0<? super AnonymousClass1> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZemerCipherSolver.this.call(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.ZemerCipherSolver$solveN$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.ZemerCipherSolver", f = "ZemerCipherSolver.kt", l = {Token.ENUM_INIT_VALUES_IN_ORDER}, m = "solveN", v = 2)
    public static final class C00771 extends dy0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00771(cy0<? super C00771> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZemerCipherSolver.this.solveN(null, this);
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.ZemerCipherSolver$solveSignature$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.ZemerCipherSolver", f = "ZemerCipherSolver.kt", l = {64}, m = "solveSignature", v = 2)
    public static final class C00781 extends dy0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00781(cy0<? super C00781> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZemerCipherSolver.this.solveSignature(null, this);
        }
    }

    private ZemerCipherSolver(QuickJsEngine quickJsEngine) {
        this.engine = quickJsEngine;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object call(String str, String str2, cy0<? super String> cy0Var) {
        AnonymousClass1 anonymousClass1;
        if (cy0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cy0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cy0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cy0Var);
        }
        Object objCallFunction = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                mt.R(objCallFunction);
                QuickJsEngine quickJsEngine = this.engine;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 1;
                objCallFunction = quickJsEngine.callFunction(str, str2, anonymousClass1);
                vz0 vz0Var = vz0.i;
                if (objCallFunction == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(objCallFunction);
            }
            return (String) objCallFunction;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Object dispose(cy0<? super Unit> cy0Var) {
        return this.engine.dispose(cy0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object solveN(String str, cy0<? super String> cy0Var) {
        C00771 c00771;
        if (cy0Var instanceof C00771) {
            c00771 = (C00771) cy0Var;
            int i = c00771.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00771.label = i - Integer.MIN_VALUE;
            } else {
                c00771 = new C00771(cy0Var);
            }
        } else {
            c00771 = new C00771(cy0Var);
        }
        Object objCall = c00771.result;
        int i2 = c00771.label;
        if (i2 == 0) {
            mt.R(objCall);
            c00771.L$0 = str;
            c00771.label = 1;
            objCall = call("_nTransformFunc", str, c00771);
            Object obj = vz0.i;
            if (objCall == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) c00771.L$0;
            mt.R(objCall);
        }
        String str2 = (String) objCall;
        if (str2 == null || wv6.f0(str2) || str2.equals(str)) {
            return null;
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object solveSignature(String str, cy0<? super String> cy0Var) {
        C00781 c00781;
        if (cy0Var instanceof C00781) {
            c00781 = (C00781) cy0Var;
            int i = c00781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00781.label = i - Integer.MIN_VALUE;
            } else {
                c00781 = new C00781(cy0Var);
            }
        } else {
            c00781 = new C00781(cy0Var);
        }
        Object objCall = c00781.result;
        int i2 = c00781.label;
        if (i2 == 0) {
            mt.R(objCall);
            c00781.L$0 = null;
            c00781.label = 1;
            objCall = call("_cipherSigFunc", str, c00781);
            Object obj = vz0.i;
            if (objCall == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objCall);
        }
        String str2 = (String) objCall;
        if (str2 == null || wv6.f0(str2)) {
            return null;
        }
        return str2;
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String buildModifiedPlayerScript$com_github_MetrolistGroup_innertubex(String str, RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig) {
            str.getClass();
            hardcodedPlayerConfig.getClass();
            String sigJsExpression = hardcodedPlayerConfig.getSigJsExpression();
            if (sigJsExpression == null) {
                ed0.j("Required value was null.");
                return null;
            }
            String strH = dw6.H(sigJsExpression, "INPUT", "sig");
            String nJsExpression = hardcodedPlayerConfig.getNJsExpression();
            if (nJsExpression != null) {
                String strQ = gn4.q("; window._cipherSigFunc=function(sig){try{return ", strH, ";}catch(e){return null;}};window._nTransformFunc=function(n){try{return ", dw6.H(nJsExpression, "INPUT", "n"), ";}catch(e){return n;}}; ");
                return wv6.P(str, ZemerCipherSolver.PLAYER_IIFE_TRAILER, false) ? dw6.H(str, ZemerCipherSolver.PLAYER_IIFE_TRAILER, strQ.concat(" })(_yt_player);")) : g21.o(str, "\n", strQ);
            }
            ed0.j("Required value was null.");
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:45:0x00e5 A[Catch: Exception -> 0x0093, CancellationException -> 0x0096, PHI: r1 r9 r10
          0x00e5: PHI (r1v7 java.lang.String) = (r1v17 java.lang.String), (r1v18 java.lang.String) binds: [B:43:0x00e1, B:32:0x00a5] A[DONT_GENERATE, DONT_INLINE]
          0x00e5: PHI (r9v17 com.metrolist.innertubex.cipher.QuickJsEngine) = (r9v52 com.metrolist.innertubex.cipher.QuickJsEngine), (r9v53 com.metrolist.innertubex.cipher.QuickJsEngine) binds: [B:43:0x00e1, B:32:0x00a5] A[DONT_GENERATE, DONT_INLINE]
          0x00e5: PHI (r10v6 com.metrolist.innertubex.cipher.RemotePlayerConfigParser$HardcodedPlayerConfig) = 
          (r10v3 com.metrolist.innertubex.cipher.RemotePlayerConfigParser$HardcodedPlayerConfig)
          (r10v8 com.metrolist.innertubex.cipher.RemotePlayerConfigParser$HardcodedPlayerConfig)
         binds: [B:43:0x00e1, B:32:0x00a5] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x0096, Exception -> 0x0093, blocks: (B:25:0x008f, B:48:0x00f8, B:32:0x00a5, B:45:0x00e5, B:35:0x00b5, B:42:0x00d4), top: B:79:0x0022 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:48:0x00f8 A[Catch: Exception -> 0x0093, CancellationException -> 0x0096, PHI: r1 r9 r10
          0x00f8: PHI (r1v10 java.lang.String) = (r1v15 java.lang.String), (r1v16 java.lang.String) binds: [B:46:0x00f4, B:25:0x008f] A[DONT_GENERATE, DONT_INLINE]
          0x00f8: PHI (r9v20 ??) = (r9v50 ??), (r9v51 ??) binds: [B:46:0x00f4, B:25:0x008f] A[DONT_GENERATE, DONT_INLINE]
          0x00f8: PHI (r10v9 com.metrolist.innertubex.cipher.RemotePlayerConfigParser$HardcodedPlayerConfig) = 
          (r10v6 com.metrolist.innertubex.cipher.RemotePlayerConfigParser$HardcodedPlayerConfig)
          (r10v12 com.metrolist.innertubex.cipher.RemotePlayerConfigParser$HardcodedPlayerConfig)
         binds: [B:46:0x00f4, B:25:0x008f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0096, Exception -> 0x0093, blocks: (B:25:0x008f, B:48:0x00f8, B:32:0x00a5, B:45:0x00e5, B:35:0x00b5, B:42:0x00d4), top: B:79:0x0022 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x010c  */
        /* JADX WARN: Code duplicated, block: B:54:0x011d  */
        /* JADX WARN: Code duplicated, block: B:57:0x0122 A[Catch: Exception -> 0x0066, CancellationException -> 0x006c, TryCatch #6 {CancellationException -> 0x006c, Exception -> 0x0066, blocks: (B:15:0x0061, B:55:0x011e, B:57:0x0122, B:59:0x0128, B:61:0x012e, B:63:0x0138, B:65:0x013e, B:66:0x0145, B:22:0x007e, B:52:0x010d), top: B:79:0x0022 }] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v20, types: [com.metrolist.innertubex.cipher.QuickJsEngine, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v50 */
        /* JADX WARN: Type inference failed for: r9v51 */
        public final Object create(String str, RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig, cy0<? super ZemerCipherSolver> cy0Var) throws Exception {
            ZemerCipherSolver$Companion$create$1 zemerCipherSolver$Companion$create$1;
            String str2;
            QuickJsEngine quickJsEngine;
            Object obj;
            QuickJsEngine quickJsEngine2;
            String str3;
            Object objExecute;
            String str4;
            String strBuildModifiedPlayerScript$com_github_MetrolistGroup_innertubex;
            QuickJsEngine quickJsEngine3;
            QuickJsEngine quickJsEngine4;
            String str5;
            if (cy0Var instanceof ZemerCipherSolver$Companion$create$1) {
                zemerCipherSolver$Companion$create$1 = (ZemerCipherSolver$Companion$create$1) cy0Var;
                int i = zemerCipherSolver$Companion$create$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    zemerCipherSolver$Companion$create$1.label = i - Integer.MIN_VALUE;
                } else {
                    zemerCipherSolver$Companion$create$1 = new ZemerCipherSolver$Companion$create$1(this, cy0Var);
                }
            } else {
                zemerCipherSolver$Companion$create$1 = new ZemerCipherSolver$Companion$create$1(this, cy0Var);
            }
            Object objCallFunction = zemerCipherSolver$Companion$create$1.result;
            int i2 = zemerCipherSolver$Companion$create$1.label;
            DefaultConstructorMarker defaultConstructorMarker = null;
            vz0 vz0Var = vz0.i;
            try {
                try {
                    switch (i2) {
                        case 0:
                            mt.R(objCallFunction);
                            QuickJsEngine quickJsEngine5 = new QuickJsEngine();
                            try {
                                zemerCipherSolver$Companion$create$1.L$0 = str;
                                zemerCipherSolver$Companion$create$1.L$1 = hardcodedPlayerConfig;
                                zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine5;
                                zemerCipherSolver$Companion$create$1.label = 1;
                                if (quickJsEngine5.initialize(zemerCipherSolver$Companion$create$1) != vz0Var) {
                                    str2 = str;
                                    quickJsEngine = quickJsEngine5;
                                    zemerCipherSolver$Companion$create$1.L$0 = str2;
                                    zemerCipherSolver$Companion$create$1.L$1 = hardcodedPlayerConfig;
                                    zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine;
                                    zemerCipherSolver$Companion$create$1.label = 2;
                                    obj = quickJsEngine.setupYoutubeGlobals(zemerCipherSolver$Companion$create$1);
                                    str3 = str2;
                                    quickJsEngine2 = quickJsEngine;
                                    if (obj == vz0Var) {
                                        zemerCipherSolver$Companion$create$1.L$0 = str3;
                                        zemerCipherSolver$Companion$create$1.L$1 = hardcodedPlayerConfig;
                                        zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine2;
                                        zemerCipherSolver$Companion$create$1.label = 3;
                                        objExecute = quickJsEngine2.execute("globalThis._yt_player = globalThis._yt_player || {};", zemerCipherSolver$Companion$create$1);
                                        str4 = str3;
                                        str = quickJsEngine2;
                                        if (objExecute != vz0Var) {
                                            strBuildModifiedPlayerScript$com_github_MetrolistGroup_innertubex = buildModifiedPlayerScript$com_github_MetrolistGroup_innertubex(str4, hardcodedPlayerConfig);
                                            zemerCipherSolver$Companion$create$1.L$0 = null;
                                            zemerCipherSolver$Companion$create$1.L$1 = null;
                                            zemerCipherSolver$Companion$create$1.L$2 = str;
                                            zemerCipherSolver$Companion$create$1.label = 4;
                                            if (str.execute(strBuildModifiedPlayerScript$com_github_MetrolistGroup_innertubex, zemerCipherSolver$Companion$create$1) != vz0Var) {
                                                quickJsEngine3 = str;
                                                zemerCipherSolver$Companion$create$1.L$0 = null;
                                                zemerCipherSolver$Companion$create$1.L$1 = null;
                                                zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine3;
                                                zemerCipherSolver$Companion$create$1.label = 5;
                                                objCallFunction = quickJsEngine3.callFunction("_nTransformFunc", ZemerCipherSolver.N_PROBE_INPUT, zemerCipherSolver$Companion$create$1);
                                                quickJsEngine4 = quickJsEngine3;
                                                if (objCallFunction == vz0Var) {
                                                }
                                                str5 = (String) objCallFunction;
                                                if (str5 != null || str5.equals(ZemerCipherSolver.N_PROBE_INPUT) || str5.length() < 5 || !ZemerCipherSolver.VALID_N_RESULT.e(str5)) {
                                                    throw new IllegalStateException("Faraday n-transform probe failed");
                                                }
                                                return new ZemerCipherSolver(quickJsEngine4, defaultConstructorMarker);
                                            }
                                        }
                                    }
                                }
                            } catch (CancellationException e) {
                                e = e;
                                str = quickJsEngine5;
                                zemerCipherSolver$Companion$create$1.L$0 = null;
                                zemerCipherSolver$Companion$create$1.L$1 = null;
                                zemerCipherSolver$Companion$create$1.L$2 = null;
                                zemerCipherSolver$Companion$create$1.L$3 = e;
                                zemerCipherSolver$Companion$create$1.label = 6;
                                if (str.dispose(zemerCipherSolver$Companion$create$1) != vz0Var) {
                                    throw e;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                str = quickJsEngine5;
                                zemerCipherSolver$Companion$create$1.L$0 = null;
                                zemerCipherSolver$Companion$create$1.L$1 = null;
                                zemerCipherSolver$Companion$create$1.L$2 = null;
                                zemerCipherSolver$Companion$create$1.L$3 = e;
                                zemerCipherSolver$Companion$create$1.label = 7;
                                if (str.dispose(zemerCipherSolver$Companion$create$1) != vz0Var) {
                                    throw e;
                                }
                            }
                            return vz0Var;
                        case 1:
                            QuickJsEngine quickJsEngine6 = (QuickJsEngine) zemerCipherSolver$Companion$create$1.L$2;
                            hardcodedPlayerConfig = (RemotePlayerConfigParser.HardcodedPlayerConfig) zemerCipherSolver$Companion$create$1.L$1;
                            String str6 = (String) zemerCipherSolver$Companion$create$1.L$0;
                            mt.R(objCallFunction);
                            str2 = str6;
                            quickJsEngine = quickJsEngine6;
                            zemerCipherSolver$Companion$create$1.L$0 = str2;
                            zemerCipherSolver$Companion$create$1.L$1 = hardcodedPlayerConfig;
                            zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine;
                            zemerCipherSolver$Companion$create$1.label = 2;
                            obj = quickJsEngine.setupYoutubeGlobals(zemerCipherSolver$Companion$create$1);
                            str3 = str2;
                            quickJsEngine2 = quickJsEngine;
                            if (obj == vz0Var) {
                                zemerCipherSolver$Companion$create$1.L$0 = str3;
                                zemerCipherSolver$Companion$create$1.L$1 = hardcodedPlayerConfig;
                                zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine2;
                                zemerCipherSolver$Companion$create$1.label = 3;
                                objExecute = quickJsEngine2.execute("globalThis._yt_player = globalThis._yt_player || {};", zemerCipherSolver$Companion$create$1);
                                str4 = str3;
                                str = quickJsEngine2;
                                if (objExecute != vz0Var) {
                                    strBuildModifiedPlayerScript$com_github_MetrolistGroup_innertubex = buildModifiedPlayerScript$com_github_MetrolistGroup_innertubex(str4, hardcodedPlayerConfig);
                                    zemerCipherSolver$Companion$create$1.L$0 = null;
                                    zemerCipherSolver$Companion$create$1.L$1 = null;
                                    zemerCipherSolver$Companion$create$1.L$2 = str;
                                    zemerCipherSolver$Companion$create$1.label = 4;
                                    if (str.execute(strBuildModifiedPlayerScript$com_github_MetrolistGroup_innertubex, zemerCipherSolver$Companion$create$1) != vz0Var) {
                                        quickJsEngine3 = str;
                                        zemerCipherSolver$Companion$create$1.L$0 = null;
                                        zemerCipherSolver$Companion$create$1.L$1 = null;
                                        zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine3;
                                        zemerCipherSolver$Companion$create$1.label = 5;
                                        objCallFunction = quickJsEngine3.callFunction("_nTransformFunc", ZemerCipherSolver.N_PROBE_INPUT, zemerCipherSolver$Companion$create$1);
                                        quickJsEngine4 = quickJsEngine3;
                                        if (objCallFunction == vz0Var) {
                                        }
                                        str5 = (String) objCallFunction;
                                        if (str5 != null) {
                                            break;
                                        }
                                        throw new IllegalStateException("Faraday n-transform probe failed");
                                    }
                                }
                            }
                            return vz0Var;
                        case 2:
                            QuickJsEngine quickJsEngine7 = (QuickJsEngine) zemerCipherSolver$Companion$create$1.L$2;
                            hardcodedPlayerConfig = (RemotePlayerConfigParser.HardcodedPlayerConfig) zemerCipherSolver$Companion$create$1.L$1;
                            String str7 = (String) zemerCipherSolver$Companion$create$1.L$0;
                            mt.R(objCallFunction);
                            str3 = str7;
                            quickJsEngine2 = quickJsEngine7;
                            zemerCipherSolver$Companion$create$1.L$0 = str3;
                            zemerCipherSolver$Companion$create$1.L$1 = hardcodedPlayerConfig;
                            zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine2;
                            zemerCipherSolver$Companion$create$1.label = 3;
                            objExecute = quickJsEngine2.execute("globalThis._yt_player = globalThis._yt_player || {};", zemerCipherSolver$Companion$create$1);
                            str4 = str3;
                            str = quickJsEngine2;
                            if (objExecute != vz0Var) {
                                strBuildModifiedPlayerScript$com_github_MetrolistGroup_innertubex = buildModifiedPlayerScript$com_github_MetrolistGroup_innertubex(str4, hardcodedPlayerConfig);
                                zemerCipherSolver$Companion$create$1.L$0 = null;
                                zemerCipherSolver$Companion$create$1.L$1 = null;
                                zemerCipherSolver$Companion$create$1.L$2 = str;
                                zemerCipherSolver$Companion$create$1.label = 4;
                                if (str.execute(strBuildModifiedPlayerScript$com_github_MetrolistGroup_innertubex, zemerCipherSolver$Companion$create$1) != vz0Var) {
                                    quickJsEngine3 = str;
                                    zemerCipherSolver$Companion$create$1.L$0 = null;
                                    zemerCipherSolver$Companion$create$1.L$1 = null;
                                    zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine3;
                                    zemerCipherSolver$Companion$create$1.label = 5;
                                    objCallFunction = quickJsEngine3.callFunction("_nTransformFunc", ZemerCipherSolver.N_PROBE_INPUT, zemerCipherSolver$Companion$create$1);
                                    quickJsEngine4 = quickJsEngine3;
                                    if (objCallFunction == vz0Var) {
                                    }
                                    str5 = (String) objCallFunction;
                                    if (str5 != null) {
                                        break;
                                    }
                                    throw new IllegalStateException("Faraday n-transform probe failed");
                                }
                            }
                            return vz0Var;
                        case 3:
                            QuickJsEngine quickJsEngine8 = (QuickJsEngine) zemerCipherSolver$Companion$create$1.L$2;
                            hardcodedPlayerConfig = (RemotePlayerConfigParser.HardcodedPlayerConfig) zemerCipherSolver$Companion$create$1.L$1;
                            String str8 = (String) zemerCipherSolver$Companion$create$1.L$0;
                            mt.R(objCallFunction);
                            str4 = str8;
                            str = quickJsEngine8;
                            strBuildModifiedPlayerScript$com_github_MetrolistGroup_innertubex = buildModifiedPlayerScript$com_github_MetrolistGroup_innertubex(str4, hardcodedPlayerConfig);
                            zemerCipherSolver$Companion$create$1.L$0 = null;
                            zemerCipherSolver$Companion$create$1.L$1 = null;
                            zemerCipherSolver$Companion$create$1.L$2 = str;
                            zemerCipherSolver$Companion$create$1.label = 4;
                            if (str.execute(strBuildModifiedPlayerScript$com_github_MetrolistGroup_innertubex, zemerCipherSolver$Companion$create$1) != vz0Var) {
                                quickJsEngine3 = str;
                                zemerCipherSolver$Companion$create$1.L$0 = null;
                                zemerCipherSolver$Companion$create$1.L$1 = null;
                                zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine3;
                                zemerCipherSolver$Companion$create$1.label = 5;
                                objCallFunction = quickJsEngine3.callFunction("_nTransformFunc", ZemerCipherSolver.N_PROBE_INPUT, zemerCipherSolver$Companion$create$1);
                                quickJsEngine4 = quickJsEngine3;
                                if (objCallFunction == vz0Var) {
                                }
                                str5 = (String) objCallFunction;
                                if (str5 != null) {
                                    break;
                                }
                                throw new IllegalStateException("Faraday n-transform probe failed");
                            }
                            return vz0Var;
                        case 4:
                            QuickJsEngine quickJsEngine9 = (QuickJsEngine) zemerCipherSolver$Companion$create$1.L$2;
                            mt.R(objCallFunction);
                            quickJsEngine3 = quickJsEngine9;
                            zemerCipherSolver$Companion$create$1.L$0 = null;
                            zemerCipherSolver$Companion$create$1.L$1 = null;
                            zemerCipherSolver$Companion$create$1.L$2 = quickJsEngine3;
                            zemerCipherSolver$Companion$create$1.label = 5;
                            objCallFunction = quickJsEngine3.callFunction("_nTransformFunc", ZemerCipherSolver.N_PROBE_INPUT, zemerCipherSolver$Companion$create$1);
                            quickJsEngine4 = quickJsEngine3;
                            if (objCallFunction == vz0Var) {
                                return vz0Var;
                            }
                            str5 = (String) objCallFunction;
                            if (str5 != null) {
                                break;
                            }
                            throw new IllegalStateException("Faraday n-transform probe failed");
                        case 5:
                            QuickJsEngine quickJsEngine10 = (QuickJsEngine) zemerCipherSolver$Companion$create$1.L$2;
                            mt.R(objCallFunction);
                            quickJsEngine4 = quickJsEngine10;
                            str5 = (String) objCallFunction;
                            if (str5 != null) {
                                break;
                            }
                            throw new IllegalStateException("Faraday n-transform probe failed");
                        case 6:
                            CancellationException cancellationException = (CancellationException) zemerCipherSolver$Companion$create$1.L$3;
                            mt.R(objCallFunction);
                            throw cancellationException;
                        case 7:
                            Exception exc = (Exception) zemerCipherSolver$Companion$create$1.L$3;
                            mt.R(objCallFunction);
                            throw exc;
                        default:
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (CancellationException e3) {
                    str = this;
                    e = e3;
                } catch (Exception e4) {
                    str = this;
                    e = e4;
                }
            } catch (CancellationException e5) {
                e = e5;
            } catch (Exception e6) {
                e = e6;
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ ZemerCipherSolver(QuickJsEngine quickJsEngine, DefaultConstructorMarker defaultConstructorMarker) {
        this(quickJsEngine);
    }
}
