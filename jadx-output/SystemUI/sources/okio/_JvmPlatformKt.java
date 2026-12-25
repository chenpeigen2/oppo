package okio;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class _JvmPlatformKt {
    public static final byte[] asUtf8ToByteArray(String str) {
        return str.getBytes(Charsets.UTF_8);
    }

    public static final ReentrantLock newLock() {
        return new ReentrantLock();
    }

    public static final String toUtf8String(byte[] bArr) {
        return new String(bArr, Charsets.UTF_8);
    }

    public static final <T> T withLock(ReentrantLock reentrantLock, Function0 function0) {
        reentrantLock.lock();
        try {
            return (T) function0.invoke();
        } finally {
            reentrantLock.unlock();
        }
    }
}
