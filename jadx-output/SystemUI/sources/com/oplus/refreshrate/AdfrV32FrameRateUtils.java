package com.oplus.refreshrate;

import android.annotation.NonNull;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.oplus.dynamicframerate.AnimationVelocityCalculator;
import com.oplus.dynamicframerate.DynamicFrameRateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AdfrV32FrameRateUtils {
    public static final String KEY_ANIMATION_TYPE = "animation_type";
    public static final String REFRESH_RATE_RECT = "refresh_rate_rect";
    private static final String TAG = "AdfrV32FrameRateUtils";
    public static final int TYPE_FOLD_CHANGE_ANIMATION = 20111;
    public static final int TYPE_ROTATION_ANIMATION = 20104;
    public static final int TYPE_TRANSITION_ANIMATION = 20101;
    private static final SurfaceControl.Transaction FRAME_RATE_TRANSACTION = new SurfaceControl.Transaction();
    public static boolean DEBUG = false;

    public static void animationVelocityCalculatorIfNeed(Bundle bundle, Transformation transformation, AnimationVelocityCalculator animationVelocityCalculator) {
        if (bundle == null || DynamicFrameRateManager.getDynamicFrameRateType() != 2) {
            return;
        }
        String string = bundle.getString(REFRESH_RATE_RECT);
        if (string == null || animationVelocityCalculator == null) {
            Log.d(TAG, "animationVelocityCalculator: " + animationVelocityCalculator + "bounds: " + string);
            return;
        }
        Rect rectUnflattenFromString = Rect.unflattenFromString(string);
        animationVelocityCalculator.calculator(rectUnflattenFromString, transformation);
        if (DEBUG) {
            Log.d(TAG, "animationVelocityCalculator calculator rect: " + rectUnflattenFromString + "tmpTransformation: " + transformation);
        }
    }

    public static AnimationVelocityCalculator getAnimationVelocityCalculator(@NonNull Animation animation, @NonNull SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Bundle bundle) {
        if (DynamicFrameRateManager.getDynamicFrameRateType() != 2 || bundle == null || !bundle.containsKey(KEY_ANIMATION_TYPE)) {
            return null;
        }
        int i = bundle.getInt(KEY_ANIMATION_TYPE);
        boolean zIsTypeEnable = DynamicFrameRateManager.isTypeEnable(i);
        StringBuilder sb = new StringBuilder("getAnimationVelocityCalculator, leash=");
        sb.append(surfaceControl);
        sb.append(", transaction=");
        sb.append(FRAME_RATE_TRANSACTION);
        sb.append(", typeId=");
        sb.append(i);
        sb.append(", typeEnable=");
        ChildHelper$$ExternalSyntheticOutline0.m(TAG, sb, zIsTypeEnable);
        if (!zIsTypeEnable) {
            return null;
        }
        AnimationVelocityCalculator animationVelocityCalculator = new AnimationVelocityCalculator(animation);
        setAnimationVelocityChangeListener(surfaceControl, transaction, animationVelocityCalculator);
        return animationVelocityCalculator;
    }

    private static void removeAnimationVelocityChangeListener(AnimationVelocityCalculator animationVelocityCalculator) {
        if (animationVelocityCalculator != null) {
            Log.d(TAG, "removeAnimationVelocityChangeListener");
            animationVelocityCalculator.setOnVelocityChangeListener((AnimationVelocityCalculator.OnVelocityChangeListener) null);
        }
    }

    private static void setAnimationVelocityChangeListener(@NonNull final SurfaceControl surfaceControl, final SurfaceControl.Transaction transaction, AnimationVelocityCalculator animationVelocityCalculator) {
        Log.d(TAG, "setAnimationVelocityChangeListener dynamic frame rate type high precision.");
        animationVelocityCalculator.setOnVelocityChangeListener(new AnimationVelocityCalculator.OnVelocityChangeListener() { // from class: com.oplus.refreshrate.AdfrV32FrameRateUtils.1
            public void onVelocityChange(float f) {
                int suggestFrameRate = DynamicFrameRateManager.getSuggestFrameRate(f, 2);
                if (AdfrV32FrameRateUtils.DEBUG) {
                    Log.d(AdfrV32FrameRateUtils.TAG, "onVelocityChange suggestFrameRate:" + suggestFrameRate + "Velocity" + f);
                }
                DynamicFrameRateManager.setFrameRate(surfaceControl, transaction, suggestFrameRate, (com.oplus.wrapper.os.Bundle) null);
            }
        });
    }

    public static void setFrameRateEnd(@NonNull SurfaceControl surfaceControl, AnimationVelocityCalculator animationVelocityCalculator, Bundle bundle) {
        int dynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
        if ((dynamicFrameRateType == 1 || dynamicFrameRateType == 2) && bundle != null && bundle.containsKey(KEY_ANIMATION_TYPE)) {
            int i = bundle.getInt(KEY_ANIMATION_TYPE);
            boolean zIsTypeEnable = DynamicFrameRateManager.isTypeEnable(i);
            StringBuilder sb = new StringBuilder("set frameRate in trantion end, leash=");
            sb.append(surfaceControl);
            sb.append(", transaction=");
            SurfaceControl.Transaction transaction = FRAME_RATE_TRANSACTION;
            sb.append(transaction);
            sb.append(", precisionType=");
            sb.append(dynamicFrameRateType);
            sb.append(", typeId=");
            sb.append(i);
            sb.append(", typeEnable=");
            sb.append(zIsTypeEnable);
            Log.d(TAG, sb.toString());
            if (!zIsTypeEnable) {
                return;
            }
            DynamicFrameRateManager.setFrameRate(surfaceControl, transaction, i, -2, (Bundle) null);
            transaction.apply();
        }
        removeAnimationVelocityChangeListener(animationVelocityCalculator);
    }

    public static void setRateLowPrecisionIfNeed(@NonNull SurfaceControl surfaceControl, Bundle bundle) {
        if (DynamicFrameRateManager.getDynamicFrameRateType() == 1 && bundle != null && bundle.containsKey(KEY_ANIMATION_TYPE)) {
            int i = bundle.getInt(KEY_ANIMATION_TYPE);
            boolean zIsTypeEnable = DynamicFrameRateManager.isTypeEnable(i);
            StringBuilder sb = new StringBuilder("set frameRate in trantion start, leash=");
            sb.append(surfaceControl);
            sb.append(", transaction=");
            SurfaceControl.Transaction transaction = FRAME_RATE_TRANSACTION;
            sb.append(transaction);
            sb.append(", typeId=");
            sb.append(i);
            sb.append(", typeEnable=");
            ChildHelper$$ExternalSyntheticOutline0.m(TAG, sb, zIsTypeEnable);
            if (zIsTypeEnable) {
                DynamicFrameRateManager.setFrameRate(surfaceControl, transaction, i, -1, (Bundle) null);
                transaction.apply();
            }
        }
    }
}
