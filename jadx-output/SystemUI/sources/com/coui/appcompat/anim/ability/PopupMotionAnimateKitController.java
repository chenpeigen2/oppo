package com.coui.appcompat.anim.ability;

import android.graphics.PointF;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.coui.animatekit.core.AnimExtensionKt;
import com.coui.animatekit.core.dsl.DefaultAnimationBuilder;
import com.coui.animatekit.core.manager.AnimationRegistry;
import com.coui.animatekit.core.property.SingleProperty;
import com.coui.animatekit.curve.IAnimCurve;
import com.coui.appcompat.anim.ability.PopupMotionAnimateKitController;
import com.coui.appcompat.anim.param.PopupGravityMotionParams;
import com.coui.appcompat.anim.param.PopupGravityMotionParamsExtKt;
import com.coui.appcompat.animation.bezier.BezierGravityConfig;
import com.coui.appcompat.animation.bezier.BezierGravityEndpoints;
import com.coui.appcompat.animation.bezier.BezierGravityPathGeometry;
import com.coui.appcompat.animation.bezier.BezierGravityPathMath;
import com.coui.appcompat.animation.rt.RtViewWrites;
import com.coui.appcompat.poplist.RoundFrameLayout;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PopupMotionAnimateKitController {
    public static final Companion Companion = new Companion();
    private static final String MOTION_DISMISS = "dismiss";
    private static final String MOTION_IDLE = "idle";
    private static final String MOTION_OPEN = "open";
    public static final String POPUP_MOTION_INSTANCE_KEY = "coui_popup_motion";
    public static final String SCENE_NAME = "PopupMotion";
    private String activeMotionLabel;
    private final AlphaProgress alphaProgress;
    public float anchorOx;
    public float anchorOy;
    private final Runnable blurScaleSyncRunnable;
    private final PopupMotionAnimateKitBridgeUnit bridge;
    private BezierGravityPathGeometry currentGeom;
    private final Lazy dismissAlphaProperty$delegate;
    private final Lazy dismissPathTProperty$delegate;
    private final Lazy dismissScaleProperty$delegate;
    public volatile boolean fullRtMotionActive;
    public final int kitInstanceId;
    private final String kitSceneName;
    private final Lazy openAlphaProperty$delegate;
    private final Lazy openPathTProperty$delegate;
    private final Lazy openScaleProperty$delegate;
    private final PathProgress pathProgress;
    private final COUIPopupTouchMotionAnimator popupAnimator;
    private View rtAlphaView;
    private final Lazy rtDismissPathTProperty$delegate;
    private final Lazy rtDismissScaleProperty$delegate;
    private View rtMotionView;
    private final Lazy rtOpenPathTProperty$delegate;
    private final Lazy rtOpenScaleProperty$delegate;
    private final ScaleProgress scaleProgress;
    private final AtomicInteger waveSession;
    private final PointF pathPointScratch = new PointF();
    private final Lazy motionParams$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$motionParams$2
        @Override // kotlin.jvm.functions.Function0
        public final PopupGravityMotionParams invoke() {
            return PopupGravityMotionParamsExtKt.get(PopupGravityMotionParams.Companion, PopupMotionAnimateKitController.POPUP_MOTION_INSTANCE_KEY, null);
        }
    });

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PopupRtPathTProperty extends SingleProperty {
        private final WeakReference<PopupMotionAnimateKitController> controllerRef;

        public PopupRtPathTProperty(PopupMotionAnimateKitController popupMotionAnimateKitController, String str) {
            super(str);
            this.controllerRef = new WeakReference<>(popupMotionAnimateKitController);
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getValue(View view) {
            PopupMotionAnimateKitController popupMotionAnimateKitController = this.controllerRef.get();
            if (popupMotionAnimateKitController != null) {
                return popupMotionAnimateKitController.currentPathT$coui_support_poplist_release();
            }
            return 0.0f;
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public void setValue(View view, float f) {
            PopupMotionAnimateKitController popupMotionAnimateKitController = this.controllerRef.get();
            if (popupMotionAnimateKitController != null) {
                popupMotionAnimateKitController.onRtPathSample$coui_support_poplist_release(f);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PopupRtScaleProperty extends SingleProperty {
        private final WeakReference<PopupMotionAnimateKitController> controllerRef;

        public PopupRtScaleProperty(PopupMotionAnimateKitController popupMotionAnimateKitController, String str) {
            super(str);
            this.controllerRef = new WeakReference<>(popupMotionAnimateKitController);
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getValue(View view) {
            PopupMotionAnimateKitController popupMotionAnimateKitController = this.controllerRef.get();
            if (popupMotionAnimateKitController != null) {
                return popupMotionAnimateKitController.currentScaleProgress$coui_support_poplist_release();
            }
            return 1.0f;
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public void setValue(View view, float f) {
            PopupMotionAnimateKitController popupMotionAnimateKitController = this.controllerRef.get();
            if (popupMotionAnimateKitController != null) {
                popupMotionAnimateKitController.onRtScaleSample$coui_support_poplist_release(f);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WaveEndAggregator {
        private final AtomicBoolean anyCanceled = new AtomicBoolean(false);
        private final WeakReference<PopupMotionAnimateKitController> controllerRef;
        public final int sessionId;
        public final boolean wasDismiss;
        private final AtomicInteger waveDone;

        public WaveEndAggregator(PopupMotionAnimateKitController popupMotionAnimateKitController, int i, boolean z, int i2) {
            this.sessionId = i;
            this.wasDismiss = z;
            this.controllerRef = new WeakReference<>(popupMotionAnimateKitController);
            this.waveDone = new AtomicInteger(i2);
        }

        public final void onWaveEnd(boolean z) {
            PopupMotionAnimateKitController popupMotionAnimateKitController = this.controllerRef.get();
            if (popupMotionAnimateKitController == null) {
                return;
            }
            int i = this.sessionId;
            if (popupMotionAnimateKitController.isWaveSessionActive(i)) {
                if (z) {
                    this.anyCanceled.set(true);
                }
                if (this.waveDone.decrementAndGet() == 0) {
                    PopupMotionAnimateKitController.access$onAllWavesEnded(popupMotionAnimateKitController, this.anyCanceled.get(), this.wasDismiss, i);
                }
            }
        }
    }

    public static void $r8$lambda$0qpqNSAOP3RH4OqRztSCGtaxy4g(boolean z, boolean z2, PopupMotionAnimateKitController popupMotionAnimateKitController) {
        if (z) {
            return;
        }
        if (z2) {
            popupMotionAnimateKitController.resetStateAfterDismiss();
            return;
        }
        View view = popupMotionAnimateKitController.rtMotionView;
        if (view != null && view.isAttachedToWindow()) {
            float t = popupMotionAnimateKitController.pathProgress.getT();
            BezierGravityPathGeometry bezierGravityPathGeometry = popupMotionAnimateKitController.currentGeom;
            if (bezierGravityPathGeometry != null) {
                PointF pointFPointOnBezier = BezierGravityPathMath.pointOnBezier(t, bezierGravityPathGeometry, popupMotionAnimateKitController.pathPointScratch);
                PopupMotionAnimateKitBridgeUnit popupMotionAnimateKitBridgeUnit = popupMotionAnimateKitController.bridge;
                float f = pointFPointOnBezier.x;
                float f2 = pointFPointOnBezier.y;
                popupMotionAnimateKitBridgeUnit.currentTx = f;
                popupMotionAnimateKitBridgeUnit.currentTy = f2;
            }
            popupMotionAnimateKitController.applyRtPathTranslation(popupMotionAnimateKitController.pathProgress.getT());
            RtViewWrites.setScaleXY(view, popupMotionAnimateKitController.scaleProgress.getScale(), popupMotionAnimateKitController.scaleProgress.getScale(), true);
            View viewResolveRtAlphaView$coui_support_poplist_release = popupMotionAnimateKitController.resolveRtAlphaView$coui_support_poplist_release();
            if (viewResolveRtAlphaView$coui_support_poplist_release == null || !viewResolveRtAlphaView$coui_support_poplist_release.isAttachedToWindow()) {
                return;
            }
            RtViewWrites.setAlpha(viewResolveRtAlphaView$coui_support_poplist_release, popupMotionAnimateKitController.alphaProgress.getAlpha(), true);
        }
    }

    public static void $r8$lambda$O6x7cyzbax1xU1jDMhcwmRSp2Eo(PopupMotionAnimateKitController popupMotionAnimateKitController) {
        float scale = popupMotionAnimateKitController.scaleProgress.getScale();
        float currentScale = popupMotionAnimateKitController.bridge.getCurrentScale();
        if (scale < currentScale) {
            scale = currentScale;
        }
        popupMotionAnimateKitController.scaleProgress.setScale(scale);
        PopupMotionAnimateKitBridgeUnit popupMotionAnimateKitBridgeUnit = popupMotionAnimateKitController.bridge;
        popupMotionAnimateKitBridgeUnit.getClass();
        if (scale < 0.0f) {
            scale = 0.0f;
        }
        popupMotionAnimateKitBridgeUnit.bridgedScale = scale;
        View viewResolveRtAlphaView$coui_support_poplist_release = popupMotionAnimateKitController.resolveRtAlphaView$coui_support_poplist_release();
        if (viewResolveRtAlphaView$coui_support_poplist_release != null) {
            float alpha = viewResolveRtAlphaView$coui_support_poplist_release.getAlpha();
            popupMotionAnimateKitController.alphaProgress.setAlpha(alpha);
            PopupMotionAnimateKitBridgeUnit popupMotionAnimateKitBridgeUnit2 = popupMotionAnimateKitController.bridge;
            popupMotionAnimateKitBridgeUnit2.getClass();
            popupMotionAnimateKitBridgeUnit2.bridgedAlpha = RangesKt___RangesKt.coerceIn(alpha, 0.0f, 1.0f);
        }
        popupMotionAnimateKitController.captureViewRtStateIfActive();
        popupMotionAnimateKitController.popupAnimator.setSkipPivotCorrection(false);
        popupMotionAnimateKitController.bridge.viewRtDriveMask = 0;
    }

    public static void $r8$lambda$b3P08OqW9xIyjCDzSHrs1lnGQIE(PopupMotionAnimateKitController popupMotionAnimateKitController) {
        View view = popupMotionAnimateKitController.rtMotionView;
        if (view != null && view.isAttachedToWindow() && popupMotionAnimateKitController.bridge.getKitAnimating() && popupMotionAnimateKitController.bridge.isViewRtDrivesScale()) {
            if (view.isAttachedToWindow()) {
                RoundFrameLayout roundFrameLayout = view instanceof RoundFrameLayout ? (RoundFrameLayout) view : null;
                if (roundFrameLayout != null) {
                    roundFrameLayout.updateBlurCornerRadiusInternal(popupMotionAnimateKitController.scaleProgress.getScale(), popupMotionAnimateKitController.scaleProgress.getScale(), true);
                }
            }
            if (!popupMotionAnimateKitController.fullRtMotionActive) {
                float t = popupMotionAnimateKitController.pathProgress.getT();
                View view2 = popupMotionAnimateKitController.rtMotionView;
                if (view2 != null) {
                    if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                        popupMotionAnimateKitController.applyRtPathTranslation(t);
                    } else {
                        PopupMotionAnimateKitController$$ExternalSyntheticLambda4 popupMotionAnimateKitController$$ExternalSyntheticLambda4 = new PopupMotionAnimateKitController$$ExternalSyntheticLambda4();
                        popupMotionAnimateKitController$$ExternalSyntheticLambda4.f$0 = popupMotionAnimateKitController;
                        popupMotionAnimateKitController$$ExternalSyntheticLambda4.f$1 = t;
                        VarHandle.storeStoreFence();
                        view2.post(popupMotionAnimateKitController$$ExternalSyntheticLambda4);
                    }
                }
            }
            View view3 = popupMotionAnimateKitController.rtMotionView;
            if (view3 != null) {
                view3.postOnAnimation(popupMotionAnimateKitController.blurScaleSyncRunnable);
            }
        }
    }

    public PopupMotionAnimateKitController(COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator) {
        this.popupAnimator = cOUIPopupTouchMotionAnimator;
        this.bridge = new PopupMotionAnimateKitBridgeUnit(this, cOUIPopupTouchMotionAnimator);
        PathProgress pathProgress = new PathProgress();
        pathProgress.t = 0.0f;
        this.pathProgress = pathProgress;
        AlphaProgress alphaProgress = new AlphaProgress();
        alphaProgress.alpha = 1.0f;
        this.alphaProgress = alphaProgress;
        ScaleProgress scaleProgress = new ScaleProgress();
        scaleProgress.scale = 1.0f;
        this.scaleProgress = scaleProgress;
        this.waveSession = new AtomicInteger(0);
        this.activeMotionLabel = MOTION_IDLE;
        int iIdentityHashCode = System.identityHashCode(this);
        this.kitInstanceId = iIdentityHashCode;
        this.kitSceneName = ListPopupWindow$$ExternalSyntheticOutline0.m(iIdentityHashCode, "PopupMotion_");
        this.openPathTProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$openPathTProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupPathTProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupPathTProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupPathT_open_"), "open");
            }
        });
        this.dismissPathTProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$dismissPathTProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupPathTProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupPathTProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupPathT_dismiss_"), "dismiss");
            }
        });
        this.openAlphaProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$openAlphaProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupAlphaProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupAlphaProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupAlpha_open_"), "open");
            }
        });
        this.dismissAlphaProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$dismissAlphaProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupAlphaProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupAlphaProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupAlpha_dismiss_"), "dismiss");
            }
        });
        this.openScaleProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$openScaleProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupScaleProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupScaleProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupScale_open_"), "open");
            }
        });
        this.dismissScaleProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$dismissScaleProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupScaleProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupScaleProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupScale_dismiss_"), "dismiss");
            }
        });
        this.rtOpenPathTProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$rtOpenPathTProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupRtPathTProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupRtPathTProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupRtPathT_open_"));
            }
        });
        this.rtDismissPathTProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$rtDismissPathTProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupRtPathTProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupRtPathTProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupRtPathT_dismiss_"));
            }
        });
        this.rtOpenScaleProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$rtOpenScaleProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupRtScaleProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupRtScaleProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupRtScale_open_"));
            }
        });
        this.rtDismissScaleProperty$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.anim.ability.PopupMotionAnimateKitController$rtDismissScaleProperty$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PopupMotionAnimateKitController.PopupRtScaleProperty invoke() {
                PopupMotionAnimateKitController popupMotionAnimateKitController = this.this$0;
                return new PopupMotionAnimateKitController.PopupRtScaleProperty(popupMotionAnimateKitController, ListPopupWindow$$ExternalSyntheticOutline0.m(popupMotionAnimateKitController.kitInstanceId, "popupRtScale_dismiss_"));
            }
        });
        PopupMotionAnimateKitController$$ExternalSyntheticLambda0 popupMotionAnimateKitController$$ExternalSyntheticLambda0 = new PopupMotionAnimateKitController$$ExternalSyntheticLambda0(0);
        popupMotionAnimateKitController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.blurScaleSyncRunnable = popupMotionAnimateKitController$$ExternalSyntheticLambda0;
    }

    public static final void access$onAllWavesEnded(PopupMotionAnimateKitController popupMotionAnimateKitController, boolean z, boolean z2, int i) {
        if (popupMotionAnimateKitController.isWaveSessionActive(i)) {
            if (popupMotionAnimateKitController.fullRtMotionActive) {
                popupMotionAnimateKitController.stopBlurSyncRunnables();
                PopupMotionAnimateKitController$$ExternalSyntheticLambda0 popupMotionAnimateKitController$$ExternalSyntheticLambda0 = new PopupMotionAnimateKitController$$ExternalSyntheticLambda0(1);
                popupMotionAnimateKitController$$ExternalSyntheticLambda0.f$0 = popupMotionAnimateKitController;
                VarHandle.storeStoreFence();
                PopupMotionAnimateKitController$$ExternalSyntheticLambda2 popupMotionAnimateKitController$$ExternalSyntheticLambda2 = new PopupMotionAnimateKitController$$ExternalSyntheticLambda2();
                popupMotionAnimateKitController$$ExternalSyntheticLambda2.f$0 = z;
                popupMotionAnimateKitController$$ExternalSyntheticLambda2.f$1 = z2;
                popupMotionAnimateKitController$$ExternalSyntheticLambda2.f$2 = popupMotionAnimateKitController;
                VarHandle.storeStoreFence();
                View view = popupMotionAnimateKitController.rtMotionView;
                if (view == null || !view.isAttachedToWindow()) {
                    popupMotionAnimateKitController$$ExternalSyntheticLambda0.run();
                } else {
                    PopupMotionAnimateKitController$$ExternalSyntheticLambda3 popupMotionAnimateKitController$$ExternalSyntheticLambda3 = new PopupMotionAnimateKitController$$ExternalSyntheticLambda3();
                    popupMotionAnimateKitController$$ExternalSyntheticLambda3.f$0 = popupMotionAnimateKitController$$ExternalSyntheticLambda0;
                    popupMotionAnimateKitController$$ExternalSyntheticLambda3.f$1 = popupMotionAnimateKitController$$ExternalSyntheticLambda2;
                    VarHandle.storeStoreFence();
                    view.post(popupMotionAnimateKitController$$ExternalSyntheticLambda3);
                }
                popupMotionAnimateKitController.fullRtMotionActive = false;
            } else if (!z) {
                if (z2) {
                    popupMotionAnimateKitController.resetStateAfterDismiss();
                } else {
                    popupMotionAnimateKitController.applyPathFromT(popupMotionAnimateKitController.pathProgress.getT(), null);
                }
            }
            popupMotionAnimateKitController.bridge.notifyPopupMotionEnd$coui_support_poplist_release(z, z2);
        }
    }

    private final PopupAlphaProperty getDismissAlphaProperty() {
        return (PopupAlphaProperty) this.dismissAlphaProperty$delegate.getValue();
    }

    private final PopupPathTProperty getDismissPathTProperty() {
        return (PopupPathTProperty) this.dismissPathTProperty$delegate.getValue();
    }

    private final PopupScaleProperty getDismissScaleProperty() {
        return (PopupScaleProperty) this.dismissScaleProperty$delegate.getValue();
    }

    private final PopupGravityMotionParams getMotionParams() {
        return (PopupGravityMotionParams) this.motionParams$delegate.getValue();
    }

    private final PopupAlphaProperty getOpenAlphaProperty() {
        return (PopupAlphaProperty) this.openAlphaProperty$delegate.getValue();
    }

    private final PopupPathTProperty getOpenPathTProperty() {
        return (PopupPathTProperty) this.openPathTProperty$delegate.getValue();
    }

    private final PopupScaleProperty getOpenScaleProperty() {
        return (PopupScaleProperty) this.openScaleProperty$delegate.getValue();
    }

    private final PopupRtPathTProperty getRtDismissPathTProperty() {
        return (PopupRtPathTProperty) this.rtDismissPathTProperty$delegate.getValue();
    }

    private final PopupRtScaleProperty getRtDismissScaleProperty() {
        return (PopupRtScaleProperty) this.rtDismissScaleProperty$delegate.getValue();
    }

    private final PopupRtPathTProperty getRtOpenPathTProperty() {
        return (PopupRtPathTProperty) this.rtOpenPathTProperty$delegate.getValue();
    }

    private final PopupRtScaleProperty getRtOpenScaleProperty() {
        return (PopupRtScaleProperty) this.rtOpenScaleProperty$delegate.getValue();
    }

    public final void applyAlphaFromValue(float f, String str) {
        if (str == null || isKitApplyAllowed(str)) {
            this.bridge.syncAlphaFromKit$coui_support_poplist_release(f);
        }
    }

    public final void applyPathFromT(float f, String str) {
        BezierGravityPathGeometry bezierGravityPathGeometry;
        if ((str == null || isKitApplyAllowed(str)) && (bezierGravityPathGeometry = this.currentGeom) != null) {
            PointF pointFPointOnBezier = BezierGravityPathMath.pointOnBezier(f, bezierGravityPathGeometry, this.pathPointScratch);
            this.bridge.setCurrentTx(pointFPointOnBezier.x);
            this.bridge.setCurrentTy(pointFPointOnBezier.y);
            this.popupAnimator.requestCollect();
        }
    }

    public final void applyRtComposedWrite() {
        View view;
        BezierGravityPathGeometry bezierGravityPathGeometry;
        if (!isRtComposedWriteAllowed() || (view = this.rtMotionView) == null || (bezierGravityPathGeometry = this.currentGeom) == null) {
            return;
        }
        PointF pointFPointOnBezier = BezierGravityPathMath.pointOnBezier(this.pathProgress.getT(), bezierGravityPathGeometry, this.pathPointScratch);
        float scale = this.scaleProgress.getScale();
        RtViewWrites.setTranslationXY(view, pointFPointOnBezier.x + this.popupAnimator.computePivotCorrectionX(scale), pointFPointOnBezier.y + this.popupAnimator.computePivotCorrectionY(scale), true);
        RtViewWrites.setScaleXY(view, scale, scale, true);
    }

    public final void applyRtPathTranslation(float f) {
        View view;
        BezierGravityPathGeometry bezierGravityPathGeometry;
        if (!isRtComposedWriteAllowed() || (view = this.rtMotionView) == null || (bezierGravityPathGeometry = this.currentGeom) == null) {
            return;
        }
        PointF pointFPointOnBezier = BezierGravityPathMath.pointOnBezier(f, bezierGravityPathGeometry, this.pathPointScratch);
        float scale = this.scaleProgress.getScale();
        RtViewWrites.setTranslationXY(view, this.popupAnimator.computePivotCorrectionX(scale) + pointFPointOnBezier.x, this.popupAnimator.computePivotCorrectionY(scale) + pointFPointOnBezier.y, true);
    }

    public final void applyScaleFromValue(float f, String str) {
        if (str == null || isKitApplyAllowed(str)) {
            this.scaleProgress.setScale(f < 0.0f ? 0.0f : f);
            boolean zIsViewRtDrivesScale = this.bridge.isViewRtDrivesScale();
            PopupMotionAnimateKitBridgeUnit popupMotionAnimateKitBridgeUnit = this.bridge;
            if (!zIsViewRtDrivesScale) {
                popupMotionAnimateKitBridgeUnit.syncScaleFromKit$coui_support_poplist_release(f);
                return;
            }
            popupMotionAnimateKitBridgeUnit.getClass();
            if (f < 0.0f) {
                f = 0.0f;
            }
            popupMotionAnimateKitBridgeUnit.bridgedScale = f;
            this.popupAnimator.requestCollect();
        }
    }

    public final void cancelKitAnimations() {
        stopBlurSyncRunnables();
        this.fullRtMotionActive = false;
        this.bridge.viewRtDriveMask = 0;
        this.waveSession.incrementAndGet();
        this.activeMotionLabel = MOTION_IDLE;
        captureViewRtStateIfActive();
        View view = this.rtMotionView;
        if (view != null) {
            AnimExtensionKt.cancelAnimations(view, AnimationRegistry.Companion.getDEFAULT(), 1);
        }
        View viewResolveRtAlphaView$coui_support_poplist_release = resolveRtAlphaView$coui_support_poplist_release();
        if (viewResolveRtAlphaView$coui_support_poplist_release != null) {
            AnimExtensionKt.cancelAnimations(viewResolveRtAlphaView$coui_support_poplist_release, AnimationRegistry.Companion.getDEFAULT(), 1);
        }
        AnimExtensionKt.cancelAnimations(this.pathProgress, AnimationRegistry.Companion.getDEFAULT(), 1);
        AnimExtensionKt.cancelAnimations(this.alphaProgress, AnimationRegistry.Companion.getDEFAULT(), 1);
        AnimExtensionKt.cancelAnimations(this.scaleProgress, AnimationRegistry.Companion.getDEFAULT(), 1);
        this.alphaProgress.setAlpha(this.bridge.getCurrentAlpha());
        this.scaleProgress.setScale(this.bridge.getCurrentScale());
        this.bridge.setKitAnimating(false);
    }

    public final void captureViewRtStateIfActive() {
        if (this.bridge.isViewRtDrivesScale()) {
            ScaleProgress scaleProgress = this.scaleProgress;
            float scale = scaleProgress.getScale();
            float currentScale = this.bridge.getCurrentScale();
            if (scale < currentScale) {
                scale = currentScale;
            }
            scaleProgress.setScale(scale);
            PopupMotionAnimateKitBridgeUnit popupMotionAnimateKitBridgeUnit = this.bridge;
            float scale2 = this.scaleProgress.getScale();
            popupMotionAnimateKitBridgeUnit.getClass();
            if (scale2 < 0.0f) {
                scale2 = 0.0f;
            }
            popupMotionAnimateKitBridgeUnit.bridgedScale = scale2;
        }
        if ((this.bridge.viewRtDriveMask & 4) != 0) {
            View viewResolveRtAlphaView$coui_support_poplist_release = resolveRtAlphaView$coui_support_poplist_release();
            AlphaProgress alphaProgress = this.alphaProgress;
            alphaProgress.setAlpha(viewResolveRtAlphaView$coui_support_poplist_release != null ? viewResolveRtAlphaView$coui_support_poplist_release.getAlpha() : alphaProgress.getAlpha());
            PopupMotionAnimateKitBridgeUnit popupMotionAnimateKitBridgeUnit2 = this.bridge;
            float alpha = this.alphaProgress.getAlpha();
            popupMotionAnimateKitBridgeUnit2.getClass();
            popupMotionAnimateKitBridgeUnit2.bridgedAlpha = RangesKt___RangesKt.coerceIn(alpha, 0.0f, 1.0f);
        }
    }

    public final void clearPopupMotionAnimationState() {
        stopBlurSyncRunnables();
        this.fullRtMotionActive = false;
        captureViewRtStateIfActive();
        this.bridge.viewRtDriveMask = 0;
        View view = this.rtMotionView;
        if (view != null) {
            AnimExtensionKt.cancelAnimations(view, AnimationRegistry.Companion.getDEFAULT(), 1);
        }
        View viewResolveRtAlphaView$coui_support_poplist_release = resolveRtAlphaView$coui_support_poplist_release();
        if (viewResolveRtAlphaView$coui_support_poplist_release != null) {
            AnimExtensionKt.cancelAnimations(viewResolveRtAlphaView$coui_support_poplist_release, AnimationRegistry.Companion.getDEFAULT(), 1);
        }
        AnimExtensionKt.cancelAnimations(this.pathProgress, AnimationRegistry.Companion.getDEFAULT(), 1);
        AnimExtensionKt.cancelAnimations(this.alphaProgress, AnimationRegistry.Companion.getDEFAULT(), 1);
        AnimExtensionKt.cancelAnimations(this.scaleProgress, AnimationRegistry.Companion.getDEFAULT(), 1);
        this.bridge.setKitAnimating(false);
    }

    public final float currentPathT$coui_support_poplist_release() {
        return this.pathProgress.getT();
    }

    public final float currentScaleProgress$coui_support_poplist_release() {
        return this.scaleProgress.getScale();
    }

    public final PopupMotionAnimateKitBridgeUnit getBridge() {
        return this.bridge;
    }

    public final View getRtAlphaView$coui_support_poplist_release() {
        return this.rtAlphaView;
    }

    public final View getRtMotionView() {
        return this.rtMotionView;
    }

    public final View getRtMotionView$coui_support_poplist_release() {
        return this.rtMotionView;
    }

    public final boolean isKitApplyAllowed(String str) {
        return this.bridge.getKitAnimating() && Intrinsics.areEqual(this.activeMotionLabel, str);
    }

    public final boolean isRtComposedWriteAllowed() {
        View view = this.rtMotionView;
        if (view != null && view.isAttachedToWindow() && this.fullRtMotionActive && this.bridge.viewRtDriveMask != 0) {
            return this.bridge.getKitAnimating();
        }
        return false;
    }

    public final boolean isWaveSessionActive(int i) {
        return this.waveSession.get() == i;
    }

    public final void onRtPathSample$coui_support_poplist_release(float f) {
        this.pathProgress.setT(f);
        applyRtComposedWrite();
    }

    public final void onRtScaleSample$coui_support_poplist_release(float f) {
        ScaleProgress scaleProgress = this.scaleProgress;
        if (f < 0.0f) {
            f = 0.0f;
        }
        scaleProgress.setScale(f);
        PopupMotionAnimateKitBridgeUnit popupMotionAnimateKitBridgeUnit = this.bridge;
        float scale = this.scaleProgress.getScale();
        popupMotionAnimateKitBridgeUnit.getClass();
        popupMotionAnimateKitBridgeUnit.bridgedScale = scale >= 0.0f ? scale : 0.0f;
        applyRtComposedWrite();
    }

    public final void rebuildGeom() {
        PopupGravityMotionParams motionParams = getMotionParams();
        this.currentGeom = BezierGravityPathMath.controlPoints(new BezierGravityEndpoints(this.anchorOx, this.anchorOy, 0.0f, 0.0f), new BezierGravityConfig(motionParams.getGravityDistanceMinPx(), motionParams.getGravityDistanceMaxPx(), motionParams.getGravityArcMaxPx()), RangesKt___RangesKt.coerceIn(motionParams.getP1T(), 0.05f, 0.95f), RangesKt___RangesKt.coerceIn(motionParams.getP2T(), 0.05f, 0.95f));
    }

    public final void resetStateAfterDismiss() {
        this.pathProgress.setT(0.0f);
        this.alphaProgress.setAlpha(0.0f);
        this.scaleProgress.setScale(0.0f);
        applyAlphaFromValue(0.0f, null);
        applyScaleFromValue(0.0f, null);
        applyPathFromT(0.0f, null);
    }

    public final View resolveRtAlphaView$coui_support_poplist_release() {
        View view = this.rtMotionView;
        View view2 = this.rtAlphaView;
        return view == null ? view2 : (((view instanceof RoundFrameLayout) && ((RoundFrameLayout) view).getUseBackgroundBlur()) || view2 == null) ? view : view2;
    }

    public final void runLegacyMainThreadWaves(boolean z, PopupGravityMotionParams popupGravityMotionParams, WaveEndAggregator waveEndAggregator) {
        PopupPathTProperty openPathTProperty = z ? getOpenPathTProperty() : getDismissPathTProperty();
        float f = z ? 1.0f : 0.0f;
        PathProgress pathProgress = this.pathProgress;
        AnimationRegistry.Companion companion = AnimationRegistry.Companion;
        AnimationRegistry animationRegistry = companion.getDEFAULT();
        DefaultAnimationBuilder defaultAnimationBuilder = new DefaultAnimationBuilder(pathProgress);
        defaultAnimationBuilder.property(openPathTProperty, Float.valueOf(this.pathProgress.getT()), f, z ? new IAnimCurve.Spring(popupGravityMotionParams.getOpenPathSpring().getResponse(), popupGravityMotionParams.getOpenPathSpring().getBounce(), popupGravityMotionParams.getPathTSpringMinVisibleChange(), 0L) : new IAnimCurve.Spring(popupGravityMotionParams.getClosePathSpring().getResponse(), popupGravityMotionParams.getClosePathSpring().getBounce(), popupGravityMotionParams.getPathTSpringMinVisibleChange(), 0L), (Function1) null);
        defaultAnimationBuilder.setSceneName(this.kitSceneName);
        defaultAnimationBuilder.setOnEnd(new PopupMotionAnimateKitController$runLegacyMainThreadWaves$1$1(1, waveEndAggregator, WaveEndAggregator.class, "onWaveEnd", "onWaveEnd(Z)V", 0));
        defaultAnimationBuilder.start(animationRegistry);
        PopupAlphaProperty openAlphaProperty = z ? getOpenAlphaProperty() : getDismissAlphaProperty();
        float f2 = z ? 1.0f : 0.0f;
        AlphaProgress alphaProgress = this.alphaProgress;
        AnimationRegistry animationRegistry2 = companion.getDEFAULT();
        DefaultAnimationBuilder defaultAnimationBuilder2 = new DefaultAnimationBuilder(alphaProgress);
        defaultAnimationBuilder2.property(openAlphaProperty, Float.valueOf(this.alphaProgress.getAlpha()), f2, z ? new IAnimCurve.Spring(popupGravityMotionParams.getOpenOpacitySpring().getResponse(), popupGravityMotionParams.getOpenOpacitySpring().getBounce(), 0.001f, 0L) : new IAnimCurve.Spring(popupGravityMotionParams.getCloseOpacitySpring().getResponse(), popupGravityMotionParams.getCloseOpacitySpring().getBounce(), 0.001f, 0L), (Function1) null);
        defaultAnimationBuilder2.setSceneName(this.kitSceneName);
        defaultAnimationBuilder2.setOnEnd(new PopupMotionAnimateKitController$runLegacyMainThreadWaves$2$1(1, waveEndAggregator, WaveEndAggregator.class, "onWaveEnd", "onWaveEnd(Z)V", 0));
        defaultAnimationBuilder2.start(animationRegistry2);
        PopupScaleProperty openScaleProperty = z ? getOpenScaleProperty() : getDismissScaleProperty();
        float f3 = z ? 1.0f : 0.0f;
        ScaleProgress scaleProgress = this.scaleProgress;
        AnimationRegistry animationRegistry3 = companion.getDEFAULT();
        DefaultAnimationBuilder defaultAnimationBuilder3 = new DefaultAnimationBuilder(scaleProgress);
        defaultAnimationBuilder3.property(openScaleProperty, Float.valueOf(this.scaleProgress.getScale()), f3, z ? new IAnimCurve.Spring(popupGravityMotionParams.getOpenScaleSpring().getResponse(), popupGravityMotionParams.getOpenScaleSpring().getBounce(), 0.001f, 0L) : new IAnimCurve.Spring(popupGravityMotionParams.getCloseScaleSpring().getResponse(), popupGravityMotionParams.getCloseScaleSpring().getBounce(), 0.001f, 0L), (Function1) null);
        defaultAnimationBuilder3.setSceneName(this.kitSceneName);
        defaultAnimationBuilder3.setOnEnd(new PopupMotionAnimateKitController$runLegacyMainThreadWaves$3$1(1, waveEndAggregator, WaveEndAggregator.class, "onWaveEnd", "onWaveEnd(Z)V", 0));
        defaultAnimationBuilder3.start(animationRegistry3);
    }

    public final void setRtAlphaView(View view) {
        this.rtAlphaView = view;
    }

    public final void setRtMotionView(View view) {
        this.rtMotionView = view;
    }

    public final void startDismissPopupMotion() {
        cancelKitAnimations();
        this.activeMotionLabel = MOTION_DISMISS;
        int iIncrementAndGet = this.waveSession.incrementAndGet();
        rebuildGeom();
        PopupGravityMotionParams motionParams = getMotionParams();
        this.bridge.setKitAnimating(true);
        applyPathFromT(this.pathProgress.getT(), null);
        runLegacyMainThreadWaves(false, motionParams, new WaveEndAggregator(this, iIncrementAndGet, true, 3));
    }

    public final void startOpenPopupMotion(boolean z) {
        cancelKitAnimations();
        this.activeMotionLabel = "open";
        int iIncrementAndGet = this.waveSession.incrementAndGet();
        rebuildGeom();
        PopupGravityMotionParams motionParams = getMotionParams();
        this.bridge.setKitAnimating(true);
        if (z) {
            this.pathProgress.setT(0.0f);
            this.alphaProgress.setAlpha(0.0f);
            this.scaleProgress.setScale(0.0f);
            applyAlphaFromValue(0.0f, null);
            applyScaleFromValue(0.0f, null);
            applyPathFromT(0.0f, null);
        } else {
            applyAlphaFromValue(this.alphaProgress.getAlpha(), null);
            applyScaleFromValue(this.scaleProgress.getScale(), null);
            applyPathFromT(this.pathProgress.getT(), null);
        }
        runLegacyMainThreadWaves(true, motionParams, new WaveEndAggregator(this, iIncrementAndGet, false, 3));
    }

    public final void stopBlurSyncRunnables() {
        View view = this.rtMotionView;
        if (view != null) {
            view.removeCallbacks(this.blurScaleSyncRunnable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PopupAlphaProperty extends SingleProperty {
        private final WeakReference<PopupMotionAnimateKitController> controllerRef;
        private final String motionKind;

        public PopupAlphaProperty(PopupMotionAnimateKitController popupMotionAnimateKitController, String str, String str2) {
            super(str);
            this.motionKind = str2;
            this.controllerRef = new WeakReference<>(popupMotionAnimateKitController);
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public void setValue(AlphaProgress alphaProgress, float f) {
            alphaProgress.setAlpha(f);
            PopupMotionAnimateKitController popupMotionAnimateKitController = this.controllerRef.get();
            if (popupMotionAnimateKitController != null) {
                popupMotionAnimateKitController.applyAlphaFromValue(f, this.motionKind);
            }
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getValue(AlphaProgress alphaProgress) {
            return alphaProgress.getAlpha();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PopupPathTProperty extends SingleProperty {
        private final WeakReference<PopupMotionAnimateKitController> controllerRef;
        private final String motionKind;

        public PopupPathTProperty(PopupMotionAnimateKitController popupMotionAnimateKitController, String str, String str2) {
            super(str);
            this.motionKind = str2;
            this.controllerRef = new WeakReference<>(popupMotionAnimateKitController);
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public void setValue(PathProgress pathProgress, float f) {
            pathProgress.setT(f);
            PopupMotionAnimateKitController popupMotionAnimateKitController = this.controllerRef.get();
            if (popupMotionAnimateKitController != null) {
                popupMotionAnimateKitController.applyPathFromT(f, this.motionKind);
            }
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getValue(PathProgress pathProgress) {
            return pathProgress.getT();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PopupScaleProperty extends SingleProperty {
        private final WeakReference<PopupMotionAnimateKitController> controllerRef;
        private final String motionKind;

        public PopupScaleProperty(PopupMotionAnimateKitController popupMotionAnimateKitController, String str, String str2) {
            super(str);
            this.motionKind = str2;
            this.controllerRef = new WeakReference<>(popupMotionAnimateKitController);
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public void setValue(ScaleProgress scaleProgress, float f) {
            scaleProgress.setScale(f);
            PopupMotionAnimateKitController popupMotionAnimateKitController = this.controllerRef.get();
            if (popupMotionAnimateKitController != null) {
                popupMotionAnimateKitController.applyScaleFromValue(f, this.motionKind);
            }
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getValue(ScaleProgress scaleProgress) {
            return scaleProgress.getScale();
        }
    }
}
