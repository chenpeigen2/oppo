package com.oplus.zoom.zoommenu;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomDecorAnimationHelper {
    private static final int BOUND_ALPHA_ANIM_TIME = 250;
    private static final float BUTTON_ALPHA_ANIM_1 = 0.3f;
    private static final float BUTTON_ALPHA_ANIM_2 = 0.1f;
    private static final int BUTTON_ALPHA_ANIM_TIME = 200;
    private static final float COLOR_ALPHA_ANIM_1 = 0.33f;
    private static final float COLOR_ALPHA_ANIM_2 = 0.67f;
    private static final int COLOR_CHANGE_ANIM_TIME = 217;
    private static final float HANDLE_BACKGROUND_ALPHA_ANIM_1 = 0.2f;
    private static final float HANDLE_BACKGROUND_ALPHA_ANIM_2 = 0.2f;
    private static final long HANDLE_BACKGROUND_ANIM_TIME = 217;
    private static final float SCALE_ALPHA_ANIM_1 = 0.33f;
    private static final float SCALE_ALPHA_ANIM_2 = 0.67f;
    private static final String TAG = "ZoomDecor";
    private ValueAnimator mBoundAlphaAnimator;
    private AnimatorSet mHandleBackgroundAnimator;
    private ValueAnimator mHandleColorAnimator;
    private ValueAnimator mThreeButtonAnimator;
    private ValueAnimator mZoomTipAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AnimationUpdater {
        void onAnimationUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateHandleColorWithAnim$0(Drawable drawable, ImageView imageView, ValueAnimator valueAnimator) {
        drawable.setTint(((Integer) valueAnimator.getAnimatedValue()).intValue());
        imageView.setImageDrawable(drawable);
    }

    public void updateHandleBackgroundWithAnim(View view, boolean z, AnimationUpdater animationUpdater) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        if (view == null || animationUpdater == null) {
            return;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("updateHandleBackgroundWithAnim current state is ", "ZoomDecor", z);
        AnimatorSet animatorSet = this.mHandleBackgroundAnimator;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mHandleBackgroundAnimator.cancel();
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.625f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f, 0.625f);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.mHandleBackgroundAnimator = animatorSet2;
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.mHandleBackgroundAnimator.setDuration(HANDLE_BACKGROUND_ANIM_TIME);
        this.mHandleBackgroundAnimator.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.2f, 1.0f));
        this.mHandleBackgroundAnimator.start();
    }

    public void updateHandleColorWithAnim(final ImageView imageView, final Drawable drawable, final boolean z, AnimationUpdater animationUpdater) {
        if (imageView == null || drawable == null || animationUpdater == null) {
            return;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("updateHandleColorWithAnim current state is ", "ZoomDecor", z);
        ValueAnimator valueAnimator = this.mHandleColorAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mHandleColorAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfObject = z ? ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(Color.parseColor("#0A7FFB")), Integer.valueOf(Color.parseColor("#BDBDBD"))) : ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(Color.parseColor("#BDBDBD")), Integer.valueOf(Color.parseColor("#0A7FFB")));
        ZoomDecorAnimationHelper$$ExternalSyntheticLambda0 zoomDecorAnimationHelper$$ExternalSyntheticLambda0 = new ZoomDecorAnimationHelper$$ExternalSyntheticLambda0();
        zoomDecorAnimationHelper$$ExternalSyntheticLambda0.f$0 = drawable;
        zoomDecorAnimationHelper$$ExternalSyntheticLambda0.f$1 = imageView;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject.addUpdateListener(zoomDecorAnimationHelper$$ExternalSyntheticLambda0);
        valueAnimatorOfObject.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.zoom.zoommenu.ZoomDecorAnimationHelper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Log.d("ZoomDecor", "updateHandleColor end");
                boolean z2 = z;
                Drawable drawable2 = drawable;
                if (z2) {
                    drawable2.setTint(Color.parseColor("#BDBDBD"));
                    imageView.setImageDrawable(drawable);
                } else {
                    drawable2.setTint(Color.parseColor("#0A7FFB"));
                    imageView.setImageDrawable(drawable);
                }
            }
        });
        valueAnimatorOfObject.setDuration(HANDLE_BACKGROUND_ANIM_TIME);
        valueAnimatorOfObject.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        this.mHandleColorAnimator = valueAnimatorOfObject;
        valueAnimatorOfObject.start();
    }

    public void updateScaleBoundWithAnim(View view, boolean z, AnimationUpdater animationUpdater) {
        if (view == null || animationUpdater == null) {
            return;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("updateScaleBoundWithAnim current state is ", "ZoomDecor", z);
        ValueAnimator valueAnimator = this.mBoundAlphaAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mBoundAlphaAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = z ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f) : ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        this.mBoundAlphaAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    public void updateThreeButtonWithAnim(View view, boolean z, AnimationUpdater animationUpdater) {
        if (view == null || animationUpdater == null) {
            return;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("updateThreeButtonWithAnim change state, current state is ", "ZoomDecor", z);
        ValueAnimator valueAnimator = this.mThreeButtonAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mThreeButtonAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = z ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f) : ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
        this.mThreeButtonAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    public void updateZoomTipWithAnim(View view, boolean z, AnimationUpdater animationUpdater) {
        if (view == null || animationUpdater == null) {
            return;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("updateZoomTipWithAnim current state is ", "ZoomDecor", z);
        ValueAnimator valueAnimator = this.mZoomTipAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mZoomTipAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = z ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f) : ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        this.mZoomTipAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }
}
