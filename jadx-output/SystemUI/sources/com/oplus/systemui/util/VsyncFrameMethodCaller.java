package com.oplus.systemui.util;

import android.view.Choreographer;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class VsyncFrameMethodCaller {
    public static long frameTimeNanos = Long.MIN_VALUE;
    public static final VsyncFrameMethodCaller INSTANCE = new VsyncFrameMethodCaller();
    private static final HashMap<Object, Object> methodMap = new HashMap<>();

    public static final <T> T call(Function0 function0) {
        String name = function0.getClass().getName();
        long lastFrameTimeNanos = Choreographer.getInstance().getLastFrameTimeNanos();
        if (frameTimeNanos == lastFrameTimeNanos) {
            HashMap<Object, Object> map = methodMap;
            if (map.containsKey(name)) {
                return (T) map.get(name);
            }
            T t = (T) function0.invoke();
            map.put(name, t);
            return t;
        }
        frameTimeNanos = lastFrameTimeNanos;
        HashMap<Object, Object> map2 = methodMap;
        map2.clear();
        T t2 = (T) function0.invoke();
        map2.put(name, t2);
        return t2;
    }
}
