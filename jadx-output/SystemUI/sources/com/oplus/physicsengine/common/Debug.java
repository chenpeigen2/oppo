package com.oplus.physicsengine.common;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class Debug {
    public static boolean sDebug;
    public static boolean sDebugFrame;

    public static void logD(String str) {
        Log.d("PhysicsWorld", str);
    }

    public static void setDebugMode(boolean z) {
        sDebug = z;
        sDebugFrame = z;
    }
}
