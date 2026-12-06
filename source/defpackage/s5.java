package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.view.Display;
import android.view.animation.PathInterpolator;
import androidx.compose.runtime.MutableState;
import com.auditive.app.MainActivity;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Unit;
import org.jsoup.helper.HttpConnection;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeVisitor;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextAction;
import org.mozilla.javascript.JavaAdapter;
import org.mozilla.javascript.Script;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s5 implements k5, hq3, NodeVisitor, z40, ContextAction, a44, kw0, kz6 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ s5(kq3 kq3Var, pt5 pt5Var) {
        this.i = (byte) 21;
        this.m = kq3Var;
    }

    @Override // defpackage.k5
    public void a(Object obj) {
        ((sf2) ((MutableState) this.m).getValue()).invoke(obj);
    }

    @Override // defpackage.kw0
    public void accept(Object obj) {
        ((i23) this.m).a((y11) obj);
    }

    public ah0 b(dm0 dm0Var) throws IOException {
        bh0 bh0Var = (bh0) this.m;
        URL url = (URL) dm0Var.m;
        ec1.V(url, "CctTransportBackend", "Making request to: %s");
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(40000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.3 android/");
        httpURLConnection.setRequestProperty(HttpConnection.CONTENT_ENCODING, "gzip");
        httpURLConnection.setRequestProperty(HttpConnection.CONTENT_TYPE, "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) dm0Var.o;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    c81 c81Var = bh0Var.a;
                    yz yzVar = (yz) dm0Var.n;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    gd3 gd3Var = (gd3) c81Var.m;
                    je3 je3Var = new je3(bufferedWriter, gd3Var.a, gd3Var.b, gd3Var.c, gd3Var.d);
                    je3Var.e(yzVar);
                    je3Var.g();
                    je3Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.i("TransportRuntime.CctTransportBackend", "Status Code: " + responseCode);
                    Log.i("TransportRuntime.CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField(HttpConnection.CONTENT_TYPE));
                    Log.i("TransportRuntime.CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField(HttpConnection.CONTENT_ENCODING));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new ah0(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new ah0(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField(HttpConnection.CONTENT_ENCODING)) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            ah0 ah0Var = new ah0(responseCode, null, g00.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return ah0Var;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (cu1 | IOException e) {
            Log.e("TransportRuntime.CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ah0(400, null, 0L);
        } catch (ConnectException | UnknownHostException e2) {
            Log.e("TransportRuntime.CctTransportBackend", "Couldn't open connection, returning with 500", e2);
            return new ah0(500, null, 0L);
        }
    }

    @Override // defpackage.z40
    public long c(long j) {
        b72 b72Var = (b72) this.m;
        return nl7.k((j * ((long) b72Var.e)) / 1000000, 0L, b72Var.j - 1);
    }

    @Override // defpackage.a44
    public int d(Object obj) {
        pc2 pc2Var = (pc2) this.m;
        r34 r34Var = (r34) obj;
        String str = r34Var.b;
        return ((str.equals(pc2Var.w) || str.equals(b44.b(pc2Var))) && r34Var.c(pc2Var, false)) ? 1 : 0;
    }

    public void e() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 22:
                dg1 dg1Var = (dg1) obj;
                synchronized (bq6.c) {
                    bq6.i = on0.z0(bq6.i, dg1Var);
                }
                bq6.c();
                return;
            default:
                gg2 gg2Var = (gg2) obj;
                synchronized (bq6.c) {
                    bq6.h = on0.z0(bq6.h, gg2Var);
                }
                return;
        }
    }

    @Override // defpackage.kz6
    public Object execute() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 25:
                a06 a06Var = (a06) ((jk7) obj).e;
                SQLiteDatabase sQLiteDatabaseC = a06Var.c();
                sQLiteDatabaseC.beginTransaction();
                try {
                    sQLiteDatabaseC.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseC.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + a06Var.m.b()).execute();
                    sQLiteDatabaseC.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseC.endTransaction();
                }
            default:
                je7 je7Var = (je7) obj;
                Iterator it = ((Iterable) ((a06) je7Var.m).h(new cr4((byte) 17))).iterator();
                while (it.hasNext()) {
                    ((dm0) je7Var.n).o0((l00) it.next(), 1, false);
                }
                return null;
        }
    }

    public void f(Display display) {
        do7 do7Var = (do7) this.m;
        do7Var.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            do7Var.k = refreshRate;
            do7Var.l = (refreshRate * 80) / 100;
        } else {
            dr7.F("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            do7Var.k = -9223372036854775807L;
            do7Var.l = -9223372036854775807L;
        }
    }

    public void g(p44 p44Var) {
        Object dx5Var;
        pb4 pb4Var = (pb4) p44Var.m;
        MainActivity mainActivity = (MainActivity) this.m;
        int i = MainActivity.T;
        try {
            pb4Var.E().animate().alpha(0.0f).scaleX(1.025f).scaleY(1.025f).setDuration(260L).setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f)).withEndAction(new e0(mainActivity, p44Var, (byte) 16)).start();
            dx5Var = Unit.a;
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        Throwable thA = ex5.a(dx5Var);
        if (thA != null) {
            Log.w("AuditiveStartup", "Splash exit animation skipped", thA);
            try {
                pb4Var.N();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // org.jsoup.select.NodeVisitor
    public void head(Node node, int i) {
        Element.lambda$data$2((StringBuilder) this.m, node, i);
    }

    @Override // defpackage.hq3
    public void invoke(Object obj) {
        byte b = this.i;
        Object obj2 = this.m;
        switch (b) {
            case 3:
                break;
            case 4:
                ((ra) obj).e((n51) obj2);
                break;
            case 5:
                ((ra) obj).d((h54) obj2);
                break;
            case 6:
                ((ra) obj).b((n85) obj2);
                break;
            case 7:
            case 8:
            default:
                ((y85) obj).K((ob4) obj2);
                break;
            case 9:
                ((y85) obj).j((ge7) obj2);
                break;
            case 10:
                ((y85) obj).B((l54) obj2);
                break;
            case 11:
                ((y85) obj).i((tw) obj2);
                break;
            case 12:
                ((y85) obj).v((w11) obj2);
                break;
            case 13:
                ((y85) obj).B(((ly1) obj2).a.L);
                break;
        }
    }

    @Override // org.mozilla.javascript.ContextAction
    public Object run(Context context) {
        return JavaAdapter.lambda$runScript$1((Script) this.m, context);
    }

    public /* synthetic */ s5(qa qaVar, Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    public /* synthetic */ s5(qa qaVar, Object obj, long j) {
        this.i = (byte) 3;
        this.m = obj;
    }

    public /* synthetic */ s5(qa qaVar, sq3 sq3Var, h54 h54Var, IOException iOException, boolean z) {
        this.i = (byte) 5;
        this.m = h54Var;
    }

    public /* synthetic */ s5(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }
}
