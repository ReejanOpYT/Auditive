package defpackage;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class le3 implements Closeable {
    public final boolean i;
    public boolean m;
    public int n;
    public final ReentrantLock o = new ReentrantLock();
    public final RandomAccessFile p;

    public le3(boolean z, RandomAccessFile randomAccessFile) {
        this.i = z;
        this.p = randomAccessFile;
    }

    public static o52 c(le3 le3Var) {
        if (!le3Var.i) {
            ed0.l("file handle is read-only");
            return null;
        }
        ReentrantLock reentrantLock = le3Var.o;
        reentrantLock.lock();
        try {
            if (le3Var.m) {
                throw new IllegalStateException("closed");
            }
            le3Var.n++;
            reentrantLock.unlock();
            return new o52(le3Var);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            if (this.m) {
                reentrantLock.unlock();
                return;
            }
            this.m = true;
            if (this.n != 0) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.p.close();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final p52 e(long j) {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            if (this.m) {
                throw new IllegalStateException("closed");
            }
            this.n++;
            reentrantLock.unlock();
            return new p52(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.i) {
            ed0.l("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            if (this.m) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.p.getFD().sync();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            if (this.m) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.p.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
