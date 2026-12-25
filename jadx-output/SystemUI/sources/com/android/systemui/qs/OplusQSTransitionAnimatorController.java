package com.android.systemui.qs;

import android.graphics.Outline;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.shade.ShadeControllerImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.oplus.graphics.OplusOutline;
import dagger.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusQSTransitionAnimatorController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSTransitionAnimatorController";
    private final Rect cropRect;
    public final float defaultCornerRadius;
    public final float defaultWeight;
    private final PointF endPointF;
    public int endRight;
    public final boolean isSeparateQS;
    private final PointF middlePointF;
    private OplusQSTileBgScaleDrawable oplusQSTileBgScaleDrawable;
    private final Lazy platformBlurManager;
    private final CoroutineScope scope;
    private final ShadeControllerImpl shadeControllerImpl;
    private final ShadeInteractor shadeInteractor;
    private final PointF sizeChangePointF;
    private SmoothOutlineProvider smoothOutlineProvider;
    private final PointF startPoint;
    private final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SmoothOutlineProvider extends ViewOutlineProvider {
        private Rect cropRect;
        public float radius;
        public final float weight;

        public SmoothOutlineProvider(float f, float f2, Rect rect) {
            this.radius = f;
            this.weight = f2;
            this.cropRect = rect;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int height;
            int width;
            int i;
            int i2;
            int i3;
            if (view != null) {
                width = view.getWidth();
                height = view.getHeight();
            } else {
                height = 0;
                width = 0;
            }
            Rect rect = this.cropRect;
            if (rect != null) {
                int i4 = rect.left;
                int i5 = rect.top;
                width = rect.right;
                i3 = i5;
                i2 = i4;
                i = rect.bottom;
            } else {
                i = height;
                i2 = 0;
                i3 = 0;
            }
            int i6 = width;
            if (outline != null) {
                new OplusOutline(outline).setSmoothRoundRect(i2, i3, i6, i, this.radius, this.weight);
            }
        }

        public final void update(float f, Rect rect) {
            this.radius = f;
            this.cropRect = rect;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewSnapshot {
        public final float alpha;
        private final Drawable background;
        public final int index;
        private final View label;
        public final int ld;
        private final ViewGroup.LayoutParams lp;
        private final ViewGroup parent;
        public final float radius;

        public ViewSnapshot(float f, ViewGroup.LayoutParams layoutParams, int i, ViewGroup viewGroup, View view, int i2, float f2, Drawable drawable) {
            this.radius = f;
            this.lp = layoutParams;
            this.ld = i;
            this.parent = viewGroup;
            this.label = view;
            this.index = i2;
            this.alpha = f2;
            this.background = drawable;
        }

        public final ViewGroup.LayoutParams component2() {
            return this.lp;
        }

        public final ViewGroup component4() {
            return this.parent;
        }

        public final View component5() {
            return this.label;
        }

        public final Drawable component8() {
            return this.background;
        }

        public final ViewSnapshot copy(float f, ViewGroup.LayoutParams layoutParams, int i, ViewGroup viewGroup, View view, int i2, float f2, Drawable drawable) {
            return new ViewSnapshot(f, layoutParams, i, viewGroup, view, i2, f2, drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ViewSnapshot)) {
                return false;
            }
            ViewSnapshot viewSnapshot = (ViewSnapshot) obj;
            return Float.compare(this.radius, viewSnapshot.radius) == 0 && Intrinsics.areEqual(this.lp, viewSnapshot.lp) && this.ld == viewSnapshot.ld && Intrinsics.areEqual(this.parent, viewSnapshot.parent) && Intrinsics.areEqual(this.label, viewSnapshot.label) && this.index == viewSnapshot.index && Float.compare(this.alpha, viewSnapshot.alpha) == 0 && Intrinsics.areEqual(this.background, viewSnapshot.background);
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final Drawable getBackground() {
            return this.background;
        }

        public final int getIndex() {
            return this.index;
        }

        public final View getLabel() {
            return this.label;
        }

        public final int getLd() {
            return this.ld;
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
            int iHashCode = (this.parent.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.ld, (this.lp.hashCode() + (Float.hashCode(this.radius) * 31)) * 31, 31)) * 31;
            View view = this.label;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, MonoSpline$$ExternalSyntheticOutline0.m(this.index, (iHashCode + (view == null ? 0 : view.hashCode())) * 31, 31), 31);
            Drawable drawable = this.background;
            return iM + (drawable != null ? drawable.hashCode() : 0);
        }

        public String toString() {
            return "ViewSnapshot(radius=" + this.radius + ", lp=" + this.lp + ", ld=" + this.ld + ", parent=" + this.parent + ", label=" + this.label + ", index=" + this.index + ", alpha=" + this.alpha + ", background=" + this.background + ")";
        }
    }

    public OplusQSTransitionAnimatorController(View view, boolean z, ShadeControllerImpl shadeControllerImpl, ShadeInteractor shadeInteractor, CoroutineScope coroutineScope, Lazy lazy) {
        this.view = view;
        this.isSeparateQS = z;
        this.shadeControllerImpl = shadeControllerImpl;
        this.shadeInteractor = shadeInteractor;
        this.scope = coroutineScope;
        this.platformBlurManager = lazy;
        this.defaultCornerRadius = 16.0f;
        this.defaultWeight = 0.99f;
        this.startPoint = new PointF();
        this.endPointF = new PointF(0.0f, 1.0f);
        this.middlePointF = new PointF();
        this.cropRect = new Rect();
        this.sizeChangePointF = new PointF();
    }

    public Drawable createAnimatorBackground() {
        return this.view.getBackground();
    }

    public final ActivityTransitionAnimator.Controller getActivityTransitionAnimator() {
        return new OplusQSTransitionAnimatorController$createController$1(this.view, this);
    }

    public float[] getCouiSpringConfig() {
        ShadeControllerImpl shadeControllerImpl = this.shadeControllerImpl;
        return new float[]{1.12f, -0.12f, 0.3142f, (shadeControllerImpl == null || !shadeControllerImpl.isOnKeyguard()) ? 0.002f : 1.0E-4f};
    }

    public final OplusQSTileBgScaleDrawable getOplusQSTileBgScaleDrawable() {
        return this.oplusQSTileBgScaleDrawable;
    }

    public Drawable getOriginBackground() {
        return this.view.getBackground();
    }

    public final void setOplusQSTileBgScaleDrawable(OplusQSTileBgScaleDrawable oplusQSTileBgScaleDrawable) {
        this.oplusQSTileBgScaleDrawable = oplusQSTileBgScaleDrawable;
    }

    public OplusQSTransitionAnimatorController(View view, boolean z, ShadeControllerImpl shadeControllerImpl) {
        this(view, z, shadeControllerImpl, (ShadeInteractor) null, (CoroutineScope) null, 56);
    }

    public OplusQSTransitionAnimatorController(View view, boolean z, ShadeControllerImpl shadeControllerImpl, ShadeInteractor shadeInteractor) {
        this(view, z, shadeControllerImpl, shadeInteractor, (CoroutineScope) null, 48);
    }

    public OplusQSTransitionAnimatorController(View view, boolean z, ShadeControllerImpl shadeControllerImpl, ShadeInteractor shadeInteractor, CoroutineScope coroutineScope) {
        this(view, z, shadeControllerImpl, shadeInteractor, coroutineScope, 32);
    }

    public /* synthetic */ OplusQSTransitionAnimatorController(View view, boolean z, ShadeControllerImpl shadeControllerImpl, ShadeInteractor shadeInteractor, CoroutineScope coroutineScope, int i) {
        this(view, z, (i & 4) != 0 ? null : shadeControllerImpl, (i & 8) != 0 ? null : shadeInteractor, (i & 16) != 0 ? null : coroutineScope, (Lazy) null);
    }

    public OplusQSTransitionAnimatorController(View view, boolean z) {
        this(view, z, (ShadeControllerImpl) null, (ShadeInteractor) null, (CoroutineScope) null, 60);
    }
}
