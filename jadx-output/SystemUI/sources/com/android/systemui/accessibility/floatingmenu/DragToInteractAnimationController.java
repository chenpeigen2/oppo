package com.android.systemui.accessibility.floatingmenu;

import android.R;
import android.animation.ValueAnimator;
import android.util.ArrayMap;
import android.util.Pair;
import android.view.MotionEvent;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DragToInteractAnimationController {
    public ArrayMap mInteractMap;
    public DragToInteractView mInteractView;
    public MenuView mMenuView;
    public float mMinInteractSize;
    public float mSizePercent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.floatingmenu.DragToInteractAnimationController$1, reason: invalid class name */
    public final class AnonymousClass1 extends MagnetizedObject {
        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
        public final float getHeight(Object obj) {
            return ((MenuView) obj).getHeight();
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
        public final void getLocationOnScreen(Object obj, int[] iArr) {
            ((MenuView) obj).getLocationOnScreen(iArr);
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
        public final float getWidth(Object obj) {
            return ((MenuView) obj).getWidth();
        }
    }

    public final void animateInteractMenu(int i, boolean z) {
        Pair pair = (Pair) this.mInteractMap.get(Integer.valueOf(i));
        if (pair == null) {
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) pair.second;
        if (z) {
            valueAnimator.start();
        } else {
            valueAnimator.reverse();
        }
    }

    @VisibleForTesting
    public MagnetizedObject.MagnetListener getMagnetListener(int i) {
        Pair pair = (Pair) this.mInteractMap.get(Integer.valueOf(i));
        Objects.requireNonNull(pair);
        return ((MagnetizedObject) pair.first).getMagnetListener();
    }

    public final int maybeConsumeMotionEvent(MotionEvent motionEvent) {
        for (Map.Entry entry : this.mInteractMap.entrySet()) {
            if (((MagnetizedObject) ((Pair) entry.getValue()).first).maybeConsumeMotionEvent(motionEvent)) {
                return ((Integer) entry.getKey()).intValue();
            }
        }
        return R.id.empty;
    }

    public void setMagnetListener(MagnetizedObject.MagnetListener magnetListener) {
        ArrayMap arrayMap = this.mInteractMap;
        DragToInteractAnimationController$$ExternalSyntheticLambda0 dragToInteractAnimationController$$ExternalSyntheticLambda0 = new DragToInteractAnimationController$$ExternalSyntheticLambda0(1);
        dragToInteractAnimationController$$ExternalSyntheticLambda0.f$0 = magnetListener;
        VarHandle.storeStoreFence();
        arrayMap.forEach(dragToInteractAnimationController$$ExternalSyntheticLambda0);
    }
}
