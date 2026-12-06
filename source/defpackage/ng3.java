package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ng3 {
    public static final Map a = r04.L(new Pair(2, "Invalid service — please contact support."), new Pair(3, "Invalid method — please update the app."), new Pair(4, "Authentication failed — your API key or secret may be wrong. Double-check them in Settings."), new Pair(5, "Invalid format specified."), new Pair(6, "Invalid parameters — one or more required fields are missing."), new Pair(7, "Invalid resource."), new Pair(8, "Operation failed — try again in a moment."), new Pair(9, "Invalid session key — please sign in again."), new Pair(10, "Invalid API key — paste your key from last.fm/api/accounts exactly."), new Pair(11, "Service temporarily offline — try again later."), new Pair(13, "Invalid API signature — make sure your API secret is pasted correctly with no extra spaces."), new Pair(14, "Unauthorized token — please authorize the app in the browser first."), new Pair(15, "This token has expired — please sign in again."), new Pair(16, "Service temporarily unavailable — try again in a few seconds."), new Pair(26, "Suspended API key — contact Last.fm support."), new Pair(29, "Rate limit exceeded — please wait a moment then try again."));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    public static String a(Integer num, String str) {
        if (num != 0) {
            String str2 = (String) a.get(Integer.valueOf(num.intValue()));
            if (str2 != null) {
                return str2;
            }
        }
        if (str != null) {
            return str;
        }
        if (num == 0) {
            num = "unknown";
        }
        return "Auth error (code " + num + ")";
    }
}
