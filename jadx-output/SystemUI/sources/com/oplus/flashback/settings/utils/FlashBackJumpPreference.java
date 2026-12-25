package com.oplus.flashback.settings.utils;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.oplus.flashback.FlashBackModule;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashBackJumpPreference extends COUIJumpPreference {
    public ImageView mImageView;
    public boolean mIsNeedToDelayCancelScaleAnim;
    public float mItemAnimationPressValue;
    public ValueAnimator mPressAnimationRecorder;
    public int mResId;
    public View mRootView;
    public TextView mTextViewSummary;
    public TextView mTextViewTitle;
    public int mText_1;
    public int mText_2;

    public FlashBackJumpPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mItemAnimationPressValue = 1.0f;
        setLayoutResource(R.layout.flashback_setting_jump);
    }

    public final void animateNormal(View view) {
        if (this.mIsNeedToDelayCancelScaleAnim || view == null) {
            return;
        }
        view.clearAnimation();
        float f = this.mItemAnimationPressValue;
        PressFeedbackUtil.createAnim(view, (0.8f * f) / 0.9f, 1.0f, f, 1.0f, f, 1.0f, 340L, PressFeedbackUtil.PRESS_FEEDBACK_INTERPOLATOR, null).start();
    }

    public final void cancelPressAnimRecord(boolean z) {
        boolean z2 = false;
        this.mIsNeedToDelayCancelScaleAnim = false;
        ValueAnimator valueAnimator = this.mPressAnimationRecorder;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        if (!z && this.mPressAnimationRecorder.getCurrentPlayTime() < this.mPressAnimationRecorder.getDuration() * 0.4f) {
            z2 = true;
        }
        this.mIsNeedToDelayCancelScaleAnim = z2;
        if (z2) {
            return;
        }
        this.mPressAnimationRecorder.cancel();
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        setLayoutResource(R.layout.flashback_setting_jump);
        this.mTextViewTitle = (TextView) preferenceViewHolder.itemView.findViewById(R.id.text_title);
        this.mTextViewSummary = (TextView) preferenceViewHolder.itemView.findViewById(R.id.text_summary_3);
        this.mImageView = (ImageView) preferenceViewHolder.itemView.findViewById(R.id.image_view);
        TextView textView = this.mTextViewTitle;
        if (textView != null) {
            textView.setText(this.mText_1);
            this.mTextViewTitle.setVisibility(0);
        }
        TextView textView2 = this.mTextViewSummary;
        if (textView2 != null) {
            textView2.setText(this.mText_2);
            this.mTextViewSummary.setVisibility(0);
        }
        ImageView imageView = this.mImageView;
        if (imageView != null) {
            if (FlashBackModule.isTablet) {
                imageView.getLayoutParams().width = (int) TypedValue.applyDimension(1, 113.27f, getContext().getResources().getDisplayMetrics());
                this.mImageView.getLayoutParams().height = (int) TypedValue.applyDimension(1, 72.0f, getContext().getResources().getDisplayMetrics());
            }
            this.mImageView.setImageResource(this.mResId);
            this.mImageView.setVisibility(0);
        }
        View view = preferenceViewHolder.itemView;
        this.mRootView = view;
        FlashBackJumpPreference$$ExternalSyntheticLambda0 flashBackJumpPreference$$ExternalSyntheticLambda0 = new FlashBackJumpPreference$$ExternalSyntheticLambda0();
        flashBackJumpPreference$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnTouchListener(flashBackJumpPreference$$ExternalSyntheticLambda0);
    }

    public void setImageView(int i) {
        this.mResId = i;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public void setSummary(int i) {
        this.mText_2 = i;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public void setTitle(int i) {
        this.mText_1 = i;
        notifyChanged();
    }

    public FlashBackJumpPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mItemAnimationPressValue = 1.0f;
        setLayoutResource(R.layout.flashback_setting_jump);
    }

    public FlashBackJumpPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItemAnimationPressValue = 1.0f;
        setLayoutResource(R.layout.flashback_setting_jump);
    }

    public FlashBackJumpPreference(Context context) {
        super(context);
        this.mItemAnimationPressValue = 1.0f;
        setLayoutResource(R.layout.flashback_setting_jump);
    }
}
