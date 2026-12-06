package defpackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import org.jsoup.internal.SharedConstants;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: loaded from: classes.dex */
public abstract class c62 extends jb1 {
    public static void R(File file, File file2) throws IOException {
        if (!file.exists()) {
            throw new a52(file, null, "The source file doesn't exist.");
        }
        if (file2.exists() && !file2.delete()) {
            throw new a52(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new vm0(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                l13.r(fileInputStream, fileOutputStream, SharedConstants.DefaultBufferSize);
                fileOutputStream.close();
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    m35.k(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                m35.k(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static String S(File file) {
        file.getClass();
        String name = file.getName();
        name.getClass();
        return wv6.A0('.', name, VideoStream.RESOLUTION_UNKNOWN);
    }

    public static String T(File file) {
        String name = file.getName();
        name.getClass();
        return wv6.F0(name, ".");
    }

    public static ArrayList U(File file, Charset charset) throws IOException {
        charset.getClass();
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
        try {
            for (String str : new xv0(new sr(bufferedReader, (byte) 2))) {
                str.getClass();
                arrayList.add(str);
            }
            bufferedReader.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m35.k(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static String V(File file, Charset charset) throws IOException {
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strK = pk6.k(inputStreamReader);
            inputStreamReader.close();
            return strK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m35.k(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static File X(File file, String str) {
        int iC0;
        File file2 = new File(str);
        String path = file2.getPath();
        path.getClass();
        char c = File.separatorChar;
        int length = 0;
        int iC1 = wv6.c0(path, c, 0, 4);
        if (iC1 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c || (iC0 = wv6.c0(path, c, 2, 4)) < 0) {
                length = 1;
            } else {
                int iC2 = wv6.c0(path, c, iC0 + 1, 4);
                length = iC2 >= 0 ? iC2 + 1 : path.length();
            }
        } else if (iC1 > 0 && path.charAt(iC1 - 1) == ':') {
            length = iC1 + 1;
        } else if (iC1 == -1 && wv6.V(path, ':')) {
            length = path.length();
        }
        if (length > 0) {
            return file2;
        }
        String string = file.toString();
        string.getClass();
        if (string.length() == 0 || wv6.V(string, c)) {
            return new File(string + file2);
        }
        return new File(string + c + file2);
    }

    public static final hc1 Y(File file, b62 b62Var) {
        file.getClass();
        return new hc1(file, b62Var, ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
    }

    public static void Z(File file, String str, Charset charset) throws IOException {
        file.getClass();
        str.getClass();
        charset.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            b0(fileOutputStream, str, charset);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m35.k(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void b0(FileOutputStream fileOutputStream, String str, Charset charset) throws IOException {
        str.getClass();
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(SharedConstants.DefaultBufferSize);
        charsetEncoderOnUnmappableCharacter.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(SharedConstants.DefaultBufferSize * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        byteBufferAllocate.getClass();
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int iMin = Math.min(8192 - i2, str.length() - i);
            int i3 = i + iMin;
            char[] cArrArray = charBufferAllocate.array();
            cArrArray.getClass();
            str.getChars(i, i3, cArrArray, i2);
            charBufferAllocate.limit(iMin + i2);
            i2 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i3 == str.length()).isUnderflow()) {
                ed0.l("Check failed.");
                return;
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i2 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i = i3;
        }
    }
}
