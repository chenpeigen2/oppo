package com.android.systemui.animation;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActivityTransitionAnimator$AnimationDelegateInternal$onLongTimeout$1 implements Runnable {
    public static final ActivityTransitionAnimator$AnimationDelegateInternal$onLongTimeout$1 INSTANCE = new ActivityTransitionAnimator$AnimationDelegateInternal$onLongTimeout$1();

    @Override // java.lang.Runnable
    public final void run() {
        Log.wtf("ActivityTransitionAnimator", "The remote animation was neither cancelled or started within 5000");
    }
}
