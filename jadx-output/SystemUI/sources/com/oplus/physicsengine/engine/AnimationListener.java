package com.oplus.physicsengine.engine;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AnimationListener {
    default void onAnimationCancel(BaseBehavior baseBehavior) {
    }

    void onAnimationEnd(BaseBehavior baseBehavior);

    default void onAnimationStart(BaseBehavior baseBehavior) {
    }
}
