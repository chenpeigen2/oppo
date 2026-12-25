package com.android.systemui.plugins.qs;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IExpandable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static View getAnimatorView(IExpandable iExpandable, int i) {
            return IExpandable.super.getAnimatorView(i);
        }

        @Deprecated
        public static void setCusTranslationY(IExpandable iExpandable, int i, float f) {
            IExpandable.super.setCusTranslationY(i, f);
        }

        @Deprecated
        public static void setQsExpansion(IExpandable iExpandable, float f) {
            IExpandable.super.setQsExpansion(f);
        }

        @Deprecated
        public static void updateInnerViewState(IExpandable iExpandable, int i, float f, float f2, float f3) {
            IExpandable.super.updateInnerViewState(i, f, f2, f3);
        }
    }

    default View getAnimatorView(int i) {
        return null;
    }

    default void setCusTranslationY(int i, float f) {
    }

    default void setQsExpansion(float f) {
    }

    default void updateInnerViewState(int i, float f, float f2, float f3) {
    }
}
