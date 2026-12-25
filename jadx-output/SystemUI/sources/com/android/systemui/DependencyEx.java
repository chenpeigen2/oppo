package com.android.systemui;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DependencyEx {
    public static DependencyEx sDependency;
    public final Context mContext;
    public static final DependencyKey MAIN_DISPATCHER = new DependencyKey("main_dispatcher");
    public static final DependencyKey BACKGROUND_DISPATCHER = new DependencyKey("background_dispatcher");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DependencyKey {
        public final String mDisplayName;

        public DependencyKey(String str) {
            this.mDisplayName = str;
        }

        public final String toString() {
            return this.mDisplayName;
        }
    }

    public DependencyEx(Context context) {
        this.mContext = context;
    }

    public static void setInstance(DependencyEx dependencyEx) {
        sDependency = dependencyEx;
    }

    public Object createNewInstance(Class cls) {
        return cls;
    }

    public Object getDependency() {
        return null;
    }

    public void start() {
        setInstance(this);
    }

    public Object getDependency(Class cls) {
        return cls;
    }
}
