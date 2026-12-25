package com.oplus.keyguard.folder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.app.animation.Interpolators;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardSecurityViewFlipper;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBouncerLocationController {
    private static final String BOUNCER_CHANGE_LEFT_BUTTON_TAG = "bouncer_change_left_tag";
    private static final String BOUNCER_CHANGE_RIGHT_BUTTON_TAG = "bouncer_change_right_tag";
    private static final String BOUNCER_POSITION_MODE_KEY = "keyguard_bouncer_position_mode";
    public static final Companion Companion = new Companion();
    private static final String DATA_BUTTON_CURRENT_LOCATION = "date_button_current_location";
    private static final String DATA_BUTTON_NEW_LOCATION = "date_button_new_location";
    private static final String DATA_BUTTON_TYPE = "date_button_type";
    private static final String TAG = "OplusBouncerLocationController";
    public int bouncerLocationMode;
    public int bouncerState;
    private ViewPropertyAnimator buttonLeftAlphaAnimator;
    private ViewPropertyAnimator buttonRightAlphaAnimator;
    private final View.OnClickListener clickListener;
    public float folderKeyguardBouncerWidth;
    public boolean isBouncerShow;
    private KeyguardSecurityContainer keyguardSecurityContainer;
    private ScaleAnimation leftDownScaleAnimation;
    private ScaleAnimation leftUpScaleAnimation;
    private final Context mContext;
    private PowerManager powerManager;
    private ScaleAnimation rightDownScaleAnimation;
    private ScaleAnimation rightUpScaleAnimation;
    private ViewPropertyAnimator runningBouncerXAnimator;
    private final View.OnTouchListener touchListener;
    private final OplusBouncerLocationController$updateMonitorCallback$1 updateMonitorCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusBouncerLocationController(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.mContext = context;
        OplusBouncerLocationController$updateMonitorCallback$1 oplusBouncerLocationController$updateMonitorCallback$1 = new OplusBouncerLocationController$updateMonitorCallback$1();
        oplusBouncerLocationController$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = oplusBouncerLocationController$updateMonitorCallback$1;
        this.bouncerLocationMode = getBouncerLocationMode();
        this.powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        keyguardUpdateMonitor.registerCallback(oplusBouncerLocationController$updateMonitorCallback$1);
        OplusBouncerLocationController$clickListener$1 oplusBouncerLocationController$clickListener$1 = new OplusBouncerLocationController$clickListener$1();
        oplusBouncerLocationController$clickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.clickListener = oplusBouncerLocationController$clickListener$1;
        OplusBouncerLocationController$touchListener$1 oplusBouncerLocationController$touchListener$1 = new OplusBouncerLocationController$touchListener$1();
        oplusBouncerLocationController$touchListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.touchListener = oplusBouncerLocationController$touchListener$1;
    }

    public static final void access$doActionDown(OplusBouncerLocationController oplusBouncerLocationController, View view) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusBouncerLocationController-->".concat("doActionDown view:" + view + ",tag:" + (view != null ? view.getTag() : null)));
        }
        Object tag = view != null ? view.getTag() : null;
        if (Intrinsics.areEqual(tag, BOUNCER_CHANGE_LEFT_BUTTON_TAG)) {
            ScaleAnimation scaleAnimation = oplusBouncerLocationController.leftDownScaleAnimation;
            if (scaleAnimation != null) {
                scaleAnimation.cancel();
            }
            ScaleAnimation scaleAnimation2 = oplusBouncerLocationController.leftUpScaleAnimation;
            if (scaleAnimation2 != null) {
                scaleAnimation2.cancel();
            }
            ScaleAnimation scaleAnimationGeneratePressAnimation = PressFeedbackHelper.INSTANCE.generatePressAnimation(view);
            oplusBouncerLocationController.leftDownScaleAnimation = scaleAnimationGeneratePressAnimation;
            view.startAnimation(scaleAnimationGeneratePressAnimation);
            return;
        }
        if (Intrinsics.areEqual(tag, BOUNCER_CHANGE_RIGHT_BUTTON_TAG)) {
            ScaleAnimation scaleAnimation3 = oplusBouncerLocationController.rightDownScaleAnimation;
            if (scaleAnimation3 != null) {
                scaleAnimation3.cancel();
            }
            ScaleAnimation scaleAnimation4 = oplusBouncerLocationController.rightUpScaleAnimation;
            if (scaleAnimation4 != null) {
                scaleAnimation4.cancel();
            }
            ScaleAnimation scaleAnimationGeneratePressAnimation2 = PressFeedbackHelper.INSTANCE.generatePressAnimation(view);
            oplusBouncerLocationController.rightDownScaleAnimation = scaleAnimationGeneratePressAnimation2;
            view.startAnimation(scaleAnimationGeneratePressAnimation2);
        }
    }

    public static final void access$doActionUpOrCancel(OplusBouncerLocationController oplusBouncerLocationController, View view) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusBouncerLocationController-->".concat("doActionUpOrCancel view:" + view + ",tag:" + (view != null ? view.getTag() : null)));
        }
        Object tag = view != null ? view.getTag() : null;
        if (Intrinsics.areEqual(tag, BOUNCER_CHANGE_LEFT_BUTTON_TAG)) {
            ScaleAnimation scaleAnimation = oplusBouncerLocationController.leftDownScaleAnimation;
            if (scaleAnimation != null) {
                scaleAnimation.cancel();
            }
            ScaleAnimation scaleAnimation2 = oplusBouncerLocationController.leftUpScaleAnimation;
            if (scaleAnimation2 != null) {
                scaleAnimation2.cancel();
            }
            ScaleAnimation scaleAnimationGenerateResumeAnimation = PressFeedbackHelper.INSTANCE.generateResumeAnimation(view, view.getScaleX());
            oplusBouncerLocationController.leftUpScaleAnimation = scaleAnimationGenerateResumeAnimation;
            view.startAnimation(scaleAnimationGenerateResumeAnimation);
            return;
        }
        if (Intrinsics.areEqual(tag, BOUNCER_CHANGE_RIGHT_BUTTON_TAG)) {
            ScaleAnimation scaleAnimation3 = oplusBouncerLocationController.rightDownScaleAnimation;
            if (scaleAnimation3 != null) {
                scaleAnimation3.cancel();
            }
            ScaleAnimation scaleAnimation4 = oplusBouncerLocationController.rightUpScaleAnimation;
            if (scaleAnimation4 != null) {
                scaleAnimation4.cancel();
            }
            ScaleAnimation scaleAnimationGenerateResumeAnimation2 = PressFeedbackHelper.INSTANCE.generateResumeAnimation(view, view.getScaleX());
            oplusBouncerLocationController.rightUpScaleAnimation = scaleAnimationGenerateResumeAnimation2;
            view.startAnimation(scaleAnimationGenerateResumeAnimation2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getBouncerLocationMode() {
        return Settings.System.getIntForUser(this.mContext.getContentResolver(), BOUNCER_POSITION_MODE_KEY, 0, -2);
    }

    private final float getBouncerTranslationX() {
        if (!isDisableChangeLocation()) {
            int stableDisplayWidth = ScreenResolutionHelper.Companion.getInstance(this.mContext).getStableDisplayWidth();
            int i = this.bouncerLocationMode;
            if (i == -1) {
                return (-(stableDisplayWidth - this.folderKeyguardBouncerWidth)) / 2.0f;
            }
            if (i != 0 && i == 1) {
                return (stableDisplayWidth - this.folderKeyguardBouncerWidth) / 2.0f;
            }
        }
        return 0.0f;
    }

    private final KeyguardSecurityViewFlipper getKeyguardSecurityViewFlipper() {
        KeyguardSecurityContainer keyguardSecurityContainer = this.keyguardSecurityContainer;
        if (keyguardSecurityContainer != null) {
            return (KeyguardSecurityViewFlipper) keyguardSecurityContainer.findViewById(R.id.view_flipper);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBouncerPositionMode(String str) {
        String str2;
        int i;
        if (Intrinsics.areEqual(str, BOUNCER_CHANGE_LEFT_BUTTON_TAG)) {
            this.bouncerLocationMode--;
        } else if (Intrinsics.areEqual(str, BOUNCER_CHANGE_RIGHT_BUTTON_TAG)) {
            this.bouncerLocationMode++;
        }
        int i2 = this.bouncerLocationMode;
        if (-1 >= i2) {
            i2 = -1;
        }
        int i3 = i2 <= 1 ? i2 : 1;
        this.bouncerLocationMode = i3;
        HashMap map = new HashMap();
        if (Intrinsics.areEqual(str, BOUNCER_CHANGE_LEFT_BUTTON_TAG)) {
            i = i3 + 1;
            str2 = "left";
        } else if (Intrinsics.areEqual(str, BOUNCER_CHANGE_RIGHT_BUTTON_TAG)) {
            i = i3 - 1;
            str2 = "right";
        } else {
            str2 = "NONE";
            i = 0;
        }
        map.put(DATA_BUTTON_TYPE, str2);
        map.put(DATA_BUTTON_CURRENT_LOCATION, String.valueOf(i));
        map.put(DATA_BUTTON_NEW_LOCATION, String.valueOf(i3));
        KeyguardStatistic.sendEventData(this.mContext, "click_change_bouncer_location_button", map);
        Settings.System.putIntForUser(this.mContext.getContentResolver(), BOUNCER_POSITION_MODE_KEY, this.bouncerLocationMode, -2);
    }

    public final ViewPropertyAnimator getButtonAlphaAnimator(View view, String str) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator interpolator2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha3;
        ViewPropertyAnimator interpolator3;
        ViewPropertyAnimator viewPropertyAnimatorAlpha4;
        ViewPropertyAnimator interpolator4;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorAlpha5;
        ViewPropertyAnimator interpolator5;
        ViewPropertyAnimator viewPropertyAnimatorAlpha6;
        ViewPropertyAnimator interpolator6;
        ViewPropertyAnimator viewPropertyAnimatorAlpha7;
        ViewPropertyAnimator interpolator7;
        if (view == null) {
            return null;
        }
        if (isDisableChangeLocation()) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate4 = view.animate();
            if (viewPropertyAnimatorAnimate4 == null || (viewPropertyAnimatorAlpha7 = viewPropertyAnimatorAnimate4.alpha(0.0f)) == null || (interpolator7 = viewPropertyAnimatorAlpha7.setInterpolator(Interpolators.TOUCH_RESPONSE)) == null) {
                return null;
            }
            return interpolator7.setDuration(0L);
        }
        int i = this.bouncerLocationMode;
        if (i == -1) {
            if (str.equals(BOUNCER_CHANGE_LEFT_BUTTON_TAG)) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate5 = view.animate();
                if (viewPropertyAnimatorAnimate5 == null || (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate5.alpha(0.0f)) == null || (interpolator2 = viewPropertyAnimatorAlpha2.setInterpolator(Interpolators.TOUCH_RESPONSE)) == null) {
                    return null;
                }
                return interpolator2.setDuration(150L);
            }
            if (!str.equals(BOUNCER_CHANGE_RIGHT_BUTTON_TAG) || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (interpolator = viewPropertyAnimatorAlpha.setInterpolator(Interpolators.TOUCH_RESPONSE)) == null) {
                return null;
            }
            return interpolator.setDuration(150L);
        }
        if (i == 0) {
            if (str.equals(BOUNCER_CHANGE_LEFT_BUTTON_TAG)) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate6 = view.animate();
                if (viewPropertyAnimatorAnimate6 == null || (viewPropertyAnimatorAlpha4 = viewPropertyAnimatorAnimate6.alpha(1.0f)) == null || (interpolator4 = viewPropertyAnimatorAlpha4.setInterpolator(Interpolators.TOUCH_RESPONSE)) == null) {
                    return null;
                }
                return interpolator4.setDuration(150L);
            }
            if (!str.equals(BOUNCER_CHANGE_RIGHT_BUTTON_TAG) || (viewPropertyAnimatorAnimate2 = view.animate()) == null || (viewPropertyAnimatorAlpha3 = viewPropertyAnimatorAnimate2.alpha(1.0f)) == null || (interpolator3 = viewPropertyAnimatorAlpha3.setInterpolator(Interpolators.TOUCH_RESPONSE)) == null) {
                return null;
            }
            return interpolator3.setDuration(150L);
        }
        if (i != 1) {
            return null;
        }
        if (str.equals(BOUNCER_CHANGE_LEFT_BUTTON_TAG)) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate7 = view.animate();
            if (viewPropertyAnimatorAnimate7 == null || (viewPropertyAnimatorAlpha6 = viewPropertyAnimatorAnimate7.alpha(1.0f)) == null || (interpolator6 = viewPropertyAnimatorAlpha6.setInterpolator(Interpolators.TOUCH_RESPONSE)) == null) {
                return null;
            }
            return interpolator6.setDuration(150L);
        }
        if (!str.equals(BOUNCER_CHANGE_RIGHT_BUTTON_TAG) || (viewPropertyAnimatorAnimate3 = view.animate()) == null || (viewPropertyAnimatorAlpha5 = viewPropertyAnimatorAnimate3.alpha(0.0f)) == null || (interpolator5 = viewPropertyAnimatorAlpha5.setInterpolator(Interpolators.TOUCH_RESPONSE)) == null) {
            return null;
        }
        return interpolator5.setDuration(150L);
    }

    public final boolean isDisableChangeLocation() {
        return DeviceStateController.getInstance().getState() == 0 || (this.bouncerState & 3) != 0;
    }

    public final void updateBouncerPosition(boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        if (this.keyguardSecurityContainer == null) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.runningBouncerXAnimator;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX = null;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            this.runningBouncerXAnimator = null;
        }
        if (!z) {
            KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = getKeyguardSecurityViewFlipper();
            if (keyguardSecurityViewFlipper != null) {
                keyguardSecurityViewFlipper.setTranslationX(getBouncerTranslationX());
                return;
            }
            return;
        }
        float bouncerTranslationX = getBouncerTranslationX();
        KeyguardSecurityViewFlipper keyguardSecurityViewFlipper2 = getKeyguardSecurityViewFlipper();
        if (Intrinsics.areEqual(keyguardSecurityViewFlipper2 != null ? Float.valueOf(keyguardSecurityViewFlipper2.getTranslationX()) : null, bouncerTranslationX)) {
            return;
        }
        KeyguardSecurityViewFlipper keyguardSecurityViewFlipper3 = getKeyguardSecurityViewFlipper();
        if (keyguardSecurityViewFlipper3 != null && (viewPropertyAnimatorAnimate = keyguardSecurityViewFlipper3.animate()) != null) {
            viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(bouncerTranslationX);
        }
        this.runningBouncerXAnimator = viewPropertyAnimatorTranslationX;
        if (viewPropertyAnimatorTranslationX != null) {
            viewPropertyAnimatorTranslationX.setInterpolator(Interpolators.TOUCH_RESPONSE);
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.runningBouncerXAnimator;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.setListener(new AnimatorListenerAdapter() { // from class: com.oplus.keyguard.folder.OplusBouncerLocationController.updateBouncerPosition.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    OplusBouncerLocationController.this.runningBouncerXAnimator = null;
                }
            });
        }
        ViewPropertyAnimator viewPropertyAnimator3 = this.runningBouncerXAnimator;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.setDuration(300L);
        }
        ViewPropertyAnimator viewPropertyAnimator4 = this.runningBouncerXAnimator;
        if (viewPropertyAnimator4 != null) {
            viewPropertyAnimator4.start();
        }
    }

    public final void updateButtonAlpha() {
        KeyguardSecurityContainer keyguardSecurityContainer = this.keyguardSecurityContainer;
        if (keyguardSecurityContainer == null) {
            return;
        }
        final View viewFindViewById = keyguardSecurityContainer.findViewById(R.id.bouncer_change_left);
        KeyguardSecurityContainer keyguardSecurityContainer2 = this.keyguardSecurityContainer;
        final View viewFindViewById2 = keyguardSecurityContainer2 != null ? keyguardSecurityContainer2.findViewById(R.id.bouncer_change_right) : null;
        ViewPropertyAnimator viewPropertyAnimator = this.buttonLeftAlphaAnimator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            this.buttonLeftAlphaAnimator = null;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.buttonRightAlphaAnimator;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            this.buttonRightAlphaAnimator = null;
        }
        final int i = 0;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        final int i2 = 1;
        if (viewFindViewById != null) {
            viewFindViewById.setClickable(true);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setClickable(true);
        }
        this.buttonLeftAlphaAnimator = getButtonAlphaAnimator(viewFindViewById, BOUNCER_CHANGE_LEFT_BUTTON_TAG);
        this.buttonRightAlphaAnimator = getButtonAlphaAnimator(viewFindViewById2, BOUNCER_CHANGE_RIGHT_BUTTON_TAG);
        ViewPropertyAnimator viewPropertyAnimator3 = this.buttonLeftAlphaAnimator;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.setListener(new AnimatorListenerAdapter() { // from class: com.oplus.keyguard.folder.OplusBouncerLocationController.updateButtonAlpha.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i) {
                        case 0:
                            View view = viewFindViewById;
                            if (Intrinsics.areEqual(view != null ? Float.valueOf(view.getAlpha()) : null, 0.0f)) {
                                viewFindViewById.setVisibility(8);
                                viewFindViewById.setClickable(false);
                            }
                            this.buttonLeftAlphaAnimator = null;
                            break;
                        default:
                            View view2 = viewFindViewById;
                            if (Intrinsics.areEqual(view2 != null ? Float.valueOf(view2.getAlpha()) : null, 0.0f)) {
                                viewFindViewById.setVisibility(8);
                                viewFindViewById.setClickable(false);
                            }
                            this.buttonRightAlphaAnimator = null;
                            break;
                    }
                }
            });
        }
        ViewPropertyAnimator viewPropertyAnimator4 = this.buttonRightAlphaAnimator;
        if (viewPropertyAnimator4 != null) {
            viewPropertyAnimator4.setListener(new AnimatorListenerAdapter() { // from class: com.oplus.keyguard.folder.OplusBouncerLocationController.updateButtonAlpha.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i2) {
                        case 0:
                            View view = viewFindViewById2;
                            if (Intrinsics.areEqual(view != null ? Float.valueOf(view.getAlpha()) : null, 0.0f)) {
                                viewFindViewById2.setVisibility(8);
                                viewFindViewById2.setClickable(false);
                            }
                            this.buttonLeftAlphaAnimator = null;
                            break;
                        default:
                            View view2 = viewFindViewById2;
                            if (Intrinsics.areEqual(view2 != null ? Float.valueOf(view2.getAlpha()) : null, 0.0f)) {
                                viewFindViewById2.setVisibility(8);
                                viewFindViewById2.setClickable(false);
                            }
                            this.buttonRightAlphaAnimator = null;
                            break;
                    }
                }
            });
        }
        ViewPropertyAnimator viewPropertyAnimator5 = this.buttonLeftAlphaAnimator;
        if (viewPropertyAnimator5 != null) {
            viewPropertyAnimator5.start();
        }
        ViewPropertyAnimator viewPropertyAnimator6 = this.buttonRightAlphaAnimator;
        if (viewPropertyAnimator6 != null) {
            viewPropertyAnimator6.start();
        }
    }

    public final void updateFlipperViewWidth() {
        KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = getKeyguardSecurityViewFlipper();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) (keyguardSecurityViewFlipper != null ? keyguardSecurityViewFlipper.getLayoutParams() : null);
        if (isDisableChangeLocation()) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) this.mContext.getResources().getDimension(R.dimen.folder_bouncer_width);
        }
        KeyguardSecurityViewFlipper keyguardSecurityViewFlipper2 = getKeyguardSecurityViewFlipper();
        if (keyguardSecurityViewFlipper2 != null) {
            keyguardSecurityViewFlipper2.setLayoutParams(layoutParams);
        }
    }

    public final void updateSecurityContainerViewAndClick(KeyguardSecurityContainer keyguardSecurityContainer) {
        this.keyguardSecurityContainer = keyguardSecurityContainer;
        this.folderKeyguardBouncerWidth = this.mContext.getResources().getDimension(R.dimen.folder_bouncer_width);
        ImageView imageView = (ImageView) keyguardSecurityContainer.findViewById(R.id.bouncer_change_left);
        ImageView imageView2 = (ImageView) keyguardSecurityContainer.findViewById(R.id.bouncer_change_right);
        if (imageView != null) {
            imageView.setOnClickListener(this.clickListener);
        }
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.clickListener);
        }
        if (imageView != null) {
            imageView.setOnTouchListener(this.touchListener);
        }
        if (imageView2 != null) {
            imageView2.setOnTouchListener(this.touchListener);
        }
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().isWallpaperBrightColor()) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.folder_bouncer_change_left_dark);
            }
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.folder_bouncer_change_right_dark);
            }
        } else {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.folder_bouncer_change_left);
            }
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.folder_bouncer_change_right);
            }
        }
        updateFlipperViewWidth();
        updateBouncerPosition(false);
        updateButtonAlpha();
    }
}
