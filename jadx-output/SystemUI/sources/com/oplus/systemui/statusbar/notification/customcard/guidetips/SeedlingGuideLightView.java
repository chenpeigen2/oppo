package com.oplus.systemui.statusbar.notification.customcard.guidetips;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.systemui.R;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingGuideLightView extends AppCompatImageView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SeedlingGuideLightView";
    private GuideTipsAnimatorListener animatorListener;
    private final Animator endAnimator;
    private final Animator startAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public SeedlingGuideLightView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Drawable drawable = context.getResources().getDrawable(R.drawable.seedling_guide_light_view);
        this.startAnimation = getStartAnimation();
        this.endAnimator = getEndAnimator();
        setImageDrawable(drawable);
        setAlpha(0.0f);
    }

    private final Animator getEndAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getAlpha(), 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setRepeatCount(1);
        SeedlingGuideLightView$getEndAnimator$endAnimator$1$1 seedlingGuideLightView$getEndAnimator$endAnimator$1$1 = new SeedlingGuideLightView$getEndAnimator$endAnimator$1$1(0);
        seedlingGuideLightView$getEndAnimator$endAnimator$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(seedlingGuideLightView$getEndAnimator$endAnimator$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.notification.customcard.guidetips.SeedlingGuideLightView$getEndAnimator$endAnimator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SeedlingGuideLightView seedlingGuideLightView = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "SeedlingGuideLightView-->".concat("endAnimator onAnimationEnd, animatorListener=" + seedlingGuideLightView.animatorListener));
                }
                GuideTipsAnimatorListener guideTipsAnimatorListener = this.this$0.animatorListener;
                if (guideTipsAnimatorListener != null) {
                    ((CustomCardGuideTipsViewController) guideTipsAnimatorListener).onGuideTipsAnimatorEnd();
                }
                this.this$0.setVisibility(4);
            }
        });
        return valueAnimatorOfFloat;
    }

    private final Animator getStartAnimation() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        SeedlingGuideLightView$getEndAnimator$endAnimator$1$1 seedlingGuideLightView$getEndAnimator$endAnimator$1$1 = new SeedlingGuideLightView$getEndAnimator$endAnimator$1$1(1);
        seedlingGuideLightView$getEndAnimator$endAnimator$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(seedlingGuideLightView$getEndAnimator$endAnimator$1$1);
        return valueAnimatorOfFloat;
    }

    public final void endAnimator() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "SeedlingGuideLightView-->endAnimator");
        }
        if (this.startAnimation.isRunning()) {
            this.startAnimation.cancel();
        }
        this.endAnimator.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.startAnimation.cancel();
        this.endAnimator.cancel();
    }

    public final void removeAnimatorListener() {
        this.animatorListener = null;
    }

    public final void setAnimatorListener(GuideTipsAnimatorListener guideTipsAnimatorListener) {
        this.animatorListener = guideTipsAnimatorListener;
    }

    public final void setPosition(Rect rect) {
        float translationX = getTranslationX() + (getWidth() / 2.0f) + getLeft();
        float translationY = getTranslationY() + (getHeight() / 2.0f) + getTop();
        float fExactCenterX = rect.exactCenterX() - translationX;
        float fExactCenterY = rect.exactCenterY() - translationY;
        setTranslationX(getTranslationX() + fExactCenterX);
        setTranslationY(getTranslationY() + fExactCenterY);
    }

    public final void startAnimator() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "SeedlingGuideLightView-->startAnimator");
        }
        this.startAnimation.start();
    }
}
