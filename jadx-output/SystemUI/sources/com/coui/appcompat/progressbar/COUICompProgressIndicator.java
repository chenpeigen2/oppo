package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.coui.appcompat.log.COUILog;
import com.oplus.anim.EffectiveAnimationView;
import com.support.progressbar.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class COUICompProgressIndicator extends LinearLayout {
    public final boolean mAutoPlay;
    public final Context mContext;
    public final int mCouiLargeLoadingTextviewTopMargin;
    public final int mCouiLoadingTextviewBottomMargin;
    public final int mCouiLoadingTextviewLeftMargin;
    public int mCouiLoadingType;
    public final String mCouiLottieLoadingJsonName;
    public final int mCouiLottieLoadingRawRes;
    public final int mCouiLottieLoadingViewHeight;
    public final int mCouiLottieLoadingViewWidth;
    public final int mCouiSmallLoadingTextviewTopMargin;
    public final int mCouiSmallLottieLoadingViewHeight;
    public final int mCouiSmallLottieLoadingViewWidth;
    public EffectiveAnimationView mEffectViewAnimationView;
    public String mLoadingTips;
    public boolean mNeedRePlay;
    public final int mRepeatCount;
    public final boolean mTextFix;
    public TextView mTipsTextView;

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.mTextFix = false;
        this.mCouiLottieLoadingRawRes = -1;
        this.mRepeatCount = -1;
        this.mAutoPlay = true;
        this.mNeedRePlay = false;
        this.mContext = context;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_loading_max_large_width);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.coui_loading_max_large_height);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICompProgressIndicator, i, 0);
        this.mCouiLoadingType = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.mLoadingTips = typedArrayObtainStyledAttributes.getString(10);
        String string = typedArrayObtainStyledAttributes.getString(2);
        this.mCouiLottieLoadingJsonName = string;
        this.mCouiLottieLoadingRawRes = typedArrayObtainStyledAttributes.getResourceId(3, -1);
        this.mRepeatCount = typedArrayObtainStyledAttributes.getInt(6, -1);
        this.mAutoPlay = typedArrayObtainStyledAttributes.getBoolean(0, true);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, getResources().getDimensionPixelOffset(R.dimen.coui_loading_large_width));
        this.mCouiLottieLoadingViewWidth = dimensionPixelSize3;
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, getResources().getDimensionPixelOffset(R.dimen.coui_loading_large_height));
        this.mCouiLottieLoadingViewHeight = dimensionPixelSize4;
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, getResources().getDimensionPixelOffset(R.dimen.coui_loading_small_width));
        this.mCouiSmallLottieLoadingViewWidth = dimensionPixelSize5;
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, getResources().getDimensionPixelOffset(R.dimen.coui_loading_small_height));
        this.mCouiSmallLottieLoadingViewHeight = dimensionPixelSize6;
        if (dimensionPixelSize3 > dimensionPixelSize) {
            this.mCouiLottieLoadingViewWidth = dimensionPixelSize;
            boolean z = COUILog.LOG_DEBUG;
        }
        if (dimensionPixelSize4 > dimensionPixelSize2) {
            this.mCouiLottieLoadingViewHeight = dimensionPixelSize2;
            boolean z2 = COUILog.LOG_DEBUG;
        }
        if (dimensionPixelSize5 > dimensionPixelSize) {
            this.mCouiSmallLottieLoadingViewWidth = dimensionPixelSize;
            boolean z3 = COUILog.LOG_DEBUG;
        }
        if (dimensionPixelSize6 > dimensionPixelSize2) {
            this.mCouiSmallLottieLoadingViewHeight = dimensionPixelSize2;
            boolean z4 = COUILog.LOG_DEBUG;
        }
        if (TextUtils.isEmpty(string)) {
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{R.attr.couiRotatingSpinnerJsonName});
            String string2 = typedArrayObtainStyledAttributes2.getString(0);
            typedArrayObtainStyledAttributes2.recycle();
            this.mCouiLottieLoadingJsonName = string2;
        }
        this.mTextFix = typedArrayObtainStyledAttributes.getBoolean(9, false);
        typedArrayObtainStyledAttributes.recycle();
        this.mCouiLoadingTextviewLeftMargin = context.getResources().getDimensionPixelSize(R.dimen.coui_loading_textview_left_margin);
        this.mCouiLargeLoadingTextviewTopMargin = context.getResources().getDimensionPixelSize(R.dimen.coui_loading_textview_top_margin);
        this.mCouiSmallLoadingTextviewTopMargin = context.getResources().getDimensionPixelSize(R.dimen.coui_loading_textview_top_margin_small);
        this.mCouiLoadingTextviewBottomMargin = context.getResources().getDimensionPixelSize(R.dimen.coui_loading_textview_bottom_margin);
        setGravity(17);
        setOrientation(1);
    }

    public final void addEffectiveView(boolean z) {
        EffectiveAnimationView effectiveAnimationView = new EffectiveAnimationView(this.mContext);
        this.mEffectViewAnimationView = effectiveAnimationView;
        effectiveAnimationView.setRepeatCount(this.mRepeatCount);
        LinearLayout.LayoutParams layoutParams = z ? new LinearLayout.LayoutParams(this.mCouiLottieLoadingViewWidth, this.mCouiLottieLoadingViewHeight) : new LinearLayout.LayoutParams(this.mCouiSmallLottieLoadingViewWidth, this.mCouiSmallLottieLoadingViewHeight);
        layoutParams.gravity = 17;
        this.mEffectViewAnimationView.setLayoutParams(layoutParams);
        if (!TextUtils.isEmpty(this.mCouiLottieLoadingJsonName)) {
            this.mEffectViewAnimationView.setAnimation(this.mCouiLottieLoadingJsonName);
        }
        int i = this.mCouiLottieLoadingRawRes;
        if (i != -1) {
            this.mEffectViewAnimationView.setAnimation(i);
        }
        addView(this.mEffectViewAnimationView);
        if (this.mAutoPlay) {
            this.mEffectViewAnimationView.playAnimation();
        }
    }

    public final void addTipsTextView(boolean z) {
        TextView textView = new TextView(new ContextThemeWrapper(this.mContext, z ? R.style.Widget_COUI_COUICompProgressIndicator_TipsTextView_Vertical : R.style.Widget_COUI_COUICompProgressIndicator_TipsTextView));
        this.mTipsTextView = textView;
        textView.setText(this.mLoadingTips);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i = this.mCouiLoadingType;
        if (i == 2) {
            layoutParams.setMarginStart(this.mCouiLoadingTextviewLeftMargin);
        } else if (i == 3) {
            layoutParams.setMargins(0, this.mCouiLargeLoadingTextviewTopMargin, 0, this.mCouiLoadingTextviewBottomMargin);
        } else if (i == 4) {
            layoutParams.setMargins(0, this.mCouiSmallLoadingTextviewTopMargin, 0, this.mCouiLoadingTextviewBottomMargin);
        }
        if (this.mTextFix) {
            this.mTipsTextView.setTextSize(1, 12.0f);
        }
        addView(this.mTipsTextView, layoutParams);
    }

    public EffectiveAnimationView getAnimationView() {
        return this.mEffectViewAnimationView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mEffectViewAnimationView == null) {
            int i = this.mCouiLoadingType;
            if (i == 0) {
                addEffectiveView(true);
            } else if (i == 1) {
                addEffectiveView(false);
            } else if (i == 2) {
                setOrientation(0);
                addEffectiveView(false);
                addTipsTextView(false);
            } else if (i == 3) {
                addEffectiveView(true);
                addTipsTextView(true);
            } else if (i == 4) {
                addEffectiveView(false);
                addTipsTextView(true);
            }
        }
        EffectiveAnimationView effectiveAnimationView = this.mEffectViewAnimationView;
        if (effectiveAnimationView == null || !this.mNeedRePlay) {
            return;
        }
        effectiveAnimationView.resumeAnimation();
        this.mNeedRePlay = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EffectiveAnimationView effectiveAnimationView = this.mEffectViewAnimationView;
        if (effectiveAnimationView == null || !effectiveAnimationView.effectiveDrawable.isAnimating()) {
            return;
        }
        this.mNeedRePlay = true;
        this.mEffectViewAnimationView.pauseAnimation();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        EffectiveAnimationView effectiveAnimationView = this.mEffectViewAnimationView;
        if (effectiveAnimationView != null) {
            if (i != 0) {
                if (effectiveAnimationView.effectiveDrawable.isAnimating()) {
                    this.mNeedRePlay = true;
                    this.mEffectViewAnimationView.pauseAnimation();
                    return;
                }
                return;
            }
            if (this.mNeedRePlay) {
                effectiveAnimationView.resumeAnimation();
                this.mNeedRePlay = false;
            }
        }
    }

    public void setLoadingTips(String str) {
        this.mLoadingTips = str;
        TextView textView = this.mTipsTextView;
        if (textView != null) {
            textView.setText(str);
        } else {
            Log.e("COUICompProgressIndicator", "This method only takes effect when mCouiLoadingType is SMALL_ANIMATION_WITH_TEXT_HORIZONTAL 、LARGE_ANIMATION_WITH_TEXT_VERTICAL、SMALL_ANIMATION_WITH_TEXT_VERTICAL");
        }
    }

    public void setLoadingType(int i) {
        this.mCouiLoadingType = i;
    }

    public void setLoadingTips(int i) {
        setLoadingTips(this.mContext.getString(i));
    }

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUICompProgressIndicator(Context context) {
        this(context, null);
    }
}
