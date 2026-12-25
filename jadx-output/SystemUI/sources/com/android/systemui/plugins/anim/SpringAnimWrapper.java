package com.android.systemui.plugins.anim;

import android.os.Bundle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface SpringAnimWrapper {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        @Deprecated
        public static SpringAnimWrapper addListener(SpringAnimWrapper springAnimWrapper, AnimListener animListener) {
            return SpringAnimWrapper.super.addListener(animListener);
        }

        @Deprecated
        public static void animateToFinalPosition(SpringAnimWrapper springAnimWrapper, float f) {
            SpringAnimWrapper.super.animateToFinalPosition(f);
        }

        @Deprecated
        public static void animateToState(SpringAnimWrapper springAnimWrapper, Bundle bundle) {
            SpringAnimWrapper.super.animateToState(bundle);
        }

        @Deprecated
        public static void cancel(SpringAnimWrapper springAnimWrapper) {
            SpringAnimWrapper.super.cancel();
        }

        @Deprecated
        public static void cancelComplete(SpringAnimWrapper springAnimWrapper) {
            SpringAnimWrapper.super.cancelComplete();
        }

        @Deprecated
        public static boolean isRunning(SpringAnimWrapper springAnimWrapper) {
            return SpringAnimWrapper.super.isRunning();
        }

        @Deprecated
        public static void removeListener(SpringAnimWrapper springAnimWrapper, AnimListener animListener) {
            SpringAnimWrapper.super.removeListener(animListener);
        }

        @Deprecated
        public static void reset(SpringAnimWrapper springAnimWrapper) {
            SpringAnimWrapper.super.reset();
        }

        @Deprecated
        public static void skipToEnd(SpringAnimWrapper springAnimWrapper) {
            SpringAnimWrapper.super.skipToEnd();
        }

        @Deprecated
        public static void start(SpringAnimWrapper springAnimWrapper) {
            SpringAnimWrapper.super.start();
        }
    }

    default SpringAnimWrapper addListener(AnimListener animListener) {
        return this;
    }

    default void animateToFinalPosition(float f) {
    }

    default void animateToState(Bundle bundle) {
    }

    default void cancel() {
    }

    default void cancelComplete() {
    }

    default boolean isRunning() {
        return false;
    }

    default void removeListener(AnimListener animListener) {
    }

    default void reset() {
    }

    default void skipToEnd() {
    }

    default void start() {
    }
}
