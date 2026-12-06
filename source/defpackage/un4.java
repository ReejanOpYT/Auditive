package defpackage;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.zip.GZIPOutputStream;
import org.jsoup.helper.HttpConnection;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class un4 implements Closeable {
    public final int i;
    public final String m;
    public final InputStream n;
    public final long o;
    public final sn4 p = new sn4(this);
    public final HashMap q = new HashMap();
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;

    public un4(int i, String str, InputStream inputStream, long j) {
        this.i = i;
        this.m = str;
        this.n = inputStream;
        this.o = j;
        this.s = j < 0;
        this.u = true;
    }

    public static void j(PrintWriter printWriter, String str, String str2) {
        printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
    }

    public final void c(String str, String str2) {
        this.p.put(str, str2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.n;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final String e(String str) {
        return (String) this.q.get(str.toLowerCase());
    }

    public final boolean h() {
        return "close".equals(e("connection"));
    }

    public final void n(OutputStream outputStream) {
        int i;
        String str = this.m;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        int i2 = this.i;
        try {
            if (i2 == 0) {
                throw new Error("sendResponse(): Status can't be null.");
            }
            String str2 = new pn4(str).b;
            if (str2 == null) {
                str2 = "US-ASCII";
            }
            PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, str2)), false);
            PrintWriter printWriterAppend = printWriter.append("HTTP/1.1 ");
            StringBuilder sb = new StringBuilder(VideoStream.RESOLUTION_UNKNOWN);
            switch (i2) {
                case 1:
                    i = Token.ASSIGN_LOGICAL_OR;
                    break;
                case 2:
                    i = Context.VERSION_ES6;
                    break;
                case 3:
                    i = 201;
                    break;
                case 4:
                    i = 202;
                    break;
                case 5:
                    i = 204;
                    break;
                case 6:
                    i = 206;
                    break;
                case 7:
                    i = 207;
                    break;
                case 8:
                    i = 301;
                    break;
                case 9:
                    i = 302;
                    break;
                case 10:
                    i = 303;
                    break;
                case 11:
                    i = 304;
                    break;
                case 12:
                    i = 307;
                    break;
                case 13:
                    i = 400;
                    break;
                case 14:
                    i = 401;
                    break;
                case 15:
                    i = 403;
                    break;
                case 16:
                    i = 404;
                    break;
                case 17:
                    i = 405;
                    break;
                case 18:
                    i = 406;
                    break;
                case 19:
                    i = 408;
                    break;
                case 20:
                    i = 409;
                    break;
                case 21:
                    i = 410;
                    break;
                case 22:
                    i = 411;
                    break;
                case 23:
                    i = 412;
                    break;
                case 24:
                    i = 413;
                    break;
                case 25:
                    i = 415;
                    break;
                case 26:
                    i = 416;
                    break;
                case 27:
                    i = 417;
                    break;
                case 28:
                    i = 429;
                    break;
                case 29:
                    i = 500;
                    break;
                case 30:
                    i = 501;
                    break;
                case 31:
                    i = 503;
                    break;
                case 32:
                    i = 505;
                    break;
                default:
                    throw null;
            }
            sb.append(i);
            sb.append(Stream.ID_UNKNOWN);
            sb.append(gn4.a(i2));
            printWriterAppend.append(sb.toString()).append(" \r\n");
            if (str != null) {
                j(printWriter, HttpConnection.CONTENT_TYPE, str);
            }
            if (e("date") == null) {
                j(printWriter, "Date", simpleDateFormat.format(new Date()));
            }
            for (Map.Entry entry : this.p.entrySet()) {
                j(printWriter, (String) entry.getKey(), (String) entry.getValue());
            }
            if (e("connection") == null) {
                j(printWriter, "Connection", this.u ? "keep-alive" : "close");
            }
            if (e("content-length") != null) {
                this.t = false;
            }
            if (this.t) {
                j(printWriter, HttpConnection.CONTENT_ENCODING, "gzip");
                this.s = true;
            }
            InputStream inputStream = this.n;
            long jW = inputStream != null ? this.o : 0L;
            if (this.r != 5 && this.s) {
                j(printWriter, "Transfer-Encoding", "chunked");
            } else if (!this.t) {
                jW = w(printWriter, jW);
            }
            printWriter.append("\r\n");
            printWriter.flush();
            if (this.r != 5 && this.s) {
                tn4 tn4Var = new tn4(outputStream);
                if (this.t) {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(tn4Var);
                    r(gZIPOutputStream, -1L);
                    gZIPOutputStream.finish();
                } else {
                    r(tn4Var, -1L);
                }
                tn4Var.c();
            } else if (this.t) {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(outputStream);
                r(gZIPOutputStream2, -1L);
                gZIPOutputStream2.finish();
            } else {
                r(outputStream, jW);
            }
            outputStream.flush();
            xn4.c(inputStream);
        } catch (IOException e) {
            xn4.e.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
        }
    }

    public final void r(OutputStream outputStream, long j) throws IOException {
        byte[] bArr = new byte[16384];
        boolean z = j == -1;
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            int i = this.n.read(bArr, 0, (int) (z ? 16384L : Math.min(j, 16384L)));
            if (i <= 0) {
                return;
            }
            outputStream.write(bArr, 0, i);
            if (!z) {
                j -= (long) i;
            }
        }
    }

    public final long w(PrintWriter printWriter, long j) {
        String strE = e("content-length");
        if (strE != null) {
            try {
                j = Long.parseLong(strE);
            } catch (NumberFormatException unused) {
                xn4.e.severe("content-length was no number ".concat(strE));
            }
        }
        printWriter.print("Content-Length: " + j + "\r\n");
        return j;
    }
}
