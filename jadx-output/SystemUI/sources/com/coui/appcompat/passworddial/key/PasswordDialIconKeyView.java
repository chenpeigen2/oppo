package com.coui.appcompat.passworddial.key;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.coui.appcompat.passworddial.material.PasswordDialKeyMaterialHelper;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialIconKeyView extends ImageView {
    private Function1 chainRevealPressPrepare;
    public final boolean isLinearMotorVersion;
    private final PasswordDialKeyMaterialHelper materialHelper;
    private final PasswordDialKeyTouchDeformHelper touchDeformHelper;

    public PasswordDialIconKeyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        PasswordDialKeyMaterialHelper passwordDialKeyMaterialHelper = new PasswordDialKeyMaterialHelper(this);
        this.materialHelper = passwordDialKeyMaterialHelper;
        this.touchDeformHelper = new PasswordDialKeyTouchDeformHelper(this);
        this.isLinearMotorVersion = VibrateUtils.isLinearMotorVersion();
        passwordDialKeyMaterialHelper.init();
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
    }

    public final void applyChainRevealLight$coui_support_passworddial_release(float f, float f2) {
        this.materialHelper.applyChainRevealLight(f, f2, isTouchMotionAffectingLayout$coui_support_passworddial_release());
    }

    public final void applyDialMaterialStyle$coui_support_passworddial_release(int i, int i2) {
        PasswordDialKeyMaterialHelper passwordDialKeyMaterialHelper = this.materialHelper;
        passwordDialKeyMaterialHelper.keyRenderMode = i;
        passwordDialKeyMaterialHelper.solidBackgroundColor = i2;
        passwordDialKeyMaterialHelper.refreshMaterialEffects();
    }

    public final void beginDeleteKeyHideVisuals$coui_support_passworddial_release() {
        this.materialHelper.beginDeleteKeyHideVisuals();
    }

    public final void cancelArmHideOnNextRelease$coui_support_passworddial_release() {
        this.materialHelper.getClass();
    }

    public final void cancelDeleteHideSettledWait$coui_support_passworddial_release() {
        this.materialHelper.cancelDeleteHideSettledWait();
    }

    public final void cancelTouchScaleSettledWait$coui_support_passworddial_release() {
        this.touchDeformHelper.cancelTouchScaleSettledWait();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (isClickable() && getVisibility() == 0) {
            if (motionEvent.getActionMasked() == 0) {
                Function1 function1 = this.chainRevealPressPrepare;
                if (function1 != null) {
                    function1.invoke(this);
                }
                if (isHapticFeedbackEnabled()) {
                    if (this.isLinearMotorVersion) {
                        performHapticFeedback(302);
                    } else {
                        performHapticFeedback(HierarchySnapshot.CHANGED_INSETS);
                    }
                }
            }
            this.materialHelper.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void finalizeDeleteKeyHiddenVisuals$coui_support_passworddial_release() {
        this.materialHelper.finalizeDeleteKeyHiddenVisuals();
    }

    public final void forceReleaseTouchForHide$coui_support_passworddial_release() {
        this.touchDeformHelper.forceReleaseForHide();
    }

    public final Function1 getChainRevealPressPrepare$coui_support_passworddial_release() {
        return this.chainRevealPressPrepare;
    }

    public final Function0 isDeleteKeyHideRequested$coui_support_passworddial_release() {
        return this.materialHelper.isDeleteKeyHideRequested();
    }

    public final boolean isPressInteractionActive$coui_support_passworddial_release() {
        return this.materialHelper.isPressing;
    }

    public final boolean isPressLightCycleActive$coui_support_passworddial_release() {
        return this.materialHelper.pressLightCycleActive;
    }

    public final boolean isTouchInteractionActive$coui_support_passworddial_release() {
        return this.touchDeformHelper.pointerDown;
    }

    public final boolean isTouchMotionAffectingLayout$coui_support_passworddial_release() {
        if (this.touchDeformHelper.isTouchMotionAffectingLayout()) {
            return true;
        }
        PasswordDialKeyMaterialHelper passwordDialKeyMaterialHelper = this.materialHelper;
        return passwordDialKeyMaterialHelper.isPressing || passwordDialKeyMaterialHelper.pressLightCycleActive;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.materialHelper.onAttachedToWindow();
        this.touchDeformHelper.setOnPressScaleChanged(new Function2() { // from class: com.coui.appcompat.passworddial.key.PasswordDialIconKeyView.onAttachedToWindow.1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PasswordDialIconKeyView.this.materialHelper.onEnlargePressScaleChanged(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                return Unit.INSTANCE;
            }
        });
        this.touchDeformHelper.setOnPressScaleSettled(new Function0() { // from class: com.coui.appcompat.passworddial.key.PasswordDialIconKeyView.onAttachedToWindow.2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PasswordDialIconKeyView.this.materialHelper.onEnlargePressScaleSettled();
                return Unit.INSTANCE;
            }
        });
        this.touchDeformHelper.onAttachedToWindow();
    }

    public final void onChainTranslationChanged$coui_support_passworddial_release(float f) {
        this.touchDeformHelper.onChainTranslationChanged(f);
    }

    public final void onChainTranslationXChanged$coui_support_passworddial_release(float f) {
        this.touchDeformHelper.onChainTranslationXChanged(f);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        this.touchDeformHelper.setOnPressScaleChanged(null);
        this.touchDeformHelper.setOnPressScaleSettled(null);
        this.materialHelper.onDetachedFromWindow();
        this.touchDeformHelper.release();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PasswordDialKeyPivot.INSTANCE.applyCenterPivot(this);
        PasswordDialKeyMaterialHelper passwordDialKeyMaterialHelper = this.materialHelper;
        passwordDialKeyMaterialHelper.getClass();
        if (i > 0 && i2 > 0) {
            passwordDialKeyMaterialHelper.syncEnvLightFromMaterialState();
            if (passwordDialKeyMaterialHelper.shouldUseBlurDrawable()) {
                passwordDialKeyMaterialHelper.tryBindBlurDrawable("onSizeChanged");
            }
        }
        this.touchDeformHelper.onSizeChanged(i, i2);
    }

    public final void releaseTouchForPanelGesture$coui_support_passworddial_release() {
        this.touchDeformHelper.releaseForPanelGestureTakeover();
    }

    public final void restoreDeleteKeyIconVisualsForShow$coui_support_passworddial_release() {
        this.materialHelper.restoreDeleteKeyIconVisualsForShow();
    }

    public final void runAfterPressVisualsSettledForHide$coui_support_passworddial_release(Function0 function0) {
        this.materialHelper.runAfterPressVisualsSettledForHide(function0);
    }

    public final void runAfterTouchScaleSettled$coui_support_passworddial_release(Function0 function0) {
        this.touchDeformHelper.runAfterTouchScaleSettled(function0);
    }

    public final void setChainRevealPressPrepare$coui_support_passworddial_release(Function1 function1) {
        this.chainRevealPressPrepare = function1;
    }

    public final void setDeleteKeyHideRequested$coui_support_passworddial_release(Function0 function0) {
        this.materialHelper.setDeleteKeyHideRequested(function0);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.materialHelper.syncEnabledState();
    }

    public final void setLightweightPressFeedbackEnabled$coui_support_passworddial_release(boolean z) {
        this.materialHelper.setLightweightIconPressFeedbackEnabled(z);
    }

    public final void setMaterialEffectsEnabled(boolean z) {
        this.materialHelper.setMaterialEffectsEnabled(z);
    }

    public final void setOnTouchMotionLayoutReleasedListener$coui_support_passworddial_release(Function0 function0) {
        this.touchDeformHelper.setOnTouchMotionLayoutReleased(function0);
    }

    public final void setPressScaleOnly$coui_support_passworddial_release(boolean z) {
        this.touchDeformHelper.setPressScaleOnly(z);
    }

    public final void setShaderBlendColor$coui_support_passworddial_release(int i) {
        this.materialHelper.setShaderBlendColor(i);
    }

    public final void setTouchDeformEnabled(boolean z) {
        this.touchDeformHelper.setTouchDeformEnabled(z);
    }

    public final void softReleaseResidualPressLight$coui_support_passworddial_release() {
        this.materialHelper.softReleaseResidualPressLight$coui_support_passworddial_release();
    }

    public PasswordDialIconKeyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ PasswordDialIconKeyView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public PasswordDialIconKeyView(Context context) {
        this(context, null, 0, 6, null);
    }
}
