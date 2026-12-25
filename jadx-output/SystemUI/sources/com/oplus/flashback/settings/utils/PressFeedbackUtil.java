package com.oplus.flashback.settings.utils;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.core.graphics.ColorUtils;
import com.oplus.flashback.settings.utils.FlashBackJumpPreference;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PressFeedbackUtil {
    public static final PathInterpolator PRESS_FEEDBACK_INTERPOLATOR = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.settings.utils.PressFeedbackUtil$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ View val$target;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = valueAnimator.getAnimatedValue("brightness") != null ? ((Float) valueAnimator.getAnimatedValue("brightness")).floatValue() : 1.0f;
            float fFloatValue2 = valueAnimator.getAnimatedValue(MultiAnimViewDelegate.PROPERTY_SCALE_X) != null ? ((Float) valueAnimator.getAnimatedValue(MultiAnimViewDelegate.PROPERTY_SCALE_X)).floatValue() : 1.0f;
            float fFloatValue3 = valueAnimator.getAnimatedValue(MultiAnimViewDelegate.PROPERTY_SCALE_Y) != null ? ((Float) valueAnimator.getAnimatedValue(MultiAnimViewDelegate.PROPERTY_SCALE_Y)).floatValue() : 1.0f;
            this.val$target.setScaleX(fFloatValue2);
            this.val$target.setScaleY(fFloatValue3);
            ColorStateList backgroundTintList = this.val$target.getBackgroundTintList();
            if (backgroundTintList != null) {
                int defaultColor = backgroundTintList.getDefaultColor();
                Drawable background = this.val$target.getBackground();
                float[] fArr = new float[3];
                ColorUtils.colorToHSL(defaultColor, fArr);
                fArr[2] = fArr[2] * fFloatValue;
                int iHSLToColor = ColorUtils.HSLToColor(fArr);
                background.setTint(Color.argb(Color.alpha(iHSLToColor), Math.min(255, Color.red(iHSLToColor)), Math.min(255, Color.green(iHSLToColor)), Math.min(255, Color.blue(iHSLToColor))));
            }
        }
    }

    public static ValueAnimator createAnim(View view, float f, float f2, float f3, float f4, float f5, float f6, long j, TimeInterpolator timeInterpolator, FlashBackJumpPreference.AnonymousClass1 anonymousClass1) {
        if (view == null) {
            Path$$ExternalSyntheticBUOutline0.m("The given view is empty. Please provide a valid view.");
            return null;
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("brightness", f, f2), PropertyValuesHolder.ofFloat(MultiAnimViewDelegate.PROPERTY_SCALE_X, f3, f4), PropertyValuesHolder.ofFloat(MultiAnimViewDelegate.PROPERTY_SCALE_Y, f5, f6));
        valueAnimatorOfPropertyValuesHolder.setDuration(j);
        valueAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1();
        anonymousClass12.val$target = view;
        VarHandle.storeStoreFence();
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(anonymousClass12);
        if (anonymousClass1 != null) {
            valueAnimatorOfPropertyValuesHolder.addListener(anonymousClass1);
        }
        return valueAnimatorOfPropertyValuesHolder;
    }
}
