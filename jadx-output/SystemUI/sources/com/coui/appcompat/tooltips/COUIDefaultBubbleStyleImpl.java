package com.coui.appcompat.tooltips;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.ViewGroupUtils;
import com.android.systemui.R;
import com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder$InnerSplitTips$$ExternalSyntheticLambda0;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.support.tips.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class COUIDefaultBubbleStyleImpl implements COUIIBubbleStyle {
    public CharSequence mContentText;
    public int mContentTextResId;
    public TextView mContentTv;
    public Context mContext;
    public int[] mDefStyleParams;
    public ImageView mDismissIv;
    public int mMode;
    public ScrollView mScrollView;
    public COUIToolTips.AnonymousClass5 mToolTipsAction;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.tooltips.COUIDefaultBubbleStyleImpl$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ COUIDefaultBubbleStyleImpl this$0;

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
    /* renamed from: com.coui.appcompat.tooltips.COUIDefaultBubbleStyleImpl$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ COUIDefaultBubbleStyleImpl this$0;
        public /* synthetic */ int val$insect;
        public /* synthetic */ ViewGroup val$mainPanel;

        @Override // java.lang.Runnable
        public final void run() {
            Rect rect = new Rect();
            ViewGroupUtils.getDescendantRect(this.val$mainPanel, this.this$0.mDismissIv, rect);
            int i = -this.val$insect;
            rect.inset(i, i);
            this.val$mainPanel.setTouchDelegate(new TouchDelegate(rect, this.this$0.mDismissIv));
        }
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final void dismissWindow() {
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public TextView getContentView() {
        return this.mContentTv;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int[] getDefStyleParams() {
        int i = this.mMode;
        int[] iArr = this.mDefStyleParams;
        if (i == 0) {
            iArr[0] = R.attr.couiToolTipsStyle;
            iArr[1] = COUIContextUtil.isCOUIDarkTheme(this.mContext) ? R.style.COUIToolTips_Dark : R.style.COUIToolTips;
            return iArr;
        }
        iArr[0] = R.attr.couiToolTipsDetailFloatingStyle;
        iArr[1] = COUIContextUtil.isCOUIDarkTheme(this.mContext) ? R.style.COUIToolTips_DetailFloating_Dark : R.style.COUIToolTips_DetailFloating;
        return iArr;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public ImageView getDismissIv() {
        return this.mDismissIv;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int getLayoutId() {
        return R.layout.coui_tool_tips_layout;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public int getMaxWidth() {
        return this.mContext.getResources().getDimensionPixelSize(R.dimen.tool_tips_max_width);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final int getRealWidth(int i, ViewGroup viewGroup) {
        return Math.min(viewGroup.getMeasuredWidth(), i);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final void initBubbleStyle(ViewGroup viewGroup) throws Resources.NotFoundException {
        Context context = this.mContext;
        int[] iArr = this.mDefStyleParams;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.COUIToolTips, iArr[0], iArr[1]);
        int i = typedArrayObtainStyledAttributes.getInt(7, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(12);
        typedArrayObtainStyledAttributes.recycle();
        TextView textView = (TextView) viewGroup.findViewById(R.id.contentTv);
        this.mContentTv = textView;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        ScrollView scrollView = (ScrollView) viewGroup.findViewById(R.id.scrollView);
        this.mScrollView = scrollView;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) scrollView.getLayoutParams();
        layoutParams.gravity = i;
        layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        layoutParams.setMarginStart(dimensionPixelSize);
        layoutParams.setMarginEnd(dimensionPixelSize3);
        this.mScrollView.setLayoutParams(layoutParams);
        this.mContentTv.setTextSize(0, (int) COUIChangeTextUtil.getSuitableFontSize(this.mContext.getResources().getDimensionPixelSize(this.mMode == 0 ? R.dimen.tool_tips_content_text_size : R.dimen.detail_floating_content_text_size), this.mContext.getResources().getConfiguration().fontScale, 4));
        if (colorStateList != null) {
            this.mContentTv.setTextColor(colorStateList);
        }
        int i2 = this.mContentTextResId;
        if (i2 != 0) {
            this.mContentTv.setText(this.mContext.getString(i2));
        } else if (!TextUtils.isEmpty(this.mContentText)) {
            this.mContentTv.setText(this.mContentText);
        }
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.dismissIv);
        this.mDismissIv = imageView;
        if (this.mMode == 0) {
            imageView.setVisibility(0);
            ImageView imageView2 = this.mDismissIv;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            imageView2.setOnClickListener(anonymousClass1);
        } else {
            imageView.setVisibility(8);
        }
        int dimensionPixelOffset = this.mContext.getResources().getDimensionPixelOffset(R.dimen.couiToolTipsCancelButtonInsects);
        ImageView imageView3 = this.mDismissIv;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$mainPanel = viewGroup;
        anonymousClass2.val$insect = dimensionPixelOffset;
        VarHandle.storeStoreFence();
        imageView3.post(anonymousClass2);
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

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public /* bridge */ /* synthetic */ void setDismissTextRes(int i) {
        super.setDismissTextRes(i);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public /* bridge */ /* synthetic */ void setTitleRes(int i) {
        super.setTitleRes(i);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final void setToolTipsAction(COUIToolTips.AnonymousClass5 anonymousClass5, Context context, int i) {
        this.mToolTipsAction = anonymousClass5;
        this.mContext = context;
        this.mMode = i;
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public final void sizeBubbleStyle(int i, ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mScrollView.getLayoutParams();
        this.mContentTv.setMaxWidth((((i - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight()) - layoutParams.leftMargin) - layoutParams.rightMargin);
    }

    @Override // com.coui.appcompat.tooltips.COUIIBubbleStyle
    public void setContentTextColor(ColorStateList colorStateList) {
        TextView textView = this.mContentTv;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }
}
