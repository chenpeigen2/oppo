package com.android.systemui.animation;

import android.content.ComponentName;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.GhostView;
import android.view.KeyEvent;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.window.WindowAnimationState;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplusos.systemui.common.outline.PathCornerDrawable;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import com.oplusos.systemui.common.view.SmoothCornersGradientDrawable;
import java.lang.invoke.VarHandle;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class GhostedViewTransitionAnimatorController implements ActivityTransitionAnimator.Controller {
    public static final Companion Companion = new Companion();
    private final View _ghostedView;
    private final Drawable background;
    private WrappedDrawable backgroundDrawable;
    private final View backgroundHostView;
    private final Lazy backgroundInsets$delegate;
    private FrameLayout backgroundView;
    private RoundRectOutlineProvider blockRadiusProvider;
    private final ComponentName component;
    private final Float cornerRadius;
    private final Float cornerWeight;
    private final GhostedViewTransitionAnimatorController$detachListener$1 detachListener;
    private GhostView ghostView;
    private final Matrix ghostViewMatrix;
    private final int[] ghostedViewLocation;
    private final TransitionAnimator.State ghostedViewState;
    private final float[] initialGhostViewMatrixValues;
    private InteractionJankMonitor interactionJankMonitor;
    public final boolean isEphemeral;
    public final boolean isLaunching;
    public final boolean isOplusLaunchable;
    public boolean isSeedlingCardAnimator;
    private final Integer launchCujType;
    private final Integer returnCujType;
    private Drawable savedHostViewBackground;
    public int startBackgroundAlpha;
    private final int[] transitionContainerLocation;
    private final ActivityTransitionAnimator.TransitionCookie transitionCookie;
    private final ViewTransitionRegistry transitionRegistry;
    private final String transitionToken;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public final GradientDrawable findGradientDrawable(Drawable drawable) {
            if (drawable instanceof GradientDrawable) {
                return (GradientDrawable) drawable;
            }
            if (drawable instanceof InsetDrawable) {
                Drawable drawable2 = ((InsetDrawable) drawable).getDrawable();
                if (drawable2 != null) {
                    return GhostedViewTransitionAnimatorController.Companion.findGradientDrawable(drawable2);
                }
                return null;
            }
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    GradientDrawable gradientDrawableFindGradientDrawable = findGradientDrawable(layerDrawable.getDrawable(i));
                    if (gradientDrawableFindGradientDrawable != null) {
                        return gradientDrawableFindGradientDrawable;
                    }
                }
            }
            if (drawable instanceof StateListDrawable) {
                return findGradientDrawable(((StateListDrawable) drawable).getCurrent());
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WrappedDrawable extends Drawable {
        private float[] cornerRadii;
        public boolean isSeedlingCard;
        private float[] previousCornerRadii;
        private final Drawable wrapped;
        public int currentAlpha = 255;
        private Rect previousBounds = new Rect();

        public WrappedDrawable(Drawable drawable) {
            this.wrapped = drawable;
            float[] fArr = new float[8];
            for (int i = 0; i < 8; i++) {
                fArr[i] = -1.0f;
            }
            this.cornerRadii = fArr;
            this.previousCornerRadii = new float[8];
        }

        public static void applyBackgroundRadii(Drawable drawable, float[] fArr) {
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setCornerRadii(fArr);
                return;
            }
            if (drawable instanceof InsetDrawable) {
                Drawable drawable2 = ((InsetDrawable) drawable).getDrawable();
                if (drawable2 != null) {
                    applyBackgroundRadii(drawable2, fArr);
                    return;
                }
                return;
            }
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    applyBackgroundRadii(layerDrawable.getDrawable(i), fArr);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Drawable drawable;
            ColorStateList color;
            Drawable drawable2;
            Drawable drawable3 = this.wrapped;
            if (drawable3 == null) {
                return;
            }
            if (drawable3 instanceof PathCornerDrawable) {
                drawable3.setBounds(getBounds());
                drawable3.draw(canvas);
                return;
            }
            drawable3.copyBounds(this.previousBounds);
            drawable3.setAlpha(this.currentAlpha);
            drawable3.setBounds(getBounds());
            if (this.cornerRadii[0] >= 0.0f && (drawable2 = this.wrapped) != null) {
                GradientDrawable gradientDrawableFindGradientDrawable = GhostedViewTransitionAnimatorController.Companion.findGradientDrawable(drawable2);
                if (gradientDrawableFindGradientDrawable != null) {
                    float[] cornerRadii = gradientDrawableFindGradientDrawable.getCornerRadii();
                    if (cornerRadii != null) {
                        ArraysKt___ArraysJvmKt.copyInto$default(0, 14, cornerRadii, this.previousCornerRadii);
                    } else {
                        float cornerRadius = gradientDrawableFindGradientDrawable.getCornerRadius();
                        float[] fArr = this.previousCornerRadii;
                        fArr[0] = cornerRadius;
                        fArr[1] = cornerRadius;
                        fArr[2] = cornerRadius;
                        fArr[3] = cornerRadius;
                        fArr[4] = cornerRadius;
                        fArr[5] = cornerRadius;
                        fArr[6] = cornerRadius;
                        fArr[7] = cornerRadius;
                    }
                }
                applyBackgroundRadii(this.wrapped, this.cornerRadii);
            }
            Integer numValueOf = null;
            if (this.isSeedlingCard) {
                GradientDrawable gradientDrawableFindGradientDrawable2 = GhostedViewTransitionAnimatorController.Companion.findGradientDrawable(drawable3);
                if (gradientDrawableFindGradientDrawable2 != null && (color = gradientDrawableFindGradientDrawable2.getColor()) != null) {
                    numValueOf = Integer.valueOf(color.getDefaultColor());
                }
                if (numValueOf != null) {
                    int alphaComponent = ColorUtils.setAlphaComponent(numValueOf.intValue(), this.currentAlpha);
                    if (drawable3 instanceof GradientDrawable) {
                        ((GradientDrawable) drawable3).setColor(alphaComponent);
                    }
                }
            }
            drawable3.draw(canvas);
            drawable3.setAlpha(0);
            drawable3.setBounds(this.previousBounds);
            if (this.cornerRadii[0] >= 0.0f && (drawable = this.wrapped) != null) {
                applyBackgroundRadii(drawable, this.previousCornerRadii);
            }
            if (!this.isSeedlingCard || numValueOf == null) {
                return;
            }
            int iIntValue = numValueOf.intValue();
            if (drawable3 instanceof GradientDrawable) {
                ((GradientDrawable) drawable3).setColor(iIntValue);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getAlpha() {
            return this.currentAlpha;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            Drawable drawable = this.wrapped;
            if (drawable == null) {
                return -2;
            }
            int alpha = drawable.getAlpha();
            drawable.setAlpha(this.currentAlpha);
            int opacity = drawable.getOpacity();
            drawable.setAlpha(alpha);
            return opacity;
        }

        public final Drawable getWrapped() {
            return this.wrapped;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            if (i != this.currentAlpha) {
                this.currentAlpha = i;
                invalidateSelf();
            }
        }

        public final void setBackgroundRadius(float f, float f2) {
            float[] fArr = this.cornerRadii;
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f2;
            fArr[5] = f2;
            fArr[6] = f2;
            fArr[7] = f2;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            Drawable drawable = this.wrapped;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }

        public final void setSeedlingCard(boolean z) {
            this.isSeedlingCard = z;
        }
    }

    /* renamed from: $r8$lambda$E-UdJ1m0Gk_rYfZVHBXjD1oHFBQ, reason: not valid java name */
    public static Insets m5467$r8$lambda$EUdJ1m0Gk_rYfZVHBXjD1oHFBQ(GhostedViewTransitionAnimatorController ghostedViewTransitionAnimatorController) {
        Insets opticalInsets;
        Drawable drawable = ghostedViewTransitionAnimatorController.background;
        return (drawable == null || (opticalInsets = drawable.getOpticalInsets()) == null) ? Insets.NONE : opticalInsets;
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z, InteractionJankMonitor interactionJankMonitor, Float f, boolean z2, Float f2, ViewTransitionRegistry viewTransitionRegistry) {
        this.launchCujType = num;
        this.transitionCookie = transitionCookie;
        this.component = componentName;
        this.returnCujType = num2;
        this.isEphemeral = z;
        this.interactionJankMonitor = interactionJankMonitor;
        this.cornerRadius = f;
        this.isOplusLaunchable = z2;
        this.cornerWeight = f2;
        this.isLaunching = true;
        this.transitionContainerLocation = new int[2];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            fArr[i] = 0.0f;
        }
        this.initialGhostViewMatrixValues = fArr;
        this.ghostViewMatrix = new Matrix();
        GhostedViewTransitionAnimatorController$$ExternalSyntheticLambda0 ghostedViewTransitionAnimatorController$$ExternalSyntheticLambda0 = new GhostedViewTransitionAnimatorController$$ExternalSyntheticLambda0();
        ghostedViewTransitionAnimatorController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.backgroundInsets$delegate = LazyKt__LazyJVMKt.lazy(ghostedViewTransitionAnimatorController$$ExternalSyntheticLambda0);
        this.startBackgroundAlpha = 255;
        this.ghostedViewLocation = new int[2];
        this.ghostedViewState = new TransitionAnimator.State(0, 0, 0, 0, 0.0f, 0.0f, 0.0f, 127);
        GhostedViewTransitionAnimatorController$detachListener$1 ghostedViewTransitionAnimatorController$detachListener$1 = new GhostedViewTransitionAnimatorController$detachListener$1();
        ghostedViewTransitionAnimatorController$detachListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.detachListener = ghostedViewTransitionAnimatorController$detachListener$1;
        Drawable background = null;
        this.transitionToken = null;
        this._ghostedView = view;
        if (!(view instanceof LaunchableView)) {
            Log.e("GhostedViewTransitionAnimatorController", "fromView: Skipping animation as view " + view + " is not a LaunchableView");
        }
        View ghostedView = getGhostedView();
        if (ghostedView.getBackground() == null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(ghostedView);
            while (true) {
                if (linkedList.isEmpty()) {
                    ghostedView = null;
                    break;
                }
                ghostedView = (View) linkedList.remove(0);
                if (ghostedView.getVisibility() == 0 && ghostedView.getBackground() != null) {
                    break;
                }
                if (ghostedView instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) ghostedView;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        linkedList.add(viewGroup.getChildAt(i2));
                    }
                }
            }
        }
        this.backgroundHostView = ghostedView;
        Object tag = ghostedView != null ? ghostedView.getTag(R.id.oplus_qs_transition_animator_show_background_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        if (zBooleanValue && ghostedView != null) {
            background = ghostedView.getBackground();
        }
        this.background = background;
        if (background instanceof PathCornerDrawable) {
            PathCornerDrawable pathCornerDrawable = (PathCornerDrawable) background;
            this.blockRadiusProvider = new RoundRectOutlineProvider(pathCornerDrawable.getCornerRadius(), pathCornerDrawable.getCornerWeight());
        }
        Log.d("GhostedViewTransitionAnimatorController", "init: background = " + background + ", cornerRadius = " + this.cornerRadius + ", showBackground = " + zBooleanValue + ", backgroundHostView = " + ghostedView + ", blockRadiusProvider = " + this.blockRadiusProvider);
        if (this.isEphemeral) {
            getGhostedView().addOnAttachStateChangeListener(this.detachListener);
        }
    }

    private final Insets getBackgroundInsets() {
        return (Insets) this.backgroundInsets$delegate.getValue();
    }

    private final Integer getCujType() {
        return isLaunching() ? this.launchCujType : this.returnCujType;
    }

    private final View getGhostedView() {
        View view = this._ghostedView;
        view.getClass();
        return view;
    }

    private final ViewGroupOverlay getTransitionContainerOverlay() {
        return getTransitionContainer().getOverlay();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public TransitionAnimator.State createAnimatorState() {
        TransitionAnimator.State state = new TransitionAnimator.State(0, 0, 0, 0, getCurrentTopCornerRadius(), getCurrentBottomCornerRadius(), getCurrentCornerWeight(), 15);
        fillGhostedViewState(state);
        int left = state.getLeft();
        int top = state.getTop();
        int right = state.getRight();
        int bottom = state.getBottom();
        float topCornerRadius = state.getTopCornerRadius();
        float bottomCornerRadius = state.getBottomCornerRadius();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("createAnimatorState: left = ", left, top, ", top = ", ", right = ");
        RectList$$ExternalSyntheticOutline0.m(right, bottom, ", bottom = ", ", radius = ", sbM);
        sbM.append(topCornerRadius);
        sbM.append("-");
        sbM.append(bottomCornerRadius);
        Log.d("GhostedViewTransitionAnimatorController", sbM.toString());
        return state;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
        return super.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
    }

    public final void fillGhostedViewState(TransitionAnimator.State state) {
        getGhostedView().getLocationOnScreen(this.ghostedViewLocation);
        Insets backgroundInsets = getBackgroundInsets();
        Rect paddingForLaunchAnimation = getGhostedView() instanceof LaunchableView ? ((LaunchableView) getGhostedView()).getPaddingForLaunchAnimation() : new Rect();
        state.setTop(this.ghostedViewLocation[1] + backgroundInsets.top + paddingForLaunchAnimation.top);
        state.setBottom(((MathKt.roundToInt(getGhostedView().getScaleY() * getGhostedView().getHeight()) + this.ghostedViewLocation[1]) - backgroundInsets.bottom) + paddingForLaunchAnimation.bottom);
        state.setLeft(this.ghostedViewLocation[0] + backgroundInsets.left + paddingForLaunchAnimation.left);
        state.setRight(((MathKt.roundToInt(getGhostedView().getScaleX() * getGhostedView().getWidth()) + this.ghostedViewLocation[0]) - backgroundInsets.right) + paddingForLaunchAnimation.right);
        int[] iArr = this.ghostedViewLocation;
        int i = iArr[1];
        if (i == 0) {
            Log.i("GhostedViewTransitionAnimatorController", "fillGhostedViewState location=" + iArr[0] + " , " + i);
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public ComponentName getComponent() {
        return this.component;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCouiInterpolators() {
        return super.getCouiInterpolators();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
        return super.getCouiSpringConfig();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getCurrentBottomCornerRadius() {
        Drawable drawable = this.background;
        if (drawable == 0) {
            Float f = this.cornerRadius;
            if (f != null) {
                return f.floatValue();
            }
            return 0.0f;
        }
        if (drawable instanceof PathCornerDrawable) {
            return ((PathCornerDrawable) drawable).getCornerRadius();
        }
        GradientDrawable gradientDrawableFindGradientDrawable = Companion.findGradientDrawable(drawable);
        if (gradientDrawableFindGradientDrawable == null) {
            Float f2 = this.cornerRadius;
            if (f2 != null) {
                return f2.floatValue();
            }
            return 0.0f;
        }
        float[] cornerRadii = gradientDrawableFindGradientDrawable.getCornerRadii();
        float cornerRadius = cornerRadii != null ? cornerRadii[4] : gradientDrawableFindGradientDrawable.getCornerRadius();
        if (cornerRadius != 0.0f) {
            return getGhostedView().getScaleX() * cornerRadius;
        }
        Float f3 = this.cornerRadius;
        if (f3 != null) {
            return f3.floatValue();
        }
        return 0.0f;
    }

    public float getCurrentCornerWeight() {
        Object obj = this.background;
        if (obj == null) {
            Float f = this.cornerWeight;
            if (f != null) {
                return f.floatValue();
            }
            return 0.0f;
        }
        if (obj instanceof PathCornerDrawable) {
            Float cornerWeight = ((PathCornerDrawable) obj).getCornerWeight();
            if (cornerWeight != null) {
                return cornerWeight.floatValue();
            }
            return 0.0f;
        }
        Float f2 = this.cornerWeight;
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getCurrentTopCornerRadius() {
        Drawable drawable = this.background;
        if (drawable == 0) {
            Float f = this.cornerRadius;
            if (f != null) {
                return f.floatValue();
            }
            return 0.0f;
        }
        if (drawable instanceof PathCornerDrawable) {
            return ((PathCornerDrawable) drawable).getCornerRadius();
        }
        GradientDrawable gradientDrawableFindGradientDrawable = Companion.findGradientDrawable(drawable);
        if (gradientDrawableFindGradientDrawable == null) {
            Float f2 = this.cornerRadius;
            if (f2 != null) {
                return f2.floatValue();
            }
            return 0.0f;
        }
        float[] cornerRadii = gradientDrawableFindGradientDrawable.getCornerRadii();
        float cornerRadius = cornerRadii != null ? cornerRadii[0] : gradientDrawableFindGradientDrawable.getCornerRadius();
        if (cornerRadius != 0.0f) {
            return getGhostedView().getScaleX() * cornerRadius;
        }
        Float f3 = this.cornerRadius;
        if (f3 != null) {
            return f3.floatValue();
        }
        return 0.0f;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCustomInterpolators() {
        return super.getCustomInterpolators();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.SpringParams getCustomSpringParams() {
        return super.getCustomSpringParams();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.SpringTimings getCustomSpringTimings() {
        return super.getCustomSpringTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Timings getCustomTimings() {
        return super.getCustomTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getForceDrawHole() {
        return super.getForceDrawHole();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getForceUseWindowCorner() {
        return super.getForceUseWindowCorner();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
        return super.getManagesLaunchWindowLayerLocally();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
        return super.getOpeningWindowSyncView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
        return super.getShadeSurfaceControl();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getSkipAppWindowFadeIn() {
        return super.getSkipAppWindowFadeIn();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ PointF getStartVelocity() {
        return super.getStartVelocity();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public ViewGroup getTransitionContainer() {
        return (ViewGroup) getGhostedView().getRootView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
        return this.transitionCookie;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
        return super.getWindowAnimatorState();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
        return super.getWindowFadeInAfterDrawable();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ Bundle getZoomBundle() {
        return super.getZoomBundle();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
        return super.isFlingToZoomAnimator();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public boolean isLaunching() {
        return this.isLaunching;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final boolean isSeedlingCardAnimator() {
        return this.isSeedlingCardAnimator;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
        return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onDispose() {
        getGhostedView().removeOnAttachStateChangeListener(this.detachListener);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationCancelled(Boolean bool) {
        super.onTransitionAnimationCancelled(bool);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationEnd(boolean z) {
        ViewParent parent;
        Drawable drawable;
        Drawable wrapped;
        Drawable drawable2 = this.background;
        if (drawable2 instanceof SmoothCornersGradientDrawable) {
            ((SmoothCornersGradientDrawable) drawable2).updateAnimator(false);
        }
        if (this.ghostView == null) {
            GhostView ghost = GhostView.getGhost(getGhostedView());
            if (ghost != null) {
                ViewParent parent2 = ghost.getParent();
                ViewParent parent3 = ghost.getParent();
                parent = parent3 != null ? parent3.getParent() : null;
                Log.w("GhostedViewTransitionAnimatorController", "onLaunchAnimationEnd: ghostView is null! tmpGhostView=" + ghost + " tmpGhostParent=" + parent2 + " tmpGhostGrandParent=" + parent + " tmpAttachState=" + ghost.isAttachedToWindow());
                return;
            }
            return;
        }
        Integer cujType = getCujType();
        if (cujType != null) {
            this.interactionJankMonitor.end(cujType.intValue());
        }
        WrappedDrawable wrappedDrawable = this.backgroundDrawable;
        if (wrappedDrawable != null && (wrapped = wrappedDrawable.getWrapped()) != null) {
            wrapped.setAlpha(this.startBackgroundAlpha);
        }
        Object obj = this.background;
        if (obj instanceof PathCornerDrawable) {
            ((PathCornerDrawable) obj).setBlockPathProvider(null);
        }
        View view = this.backgroundHostView;
        if ((view != null ? view.getBackground() : null) == null && (drawable = this.savedHostViewBackground) != null) {
            View view2 = this.backgroundHostView;
            if (view2 != null) {
                view2.setBackground(drawable);
            }
            this.savedHostViewBackground = null;
        }
        GhostView ghost2 = GhostView.getGhost(getGhostedView());
        if (ghost2 != null) {
            ViewParent parent4 = ghost2.getParent();
            ViewParent parent5 = ghost2.getParent();
            ViewParent parent6 = parent5 != null ? parent5.getParent() : null;
            Log.w("GhostedViewTransitionAnimatorController", "onLaunchAnimationEnd: before remove ghost! tmpGhostView=" + ghost2 + " tmpGhostParent=" + parent4 + " tmpGhostGrandParent=" + parent6 + "  ghostView=" + this.ghostView + " tmpAttachState=" + ghost2.isAttachedToWindow());
        }
        GhostView.removeGhost(getGhostedView());
        GhostView ghost3 = GhostView.getGhost(getGhostedView());
        if (ghost3 != null) {
            ViewParent parent7 = ghost3.getParent();
            ViewParent parent8 = ghost3.getParent();
            parent = parent8 != null ? parent8.getParent() : null;
            Log.i("GhostedViewTransitionAnimatorController", "onLaunchAnimationEnd: after remove ghost! tmp2GhostView=" + ghost3 + " tmpGhostParent=" + parent7 + " tmpGhostGrandParent=" + parent + " ghostView=" + this.ghostView + " tmpAttachState=" + ghost3.isAttachedToWindow());
        }
        FrameLayout frameLayout = this.backgroundView;
        if (frameLayout != null) {
            getTransitionContainerOverlay().remove(frameLayout);
        }
        if (getGhostedView() instanceof LaunchableView) {
            ((LaunchableView) getGhostedView()).setShouldBlockVisibilityChanges(false);
            ((LaunchableView) getGhostedView()).onActivityLaunchAnimationEnd();
        } else {
            getGhostedView().setVisibility(4);
            getGhostedView().setVisibility(0);
            getGhostedView().invalidate();
        }
        if (this.isEphemeral) {
            onDispose();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        super.onTransitionAnimationEndStateCustom(state);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        GhostView ghostView = this.ghostView;
        if (ghostView == null) {
            return;
        }
        FrameLayout frameLayout = this.backgroundView;
        frameLayout.getClass();
        if (!state.getVisible() || !getGhostedView().isAttachedToWindow()) {
            if (ghostView.getVisibility() == 0) {
                ghostView.setVisibility(4);
                getGhostedView().setTransitionVisibility(4);
                frameLayout.setVisibility(4);
                return;
            }
            return;
        }
        if (ghostView.getVisibility() == 4) {
            ghostView.setVisibility(0);
            frameLayout.setVisibility(0);
        }
        fillGhostedViewState(this.ghostedViewState);
        int left = state.getLeft() - this.ghostedViewState.getLeft();
        int right = state.getRight() - this.ghostedViewState.getRight();
        int top = state.getTop() - this.ghostedViewState.getTop();
        int bottom = state.getBottom() - this.ghostedViewState.getBottom();
        float fMin = Math.min(state.getWidth() / this.ghostedViewState.getWidth(), state.getHeight() / this.ghostedViewState.getHeight());
        if (state.getIconScale() > 1.0f) {
            fMin = state.getIconScale();
        }
        if (getGhostedView().getParent() instanceof ViewGroup) {
            GhostView.calculateMatrix(getGhostedView(), getTransitionContainer(), this.ghostViewMatrix);
        }
        getTransitionContainer().getLocationOnScreen(this.transitionContainerLocation);
        if (this.isOplusLaunchable) {
            ghostView.setTransitionAlpha(state.getAlpha());
            frameLayout.setTransitionAlpha(state.getAlpha());
        }
        if (this.background != null) {
            View view = this.backgroundHostView;
            if ((view != null ? view.getBackground() : null) != null) {
                this.savedHostViewBackground = this.backgroundHostView.getBackground();
                this.backgroundHostView.setBackground(null);
            }
        }
        this.ghostViewMatrix.postScale(fMin, fMin, this.ghostedViewState.getCenterX() - this.transitionContainerLocation[0], this.ghostedViewState.getCenterY() - this.transitionContainerLocation[1]);
        if (!this.isSeedlingCardAnimator) {
            this.ghostViewMatrix.postTranslate((left + right) / 2.0f, (top + bottom) / 2.0f);
        }
        ghostView.setAnimationMatrix(this.ghostViewMatrix);
        Insets backgroundInsets = getBackgroundInsets();
        int top2 = state.getTop() - backgroundInsets.top;
        int left2 = state.getLeft() - backgroundInsets.left;
        int right2 = state.getRight() + backgroundInsets.right;
        int bottom2 = state.getBottom() + backgroundInsets.bottom;
        frameLayout.setTop(top2 - this.transitionContainerLocation[1]);
        frameLayout.setBottom(bottom2 - this.transitionContainerLocation[1]);
        frameLayout.setLeft(left2 - this.transitionContainerLocation[0]);
        frameLayout.setRight(right2 - this.transitionContainerLocation[0]);
        WrappedDrawable wrappedDrawable = this.backgroundDrawable;
        wrappedDrawable.getClass();
        Drawable wrapped = wrappedDrawable.getWrapped();
        if (wrapped != null) {
            setBackgroundCornerRadius(wrapped, state.getTopCornerRadius(), state.getBottomCornerRadius());
        }
        if (this.background instanceof PathCornerDrawable) {
            RoundRectOutlineProvider roundRectOutlineProvider = this.blockRadiusProvider;
            if (roundRectOutlineProvider != null) {
                roundRectOutlineProvider.update(state.getTopCornerRadius(), Float.valueOf(state.getCornerWeight()));
            }
            ((PathCornerDrawable) this.background).invalidatePath();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        Matrix animationMatrix;
        ViewParent parent;
        ViewParent parent2;
        if (!(getGhostedView().getParent() instanceof ViewGroup)) {
            Log.w("GhostedViewTransitionAnimatorController", "Skipping animation as ghostedView is not attached to a ViewGroup");
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getTransitionContainer().getContext());
        getTransitionContainerOverlay().add(frameLayout);
        this.backgroundView = frameLayout;
        boolean z2 = this.isOplusLaunchable;
        if (z2) {
            frameLayout.forceHasOverlappingRendering(false);
        }
        Drawable drawable = this.background;
        this.startBackgroundAlpha = drawable != null ? drawable.getAlpha() : 255;
        WrappedDrawable wrappedDrawable = new WrappedDrawable(this.background);
        this.backgroundDrawable = wrappedDrawable;
        wrappedDrawable.setSeedlingCard(this.isSeedlingCardAnimator);
        FrameLayout frameLayout2 = this.backgroundView;
        if (frameLayout2 != null) {
            frameLayout2.setBackground(this.backgroundDrawable);
        }
        KeyEvent.Callback ghostedView = getGhostedView();
        LaunchableView launchableView = ghostedView instanceof LaunchableView ? (LaunchableView) ghostedView : null;
        if (launchableView != null) {
            launchableView.setShouldBlockVisibilityChanges(true);
        }
        try {
            this.ghostView = GhostView.addGhost(getGhostedView(), getTransitionContainer());
        } catch (Exception e) {
            Log.e("GhostedViewTransitionAnimatorController", "Failed to create ghostView", e);
        }
        GhostView ghostView = this.ghostView;
        ViewParent parent3 = ghostView != null ? ghostView.getParent() : null;
        GhostView ghostView2 = this.ghostView;
        ViewParent parent4 = (ghostView2 == null || (parent2 = ghostView2.getParent()) == null) ? null : parent2.getParent();
        GhostView ghostView3 = this.ghostView;
        Log.i("GhostedViewTransitionAnimatorController", "onLaunchAnimationStart: ghostView=" + ghostView + " ghostViewParent=" + parent3 + " ghostGrandParent=" + parent4 + " ghostAttachState=" + (ghostView3 != null ? Boolean.valueOf(ghostView3.isAttachedToWindow()) : null));
        GhostView ghostView4 = this.ghostView;
        Object parent5 = (ghostView4 == null || (parent = ghostView4.getParent()) == null) ? null : parent.getParent();
        ViewGroup viewGroup = parent5 instanceof ViewGroup ? (ViewGroup) parent5 : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
        GhostView ghostView5 = this.ghostView;
        if (ghostView5 == null || (animationMatrix = ghostView5.getAnimationMatrix()) == null) {
            animationMatrix = Matrix.IDENTITY_MATRIX;
        }
        animationMatrix.getValues(this.initialGhostViewMatrixValues);
        Integer cujType = getCujType();
        if (cujType != null) {
            this.interactionJankMonitor.begin(getGhostedView(), cujType.intValue());
        }
        Drawable drawable2 = this.background;
        if (drawable2 instanceof SmoothCornersGradientDrawable) {
            ((SmoothCornersGradientDrawable) drawable2).updateAnimator(true);
        }
        Object obj = this.background;
        if (obj instanceof PathCornerDrawable) {
            ((PathCornerDrawable) obj).setBlockPathProvider(this.blockRadiusProvider);
        }
        if (z2) {
            GhostView ghostView6 = this.ghostView;
            if (ghostView6 != null && ghostView6.getVisibility() == 4) {
                GhostView ghostView7 = this.ghostView;
                if (ghostView7 != null) {
                    ghostView7.setVisibility(0);
                }
                FrameLayout frameLayout3 = this.backgroundView;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
            }
            GhostView ghostView8 = this.ghostView;
            if (ghostView8 != null) {
                ghostView8.forceHasOverlappingRendering(false);
            }
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
        super.onTransitionAnimationStartQs(z, animatedSurface, function1);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
        super.onTransitionAnimationStartWithWindow(z, animatedSurface);
    }

    public void setBackgroundCornerRadius(Drawable drawable, float f, float f2) {
        WrappedDrawable wrappedDrawable = this.backgroundDrawable;
        if (wrappedDrawable != null) {
            wrappedDrawable.setBackgroundRadius(f, f2);
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
        super.setFlingToZoomAnimator(bool);
    }

    public void setSeedlingCardAnimator(boolean z) {
        this.isSeedlingCardAnimator = z;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num) {
        this(view, num, (ActivityTransitionAnimator.TransitionCookie) null, (ComponentName) null, (Integer) null, false, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 2044);
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie) {
        this(view, num, transitionCookie, (ComponentName) null, (Integer) null, false, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 2040);
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName) {
        this(view, num, transitionCookie, componentName, (Integer) null, false, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 2032);
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2) {
        this(view, num, transitionCookie, componentName, num2, false, (InteractionJankMonitor) null, (Float) null, false, (Float) null, FlexibleUtils.FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_END_EVENT);
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z) {
        this(view, num, transitionCookie, componentName, num2, z, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 1984);
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z, InteractionJankMonitor interactionJankMonitor) {
        this(view, num, transitionCookie, componentName, num2, z, interactionJankMonitor, (Float) null, false, (Float) null, 1920);
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z, InteractionJankMonitor interactionJankMonitor, Float f) {
        this(view, num, transitionCookie, componentName, num2, z, interactionJankMonitor, f, false, (Float) null, 1792);
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z, InteractionJankMonitor interactionJankMonitor, Float f, boolean z2) {
        this(view, num, transitionCookie, componentName, num2, z, interactionJankMonitor, f, z2, (Float) null, 1536);
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z, InteractionJankMonitor interactionJankMonitor, Float f, boolean z2, Float f2) {
        this(view, num, transitionCookie, componentName, num2, z, interactionJankMonitor, f, z2, f2, 1024);
    }

    public GhostedViewTransitionAnimatorController(View view) {
        this(view, (Integer) null, (ActivityTransitionAnimator.TransitionCookie) null, (ComponentName) null, (Integer) null, false, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 2046);
    }

    public /* synthetic */ GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z, InteractionJankMonitor interactionJankMonitor, Float f, boolean z2, Float f2, int i) {
        this(view, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : transitionCookie, (i & 8) != 0 ? null : componentName, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? false : z, (i & 64) != 0 ? InteractionJankMonitor.getInstance() : interactionJankMonitor, (i & 128) != 0 ? null : f, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? null : f2, (ViewTransitionRegistry) null);
    }
}
