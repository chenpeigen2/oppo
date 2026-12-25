package io.perfmark;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class PerfMark {
    public static final Impl impl;

    static {
        Object obj;
        Class<?> cls;
        Impl impl2;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th) {
            obj = th;
            cls = null;
        }
        if (cls != null) {
            try {
                impl2 = (Impl) cls.asSubclass(Impl.class).getConstructor(Tag.class).newInstance(Impl.NO_TAG);
            } catch (Throwable th2) {
                obj = th2;
            }
        } else {
            impl2 = null;
        }
        if (impl2 != null) {
            impl = impl2;
        } else {
            impl = new Impl();
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, PerfMark.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void attachTag() {
        impl.getClass();
    }

    public static boolean setEnabled(boolean z) {
        impl.getClass();
        return false;
    }

    public static void traceTask() {
        impl.getClass();
        TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
    }
}
