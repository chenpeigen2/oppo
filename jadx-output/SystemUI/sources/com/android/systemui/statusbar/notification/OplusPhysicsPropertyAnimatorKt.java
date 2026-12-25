package com.android.systemui.statusbar.notification;

import android.view.Choreographer;
import android.view.View;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class OplusPhysicsPropertyAnimatorKt {
    public static final long getFrameTime() {
        return (Choreographer.getInstance().getLastFrameTimeNanos() == Long.MIN_VALUE ? Choreographer.getInstance().getLastFrameTimeNanos() : System.nanoTime()) / 1000000;
    }

    public static final OplusPropertyData getPropertyData(View view, int i) {
        Object tag = view.getTag(i);
        if (tag instanceof OplusPropertyData) {
            return (OplusPropertyData) tag;
        }
        return null;
    }

    public static final OplusPropertyData obtainPropertyData(View view, int i) {
        Object tag = view.getTag(i);
        OplusPropertyData oplusPropertyData = tag instanceof OplusPropertyData ? (OplusPropertyData) tag : null;
        if (oplusPropertyData != null) {
            return oplusPropertyData;
        }
        OplusPropertyData oplusPropertyData2 = new OplusPropertyData(0.0f, 0.0f, 0.0f, null, null, null, null, false);
        view.setTag(i, oplusPropertyData2);
        return oplusPropertyData2;
    }

    public static final String simpleNameAndHash(Object obj) {
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(obj.hashCode(), obj.getClass().getSimpleName(), "@");
    }
}
