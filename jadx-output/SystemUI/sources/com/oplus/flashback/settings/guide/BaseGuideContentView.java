package com.oplus.flashback.settings.guide;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.R;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.flashback.utils.LogUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseGuideContentView extends ConstraintLayout {
    public final EffectiveAnimationView mAnim;
    public String mAnimAssetsPath;
    public final long mAnimRepeatDelay;
    public int mAnimResID;
    public GuideAutoPlayListener mAutoPlayListener;
    public int mAutoRepeatCount;
    public int mAutoRepeatLimit;
    public volatile boolean mIsAttached;
    public volatile boolean mIsPlaying;
    public int mPosition;
    public final TextView mSummaryText;
    public final TextView mTitleText;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.settings.guide.BaseGuideContentView$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public AnonymousClass1() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (BaseGuideContentView.this.mIsAttached && BaseGuideContentView.this.mIsPlaying) {
                BaseGuideContentView baseGuideContentView = BaseGuideContentView.this;
                GuideAutoPlayListener guideAutoPlayListener = baseGuideContentView.mAutoPlayListener;
                if (guideAutoPlayListener != null && baseGuideContentView.mAutoRepeatLimit > 0 && ((GuideAnimAutoPlayHandler) guideAutoPlayListener).mAutoMode) {
                    BaseGuideContentView baseGuideContentView2 = BaseGuideContentView.this;
                    int i = baseGuideContentView2.mAutoRepeatCount + 1;
                    baseGuideContentView2.mAutoRepeatCount = i;
                    if (i >= baseGuideContentView2.mAutoRepeatLimit) {
                        GuideAnimAutoPlayHandler guideAnimAutoPlayHandler = (GuideAnimAutoPlayHandler) baseGuideContentView2.mAutoPlayListener;
                        ViewPager2 viewPager2 = guideAnimAutoPlayHandler.mViewPager;
                        int currentItem = viewPager2.getCurrentItem();
                        RecyclerView.Adapter adapter = viewPager2.getAdapter();
                        int i2 = currentItem + 1;
                        if (i2 >= (adapter != null ? adapter.getItemCount() : viewPager2.getChildCount())) {
                            i2 = 0;
                        }
                        LogUtils.v("GuideAnimAutoPlayHandle", "onSwitchToNextPage = " + i2);
                        guideAnimAutoPlayHandler.mCurrent = i2;
                        viewPager2.setCurrentItem(i2, true);
                        return;
                    }
                }
                BaseGuideContentView baseGuideContentView3 = BaseGuideContentView.this;
                BaseGuideContentView$1$$ExternalSyntheticLambda0 baseGuideContentView$1$$ExternalSyntheticLambda0 = new BaseGuideContentView$1$$ExternalSyntheticLambda0();
                baseGuideContentView$1$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                baseGuideContentView3.postDelayed(baseGuideContentView$1$$ExternalSyntheticLambda0, baseGuideContentView3.mAnimRepeatDelay);
            }
        }
    }

    public BaseGuideContentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View viewInflate = LayoutInflater.from(context).inflate(getWidgetLayout(), this);
        if (viewInflate != null) {
            this.mAnim = (EffectiveAnimationView) viewInflate.findViewById(R.id.anim_view);
            this.mTitleText = (TextView) viewInflate.findViewById(R.id.anim_title);
            this.mSummaryText = (TextView) viewInflate.findViewById(R.id.anim_summary);
        }
        EffectiveAnimationView effectiveAnimationView = this.mAnim;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.setForceDarkAllowed(false);
        }
        this.mAnimResID = 0;
        this.mAnimAssetsPath = null;
        this.mIsAttached = false;
        this.mIsPlaying = false;
        this.mAnimRepeatDelay = context.getResources().getInteger(getAnimRepeatDelayConfig());
        this.mAutoRepeatCount = 0;
        this.mAutoRepeatLimit = -1;
        this.mPosition = 0;
        this.mAutoPlayListener = null;
    }

    public int getAnimRepeatDelayConfig() {
        return R.integer.guide_anim_repeat_delay;
    }

    public int getPosition() {
        return this.mPosition;
    }

    public abstract int getWidgetLayout();

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsAttached = true;
        play();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        stop();
        this.mIsAttached = false;
        super.onDetachedFromWindow();
    }

    public final void play() {
        if (this.mAnim == null || this.mAnimResID == 0 || TextUtils.isEmpty(this.mAnimAssetsPath) || !this.mIsAttached || this.mIsPlaying) {
            return;
        }
        GuideAutoPlayListener guideAutoPlayListener = this.mAutoPlayListener;
        if (guideAutoPlayListener != null && ((GuideAnimAutoPlayHandler) guideAutoPlayListener).mAutoMode) {
            if (this.mPosition != ((GuideAnimAutoPlayHandler) this.mAutoPlayListener).mCurrent) {
                LogUtils.d("BaseGuideContentView", "No play animation");
                return;
            }
        }
        this.mAutoRepeatCount = 0;
        this.mAnim.removeAllAnimatorListeners();
        EffectiveAnimationView effectiveAnimationView = this.mAnim;
        effectiveAnimationView.effectiveDrawable.animator.addListener(new AnonymousClass1());
        this.mAnim.playAnimation();
        this.mIsPlaying = true;
    }

    public final void setAnimResource(int i) {
        this.mAnimResID = i;
        this.mAnimAssetsPath = "images/";
        if (this.mAnim == null || i == 0 || TextUtils.isEmpty("images/")) {
            return;
        }
        this.mAnim.setAnimation(this.mAnimResID);
        this.mAnim.setImageAssetsFolder(this.mAnimAssetsPath);
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    public void setSummaryText(int i) {
        if (this.mTitleText != null) {
            this.mSummaryText.setText(i);
        }
    }

    public void setTitleText(int i) {
        TextView textView = this.mTitleText;
        if (textView != null) {
            textView.setText(i);
        }
    }

    public final void stop() {
        if (this.mAnim == null || this.mAnimResID == 0 || TextUtils.isEmpty(this.mAnimAssetsPath) || !this.mIsPlaying) {
            return;
        }
        this.mIsPlaying = false;
        this.mAnim.removeAllAnimatorListeners();
        this.mAnim.cancelAnimation();
        this.mAnim.setProgress(0.0f);
        this.mAutoRepeatCount = 0;
    }

    public BaseGuideContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseGuideContentView(Context context) {
        this(context, null);
    }
}
