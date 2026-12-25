package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.scrim.ScrimView$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.drawable.MaskDrawable;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScrimGlobalThemeTransitionHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ScrimGlobalThemeTransitionHelper";
    private View cloneScrimView;
    private final Context context;
    public float curTransitionProgress;
    public float curVelocity;
    public boolean isEditMode;
    public ScrimController scrimController;
    public ScrimControllerExImp scrimControllerExImp;
    private final Spring springConfig = OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, OliveLinkConnector.SEP_QS_SERVER_NAME, "三方主题蒙层过渡动画", 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
    private COUISpringAnimation springTransition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.ScrimGlobalThemeTransitionHelper$updateEditMode$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ScrimGlobalThemeTransitionHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ScrimControllerExImp scrimControllerExImp = this.this$0.scrimControllerExImp;
            if (scrimControllerExImp == null) {
                scrimControllerExImp = null;
            }
            scrimControllerExImp.updateBehindMixConfig();
            COUISpringAnimation cOUISpringAnimation = this.this$0.springTransition;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.animateToFinalPosition(1.0f);
            }
        }
    }

    public ScrimGlobalThemeTransitionHelper(Context context) {
        this.context = context;
    }

    public final void bindScrimController(ScrimController scrimController, ScrimControllerExImp scrimControllerExImp) {
        this.scrimController = scrimController;
        this.scrimControllerExImp = scrimControllerExImp;
    }

    public final void updateEditMode(boolean z) {
        Boolean boolValueOf;
        boolean z2 = this.isEditMode;
        if (z2 == z) {
            float f = this.curTransitionProgress;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateEditMode() ", "=>", ", curTransitionProgress:", z2, z);
            sbM.append(f);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("updateEditMode() ", "=>", z2, z), null, 8);
        this.isEditMode = z;
        ScrimController scrimController = this.scrimController;
        if (scrimController == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) scrimController.getScrimBehind().getParent();
        COUISpringAnimation cOUISpringAnimation = this.springTransition;
        Boolean boolValueOf2 = cOUISpringAnimation != null ? Boolean.valueOf(cOUISpringAnimation.mRunning) : null;
        View view = this.cloneScrimView;
        if (view != null) {
            boolValueOf = Boolean.valueOf(viewGroup.indexOfChild(view) != -1);
        } else {
            boolValueOf = null;
        }
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "resetTransition() springTransition is running:" + boolValueOf2 + ", has cloneScrimView:" + boolValueOf, null, 8);
        COUISpringAnimation cOUISpringAnimation2 = this.springTransition;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        View view2 = this.cloneScrimView;
        if (view2 != null) {
            viewGroup.removeView(view2);
            this.cloneScrimView = null;
        }
        ScrimControllerEx.Companion.getClass();
        boolean z3 = ScrimControllerEx.isThirdTheme;
        if (!z3) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, OplusLockIconView$$ExternalSyntheticOutline0.m("updateEditMode() isThirdTheme:", ", ignore", z3), null, 8);
            return;
        }
        if (!ScrimUtil.isBAnimLevel(false)) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isLightWeightOsLowLevel()) {
                ScrimController scrimController2 = this.scrimController;
                if (scrimController2 == null) {
                    scrimController2 = null;
                }
                ViewGroup viewGroup2 = (ViewGroup) scrimController2.getScrimBehind().getParent();
                View view3 = new View(this.context);
                ScrimController scrimController3 = this.scrimController;
                if (scrimController3 == null) {
                    scrimController3 = null;
                }
                Drawable drawable = scrimController3.getScrimBehind().getDrawable();
                AutoBlurDrawable autoBlurDrawable = drawable instanceof AutoBlurDrawable ? (AutoBlurDrawable) drawable : null;
                if (autoBlurDrawable != null) {
                    ViewBlurProxy viewBlurProxy = autoBlurDrawable.getViewBlurProxy();
                    ScrimController scrimController4 = this.scrimController;
                    if (scrimController4 == null) {
                        scrimController4 = null;
                    }
                    viewGroup2.addView(view3, viewGroup2.indexOfChild(scrimController4.getScrimBehind()));
                    BlurConfig blurConfig = viewBlurProxy.getBlurConfig();
                    ViewBlurProxy viewBlurProxy2 = new ViewBlurProxy(view3, blurConfig.copy(blurConfig.blurRadius, blurConfig.blurColor, blurConfig.leftTopCornerRadius, blurConfig.rightTopCornerRadius, blurConfig.rightBottomCornerRadius, blurConfig.leftBottomCornerRadius, blurConfig.radiusWeight, blurConfig.pathProvider, blurConfig.gradientStrokeLineParam, blurConfig.gradientStrokeCornerParam, blurConfig.innerShadowParams, blurConfig.opticsParams, blurConfig.enableStaticBlurCorner, blurConfig.enableMotionAmountWithAlphaToUser, blurConfig.enableMotionSmoothCorner, blurConfig.isFullScreen, blurConfig.platformMixConfig, blurConfig.platformBlurDrawableFullOpacity, blurConfig.scaleBlurRadiusWithAmount, blurConfig.motionBlurMixConfig, blurConfig.motionBlurRadius, blurConfig.windowBlurConfig, blurConfig.isSupportMetaBall, blurConfig.captureRegion, blurConfig.onBlurDrawableCreated), null, 28);
                    viewBlurProxy2.setBlurType(viewBlurProxy.getBlurType());
                    AutoBlurDrawable autoBlurDrawable2 = new AutoBlurDrawable(viewBlurProxy2, new MaskDrawable(viewBlurProxy2.getBlurConfig()));
                    view3.setBackground(autoBlurDrawable2);
                    this.cloneScrimView = view3;
                    autoBlurDrawable2.getViewBlurProxy().getBlurConfig().setCornerRadius(viewBlurProxy.getBlurConfig().getCornerRadius());
                    autoBlurDrawable2.getViewBlurProxy().applyBlurConfig();
                }
                if (this.springTransition == null) {
                    COUISpringAnimation cOUISpringAnimation3 = new COUISpringAnimation(new FloatValueHolder());
                    COUISpringForce cOUISpringForce = new COUISpringForce();
                    cOUISpringForce.setBounce(this.springConfig.bounce());
                    cOUISpringForce.setResponse(this.springConfig.response());
                    cOUISpringAnimation3.setMinimumVisibleChange(0.00390625f);
                    cOUISpringAnimation3.setSpring(cOUISpringForce);
                    View view4 = this.cloneScrimView;
                    AutoBlurDrawable autoBlurDrawable3 = (AutoBlurDrawable) (view4 != null ? view4.getBackground() : null);
                    ScrimController scrimController5 = this.scrimController;
                    ViewGroup viewGroup3 = (ViewGroup) (scrimController5 != null ? scrimController5 : null).getScrimBehind().getParent();
                    ScrimGlobalThemeTransitionHelper$buildTransition$1$2 scrimGlobalThemeTransitionHelper$buildTransition$1$2 = new ScrimGlobalThemeTransitionHelper$buildTransition$1$2();
                    scrimGlobalThemeTransitionHelper$buildTransition$1$2.this$0 = this;
                    scrimGlobalThemeTransitionHelper$buildTransition$1$2.$cloneDrawable = autoBlurDrawable3;
                    VarHandle.storeStoreFence();
                    cOUISpringAnimation3.addUpdateListener(scrimGlobalThemeTransitionHelper$buildTransition$1$2);
                    ScrimGlobalThemeTransitionHelper$buildTransition$1$3 scrimGlobalThemeTransitionHelper$buildTransition$1$3 = new ScrimGlobalThemeTransitionHelper$buildTransition$1$3();
                    scrimGlobalThemeTransitionHelper$buildTransition$1$3.$scrimParent = viewGroup3;
                    scrimGlobalThemeTransitionHelper$buildTransition$1$3.this$0 = this;
                    VarHandle.storeStoreFence();
                    cOUISpringAnimation3.addEndListener(scrimGlobalThemeTransitionHelper$buildTransition$1$3);
                    this.springTransition = cOUISpringAnimation3;
                }
                float f2 = this.curTransitionProgress;
                boolean z4 = f2 == 0.0f;
                COUISpringAnimation cOUISpringAnimation4 = this.springTransition;
                if (z4) {
                    if (cOUISpringAnimation4 != null) {
                    }
                    COUISpringAnimation cOUISpringAnimation5 = this.springTransition;
                    if (cOUISpringAnimation5 != null) {
                    }
                } else {
                    if (cOUISpringAnimation4 != null) {
                    }
                    COUISpringAnimation cOUISpringAnimation6 = this.springTransition;
                    if (cOUISpringAnimation6 != null) {
                    }
                }
                View view5 = this.cloneScrimView;
                if (view5 != null) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = this;
                    VarHandle.storeStoreFence();
                    view5.post(anonymousClass2);
                    return;
                }
                return;
            }
        }
        ScrimController scrimController6 = this.scrimController;
        if (scrimController6 == null) {
            scrimController6 = null;
        }
        scrimController6.getScrimBehind().getExt().setDisableUpdateColor(this.isEditMode);
        boolean z5 = this.isEditMode;
        Context context = this.context;
        int color = z5 ? context.getColor(R.color.notification_scrim_bg_mask_color_in_low_gauss_level) : context.getColor(R.color.notification_scrim_bg_mask_color);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("[updateEditMode] Tint Color=", Integer.toHexString(color), "ScrimGlobalThemeTransitionHelper-->", "SystemUi--Notification");
        }
        ScrimController scrimController7 = this.scrimController;
        ScrimView scrimBehind = (scrimController7 != null ? scrimController7 : null).getScrimBehind();
        scrimBehind.getClass();
        ScrimView$$ExternalSyntheticLambda4 scrimView$$ExternalSyntheticLambda4 = new ScrimView$$ExternalSyntheticLambda4();
        scrimView$$ExternalSyntheticLambda4.f$0 = scrimBehind;
        scrimView$$ExternalSyntheticLambda4.f$1 = color;
        scrimView$$ExternalSyntheticLambda4.f$2 = true;
        VarHandle.storeStoreFence();
        scrimBehind.executeOnExecutor(scrimView$$ExternalSyntheticLambda4);
    }
}
