package com.coui.appcompat.itemview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.ICOUIBaseListItemView;
import com.android.systemui.R;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.preference.COUICustomListSelectedLinearLayout;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIBaseListItemView extends RelativeLayout implements ICOUIBaseListItemView {
    public final COUIRoundImageView mAssignIconView;
    public final COUIHintRedDot mAssignRedDotView;
    public final TextView mAssignView;
    public final Context mContext;
    public boolean mHasBorder;
    public final COUIHintRedDot mIconRedDotView;
    public int mIconStyle;
    public final COUIRoundImageView mIconView;
    public boolean mIsCustom;
    public boolean mItemEnabled;
    public int mRadius;
    public final View mRootItemView;
    public final TextView mSummaryView;
    public final TextView mTitleView;
    public final ViewGroup mWidgetFrame;

    public COUIBaseListItemView(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.mItemEnabled = true;
        this.mRadius = 14;
        this.mIconStyle = 1;
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIBaseListItemView, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.mItemEnabled = typedArrayObtainStyledAttributes.getBoolean(5, true);
        CharSequence text = typedArrayObtainStyledAttributes.getText(7);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(6);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(3);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(1);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = RelativeLayout.inflate(context, z ? R.layout.coui_preference_assignment_in_right : R.layout.coui_preference, this);
        View viewFindViewById = viewInflate.findViewById(R.id.coui_preference);
        this.mRootItemView = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.img_layout);
        this.mIconView = (COUIRoundImageView) viewInflate.findViewById(android.R.id.icon);
        this.mIconRedDotView = (COUIHintRedDot) viewInflate.findViewById(R.id.img_red_dot);
        this.mTitleView = (TextView) viewInflate.findViewById(android.R.id.title);
        this.mSummaryView = (TextView) viewInflate.findViewById(android.R.id.summary);
        this.mAssignRedDotView = (COUIHintRedDot) viewInflate.findViewById(R.id.assignment_red_dot);
        this.mAssignIconView = (COUIRoundImageView) viewInflate.findViewById(R.id.assignment_icon);
        this.mAssignView = (TextView) viewInflate.findViewById(R.id.assignment);
        this.mWidgetFrame = (ViewGroup) viewInflate.findViewById(android.R.id.widget_frame);
        viewFindViewById.setClickable(true);
        setIconMarginDependOnImageView(z2);
        viewFindViewById2.setVisibility(0);
        setTitle(text);
        setSummary(text2);
        setIcon(drawable);
        setAssignment(text3);
        setAssignIcon(drawable2);
        setWidgetView(resourceId);
        setIconStyle(this.mRadius, this.mIconStyle, this.mHasBorder, this.mIsCustom);
        setEnableState(this, this.mItemEnabled);
    }

    public static void setEnableState(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                setEnableState(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    private void setIconMarginDependOnImageView(boolean z) {
        View view = this.mRootItemView;
        if (view instanceof COUICustomListSelectedLinearLayout) {
            ((COUICustomListSelectedLinearLayout) view).setIconMarginDependOnImageView(z);
        }
    }

    public ImageView getAssignIconView() {
        return this.mAssignIconView;
    }

    public ImageView getIconView() {
        return this.mIconView;
    }

    @Override // androidx.recyclerview.widget.ICOUIBaseListItemView
    public boolean getItemEnabled() {
        return this.mItemEnabled;
    }

    public final View getRootItemView() {
        return this.mRootItemView;
    }

    public final void setAssignIcon(Drawable drawable) {
        COUIRoundImageView cOUIRoundImageView = this.mAssignIconView;
        if (cOUIRoundImageView != null) {
            if (drawable == null) {
                cOUIRoundImageView.setVisibility(8);
            } else {
                cOUIRoundImageView.setImageDrawable(drawable);
                this.mAssignIconView.setVisibility(0);
            }
        }
    }

    public void setAssignRedDotMode(int i) {
        COUIHintRedDot cOUIHintRedDot = this.mAssignRedDotView;
        if (cOUIHintRedDot != null) {
            if (i == 0) {
                cOUIHintRedDot.setVisibility(8);
                return;
            }
            cOUIHintRedDot.mIsLaidOut = true;
            cOUIHintRedDot.setVisibility(0);
            this.mAssignRedDotView.setPointMode(i);
            this.mAssignRedDotView.invalidate();
        }
    }

    public final void setAssignment(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.mAssignView;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            this.mAssignView.setVisibility(0);
        }
    }

    public void setAssignmentColor(int i) {
        if (i != 0) {
            this.mAssignView.setTextColor(i);
        }
    }

    public void setClickableStyle(int i) {
        if (i == 1) {
            this.mRootItemView.setClickable(false);
        } else {
            if (i != 2) {
                return;
            }
            this.mRootItemView.setClickable(true);
        }
    }

    public void setCustomIconRadius(boolean z) throws Resources.NotFoundException {
        this.mIsCustom = z;
        setIconStyle(this.mRadius, this.mIconStyle, this.mHasBorder, z);
    }

    @Deprecated
    public final void setEnable(boolean z) {
        setEnableState(this, z);
    }

    public final void setIcon(Drawable drawable) {
        COUIRoundImageView cOUIRoundImageView = this.mIconView;
        if (drawable == null) {
            cOUIRoundImageView.setVisibility(8);
        } else {
            cOUIRoundImageView.setImageDrawable(drawable);
            this.mIconView.setVisibility(0);
        }
    }

    public void setIconBorderRadius(int i) throws Resources.NotFoundException {
        this.mRadius = i;
        setIconStyle(i, this.mIconStyle, this.mHasBorder, this.mIsCustom);
    }

    public void setIconHasBorder(boolean z) throws Resources.NotFoundException {
        this.mHasBorder = z;
        setIconStyle(this.mRadius, this.mIconStyle, z, this.mIsCustom);
    }

    public void setIconRedDotMode(int i) {
        COUIHintRedDot cOUIHintRedDot = this.mIconRedDotView;
        if (i == 0) {
            cOUIHintRedDot.setVisibility(8);
            return;
        }
        cOUIHintRedDot.mIsLaidOut = true;
        cOUIHintRedDot.setVisibility(0);
        this.mIconRedDotView.setPointMode(i);
        this.mIconRedDotView.invalidate();
    }

    public final void setIconStyle(int i, int i2, boolean z, boolean z2) throws Resources.NotFoundException {
        COUIRoundImageView cOUIRoundImageView = this.mIconView;
        if (z2) {
            cOUIRoundImageView.setHasBorder(z);
            this.mIconView.setBorderRectRadius(0);
            this.mIconView.setType(i2);
            return;
        }
        Drawable drawable = cOUIRoundImageView.getDrawable();
        if (drawable != null && i == 14) {
            i = drawable.getIntrinsicHeight() / 6;
            if (i < getContext().getResources().getDimensionPixelOffset(R.dimen.coui_preference_icon_min_radius)) {
                i = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_preference_icon_min_radius);
            } else if (i > getContext().getResources().getDimensionPixelOffset(R.dimen.coui_preference_icon_max_radius)) {
                i = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_preference_icon_max_radius);
            }
        }
        this.mIconView.setHasBorder(z);
        this.mIconView.setBorderRectRadius(i);
        this.mIconView.setType(i2);
    }

    public final void setItemBackground(Drawable drawable) {
        this.mRootItemView.setBackground(drawable);
    }

    @Override // androidx.recyclerview.widget.ICOUIBaseListItemView
    public void setItemEnabled(boolean z) {
        if (this.mItemEnabled != z) {
            this.mItemEnabled = z;
            setEnableState(this, z);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mRootItemView.setOnClickListener(onClickListener);
    }

    public void setPaddingEnd(int i) {
        View view = this.mRootItemView;
        view.setPaddingRelative(view.getPaddingStart(), this.mRootItemView.getPaddingTop(), i, this.mRootItemView.getPaddingBottom());
    }

    public void setPaddingStart(int i) {
        View view = this.mRootItemView;
        view.setPaddingRelative(i, view.getPaddingTop(), this.mRootItemView.getPaddingEnd(), this.mRootItemView.getPaddingBottom());
    }

    public final void setSummary(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.mSummaryView;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            this.mSummaryView.setVisibility(0);
        }
    }

    public void setSummaryColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mSummaryView.setTextColor(colorStateList);
        }
    }

    public final void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.mTitleView;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            this.mTitleView.setVisibility(0);
        }
    }

    public void setTitleColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mTitleView.setTextColor(colorStateList);
        }
    }

    public final void setWidgetView(int i) {
        ViewGroup viewGroup = this.mWidgetFrame;
        if (viewGroup != null) {
            if (i == 0) {
                viewGroup.setVisibility(8);
                return;
            }
            viewGroup.setVisibility(0);
            this.mWidgetFrame.removeAllViews();
            RelativeLayout.inflate(this.mContext, i, this.mWidgetFrame);
        }
    }

    public void setWidgetView(View view) {
        ViewGroup viewGroup = this.mWidgetFrame;
        if (viewGroup != null) {
            if (view != null) {
                viewGroup.setVisibility(0);
                this.mWidgetFrame.removeAllViews();
                this.mWidgetFrame.addView(view);
                return;
            }
            viewGroup.setVisibility(8);
        }
    }

    public void setIconStyle(int i) throws Resources.NotFoundException {
        if (i == 0 || i == 1) {
            this.mIconStyle = i;
            setIconStyle(this.mRadius, i, this.mHasBorder, this.mIsCustom);
        }
    }

    public COUIBaseListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIBaseListItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIBaseListItemView(Context context) {
        this(context, null);
    }
}
