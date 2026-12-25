package androidx.startup;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.tracing.TraceApi29Impl;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppInitializer {
    public static volatile AppInitializer sInstance;
    public static final Object sLock = new Object();
    public Context mContext;
    public Set mDiscovered;
    public Map mInitialized;

    public static AppInitializer getInstance(Context context) {
        if (sInstance == null) {
            synchronized (sLock) {
                try {
                    if (sInstance == null) {
                        AppInitializer appInitializer = new AppInitializer();
                        appInitializer.mContext = context.getApplicationContext();
                        appInitializer.mDiscovered = new HashSet();
                        appInitializer.mInitialized = new HashMap();
                        VarHandle.storeStoreFence();
                        sInstance = appInitializer;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static void setDelegate(AppInitializer appInitializer) {
        synchronized (sLock) {
            sInstance = appInitializer;
        }
    }

    public final void discoverAndInitialize(Bundle bundle) throws ClassNotFoundException {
        String string = this.mContext.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (Initializer.class.isAssignableFrom(cls)) {
                            this.mDiscovered.add(cls);
                        }
                    }
                }
                Iterator it = ((HashSet) this.mDiscovered).iterator();
                while (it.hasNext()) {
                    doInitialize((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e) {
                throw new StartupException(e);
            }
        }
    }

    public final Object doInitialize(Class cls, Set set) {
        Object objCreate;
        TraceApi29Impl.INSTANCE.getClass();
        if (Trace.isEnabled()) {
            try {
                androidx.tracing.Trace.beginSection(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (this.mInitialized.containsKey(cls)) {
            objCreate = this.mInitialized.get(cls);
        } else {
            set.add(cls);
            try {
                Class[] clsArr = new Class[0];
                Initializer initializer = (Initializer) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listDependencies = initializer.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class cls2 : listDependencies) {
                        if (!this.mInitialized.containsKey(cls2)) {
                            doInitialize(cls2, set);
                        }
                    }
                }
                objCreate = initializer.create(this.mContext);
                set.remove(cls);
                this.mInitialized.put(cls, objCreate);
            } catch (Throwable th) {
                throw new StartupException(th);
            }
        }
        return objCreate;
    }
}
