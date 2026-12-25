package com.oplus.systemui.keyguard.anim;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WidgetTransitionAnimatorController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WidgetTransitionAnimatorController";
    public final boolean defaultAnimationBlurEnable;
    public final float defaultCornerRadius;
    private final OplusPanelKeyguardAnimControllerImpl defaultOplusPanelKeyguardAnimControllerImpl;
    public final float defaultWeight;
    private final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewSnapshot {
        public final float alpha;
        public final int index;
        private final ViewGroup.LayoutParams lp;
        private final ViewGroup parent;
        public final float radius;

        public ViewSnapshot(float f, ViewGroup.LayoutParams layoutParams, ViewGroup viewGroup, int i, float f2) {
            this.radius = f;
            this.lp = layoutParams;
            this.parent = viewGroup;
            this.index = i;
            this.alpha = f2;
        }

        public final ViewGroup.LayoutParams component2() {
            return this.lp;
        }

        public final ViewGroup component3() {
            return this.parent;
        }

        public final ViewSnapshot copy(float f, ViewGroup.LayoutParams layoutParams, ViewGroup viewGroup, int i, float f2) {
            return new ViewSnapshot(f, layoutParams, viewGroup, i, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ViewSnapshot)) {
                return false;
            }
            ViewSnapshot viewSnapshot = (ViewSnapshot) obj;
            return Float.compare(this.radius, viewSnapshot.radius) == 0 && Intrinsics.areEqual(this.lp, viewSnapshot.lp) && Intrinsics.areEqual(this.parent, viewSnapshot.parent) && this.index == viewSnapshot.index && Float.compare(this.alpha, viewSnapshot.alpha) == 0;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final int getIndex() {
            return this.index;
        }

        public final ViewGroup.LayoutParams getLp() {
            return this.lp;
        }

        public final ViewGroup getParent() {
            return this.parent;
        }

        public final float getRadius() {
            return this.radius;
        }

        public final int hashCode() {
            return Float.hashCode(this.alpha) + MonoSpline$$ExternalSyntheticOutline0.m(this.index, (this.parent.hashCode() + ((this.lp.hashCode() + (Float.hashCode(this.radius) * 31)) * 31)) * 31, 31);
        }

        public String toString() {
            ViewGroup.LayoutParams layoutParams = this.lp;
            ViewGroup viewGroup = this.parent;
            StringBuilder sb = new StringBuilder("ViewSnapshot(radius=");
            sb.append(this.radius);
            sb.append(", lp=");
            sb.append(layoutParams);
            sb.append(", parent=");
            sb.append(viewGroup);
            sb.append(", index=");
            sb.append(this.index);
            sb.append(", alpha=");
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.alpha, ")", sb);
        }
    }

    public WidgetTransitionAnimatorController(View view, float f, float f2, boolean z, OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl) {
        this.view = view;
        this.defaultCornerRadius = f;
        this.defaultWeight = f2;
        this.defaultAnimationBlurEnable = z;
        this.defaultOplusPanelKeyguardAnimControllerImpl = oplusPanelKeyguardAnimControllerImpl;
    }

    public final ActivityTransitionAnimator.Controller getActivityTransitionAnimator() {
        View view = this.view;
        WidgetTransitionAnimatorController$createController$1 widgetTransitionAnimatorController$createController$1 = new WidgetTransitionAnimatorController$createController$1();
        widgetTransitionAnimatorController$createController$1.$this_createController = view;
        widgetTransitionAnimatorController$createController$1.this$0 = this;
        widgetTransitionAnimatorController$createController$1.root = (ViewGroup) view.getRootView();
        widgetTransitionAnimatorController$createController$1.rootLocation = view.getRootView().getLocationOnScreen();
        float cornerRadius = WidgetAnimatorUtils.getCornerRadius(view.getContext(), this.defaultCornerRadius);
        widgetTransitionAnimatorController$createController$1.CORNER_RADIUS_PX = cornerRadius;
        widgetTransitionAnimatorController$createController$1.blurInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        ViewSnapshot viewSnapshot = new ViewSnapshot(cornerRadius, view.getLayoutParams(), (ViewGroup) view.getParent(), ((ViewGroup) view.getParent()).indexOfChild(view), view.getAlpha());
        widgetTransitionAnimatorController$createController$1.snapshot = viewSnapshot;
        int[] locationOnScreen = view.getLocationOnScreen();
        int i = locationOnScreen[1];
        int height = view.getHeight() + i;
        int i2 = locationOnScreen[0];
        widgetTransitionAnimatorController$createController$1.startState = new TransitionAnimator.State(i, height, i2, view.getWidth() + i2, viewSnapshot.getRadius(), viewSnapshot.getRadius(), 0.0f, 64);
        new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
        VarHandle.storeStoreFence();
        return widgetTransitionAnimatorController$createController$1;
    }
}
