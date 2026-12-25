package com.coui.appcompat.tooltips;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.Rect;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda0;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.anim.EffectiveAnimationView;
import com.support.tips.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIImageBubbleStyleImpl implements COUIIBubbleStyle {
    public int mAnimResId;
    public CharSequence mContentText;
    public int mContentTextResId;
    public TextView mContentTv;
    public Context mContext;
    public int[] mDefStyleParams;
    public CharSequence mDismissText;
    public int mDismissTextResId;
    public EffectiveAnimationView mEavAnim;
    public ImageView mIvImage;
    public boolean mMediaResourceWithEdges;
    public ScrollView mScrollView;
    public CharSequence mTitle;
    public int mTitleResId;
    public COUIToolTips.AnonymousClass5 mToolTipsAction;
    public TextView mTvDismiss;
    public TextView mTvTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.tooltips.COUIImageBubbleStyleImpl$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ COUIImageBubbleStyleImpl this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            COUIToolTips cOUIToolTips = this.this$0.mToolTipsAction.this$0;
            cOUIToolTips.dismiss();
            COUIToolTips.OnCloseIconClickListener onCloseIconClickListener = cOUIToolTips.mOnCloseIconClickListener;
            if (onCloseIconClickListener != null) {
                ((FullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda0) onCloseIconClickListener).onCloseIconClick();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public int mAnimResId;
        public CharSequence mContentText;
        public int mContentTextResId;
        public CharSequence mDismissText;
        public int mDismissTextResId;
        public boolean mMediaResourceWithEdges;
        public CharSequence mTitle;
        public int mTitleResId;

        public Builder setContentText(CharSequence charSequence) {
            this.mContentText = charSequence;
            this.mContentTextResId = 0;
            return this;
        }

        public Builder setContentTextRes(int i) {
            this.mContentTextResId = i;
            this.mContentText = null;
            return this;
        }

        public Builder setDismissText(CharSequence charSequence) {
            this.mDismissText = charSequence;
            this.mDismissTextResId = 0;
            return this;
        }

        public Builder setDismissTextRes(int i) {
            this.mDismissTextResId = i;
            this.mDismissText = null;
            return this;
        }

        public Builder setMediaResourceWithEdges(boolean z) {
            this.mMediaResourceWithEdges = z;
            return this;
        }

        public Builder setTitle(CharSequence charSequence) {
            this.mTitle = charSequence;
            this.mTitleResId = 0;
            return this;
        }

        public Builder setTitleRes(int i) {
            this.mTitleResId = i;
            this.mTitle = null;
            return this;
        }
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final void dismissWindow() {
        EffectiveAnimationView effectiveAnimationView = this.mEavAnim;
        if (effectiveAnimationView == null || !effectiveAnimationView.effectiveDrawable.isAnimating()) {
            return;
        }
        this.mEavAnim.cancelAnimation();
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public TextView getContentView() {
        return this.mContentTv;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int[] getDefStyleParams() {
        int[] iArr = this.mDefStyleParams;
        iArr[0] = R.attr.couiToolTipsImageStyle;
        iArr[1] = 2132017786;
        return iArr;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public /* bridge */ /* synthetic */ ImageView getDismissIv() {
        return super.getDismissIv();
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int getLayoutId() {
        return this.mMediaResourceWithEdges ? R.layout.coui_tool_tips_image_with_edges_style_layout : R.layout.coui_tool_tips_image_no_edges_style_layout;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int getMaxWidth() {
        return this.mContext.getResources().getDimensionPixelSize(R.dimen.tool_tips_image_style_max_width);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final int getRealWidth(int i, ViewGroup viewGroup) {
        return i;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final void initBubbleStyle(ViewGroup viewGroup) {
        Context context = this.mContext;
        int[] iArr = this.mDefStyleParams;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.COUIToolTips, iArr[0], iArr[1]);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(12);
        typedArrayObtainStyledAttributes.recycle();
        this.mIvImage = (ImageView) viewGroup.findViewById(R.id.iv_image);
        this.mEavAnim = (EffectiveAnimationView) viewGroup.findViewById(R.id.eav_anim);
        this.mTvTitle = (TextView) viewGroup.findViewById(R.id.tv_title);
        this.mScrollView = (ScrollView) viewGroup.findViewById(R.id.scrollView);
        this.mContentTv = (TextView) viewGroup.findViewById(R.id.contentTv);
        this.mTvDismiss = (TextView) viewGroup.findViewById(R.id.tv_dismiss);
        if (this.mMediaResourceWithEdges) {
            this.mEavAnim.setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.tooltips.COUIImageBubbleStyleImpl.1
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) throws Resources.NotFoundException {
                    outline.setRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), COUIImageBubbleStyleImpl.this.mContext.getResources().getDimension(R.dimen.coui_tooltips_imageview_radius));
                }
            });
            this.mEavAnim.setClipToOutline(true);
        }
        int i = this.mAnimResId;
        if (i != 0) {
            this.mEavAnim.setAnimation(i);
            this.mEavAnim.effectiveDrawable.setRepeatCount(-1);
            this.mEavAnim.playAnimation();
            ImageView imageView = this.mIvImage;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            EffectiveAnimationView effectiveAnimationView = this.mEavAnim;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.setVisibility(0);
            }
        } else {
            ImageView imageView2 = this.mIvImage;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            EffectiveAnimationView effectiveAnimationView2 = this.mEavAnim;
            if (effectiveAnimationView2 != null) {
                effectiveAnimationView2.setVisibility(8);
            }
        }
        int i2 = this.mTitleResId;
        if (i2 != 0) {
            this.mTvTitle.setText(this.mContext.getString(i2));
        } else if (!TextUtils.isEmpty(this.mTitle)) {
            this.mTvTitle.setText(this.mTitle);
        }
        this.mContentTv.setMovementMethod(LinkMovementMethod.getInstance());
        if (colorStateList != null) {
            this.mContentTv.setTextColor(colorStateList);
        }
        int i3 = this.mContentTextResId;
        if (i3 != 0) {
            this.mContentTv.setText(this.mContext.getString(i3));
        } else if (!TextUtils.isEmpty(this.mContentText)) {
            this.mContentTv.setText(this.mContentText);
        }
        int i4 = this.mDismissTextResId;
        if (i4 != 0) {
            this.mTvDismiss.setText(this.mContext.getString(i4));
        } else if (!TextUtils.isEmpty(this.mDismissText)) {
            this.mTvDismiss.setText(this.mDismissText);
        }
        TextView textView = this.mTvDismiss;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(anonymousClass2);
        COUITextViewCompatUtil.setPressRippleDrawable(this.mTvDismiss);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setContentText(CharSequence charSequence) {
        this.mContentTextResId = 0;
        TextView textView = this.mContentTv;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.mContentText = charSequence;
        }
    }

    public void setContentTextColor(int i) {
        setContentTextColor(ColorStateList.valueOf(i));
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setContentTextRes(int i) {
        Context context;
        this.mContentTextResId = i;
        TextView textView = this.mContentTv;
        if (textView == null || (context = this.mContext) == null || i == 0) {
            return;
        }
        textView.setText(context.getString(i));
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setContentView(View view) {
        ScrollView scrollView = this.mScrollView;
        if (scrollView != null) {
            scrollView.removeAllViews();
            this.mScrollView.addView(view);
        }
    }

    public void setDismissButtonTextRes(int i) {
        setDismissTextRes(i);
    }

    public void setDismissText(CharSequence charSequence) {
        this.mDismissTextResId = 0;
        TextView textView = this.mTvDismiss;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.mDismissText = charSequence;
        }
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setDismissTextRes(int i) {
        Context context;
        this.mDismissTextResId = i;
        TextView textView = this.mTvDismiss;
        if (textView == null || (context = this.mContext) == null || i == 0) {
            return;
        }
        textView.setText(context.getString(i));
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitleResId = 0;
        TextView textView = this.mTvTitle;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.mTitle = charSequence;
        }
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setTitleRes(int i) {
        Context context;
        this.mTitleResId = i;
        TextView textView = this.mTvTitle;
        if (textView == null || (context = this.mContext) == null || i == 0) {
            return;
        }
        textView.setText(context.getString(i));
    }

    public void setTitleTextRes(int i) {
        setTitleRes(i);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final void setToolTipsAction(COUIToolTips.AnonymousClass5 anonymousClass5, Context context, int i) {
        this.mToolTipsAction = anonymousClass5;
        this.mContext = context;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final void sizeBubbleStyle(int i, ViewGroup viewGroup) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mContentTv.getLayoutParams();
        this.mContentTv.setMaxWidth((((i - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight()) - layoutParams.getMarginStart()) - layoutParams.getMarginEnd());
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mTvTitle.getLayoutParams();
        this.mTvTitle.setMaxWidth((((i - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight()) - layoutParams2.getMarginStart()) - layoutParams2.getMarginEnd());
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.mTvDismiss.getLayoutParams();
        this.mTvDismiss.setMaxWidth((((i - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight()) - layoutParams3.getMarginStart()) - layoutParams3.getMarginEnd());
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setContentTextColor(ColorStateList colorStateList) {
        TextView textView = this.mContentTv;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }
}
