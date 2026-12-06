package defpackage;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yy {
    public final lg3 a;
    public final vb6 b;
    public final rd3 c;
    public final iu6 d;
    public final rp5 e;

    public yy(lg3 lg3Var, vb6 vb6Var, uz0 uz0Var) {
        lg3Var.getClass();
        vb6Var.getClass();
        uz0Var.getClass();
        this.a = lg3Var;
        this.b = vb6Var;
        this.c = y81.m(new eq((byte) 17));
        iu6 iu6VarF = ua3.f(null);
        this.d = iu6VarF;
        this.e = vf1.M(new u82(vb6Var.b, iu6VarF, new uy(3, null, (byte) 0), (byte) 0), uz0Var, yk6.a, dz.a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d9 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:15:0x0030, B:81:0x0182, B:22:0x0043, B:38:0x00d1, B:40:0x00d9, B:42:0x00f1, B:45:0x00f7, B:48:0x00ff, B:50:0x0109, B:53:0x010f, B:55:0x0115, B:56:0x011e, B:57:0x011f, B:59:0x0129, B:62:0x0131, B:64:0x013b, B:67:0x0148, B:69:0x0152, B:72:0x015f, B:75:0x0167, B:77:0x016d, B:83:0x0186, B:84:0x018d, B:85:0x018e, B:86:0x0195, B:34:0x007c), top: B:101:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f1 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:15:0x0030, B:81:0x0182, B:22:0x0043, B:38:0x00d1, B:40:0x00d9, B:42:0x00f1, B:45:0x00f7, B:48:0x00ff, B:50:0x0109, B:53:0x010f, B:55:0x0115, B:56:0x011e, B:57:0x011f, B:59:0x0129, B:62:0x0131, B:64:0x013b, B:67:0x0148, B:69:0x0152, B:72:0x015f, B:75:0x0167, B:77:0x016d, B:83:0x0186, B:84:0x018d, B:85:0x018e, B:86:0x0195, B:34:0x007c), top: B:101:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:15:0x0030, B:81:0x0182, B:22:0x0043, B:38:0x00d1, B:40:0x00d9, B:42:0x00f1, B:45:0x00f7, B:48:0x00ff, B:50:0x0109, B:53:0x010f, B:55:0x0115, B:56:0x011e, B:57:0x011f, B:59:0x0129, B:62:0x0131, B:64:0x013b, B:67:0x0148, B:69:0x0152, B:72:0x015f, B:75:0x0167, B:77:0x016d, B:83:0x0186, B:84:0x018d, B:85:0x018e, B:86:0x0195, B:34:0x007c), top: B:101:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:15:0x0030, B:81:0x0182, B:22:0x0043, B:38:0x00d1, B:40:0x00d9, B:42:0x00f1, B:45:0x00f7, B:48:0x00ff, B:50:0x0109, B:53:0x010f, B:55:0x0115, B:56:0x011e, B:57:0x011f, B:59:0x0129, B:62:0x0131, B:64:0x013b, B:67:0x0148, B:69:0x0152, B:72:0x015f, B:75:0x0167, B:77:0x016d, B:83:0x0186, B:84:0x018d, B:85:0x018e, B:86:0x0195, B:34:0x007c), top: B:101:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0109 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:15:0x0030, B:81:0x0182, B:22:0x0043, B:38:0x00d1, B:40:0x00d9, B:42:0x00f1, B:45:0x00f7, B:48:0x00ff, B:50:0x0109, B:53:0x010f, B:55:0x0115, B:56:0x011e, B:57:0x011f, B:59:0x0129, B:62:0x0131, B:64:0x013b, B:67:0x0148, B:69:0x0152, B:72:0x015f, B:75:0x0167, B:77:0x016d, B:83:0x0186, B:84:0x018d, B:85:0x018e, B:86:0x0195, B:34:0x007c), top: B:101:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x010f A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:15:0x0030, B:81:0x0182, B:22:0x0043, B:38:0x00d1, B:40:0x00d9, B:42:0x00f1, B:45:0x00f7, B:48:0x00ff, B:50:0x0109, B:53:0x010f, B:55:0x0115, B:56:0x011e, B:57:0x011f, B:59:0x0129, B:62:0x0131, B:64:0x013b, B:67:0x0148, B:69:0x0152, B:72:0x015f, B:75:0x0167, B:77:0x016d, B:83:0x0186, B:84:0x018d, B:85:0x018e, B:86:0x0195, B:34:0x007c), top: B:101:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x011f A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:15:0x0030, B:81:0x0182, B:22:0x0043, B:38:0x00d1, B:40:0x00d9, B:42:0x00f1, B:45:0x00f7, B:48:0x00ff, B:50:0x0109, B:53:0x010f, B:55:0x0115, B:56:0x011e, B:57:0x011f, B:59:0x0129, B:62:0x0131, B:64:0x013b, B:67:0x0148, B:69:0x0152, B:72:0x015f, B:75:0x0167, B:77:0x016d, B:83:0x0186, B:84:0x018d, B:85:0x018e, B:86:0x0195, B:34:0x007c), top: B:101:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0129 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:15:0x0030, B:81:0x0182, B:22:0x0043, B:38:0x00d1, B:40:0x00d9, B:42:0x00f1, B:45:0x00f7, B:48:0x00ff, B:50:0x0109, B:53:0x010f, B:55:0x0115, B:56:0x011e, B:57:0x011f, B:59:0x0129, B:62:0x0131, B:64:0x013b, B:67:0x0148, B:69:0x0152, B:72:0x015f, B:75:0x0167, B:77:0x016d, B:83:0x0186, B:84:0x018d, B:85:0x018e, B:86:0x0195, B:34:0x007c), top: B:101:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x012e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    /* JADX WARN: Code duplicated, block: B:85:0x018e A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:15:0x0030, B:81:0x0182, B:22:0x0043, B:38:0x00d1, B:40:0x00d9, B:42:0x00f1, B:45:0x00f7, B:48:0x00ff, B:50:0x0109, B:53:0x010f, B:55:0x0115, B:56:0x011e, B:57:0x011f, B:59:0x0129, B:62:0x0131, B:64:0x013b, B:67:0x0148, B:69:0x0152, B:72:0x015f, B:75:0x0167, B:77:0x016d, B:83:0x0186, B:84:0x018d, B:85:0x018e, B:86:0x0195, B:34:0x007c), top: B:101:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable a(String str, dy0 dy0Var) {
        vy vyVar;
        String message;
        String str2;
        String str3;
        vw5 vw5Var;
        JsonObject jsonObjectH;
        Object obj;
        JsonPrimitive jsonPrimitive;
        Integer numF;
        JsonElement jsonElement;
        JsonObject jsonObjectH2;
        String content;
        String content2;
        String str4;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        Object obj2;
        JsonPrimitive jsonPrimitive2;
        String content3;
        if (dy0Var instanceof vy) {
            vyVar = (vy) dy0Var;
            int i = vyVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                vyVar.r = i - Integer.MIN_VALUE;
            } else {
                vyVar = new vy(this, dy0Var);
            }
        } else {
            vyVar = new vy(this, dy0Var);
        }
        vy vyVar2 = vyVar;
        Object objV = vyVar2.p;
        int i2 = vyVar2.r;
        iu6 iu6Var = this.d;
        vz0 vz0Var = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(objV);
                iu6Var.j(null, cz.a);
                rp5 rp5Var = this.b.b;
                vyVar2.i = str;
                vyVar2.r = 1;
                objV = be1.V(rp5Var, vyVar2);
                if (objV != vz0Var) {
                }
                return vz0Var;
            }
            if (i2 == 1) {
                str = vyVar2.i;
                mt.R(objV);
            } else {
                if (i2 == 2) {
                    String str5 = vyVar2.n;
                    str2 = vyVar2.m;
                    mt.R(objV);
                    str3 = str5;
                    String str6 = str2;
                    vw5Var = (vw5) ((sw5) objV).b;
                    if (vw5Var != null) {
                        throw new og3("Empty response from Last.fm");
                    }
                    jsonObjectH = kd3.h(this.c.d(vw5Var.n()));
                    obj = jsonObjectH.get((Object) "error");
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        numF = kd3.f(jsonPrimitive);
                    } else {
                        numF = null;
                    }
                    if (numF != null) {
                        obj2 = jsonObjectH.get((Object) "message");
                        if (obj2 instanceof JsonPrimitive) {
                            jsonPrimitive2 = (JsonPrimitive) obj2;
                        } else {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 != null) {
                            content3 = jsonPrimitive2.getContent();
                        } else {
                            content3 = null;
                        }
                        throw new og3(ng3.a(numF, content3));
                    }
                    jsonElement = (JsonElement) jsonObjectH.get((Object) "session");
                    if (jsonElement != null) {
                        jsonObjectH2 = kd3.h(jsonElement);
                    } else {
                        jsonObjectH2 = null;
                    }
                    if (jsonObjectH2 != null || (jsonElement3 = (JsonElement) jsonObjectH2.get((Object) "key")) == null) {
                        content = null;
                    } else {
                        content = kd3.i(jsonElement3).getContent();
                    }
                    if (jsonObjectH2 != null || (jsonElement2 = (JsonElement) jsonObjectH2.get((Object) "name")) == null) {
                        content2 = null;
                    } else {
                        content2 = kd3.i(jsonElement2).getContent();
                    }
                    if (content != null || wv6.f0(content) || content2 == null || wv6.f0(content2)) {
                        throw new og3("Last.fm didn't return a session");
                    }
                    vb6 vb6Var = this.b;
                    vyVar2.i = null;
                    vyVar2.m = null;
                    vyVar2.n = null;
                    vyVar2.o = content2;
                    vyVar2.r = 3;
                    if (vb6Var.d(content2, content, str6, str3, vyVar2) != vz0Var) {
                        str4 = content2;
                    }
                    return vz0Var;
                }
                if (i2 != 3) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str4 = vyVar2.o;
                mt.R(objV);
            }
            iu6Var.setValue(null);
            return str4;
            za6 za6Var = (za6) objV;
            str2 = za6Var.a;
            String str7 = za6Var.b;
            if (wv6.f0(str2) || wv6.f0(str7)) {
                iu6Var.j(null, new zy("Add your Last.fm API key in Settings → Integrations first"));
                return new dx5(new og3("Add your Last.fm API key in Settings → Integrations first"));
            }
            Map mapL = r04.L(new Pair("method", "auth.getSession"), new Pair("token", str), new Pair("api_key", str2));
            LinkedHashMap linkedHashMapP = r04.P(mapL, r04.L(new Pair("api_sig", sg3.a(str7, mapL)), new Pair("format", "json")));
            lg3 lg3Var = this.a;
            vyVar2.i = null;
            vyVar2.m = str2;
            vyVar2.n = str7;
            vyVar2.r = 2;
            Object objB = lg3Var.b(linkedHashMapP, vyVar2);
            if (objB != vz0Var) {
                str3 = str7;
                objV = objB;
                String str8 = str2;
                vw5Var = (vw5) ((sw5) objV).b;
                if (vw5Var != null) {
                    throw new og3("Empty response from Last.fm");
                }
                jsonObjectH = kd3.h(this.c.d(vw5Var.n()));
                obj = jsonObjectH.get((Object) "error");
                if (obj instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    numF = kd3.f(jsonPrimitive);
                } else {
                    numF = null;
                }
                if (numF != null) {
                    obj2 = jsonObjectH.get((Object) "message");
                    if (obj2 instanceof JsonPrimitive) {
                        jsonPrimitive2 = (JsonPrimitive) obj2;
                    } else {
                        jsonPrimitive2 = null;
                    }
                    if (jsonPrimitive2 != null) {
                        content3 = jsonPrimitive2.getContent();
                    } else {
                        content3 = null;
                    }
                    throw new og3(ng3.a(numF, content3));
                }
                jsonElement = (JsonElement) jsonObjectH.get((Object) "session");
                if (jsonElement != null) {
                    jsonObjectH2 = kd3.h(jsonElement);
                } else {
                    jsonObjectH2 = null;
                }
                if (jsonObjectH2 != null) {
                    content = null;
                } else {
                    content = null;
                }
                if (jsonObjectH2 != null) {
                    content2 = null;
                } else {
                    content2 = null;
                }
                if (content != null) {
                }
                throw new og3("Last.fm didn't return a session");
            }
            return vz0Var;
        } catch (Exception e) {
            og3 og3Var = e instanceof og3 ? (og3) e : null;
            if ((og3Var == null || (message = og3Var.getMessage()) == null) && (message = e.getMessage()) == null) {
                message = "Could not complete sign-in";
            }
            iu6Var.j(null, new zy(message));
            return new dx5(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, String str2, dy0 dy0Var) {
        wy wyVar;
        if (dy0Var instanceof wy) {
            wyVar = (wy) dy0Var;
            int i = wyVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                wyVar.n = i - Integer.MIN_VALUE;
            } else {
                wyVar = new wy(this, dy0Var);
            }
        } else {
            wyVar = new wy(this, dy0Var);
        }
        Object objV = wyVar.i;
        int i2 = wyVar.n;
        if (i2 == 0) {
            mt.R(objV);
            rp5 rp5Var = this.b.b;
            wyVar.n = 1;
            objV = be1.V(rp5Var, wyVar);
            vz0 vz0Var = vz0.i;
            if (objV == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                try {
                    mt.R(objV);
                    vw5 vw5Var = (vw5) ((sw5) objV).b;
                    if (vw5Var == null) {
                        return new ny("Empty response from Last.fm");
                    }
                    JsonElement jsonElementD = this.c.d(vw5Var.n());
                    JsonObject jsonObject = jsonElementD instanceof JsonObject ? (JsonObject) jsonElementD : null;
                    JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "error") : null;
                    if (jsonElement == null) {
                        return py.a;
                    }
                    JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                    return new ny(ng3.a(jsonPrimitive != null ? kd3.f(jsonPrimitive) : null, null));
                } catch (Exception e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Could not delete scrobble";
                    }
                    return new ny(message);
                }
            }
            mt.R(objV);
        }
        za6 za6Var = (za6) objV;
        String str3 = za6Var.a;
        String str4 = za6Var.c;
        String str5 = za6Var.b;
        if (wv6.f0(str3) || wv6.f0(str5)) {
            return new ny("API credentials required — go to Settings");
        }
        return wv6.f0(str4) ? my.a : oy.a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d5 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:13:0x002c, B:66:0x014f, B:17:0x0037, B:35:0x00cd, B:37:0x00d5, B:39:0x00ed, B:42:0x00f3, B:45:0x00fb, B:47:0x0105, B:50:0x010b, B:51:0x010f, B:53:0x0119, B:55:0x0123, B:57:0x0131, B:60:0x013d, B:63:0x0144, B:68:0x0152, B:70:0x015a, B:32:0x0075), top: B:80:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:13:0x002c, B:66:0x014f, B:17:0x0037, B:35:0x00cd, B:37:0x00d5, B:39:0x00ed, B:42:0x00f3, B:45:0x00fb, B:47:0x0105, B:50:0x010b, B:51:0x010f, B:53:0x0119, B:55:0x0123, B:57:0x0131, B:60:0x013d, B:63:0x0144, B:68:0x0152, B:70:0x015a, B:32:0x0075), top: B:80:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:13:0x002c, B:66:0x014f, B:17:0x0037, B:35:0x00cd, B:37:0x00d5, B:39:0x00ed, B:42:0x00f3, B:45:0x00fb, B:47:0x0105, B:50:0x010b, B:51:0x010f, B:53:0x0119, B:55:0x0123, B:57:0x0131, B:60:0x013d, B:63:0x0144, B:68:0x0152, B:70:0x015a, B:32:0x0075), top: B:80:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:13:0x002c, B:66:0x014f, B:17:0x0037, B:35:0x00cd, B:37:0x00d5, B:39:0x00ed, B:42:0x00f3, B:45:0x00fb, B:47:0x0105, B:50:0x010b, B:51:0x010f, B:53:0x0119, B:55:0x0123, B:57:0x0131, B:60:0x013d, B:63:0x0144, B:68:0x0152, B:70:0x015a, B:32:0x0075), top: B:80:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0105 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:13:0x002c, B:66:0x014f, B:17:0x0037, B:35:0x00cd, B:37:0x00d5, B:39:0x00ed, B:42:0x00f3, B:45:0x00fb, B:47:0x0105, B:50:0x010b, B:51:0x010f, B:53:0x0119, B:55:0x0123, B:57:0x0131, B:60:0x013d, B:63:0x0144, B:68:0x0152, B:70:0x015a, B:32:0x0075), top: B:80:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0108  */
    /* JADX WARN: Code duplicated, block: B:50:0x010b A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:13:0x002c, B:66:0x014f, B:17:0x0037, B:35:0x00cd, B:37:0x00d5, B:39:0x00ed, B:42:0x00f3, B:45:0x00fb, B:47:0x0105, B:50:0x010b, B:51:0x010f, B:53:0x0119, B:55:0x0123, B:57:0x0131, B:60:0x013d, B:63:0x0144, B:68:0x0152, B:70:0x015a, B:32:0x0075), top: B:80:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0119 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:13:0x002c, B:66:0x014f, B:17:0x0037, B:35:0x00cd, B:37:0x00d5, B:39:0x00ed, B:42:0x00f3, B:45:0x00fb, B:47:0x0105, B:50:0x010b, B:51:0x010f, B:53:0x0119, B:55:0x0123, B:57:0x0131, B:60:0x013d, B:63:0x0144, B:68:0x0152, B:70:0x015a, B:32:0x0075), top: B:80:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:70:0x015a A[Catch: Exception -> 0x0162, TRY_LEAVE, TryCatch #0 {Exception -> 0x0162, blocks: (B:13:0x002c, B:66:0x014f, B:17:0x0037, B:35:0x00cd, B:37:0x00d5, B:39:0x00ed, B:42:0x00f3, B:45:0x00fb, B:47:0x0105, B:50:0x010b, B:51:0x010f, B:53:0x0119, B:55:0x0123, B:57:0x0131, B:60:0x013d, B:63:0x0144, B:68:0x0152, B:70:0x015a, B:32:0x0075), top: B:80:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x014c, code lost:
    
        if (r2.f(r11, r0) == r7) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r12, defpackage.dy0 r13) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy.c(java.lang.String, dy0):java.lang.Object");
    }
}
