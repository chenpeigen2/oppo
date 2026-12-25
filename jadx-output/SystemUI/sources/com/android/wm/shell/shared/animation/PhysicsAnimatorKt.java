package com.android.wm.shell.shared.animation;

import android.view.View;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PhysicsAnimatorKt {
    private static final float FLING_FRICTION_SCALAR_MULTIPLIER = 4.2f;
    private static final String TAG = "PhysicsAnimator";
    private static final float UNSET = -3.4028235E38f;
    private static boolean verboseLogging;
    private static final WeakHashMap<Object, PhysicsAnimator<?>> animators = new WeakHashMap<>();
    private static final PhysicsAnimator.SpringConfig globalDefaultSpring = new PhysicsAnimator.SpringConfig(1500.0f, 0.5f);
    private static final PhysicsAnimator.FlingConfig globalDefaultFling = new PhysicsAnimator.FlingConfig(1.0f, -3.4028235E38f, Float.MAX_VALUE);

    public static final WeakHashMap<Object, PhysicsAnimator<?>> getAnimators() {
        return animators;
    }

    public static final <T extends View> PhysicsAnimator<T> getPhysicsAnimator(T t) {
        return PhysicsAnimator.Companion.getInstance(t);
    }
}
