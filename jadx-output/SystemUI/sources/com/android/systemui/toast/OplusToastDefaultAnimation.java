package com.android.systemui.toast;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusToastDefaultAnimation {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AnimatorSet toastIn(View view) {
            View viewFindViewById = view.findViewById(R.id.icon);
            View viewFindViewById2 = view.findViewById(R.id.text);
            if (viewFindViewById == null || viewFindViewById2 == null) {
                return null;
            }
            LinearInterpolator linearInterpolator = new LinearInterpolator();
            PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.9f, 1.0f);
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat.setDuration(333L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.9f, 1.0f);
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat2.setDuration(333L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setInterpolator(linearInterpolator);
            objectAnimatorOfFloat3.setDuration(66L);
            viewFindViewById2.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewFindViewById2, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat4.setInterpolator(linearInterpolator);
            objectAnimatorOfFloat4.setDuration(283L);
            objectAnimatorOfFloat4.setStartDelay(50L);
            viewFindViewById.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat5.setInterpolator(linearInterpolator);
            objectAnimatorOfFloat5.setDuration(283L);
            objectAnimatorOfFloat5.setStartDelay(50L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
            return animatorSet;
        }

        public final AnimatorSet toastOut(View view) {
            View viewFindViewById = view.findViewById(R.id.icon);
            View viewFindViewById2 = view.findViewById(R.id.text);
            if (viewFindViewById == null || viewFindViewById2 == null) {
                return null;
            }
            LinearInterpolator linearInterpolator = new LinearInterpolator();
            PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.9f);
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.9f);
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat2.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "elevation", view.getElevation(), 0.0f);
            objectAnimatorOfFloat3.setInterpolator(linearInterpolator);
            objectAnimatorOfFloat3.setDuration(40L);
            objectAnimatorOfFloat3.setStartDelay(150L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat4.setInterpolator(linearInterpolator);
            objectAnimatorOfFloat4.setDuration(100L);
            objectAnimatorOfFloat4.setStartDelay(150L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewFindViewById2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat5.setInterpolator(linearInterpolator);
            objectAnimatorOfFloat5.setDuration(166L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat6.setInterpolator(linearInterpolator);
            objectAnimatorOfFloat6.setDuration(166L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            return animatorSet;
        }
    }
}
