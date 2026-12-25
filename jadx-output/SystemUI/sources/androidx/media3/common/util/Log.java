package androidx.media3.common.util;

import android.text.TextUtils;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Log {
    public static int logLevel = 0;
    public static boolean logStackTraces = true;
    public static final Object lock = new Object();
    public static Logger logger = Logger.DEFAULT;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Logger {
        public static final AnonymousClass1 DEFAULT = new AnonymousClass1();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.media3.common.util.Log$Logger$1, reason: invalid class name */
        public final class AnonymousClass1 implements Logger {
        }
    }

    public static String appendThrowableString(String str, Throwable th) {
        String message;
        if (th == null) {
            message = null;
        } else {
            synchronized (lock) {
                Throwable cause = th;
                while (true) {
                    if (cause != null) {
                        try {
                            if (cause instanceof UnknownHostException) {
                                message = "UnknownHostException (no network)";
                            } else {
                                cause = cause.getCause();
                            }
                        } finally {
                        }
                    } else {
                        message = !logStackTraces ? th.getMessage() : android.util.Log.getStackTraceString(th).trim().replace("\t", "    ");
                    }
                }
            }
        }
        if (TextUtils.isEmpty(message)) {
            return str;
        }
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "\n  ");
        sbM16m.append(message.replace(OplusKeyguardSimInputViewController.LINE_BREAKS, "\n  "));
        sbM16m.append('\n');
        return sbM16m.toString();
    }

    public static void d(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel == 0) {
                    ((Logger.AnonymousClass1) logger).getClass();
                    android.util.Log.d(str, appendThrowableString(str2, null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel <= 3) {
                    ((Logger.AnonymousClass1) logger).getClass();
                    android.util.Log.e(str, appendThrowableString(str2, null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Pure
    public static int getLogLevel() {
        int i;
        synchronized (lock) {
            i = logLevel;
        }
        return i;
    }

    public static void i(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel <= 1) {
                    ((Logger.AnonymousClass1) logger).getClass();
                    android.util.Log.i(str, appendThrowableString(str2, null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setLogLevel(int i) {
        synchronized (lock) {
            logLevel = i;
        }
    }

    public static void setLogStackTraces(boolean z) {
        synchronized (lock) {
            logStackTraces = z;
        }
    }

    public static void setLogger(Logger logger2) {
        synchronized (lock) {
            logger = logger2;
        }
    }

    public static void w(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel <= 2) {
                    ((Logger.AnonymousClass1) logger).getClass();
                    android.util.Log.w(str, appendThrowableString(str2, null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(String str, String str2, Throwable th) {
        synchronized (lock) {
            try {
                if (logLevel == 0) {
                    ((Logger.AnonymousClass1) logger).getClass();
                    android.util.Log.d(str, appendThrowableString(str2, th));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void e(String str, String str2, Throwable th) {
        synchronized (lock) {
            try {
                if (logLevel <= 3) {
                    ((Logger.AnonymousClass1) logger).getClass();
                    android.util.Log.e(str, appendThrowableString(str2, th));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void w(String str, String str2, Throwable th) {
        synchronized (lock) {
            try {
                if (logLevel <= 2) {
                    ((Logger.AnonymousClass1) logger).getClass();
                    android.util.Log.w(str, appendThrowableString(str2, th));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
