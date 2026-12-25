package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AnimatorHelper {
    public static final AnimatorHelper INSTANCE = new AnimatorHelper();
    private static final Interpolator QL_TIPS_ANIM_ALPHA_INTERPOLATOR_1 = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    private static final Interpolator QL_TIPS_ANIM_ALPHA_INTERPOLATOR_2 = new PathInterpolator(0.4f, 0.0f, 0.0f, 1.0f);
    private static final Interpolator IMAGE_VIEW_ENTER_ANIM_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);
    private static final Interpolator IMAGE_VIEW_OPTIONAL_ANIM_INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    private static final Interpolator IMAGE_VIEW_OPENED_ANIM_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    private static final Interpolator QL_LONG_PRESS_REVOKE_ANIM_INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);
    private static final Interpolator QL_EDIT_REGION_FADE_IN_ANIM_INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    private static final Interpolator QL_EDIT_REGION_FADE_OUT_ANIM_INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);
    private static final Interpolator QL_EDIT_REGION_OPENED_ANIM_INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 0.83f, 1.0f);
    public static final long QL_ITEM_OPTIONAL_ANIM_DURATION = 250;
    public static final long QL_ITEM_ENTER_ANIM_DURATION = 417;
    public static final long QL_ITEM_OPEN_APP_SELECT_ANIM_DURATION = 250;
    public static final long QL_ITEM_OPEN_APP_UNSELECT_ANIM_DURATION = 167;
    public static final long QL_LONG_PRESS_REVOKE_ANIM_DURATION = 200;
    public static final float QL_ITEM_OPTIONAL_ANIM_SCALE = 1.136f;
    public static final float QL_ITEM_OPEN_APP_ANIM_SCALE = 1.6f;
    public static final float QL_ITEM_OPTIONAL_ANIM_MIN_ALPHA = 0.3f;
    public static final int QL_ITEM_TRANSLATION_ANIM_DURATION = 417;

    public final ObjectAnimator createAnimator(Object obj, String str, Interpolator interpolator, int i, float... fArr) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(obj, str, Arrays.copyOf(fArr, fArr.length));
        objectAnimatorOfFloat.setDuration(i);
        if (interpolator != null) {
            objectAnimatorOfFloat.setInterpolator(interpolator);
        }
        return objectAnimatorOfFloat;
    }

    public final AnimatorSet getEditViewScaleAnim(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorHelper animatorHelper = INSTANCE;
        Interpolator interpolator = QL_EDIT_REGION_FADE_IN_ANIM_INTERPOLATOR;
        animatorSet.playTogether(animatorHelper.createAnimator(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, interpolator, 417, 0.0f, 1.0f), animatorHelper.createAnimator(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, interpolator, 417, 0.0f, 1.0f));
        return animatorSet;
    }

    public final AnimatorSet getGaussFadeInAnim(Context context) {
        return GaussBlurUtils.isGaussBlurDisabled() ? (AnimatorSet) AnimatorInflater.loadAnimator(context, R.animator.kgd_fp_ql_gauss_fade_in_anim_light) : (AnimatorSet) AnimatorInflater.loadAnimator(context, R.animator.kgd_fp_ql_gauss_fade_in_anim);
    }

    public final AnimatorSet getGaussFadeOutAnim(Context context) {
        return GaussBlurUtils.isGaussBlurDisabled() ? (AnimatorSet) AnimatorInflater.loadAnimator(context, R.animator.kgd_fp_ql_gauss_fade_out_anim_light) : (AnimatorSet) AnimatorInflater.loadAnimator(context, R.animator.kgd_fp_ql_gauss_fade_out_anim);
    }

    public final Interpolator getIMAGE_VIEW_ENTER_ANIM_INTERPOLATOR() {
        return IMAGE_VIEW_ENTER_ANIM_INTERPOLATOR;
    }

    public final Interpolator getIMAGE_VIEW_OPENED_ANIM_INTERPOLATOR() {
        return IMAGE_VIEW_OPENED_ANIM_INTERPOLATOR;
    }

    public final Interpolator getIMAGE_VIEW_OPTIONAL_ANIM_INTERPOLATOR() {
        return IMAGE_VIEW_OPTIONAL_ANIM_INTERPOLATOR;
    }

    public final AnimatorSet getItemTranslationAnim(View view, float f, float f2, float f3, float f4) {
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorHelper animatorHelper = INSTANCE;
        Interpolator interpolator = IMAGE_VIEW_ENTER_ANIM_INTERPOLATOR;
        int i = QL_ITEM_TRANSLATION_ANIM_DURATION;
        animatorSet.playTogether(animatorHelper.createAnimator(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, interpolator, i, f, f2), animatorHelper.createAnimator(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, interpolator, i, f3, f4));
        return animatorSet;
    }

    public final AnimatorSet getLongPressAnim(View view) {
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(view.getContext(), R.animator.kgd_fp_ql_round_spread_anim);
        animatorSet.setTarget(view);
        return animatorSet;
    }

    public final AnimatorSet getLongPressRevokeAnim(ImageView imageView, float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, MultiAnimViewDelegate.PROPERTY_SCALE_X, f, 1.1f);
        long j = QL_LONG_PRESS_REVOKE_ANIM_DURATION;
        objectAnimatorOfFloat.setDuration(j);
        Interpolator interpolator = QL_LONG_PRESS_REVOKE_ANIM_INTERPOLATOR;
        objectAnimatorOfFloat.setInterpolator(interpolator);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, MultiAnimViewDelegate.PROPERTY_SCALE_Y, f, 1.1f);
        objectAnimatorOfFloat2.setDuration(j);
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "alpha", f2, 0.0f);
        objectAnimatorOfFloat3.setDuration(j);
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        return animatorSet;
    }

    public final Interpolator getQL_EDIT_REGION_FADE_IN_ANIM_INTERPOLATOR() {
        return QL_EDIT_REGION_FADE_IN_ANIM_INTERPOLATOR;
    }

    public final Interpolator getQL_EDIT_REGION_FADE_OUT_ANIM_INTERPOLATOR() {
        return QL_EDIT_REGION_FADE_OUT_ANIM_INTERPOLATOR;
    }

    public final Interpolator getQL_EDIT_REGION_OPENED_ANIM_INTERPOLATOR() {
        return QL_EDIT_REGION_OPENED_ANIM_INTERPOLATOR;
    }

    public final long getQL_ITEM_ENTER_ANIM_DURATION() {
        return QL_ITEM_ENTER_ANIM_DURATION;
    }

    public final float getQL_ITEM_OPEN_APP_ANIM_SCALE() {
        return QL_ITEM_OPEN_APP_ANIM_SCALE;
    }

    public final long getQL_ITEM_OPEN_APP_SELECT_ANIM_DURATION() {
        return QL_ITEM_OPEN_APP_SELECT_ANIM_DURATION;
    }

    public final long getQL_ITEM_OPEN_APP_UNSELECT_ANIM_DURATION() {
        return QL_ITEM_OPEN_APP_UNSELECT_ANIM_DURATION;
    }

    public final long getQL_ITEM_OPTIONAL_ANIM_DURATION() {
        return QL_ITEM_OPTIONAL_ANIM_DURATION;
    }

    public final float getQL_ITEM_OPTIONAL_ANIM_MIN_ALPHA() {
        return QL_ITEM_OPTIONAL_ANIM_MIN_ALPHA;
    }

    public final float getQL_ITEM_OPTIONAL_ANIM_SCALE() {
        return QL_ITEM_OPTIONAL_ANIM_SCALE;
    }

    public final long getQL_LONG_PRESS_REVOKE_ANIM_DURATION() {
        return QL_LONG_PRESS_REVOKE_ANIM_DURATION;
    }

    public final Interpolator getQL_LONG_PRESS_REVOKE_ANIM_INTERPOLATOR() {
        return QL_LONG_PRESS_REVOKE_ANIM_INTERPOLATOR;
    }

    public final Interpolator getQL_TIPS_ANIM_ALPHA_INTERPOLATOR_1() {
        return QL_TIPS_ANIM_ALPHA_INTERPOLATOR_1;
    }

    public final Interpolator getQL_TIPS_ANIM_ALPHA_INTERPOLATOR_2() {
        return QL_TIPS_ANIM_ALPHA_INTERPOLATOR_2;
    }
}
