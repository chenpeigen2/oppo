package com.android.systemui.plugins.anim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AnimListener {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        @Deprecated
        public static void onAnimationEnd(AnimListener animListener, SpringAnimWrapper springAnimWrapper, boolean z, float f, float f2) {
            AnimListener.super.onAnimationEnd(springAnimWrapper, z, f, f2);
        }

        @Deprecated
        public static void onAnimationUpdate(AnimListener animListener, SpringAnimWrapper springAnimWrapper, float f, float f2) {
            AnimListener.super.onAnimationUpdate(springAnimWrapper, f, f2);
        }
    }

    default void onAnimationEnd(SpringAnimWrapper springAnimWrapper, boolean z, float f, float f2) {
    }

    default void onAnimationUpdate(SpringAnimWrapper springAnimWrapper, float f, float f2) {
    }
}
