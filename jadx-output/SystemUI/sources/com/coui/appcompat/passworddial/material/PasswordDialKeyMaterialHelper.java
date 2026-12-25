package com.coui.appcompat.passworddial.material;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.coui.appcompat.COUIEffectVersionUtil;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.passworddial.gesture.PasswordDialGestureLog;
import com.coui.appcompat.passworddial.key.PasswordDialIconKeyView;
import com.coui.appcompat.passworddial.key.PasswordDialKeyView;
import com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper;
import com.coui.appcompat.passworddial.olivelink.PasswordDialDeleteKeyVisibilityParamsHolder;
import com.coui.appcompat.passworddial.olivelink.PasswordDialEffectSwitchParamsHolder;
import com.coui.appcompat.passworddial.olivelink.PasswordDialIconKeyMaterialParams;
import com.coui.appcompat.passworddial.olivelink.PasswordDialIconKeyMaterialParamsHolder;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyEnvLightParamsHolder;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyPressLightParamsHolder;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.posteffect.Blur;
import com.oplus.posteffect.BlurDrawable;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.SpeechAssistAccessProvider;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialKeyMaterialHelper {
    private static final Companion Companion = new Companion();
    private ViewTreeObserver.OnGlobalLayoutListener bindLayoutListener;
    private final PasswordDialKeyBlurHolder blurHolder;
    private Function0 deleteHideSettledCallback;
    public boolean deleteKeyHideMaterialFollowsFactor;
    public boolean deleteKeyHideReleaseStarted;
    public boolean deleteKeyHideVisualsActive;
    private final PasswordDialKeyEnvLightHelper envLightHelper;
    private final View host;
    private final PasswordDialIconKeyAlphaAnimator iconKeyAlphaAnimator;
    private GradientDrawable iconSolidBackground;
    private Function0 isDeleteKeyHideRequested;
    public final boolean isIconKey;
    public boolean isPressing;
    public int keyRenderMode;
    public float lastEnlargeCollectorScale;
    public boolean lightweightIconPressFeedbackEnabled;
    public boolean materialEffectsEnabled;
    public boolean pendingLightSettleCleanup;
    private final PasswordDialKeyPressLightAnimator pressLightAnimator = new PasswordDialKeyPressLightAnimator(new Function1() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyMaterialHelper$pressLightAnimator$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            this.this$0.applyPressLightFactor(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }, new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyMaterialHelper$pressLightAnimator$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PasswordDialKeyMaterialHelper passwordDialKeyMaterialHelper = this.this$0;
            passwordDialKeyMaterialHelper.pendingLightSettleCleanup = true;
            passwordDialKeyMaterialHelper.tryFinishLightSettleCleanup();
            this.this$0.dispatchDeleteHideSettledIfReady();
            return Unit.INSTANCE;
        }
    });
    public boolean pressLightCycleActive;
    public int solidBackgroundColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$LHKb-_dSL4DlC83FDO7ffP3Ecu0, reason: not valid java name */
    public static void m8914$r8$lambda$LHKb_dSL4DlC83FDO7ffP3Ecu0(PasswordDialKeyMaterialHelper passwordDialKeyMaterialHelper) {
        if (passwordDialKeyMaterialHelper.host.isAttachedToWindow()) {
            passwordDialKeyMaterialHelper.resumeWindowBlurIfNeeded();
            passwordDialKeyMaterialHelper.refreshMaterialEffects();
        }
    }

    public static void $r8$lambda$h0hQF9ZCALYGKCWFmmUvGfI2qL0(PasswordDialKeyMaterialHelper passwordDialKeyMaterialHelper) {
        if (!passwordDialKeyMaterialHelper.host.isAttachedToWindow()) {
            passwordDialKeyMaterialHelper.cancelBindLayoutListener();
            return;
        }
        if (!passwordDialKeyMaterialHelper.shouldUseBlurDrawable()) {
            passwordDialKeyMaterialHelper.cancelBindLayoutListener();
            return;
        }
        if (passwordDialKeyMaterialHelper.blurHolder.isReady()) {
            passwordDialKeyMaterialHelper.cancelBindLayoutListener();
        } else {
            if (passwordDialKeyMaterialHelper.host.getWidth() <= 0 || passwordDialKeyMaterialHelper.host.getHeight() <= 0 || passwordDialKeyMaterialHelper.blurHolder.resolveSurfaceControl() == null) {
                return;
            }
            passwordDialKeyMaterialHelper.tryBindBlurDrawable("onGlobalLayout");
        }
    }

    public static void $r8$lambda$n5DG9wfGb3lEodLScLYwxyHuvAY(PasswordDialKeyMaterialHelper passwordDialKeyMaterialHelper) {
        if (passwordDialKeyMaterialHelper.hasSiblingPressLightCycleActive()) {
            return;
        }
        PasswordDialKeyEnvLightHelper passwordDialKeyEnvLightHelper = passwordDialKeyMaterialHelper.envLightHelper;
        if (passwordDialKeyEnvLightHelper.receiverAllowedByHost && PasswordDialKeyEnvLightHelper.Companion.access$isAvailable(PasswordDialKeyEnvLightHelper.Companion) && PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getEnvLightEnabled()) {
            passwordDialKeyEnvLightHelper.disableReceiverOnly();
            passwordDialKeyEnvLightHelper.refreshReceiver();
            passwordDialKeyEnvLightHelper.invalidateHostAndNeighbors();
        }
    }

    public PasswordDialKeyMaterialHelper(View view) {
        this.host = view;
        boolean z = view instanceof PasswordDialIconKeyView;
        this.isIconKey = z;
        this.blurHolder = new PasswordDialKeyBlurHolder(view);
        this.envLightHelper = new PasswordDialKeyEnvLightHelper(view);
        this.iconKeyAlphaAnimator = z ? new PasswordDialIconKeyAlphaAnimator(new Function1() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyMaterialHelper$iconKeyAlphaAnimator$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.this$0.applyIconKeyPressAlpha(((Number) obj).floatValue());
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyMaterialHelper$iconKeyAlphaAnimator$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.this$0.applyIconKeyPressAlpha(0.0f);
                this.this$0.dispatchDeleteHideSettledIfReady();
                return Unit.INSTANCE;
            }
        }) : null;
        this.materialEffectsEnabled = true;
        this.lastEnlargeCollectorScale = 1.0f;
    }

    public final void applyChainRevealLight(float f, float f2, boolean z) {
        if (this.isIconKey || z || this.pressLightCycleActive || !isPressOpticsActive()) {
            return;
        }
        float fCoerceIn = 1.0f - RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        float f3 = f2 * fCoerceIn;
        PasswordDialKeyBlurHolder passwordDialKeyBlurHolder = this.blurHolder;
        if (f3 <= 0.0f) {
            passwordDialKeyBlurHolder.setOpticsAlpha(0.0f);
        } else {
            passwordDialKeyBlurHolder.setOpticsAlpha(RangesKt___RangesKt.coerceIn(f3, 0.0f, 1.0f));
        }
    }

    public final void applyIconKeyPressAlpha(float f) {
        int iCoerceIn;
        float materialAlpha;
        PasswordDialIconKeyMaterialParams passwordDialIconKeyMaterialParams = PasswordDialIconKeyMaterialParamsHolder.INSTANCE.get();
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        float materialAlphaMax = (!this.deleteKeyHideVisualsActive || this.deleteKeyHideMaterialFollowsFactor) ? passwordDialIconKeyMaterialParams.getMaterialAlphaMax() * fCoerceIn : 0.0f;
        if (this.host.isEnabled() && (this.lightweightIconPressFeedbackEnabled || (this.materialEffectsEnabled && (shouldUseBlurDrawable() || usesPressDrivenSolidBackground())))) {
            boolean zUsesPressDrivenSolidBackground = usesPressDrivenSolidBackground();
            PasswordDialKeyBlurHolder passwordDialKeyBlurHolder = this.blurHolder;
            if (zUsesPressDrivenSolidBackground) {
                passwordDialKeyBlurHolder.setMaterialAlpha(0.0f);
                applyPressDrivenSolidBackgroundAlpha(materialAlphaMax);
            } else {
                passwordDialKeyBlurHolder.setMaterialAlpha(materialAlphaMax);
            }
        } else {
            this.blurHolder.setMaterialAlpha(0.0f);
            applyPressDrivenSolidBackgroundAlpha(0.0f);
        }
        if (this.deleteKeyHideVisualsActive) {
            iCoerceIn = (int) ((passwordDialIconKeyMaterialParams.getIconAlphaMax() * fCoerceIn * 255.0f) + 0.5f);
        } else {
            float iconAlphaMin = passwordDialIconKeyMaterialParams.getIconAlphaMin();
            iCoerceIn = (int) ((((RangesKt___RangesKt.coerceIn(fCoerceIn, 0.0f, 1.0f) * (passwordDialIconKeyMaterialParams.getIconAlphaMax() - iconAlphaMin)) + iconAlphaMin) * 255.0f) + 0.5f);
        }
        boolean z = false;
        int iCoerceIn2 = RangesKt___RangesKt.coerceIn(iCoerceIn, 0, 255);
        View view = this.host;
        if (view instanceof PasswordDialIconKeyView) {
            ((PasswordDialIconKeyView) view).setImageAlpha(iCoerceIn2);
        }
        if (this.isIconKey) {
            if (usesPressDrivenSolidBackground()) {
                materialAlpha = (this.iconSolidBackground != null ? r7.getAlpha() : 0) / 255.0f;
            } else {
                materialAlpha = this.blurHolder.getMaterialAlpha();
            }
            if (this.materialEffectsEnabled && materialAlpha > 0.001f) {
                z = true;
            }
            this.envLightHelper.setReceiverAllowedByHost(z);
        }
        this.host.invalidate();
    }

    public final void applyPressDrivenSolidBackgroundAlpha(float f) {
        int iCoerceIn;
        if (usesPressDrivenSolidBackground()) {
            ensureIconSolidBackground();
            GradientDrawable gradientDrawable = this.iconSolidBackground;
            if (gradientDrawable == null || gradientDrawable.getAlpha() == (iCoerceIn = RangesKt___RangesKt.coerceIn((int) ((RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f) * 255.0f) + 0.5f), 0, 255))) {
                return;
            }
            gradientDrawable.setAlpha(iCoerceIn);
            gradientDrawable.invalidateSelf();
            this.host.invalidate();
        }
    }

    public final void applyPressLightFactor(float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        float f2 = this.lastEnlargeCollectorScale;
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(fCoerceIn / f2, 0.0f, 1.0f);
        if (isPressOpticsActive()) {
            this.blurHolder.setOpticsAlpha(fCoerceIn2);
        } else if (!this.isPressing) {
            this.blurHolder.setOpticsAlpha(0.0f);
        }
        if (isEnvLightPressActive()) {
            if (fCoerceIn2 <= 0.02f && Math.abs(this.lastEnlargeCollectorScale - 1.0f) > 0.02f) {
                PasswordDialKeyEnvLightHelper passwordDialKeyEnvLightHelper = this.envLightHelper;
                passwordDialKeyEnvLightHelper.getClass();
                if (!PasswordDialKeyEnvLightHelper.Companion.access$isAvailable(PasswordDialKeyEnvLightHelper.Companion) || !passwordDialKeyEnvLightHelper.sourceActive) {
                    passwordDialKeyEnvLightHelper.intensityFactor = 0.0f;
                    return;
                } else {
                    if (PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getEnvLightEnabled()) {
                        passwordDialKeyEnvLightHelper.intensityFactor = 0.0f;
                        passwordDialKeyEnvLightHelper.applySourceInternal(0.0f);
                        return;
                    }
                    return;
                }
            }
            PasswordDialKeyEnvLightHelper passwordDialKeyEnvLightHelper2 = this.envLightHelper;
            passwordDialKeyEnvLightHelper2.getClass();
            if (PasswordDialKeyEnvLightHelper.Companion.access$isAvailable(PasswordDialKeyEnvLightHelper.Companion)) {
                if (!PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getEnvLightEnabled()) {
                    passwordDialKeyEnvLightHelper2.disableSource();
                    return;
                }
                float fCoerceIn3 = RangesKt___RangesKt.coerceIn(fCoerceIn2, 0.0f, 1.0f);
                passwordDialKeyEnvLightHelper2.intensityFactor = fCoerceIn3;
                if (fCoerceIn3 <= 0.02f) {
                    passwordDialKeyEnvLightHelper2.disableSource();
                } else {
                    passwordDialKeyEnvLightHelper2.applySourceInternal(PasswordDialKeyEnvLightParamsHolder.INSTANCE.get().getSourceIntensity() * fCoerceIn3);
                }
            }
        }
    }

    public final void beginDeleteKeyHideVisuals() {
        if (!this.isIconKey || this.deleteKeyHideReleaseStarted) {
            return;
        }
        boolean z = true;
        this.deleteKeyHideReleaseStarted = true;
        if (this.isPressing) {
            this.isPressing = false;
            PasswordDialKeyPressLightAnimator passwordDialKeyPressLightAnimator = this.pressLightAnimator;
            passwordDialKeyPressLightAnimator.getClass();
            passwordDialKeyPressLightAnimator.animateTo(0.0f, PasswordDialKeyPressLightParamsHolder.INSTANCE.get().getReleaseSpring());
        }
        PasswordDialIconKeyView passwordDialIconKeyView = (PasswordDialIconKeyView) this.host;
        PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator = this.iconKeyAlphaAnimator;
        float fCurrentFactor = passwordDialIconKeyAlphaAnimator != null ? passwordDialIconKeyAlphaAnimator.currentFactor() : 0.0f;
        float fCurrentFactor2 = this.pressLightAnimator.currentFactor();
        this.deleteKeyHideVisualsActive = true;
        if (fCurrentFactor <= 0.02f && fCurrentFactor2 <= 0.02f) {
            z = false;
        }
        this.deleteKeyHideMaterialFollowsFactor = z;
        PasswordDialIconKeyMaterialParams passwordDialIconKeyMaterialParams = PasswordDialIconKeyMaterialParamsHolder.INSTANCE.get();
        float fCoerceIn = passwordDialIconKeyMaterialParams.getIconAlphaMax() <= 0.0f ? 0.0f : RangesKt___RangesKt.coerceIn((passwordDialIconKeyView.getImageAlpha() / 255.0f) / passwordDialIconKeyMaterialParams.getIconAlphaMax(), 0.0f, 1.0f);
        int imageAlpha = passwordDialIconKeyView.getImageAlpha();
        PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator2 = this.iconKeyAlphaAnimator;
        if (imageAlpha <= 2) {
            if (passwordDialIconKeyAlphaAnimator2 != null) {
                passwordDialIconKeyAlphaAnimator2.snapTo(0.0f);
            }
            applyIconKeyPressAlpha(0.0f);
        } else {
            if (passwordDialIconKeyAlphaAnimator2 != null) {
                passwordDialIconKeyAlphaAnimator2.snapTo(fCoerceIn);
            }
            PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator3 = this.iconKeyAlphaAnimator;
            if (passwordDialIconKeyAlphaAnimator3 != null) {
                passwordDialIconKeyAlphaAnimator3.animateTo(0.0f, PasswordDialDeleteKeyVisibilityParamsHolder.INSTANCE.get().getAlphaHideSpring());
            }
        }
        if (fCurrentFactor2 > 0.02f) {
            PasswordDialKeyPressLightAnimator passwordDialKeyPressLightAnimator2 = this.pressLightAnimator;
            passwordDialKeyPressLightAnimator2.getClass();
            passwordDialKeyPressLightAnimator2.animateTo(0.0f, PasswordDialKeyPressLightParamsHolder.INSTANCE.get().getReleaseSpring());
        }
    }

    public final void cancelBindLayoutListener() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.bindLayoutListener;
        if (onGlobalLayoutListener == null) {
            return;
        }
        if (this.host.getViewTreeObserver().isAlive()) {
            this.host.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        View rootView = this.host.getRootView();
        if (rootView != null && (viewTreeObserver = rootView.getViewTreeObserver()) != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        }
        this.bindLayoutListener = null;
    }

    public final void cancelDeleteHideSettledWait() {
        this.deleteHideSettledCallback = null;
        endDeleteKeyHideVisuals();
    }

    public final void clearBackground() {
        this.iconSolidBackground = null;
        this.host.setBackgroundResource(0);
        this.host.setBackground(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0041, code lost:
    
        if (((com.coui.appcompat.passworddial.key.PasswordDialIconKeyView) r1).getImageAlpha() > 2) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchDeleteHideSettledIfReady() {
        /*
            r5 = this;
            kotlin.jvm.functions.Function0 r0 = r5.deleteHideSettledCallback
            if (r0 != 0) goto L5
            goto L5c
        L5:
            boolean r1 = r5.isIconKey
            if (r1 == 0) goto L5c
            boolean r1 = r5.isPressing
            if (r1 == 0) goto Le
            goto L5c
        Le:
            com.coui.appcompat.passworddial.material.PasswordDialIconKeyAlphaAnimator r1 = r5.iconKeyAlphaAnimator
            if (r1 == 0) goto L17
            float r1 = r1.currentFactor()
            goto L18
        L17:
            r1 = 0
        L18:
            com.coui.appcompat.passworddial.material.PasswordDialKeyPressLightAnimator r2 = r5.pressLightAnimator
            float r2 = r2.currentFactor()
            r3 = 1017370378(0x3ca3d70a, float:0.02)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r4 = 0
            if (r2 > 0) goto L28
            r2 = 1
            goto L29
        L28:
            r2 = r4
        L29:
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L59
            if (r2 != 0) goto L30
            goto L59
        L30:
            boolean r1 = r5.deleteKeyHideVisualsActive
            if (r1 == 0) goto L43
            android.view.View r1 = r5.host
            boolean r2 = r1 instanceof com.coui.appcompat.passworddial.key.PasswordDialIconKeyView
            if (r2 == 0) goto L43
            com.coui.appcompat.passworddial.key.PasswordDialIconKeyView r1 = (com.coui.appcompat.passworddial.key.PasswordDialIconKeyView) r1
            int r1 = r1.getImageAlpha()
            r2 = 2
            if (r1 > r2) goto L59
        L43:
            r1 = 0
            r5.deleteHideSettledCallback = r1
            r5.endDeleteKeyHideVisuals()
            android.view.View r5 = r5.host
            com.coui.appcompat.passworddial.material.PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda1 r1 = new com.coui.appcompat.passworddial.material.PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda1
            r1.<init>(r4)
            r1.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.post(r1)
            return
        L59:
            r5.beginDeleteKeyHideVisuals()
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.material.PasswordDialKeyMaterialHelper.dispatchDeleteHideSettledIfReady():void");
    }

    public final void dispatchTouchEvent(MotionEvent motionEvent) {
        PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator;
        boolean z = this.isIconKey;
        if (z || this.keyRenderMode != 1) {
            if ((this.materialEffectsEnabled || this.lightweightIconPressFeedbackEnabled) && this.host.isClickable() && this.host.getVisibility() == 0) {
                if (z && this.deleteKeyHideVisualsActive) {
                    return;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        onPointerUp();
                        return;
                    }
                    return;
                }
                ViewParent parent = this.host.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof PasswordDialKeyView) {
                            ((PasswordDialKeyView) childAt).softReleaseResidualPressLight$coui_support_passworddial_release();
                        } else if (childAt instanceof PasswordDialIconKeyView) {
                            ((PasswordDialIconKeyView) childAt).softReleaseResidualPressLight$coui_support_passworddial_release();
                        }
                    }
                }
                this.isPressing = true;
                if (!this.blurHolder.isReady() && shouldUseBlurDrawable()) {
                    tryBindBlurDrawable("onPointerDown");
                }
                if (z && (passwordDialIconKeyAlphaAnimator = this.iconKeyAlphaAnimator) != null) {
                    passwordDialIconKeyAlphaAnimator.animateTo(1.0f, PasswordDialIconKeyMaterialParamsHolder.INSTANCE.get().getAlphaPressSpring());
                }
                this.pendingLightSettleCleanup = false;
                this.pressLightCycleActive = true;
                if (isEnvLightPressActive()) {
                    PasswordDialKeyEnvLightHelper passwordDialKeyEnvLightHelper = this.envLightHelper;
                    passwordDialKeyEnvLightHelper.getClass();
                    if (!PasswordDialKeyEnvLightHelper.Companion.access$isAvailable(PasswordDialKeyEnvLightHelper.Companion)) {
                        PasswordDialKeyEnvLightHelper.debugLog("prepareForPress skip: env light API unavailable");
                    } else if (PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getEnvLightEnabled()) {
                        passwordDialKeyEnvLightHelper.refreshReceiver();
                    } else {
                        passwordDialKeyEnvLightHelper.disableEnvLight();
                    }
                }
                PasswordDialKeyPressLightAnimator passwordDialKeyPressLightAnimator = this.pressLightAnimator;
                passwordDialKeyPressLightAnimator.getClass();
                passwordDialKeyPressLightAnimator.animateTo(1.0f, PasswordDialKeyPressLightParamsHolder.INSTANCE.get().getPressSpring());
            }
        }
    }

    public final void endDeleteKeyHideVisuals() {
        this.deleteKeyHideReleaseStarted = false;
        if (this.deleteKeyHideVisualsActive) {
            this.deleteKeyHideVisualsActive = false;
            this.deleteKeyHideMaterialFollowsFactor = false;
        }
    }

    public final void ensureIconSolidBackground() {
        if (this.solidBackgroundColor == 0) {
            this.iconSolidBackground = null;
            clearBackground();
            return;
        }
        GradientDrawable gradientDrawable = this.iconSolidBackground;
        if (gradientDrawable != null && this.host.getBackground() == gradientDrawable) {
            gradientDrawable.setColor(this.solidBackgroundColor);
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(this.solidBackgroundColor);
        gradientDrawable2.setAlpha(0);
        this.iconSolidBackground = gradientDrawable2;
        this.host.setBackgroundResource(0);
        this.host.setBackground(gradientDrawable2);
    }

    public final void finalizeDeleteKeyHiddenVisuals() {
        if (this.isIconKey) {
            endDeleteKeyHideVisuals();
            PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator = this.iconKeyAlphaAnimator;
            if (passwordDialIconKeyAlphaAnimator != null) {
                passwordDialIconKeyAlphaAnimator.snapTo(0.0f);
            }
            this.pressLightAnimator.snapTo();
            this.blurHolder.setMaterialAlpha(0.0f);
            this.blurHolder.setOpticsAlpha(0.0f);
            applyPressDrivenSolidBackgroundAlpha(0.0f);
            View view = this.host;
            if (view instanceof PasswordDialIconKeyView) {
                ((PasswordDialIconKeyView) view).setImageAlpha(0);
            }
            this.envLightHelper.disableSource();
            this.envLightHelper.setReceiverAllowedByHost(false);
            this.host.invalidate();
            Object parent = this.host.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view2.invalidate();
            }
        }
    }

    public final boolean hasSiblingPressLightCycleActive() {
        ViewParent parent = this.host.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != this.host) {
                    if (childAt instanceof PasswordDialKeyView) {
                        PasswordDialKeyView passwordDialKeyView = (PasswordDialKeyView) childAt;
                        if (passwordDialKeyView.isPressLightCycleActive$coui_support_passworddial_release() || passwordDialKeyView.isPressInteractionActive$coui_support_passworddial_release()) {
                            return true;
                        }
                    } else if (childAt instanceof PasswordDialIconKeyView) {
                        PasswordDialIconKeyView passwordDialIconKeyView = (PasswordDialIconKeyView) childAt;
                        if (passwordDialIconKeyView.isPressLightCycleActive$coui_support_passworddial_release() || passwordDialIconKeyView.isPressInteractionActive$coui_support_passworddial_release()) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    public final void init() {
        this.host.setClickable(true);
        UIUtil.setViewShadowClippingEnabled(this.host, true);
        if (this.isIconKey) {
            applyIconKeyPressAlpha(0.0f);
        }
    }

    public final Function0 isDeleteKeyHideRequested() {
        return this.isDeleteKeyHideRequested;
    }

    public final boolean isEnvLightPressActive() {
        if (!this.materialEffectsEnabled || !this.host.isEnabled()) {
            return false;
        }
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        return COUIEffectVersionUtil.isMaterialVersion() && PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getEnvLightEnabled() && shouldUseBlurDrawable();
    }

    public final boolean isPressOpticsActive() {
        return this.materialEffectsEnabled && this.host.isEnabled() && shouldUseBlurDrawable() && this.blurHolder.isReady() && PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getOpticsEnabled();
    }

    public final void logBlurBindDiagnostics(String str, String str2) {
        Drawable background = this.host.getBackground();
        String simpleName = background == null ? "null" : background instanceof BlurDrawable ? BlurDrawable.TAG : background.getClass().getSimpleName();
        PasswordDialGestureLog passwordDialGestureLog = PasswordDialGestureLog.INSTANCE;
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("result=", str2, " host=");
        sbM.append(this.host.getClass().getSimpleName());
        sbM.append(" materialVersion=");
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        sbM.append(COUIEffectVersionUtil.isMaterialVersion());
        sbM.append(" materialEffectsEnabled=");
        sbM.append(this.materialEffectsEnabled);
        sbM.append(" size=");
        sbM.append(this.host.getWidth());
        sbM.append('x');
        sbM.append(this.host.getHeight());
        sbM.append(" rootAttached=");
        View rootView = this.host.getRootView();
        sbM.append(rootView != null && rootView.isAttachedToWindow());
        sbM.append(" surfaceControl=");
        sbM.append(this.blurHolder.resolveSurfaceControl() != null);
        sbM.append(" ready=");
        sbM.append(this.blurHolder.isReady());
        sbM.append(" background=");
        sbM.append(simpleName);
        passwordDialGestureLog.logBlurBind(str, sbM.toString());
    }

    public final void onAttachedToWindow() {
        int i = 0;
        if (this.isIconKey) {
            this.envLightHelper.setReceiverAllowedByHost(false);
        }
        syncEnvLightFromMaterialState();
        View view = this.host;
        PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda0 passwordDialKeyMaterialHelper$$ExternalSyntheticLambda0 = new PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda0(i);
        passwordDialKeyMaterialHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        view.post(passwordDialKeyMaterialHelper$$ExternalSyntheticLambda0);
    }

    public final void onDetachedFromWindow() {
        cancelBindLayoutListener();
        this.envLightHelper.onDetached();
        releaseBlurDrawable();
    }

    public final void onEnlargePressScaleChanged(float f, float f2) {
        float fMax = Math.max(f, f2);
        this.lastEnlargeCollectorScale = fMax;
        this.envLightHelper.setScaleCompensation(fMax);
        if (this.pressLightCycleActive || this.pendingLightSettleCleanup) {
            applyPressLightFactor(this.pressLightAnimator.currentFactor());
        }
        tryFinishLightSettleCleanup();
    }

    public final void onEnlargePressScaleSettled() {
        this.lastEnlargeCollectorScale = 1.0f;
        this.envLightHelper.setScaleCompensation(1.0f);
        tryFinishLightSettleCleanup();
    }

    public final void onPointerUp() {
        PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator;
        this.isPressing = false;
        if (this.isIconKey && !this.deleteKeyHideVisualsActive && (passwordDialIconKeyAlphaAnimator = this.iconKeyAlphaAnimator) != null) {
            passwordDialIconKeyAlphaAnimator.animateTo(0.0f, PasswordDialIconKeyMaterialParamsHolder.INSTANCE.get().getAlphaReleaseSpring());
        }
        if (this.deleteKeyHideVisualsActive) {
            return;
        }
        PasswordDialKeyPressLightAnimator passwordDialKeyPressLightAnimator = this.pressLightAnimator;
        passwordDialKeyPressLightAnimator.getClass();
        passwordDialKeyPressLightAnimator.animateTo(0.0f, PasswordDialKeyPressLightParamsHolder.INSTANCE.get().getReleaseSpring());
    }

    public final void refreshMaterialEffects() {
        cancelBindLayoutListener();
        syncEnvLightFromMaterialState();
        if (this.keyRenderMode == 1) {
            snapPressLightOrIconAlphaIdle();
            releaseBlurDrawable();
            refreshSolidOrFallbackBackground();
            return;
        }
        clearBackground();
        if (this.materialEffectsEnabled) {
            COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
            if (COUIEffectVersionUtil.isMaterialVersion()) {
                if (shouldUseBlurDrawable()) {
                    if (!this.isPressing) {
                        snapPressLightOrIconAlphaIdle();
                    }
                    resumeWindowBlurIfNeeded();
                    tryBindBlurDrawable("refresh");
                    return;
                }
                snapPressLightOrIconAlphaIdle();
                logBlurBindDiagnostics("refresh", "blur_disabled_solid_fallback");
                releaseBlurDrawable();
                refreshSolidOrFallbackBackground();
                return;
            }
        }
        snapPressLightOrIconAlphaIdle();
        logBlurBindDiagnostics("refresh", "effects_disabled");
        releaseBlurDrawable();
        clearBackground();
    }

    public final void refreshSolidOrFallbackBackground() {
        if (this.isIconKey) {
            ensureIconSolidBackground();
            PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator = this.iconKeyAlphaAnimator;
            applyIconKeyPressAlpha(passwordDialIconKeyAlphaAnimator != null ? passwordDialIconKeyAlphaAnimator.currentFactor() : 0.0f);
            return;
        }
        this.iconSolidBackground = null;
        if (this.solidBackgroundColor == 0) {
            clearBackground();
            return;
        }
        View view = this.host;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(this.solidBackgroundColor);
        view.setBackground(gradientDrawable);
    }

    public final void releaseBlurDrawable() {
        if (this.isIconKey) {
            endDeleteKeyHideVisuals();
            PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator = this.iconKeyAlphaAnimator;
            if (passwordDialIconKeyAlphaAnimator != null) {
                passwordDialIconKeyAlphaAnimator.cancel();
            }
            this.envLightHelper.setReceiverAllowedByHost(false);
        }
        this.pressLightAnimator.cancel();
        this.blurHolder.release();
    }

    public final void restoreDeleteKeyIconVisualsForShow() {
        if (this.isIconKey) {
            endDeleteKeyHideVisuals();
            PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator = this.iconKeyAlphaAnimator;
            if (passwordDialIconKeyAlphaAnimator != null) {
                passwordDialIconKeyAlphaAnimator.snapTo(0.0f);
            }
        }
    }

    public final void resumeWindowBlurIfNeeded() {
        if (shouldUseBlurDrawable()) {
            try {
                Blur.resumeWindowBlur(this.host.getContext().getApplicationContext());
            } catch (Throwable th) {
                PasswordDialGestureLog.INSTANCE.wBlurBind("resumeWindowBlur failed host=".concat(this.host.getClass().getSimpleName()), th);
            }
        }
    }

    public final void runAfterPressVisualsSettledForHide(Function0 function0) {
        if (this.isIconKey) {
            this.deleteHideSettledCallback = function0;
            dispatchDeleteHideSettledIfReady();
            return;
        }
        View view = this.host;
        PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda1 passwordDialKeyMaterialHelper$$ExternalSyntheticLambda1 = new PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda1(1);
        passwordDialKeyMaterialHelper$$ExternalSyntheticLambda1.f$0 = function0;
        VarHandle.storeStoreFence();
        view.post(passwordDialKeyMaterialHelper$$ExternalSyntheticLambda1);
    }

    public final void setDeleteKeyHideRequested(Function0 function0) {
        this.isDeleteKeyHideRequested = function0;
    }

    public final void setLightweightIconPressFeedbackEnabled(boolean z) {
        if (this.lightweightIconPressFeedbackEnabled == z) {
            return;
        }
        this.lightweightIconPressFeedbackEnabled = z;
        refreshMaterialEffects();
    }

    public final void setMaterialEffectsEnabled(boolean z) {
        if (this.materialEffectsEnabled == z) {
            return;
        }
        this.materialEffectsEnabled = z;
        refreshMaterialEffects();
    }

    public final void setShaderBlendColor(int i) {
        this.blurHolder.setShaderBlendColor(i);
    }

    public final boolean shouldUseBlurDrawable() {
        if (!this.materialEffectsEnabled || !PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getBlurEnabled()) {
            return false;
        }
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        return COUIEffectVersionUtil.isMaterialVersion();
    }

    public final void snapPressLightOrIconAlphaIdle() {
        PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator;
        if (this.isIconKey && (passwordDialIconKeyAlphaAnimator = this.iconKeyAlphaAnimator) != null) {
            passwordDialIconKeyAlphaAnimator.snapTo(0.0f);
        }
        this.pressLightAnimator.snapTo();
    }

    public final void softReleaseResidualPressLight$coui_support_passworddial_release() {
        if (this.isPressing || !this.pressLightCycleActive) {
            return;
        }
        PasswordDialKeyPressLightAnimator passwordDialKeyPressLightAnimator = this.pressLightAnimator;
        passwordDialKeyPressLightAnimator.getClass();
        passwordDialKeyPressLightAnimator.animateTo(0.0f, PasswordDialKeyPressLightParamsHolder.INSTANCE.get().getReleaseSpring());
    }

    public final void syncEnabledState() {
        if (!this.host.isEnabled()) {
            onPointerUp();
        }
        if (this.blurHolder.isReady()) {
            this.blurHolder.updateMaterialState(this.materialEffectsEnabled);
        }
    }

    public final void syncEnvLightFromMaterialState() {
        PasswordDialKeyEnvLightHelper passwordDialKeyEnvLightHelper = this.envLightHelper;
        if (shouldUseBlurDrawable()) {
            passwordDialKeyEnvLightHelper.getClass();
            if (PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getEnvLightEnabled()) {
                passwordDialKeyEnvLightHelper.refreshReceiver();
                return;
            }
        }
        passwordDialKeyEnvLightHelper.disableEnvLight();
    }

    public final void tryBindBlurDrawable(String str) {
        ViewTreeObserver viewTreeObserver;
        if (this.blurHolder.ensureBlurDrawable(this.materialEffectsEnabled)) {
            boolean z = this.isIconKey;
            if (z) {
                PasswordDialIconKeyAlphaAnimator passwordDialIconKeyAlphaAnimator = this.iconKeyAlphaAnimator;
                applyIconKeyPressAlpha(passwordDialIconKeyAlphaAnimator != null ? passwordDialIconKeyAlphaAnimator.currentFactor() : 0.0f);
            }
            if (z || this.isPressing || this.pressLightCycleActive) {
                applyPressLightFactor(this.pressLightAnimator.currentFactor());
            }
            logBlurBindDiagnostics(str, SpeechAssistAccessProvider.MESSAGE_OK);
            cancelBindLayoutListener();
            return;
        }
        logBlurBindDiagnostics(str, "pending");
        releaseBlurDrawable();
        clearBackground();
        if (!shouldUseBlurDrawable() || this.blurHolder.isReady()) {
            cancelBindLayoutListener();
            return;
        }
        if (this.bindLayoutListener != null) {
            return;
        }
        PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda2 passwordDialKeyMaterialHelper$$ExternalSyntheticLambda2 = new PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda2();
        passwordDialKeyMaterialHelper$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.bindLayoutListener = passwordDialKeyMaterialHelper$$ExternalSyntheticLambda2;
        this.host.getViewTreeObserver().addOnGlobalLayoutListener(passwordDialKeyMaterialHelper$$ExternalSyntheticLambda2);
        View rootView = this.host.getRootView();
        if (rootView == null || (viewTreeObserver = rootView.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(passwordDialKeyMaterialHelper$$ExternalSyntheticLambda2);
    }

    public final void tryFinishLightSettleCleanup() {
        if (this.pendingLightSettleCleanup && this.pressLightAnimator.currentFactor() <= 0.02f && Math.abs(this.lastEnlargeCollectorScale - 1.0f) <= 0.02f) {
            this.pendingLightSettleCleanup = false;
            this.envLightHelper.disableSource();
            this.lastEnlargeCollectorScale = 1.0f;
            this.envLightHelper.setScaleCompensation(1.0f);
            if (this.pressLightCycleActive) {
                this.pressLightCycleActive = false;
                if (hasSiblingPressLightCycleActive()) {
                    return;
                }
                View view = this.host;
                PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda0 passwordDialKeyMaterialHelper$$ExternalSyntheticLambda0 = new PasswordDialKeyMaterialHelper$$ExternalSyntheticLambda0(1);
                passwordDialKeyMaterialHelper$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                view.postOnAnimation(passwordDialKeyMaterialHelper$$ExternalSyntheticLambda0);
            }
        }
    }

    public final boolean usesPressDrivenSolidBackground() {
        if (!this.isIconKey) {
            return false;
        }
        if (!this.materialEffectsEnabled && !this.lightweightIconPressFeedbackEnabled) {
            return false;
        }
        if (!this.lightweightIconPressFeedbackEnabled && this.keyRenderMode != 1) {
            COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
            if (!COUIEffectVersionUtil.isMaterialVersion() || shouldUseBlurDrawable()) {
                return false;
            }
        }
        return true;
    }
}
