package com.android.systemui.temporarydisplay.chipbar;

import android.view.View;
import android.view.ViewGroup;
import com.android.app.animation.Interpolators;
import com.android.systemui.animation.ViewHierarchyAnimator;
import com.android.systemui.util.ConvenienceExtensionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ChipbarAnimator {
    public boolean animateViewIn(ViewGroup viewGroup, Runnable runnable) {
        return ViewHierarchyAnimator.Companion.animateAddition$default(ViewHierarchyAnimator.Companion, viewGroup, ViewHierarchyAnimator.Hotspot.TOP, Interpolators.EMPHASIZED_DECELERATE, 500L, true, true, null, runnable, 64);
    }

    public boolean animateViewOut(ViewGroup viewGroup, Runnable runnable) {
        return ViewHierarchyAnimator.Companion.animateRemoval(viewGroup, ViewHierarchyAnimator.Hotspot.TOP, Interpolators.EMPHASIZED_ACCELERATE, 250L, true, runnable);
    }

    public final void forceDisplayView(View view) {
        view.setAlpha(1.0f);
        if (view instanceof ViewGroup) {
            for (View view2 : ConvenienceExtensionsKt.getChildren((ViewGroup) view)) {
                view2.getClass();
                forceDisplayView(view2);
            }
        }
    }
}
