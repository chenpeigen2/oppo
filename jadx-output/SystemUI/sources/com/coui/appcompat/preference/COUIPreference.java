package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.poplist.PreciseClickHelper;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.support.preference.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPreference extends Preference implements COUICardSupportInterface, COUIRecyclerView.ICOUIDividerDecorationInterface {
    public COUIHintRedDot assignRedDot;
    public COUIRoundImageView assignmentIcon;
    public COUIHintRedDot endRedDot;
    public View iconRedDot;
    public Drawable mAssignIconRes;
    public int mAssignRedDotMode;
    public CharSequence mAssignment;
    public int mAssignmentColor;
    public int mClickStyle;
    public final Context mContext;
    public int mCouiSummaryLineLimit;
    public final int mDividerDefaultHorizontalPadding;
    public int mEndRedDotMode;
    public int mEndRedDotNum;
    public final boolean mHasBorder;
    public int mIconRedDotMode;
    public int mIconStyle;
    public boolean mIsBackgroundAnimationEnabled;
    public boolean mIsCustom;
    public boolean mIsEnableClickSpan;
    public boolean mIsSelected;
    public boolean mIsSupportCardUse;
    public View mItemView;
    public Drawable mJumpRes;
    public PreciseClickHelper mPreciseHelper;
    public PreciseClickHelper.OnPreciseClickListener mPreciseListener;
    public int mRadius;
    public boolean mShowDivider;
    public CharSequence mStatusText1;
    public ColorStateList mSummaryTextColor;
    public TextView mSummaryView;
    public ColorStateList mTitleTextColor;
    public TextView mTitleView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements PreciseClickHelper.OnPreciseClickListener {
        public /* synthetic */ COUIPreference this$0;

        @Override // com.coui.appcompat.poplist.PreciseClickHelper.OnPreciseClickListener
        public final void onClick(View view, int i, int i2) {
            this.this$0.mPreciseListener.onClick(view, i, i2);
        }
    }

    public COUIPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mShowDivider = true;
        this.mClickStyle = 0;
        this.mIsSelected = false;
        this.mIsBackgroundAnimationEnabled = true;
        this.mIsCustom = false;
        this.mTitleTextColor = null;
        this.mSummaryTextColor = null;
        this.mCouiSummaryLineLimit = 0;
        this.mContext = context;
        this.mDividerDefaultHorizontalPadding = context.getResources().getDimensionPixelSize(R.dimen.coui_preference_divider_default_horizontal_padding);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i, i2);
        this.mShowDivider = typedArrayObtainStyledAttributes.getBoolean(13, this.mShowDivider);
        this.mIsEnableClickSpan = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.mJumpRes = typedArrayObtainStyledAttributes.getDrawable(17);
        this.mAssignIconRes = typedArrayObtainStyledAttributes.getDrawable(16);
        this.mStatusText1 = typedArrayObtainStyledAttributes.getText(18);
        this.mClickStyle = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.mAssignment = typedArrayObtainStyledAttributes.getText(1);
        this.mAssignmentColor = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.mIconStyle = typedArrayObtainStyledAttributes.getInt(8, 1);
        this.mHasBorder = typedArrayObtainStyledAttributes.getBoolean(21, false);
        this.mRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(26, 14);
        this.mIconRedDotMode = typedArrayObtainStyledAttributes.getInt(22, 0);
        this.mEndRedDotMode = typedArrayObtainStyledAttributes.getInt(19, 0);
        this.mAssignRedDotMode = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.mEndRedDotNum = typedArrayObtainStyledAttributes.getInt(20, 0);
        this.mIsBackgroundAnimationEnabled = typedArrayObtainStyledAttributes.getBoolean(23, true);
        this.mIsSupportCardUse = typedArrayObtainStyledAttributes.getBoolean(25, true);
        if (typedArrayObtainStyledAttributes.getBoolean(12, false)) {
            this.mTitleTextColor = typedArrayObtainStyledAttributes.getColorStateList(27);
            this.mSummaryTextColor = typedArrayObtainStyledAttributes.getColorStateList(14);
        }
        this.mIsCustom = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.mCouiSummaryLineLimit = typedArrayObtainStyledAttributes.getInt(15, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean drawDivider() {
        if (!this.mShowDivider || !(this.mItemView instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int positionInGroup = COUICardListHelper.getPositionInGroup(this);
        return positionInGroup == 1 || positionInGroup == 2;
    }

    public int getAssignRedDotMode() {
        return this.mAssignRedDotMode;
    }

    public CharSequence getAssignment() {
        return this.mAssignment;
    }

    public int getClickStyle() {
        return this.mClickStyle;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public View getDividerEndAlignView() {
        return null;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerEndInset() {
        return this.mDividerDefaultHorizontalPadding;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public View getDividerStartAlignView() {
        return this.mTitleView;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerStartInset() {
        return this.mDividerDefaultHorizontalPadding;
    }

    public int getEndRedDotMode() {
        return this.mEndRedDotMode;
    }

    public int getEndRedDotNum() {
        return this.mEndRedDotNum;
    }

    public int getIconRedDotMode() {
        return this.mIconRedDotMode;
    }

    public int getIconStyle() {
        return this.mIconStyle;
    }

    public boolean getIsSelected() {
        return this.mIsSelected;
    }

    public CharSequence getStatusText1() {
        return this.mStatusText1;
    }

    public final void initPreciseHelper$3() {
        if (this.mItemView == null || this.mPreciseListener == null) {
            return;
        }
        PreciseClickHelper preciseClickHelper = this.mPreciseHelper;
        if (preciseClickHelper != null) {
            preciseClickHelper.unSet();
            this.mPreciseHelper = null;
        }
        View view = this.mItemView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        PreciseClickHelper preciseClickHelper2 = new PreciseClickHelper(view, anonymousClass1);
        this.mPreciseHelper = preciseClickHelper2;
        preciseClickHelper2.setup();
    }

    @Override // com.coui.appcompat.preference.COUICardSupportInterface
    public final boolean isSupportCardUse() {
        return this.mIsSupportCardUse;
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        boolean z;
        super.onBindViewHolder(preferenceViewHolder);
        COUICardListHelper.setItemCardBackground(COUICardListHelper.getPositionInGroup(this), preferenceViewHolder.itemView);
        View view = preferenceViewHolder.itemView;
        if (view instanceof COUICardListSelectedItemLayout) {
            ((COUICardListSelectedItemLayout) view).mConsumeDispatchingEventForState = false;
        }
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.coui_preference);
        boolean z2 = true;
        if (viewFindViewById != null) {
            int i = this.mClickStyle;
            if (i == 1) {
                viewFindViewById.setClickable(false);
            } else if (i == 2) {
                viewFindViewById.setClickable(true);
            }
        }
        this.mItemView = preferenceViewHolder.itemView;
        initPreciseHelper$3();
        View view2 = this.mItemView;
        if (view2 != null) {
            if (view2 instanceof ListSelectedItemLayout) {
                ((ListSelectedItemLayout) view2).setBackgroundAnimationEnabled(this.mIsBackgroundAnimationEnabled);
            }
            View view3 = this.mItemView;
            if (view3 instanceof COUICardListSelectedItemLayout) {
                ((COUICardListSelectedItemLayout) view3).setIsSelected(this.mIsSelected);
            }
        }
        int i2 = this.mAssignmentColor;
        Drawable drawable = this.mJumpRes;
        if (i2 == 0) {
            COUIPreferenceUtils.bindView(preferenceViewHolder, drawable, this.mStatusText1, getAssignment(), 0);
        } else {
            COUIPreferenceUtils.bindView(preferenceViewHolder, drawable, this.mStatusText1, getAssignment(), this.mAssignmentColor);
        }
        getContext();
        ColorStateList colorStateList = this.mTitleTextColor;
        View viewFindViewById2 = preferenceViewHolder.findViewById(android.R.id.title);
        if (viewFindViewById2 != null && colorStateList != null) {
            ((TextView) viewFindViewById2).setTextColor(colorStateList);
        }
        COUIPreferenceUtils.setIconStyle(preferenceViewHolder, getContext(), this.mRadius, this.mHasBorder, this.mIconStyle, this.mIsCustom);
        ColorStateList colorStateList2 = this.mSummaryTextColor;
        TextView textView = (TextView) preferenceViewHolder.findViewById(android.R.id.summary);
        if (textView != null && colorStateList2 != null) {
            textView.setTextColor(colorStateList2);
        }
        if (this.mIsEnableClickSpan) {
            COUIPreferenceUtils.setSummaryView(getContext(), preferenceViewHolder);
        }
        this.mTitleView = (TextView) preferenceViewHolder.findViewById(android.R.id.title);
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(android.R.id.summary);
        this.mSummaryView = textView2;
        if (textView2 != null) {
            int i3 = this.mCouiSummaryLineLimit;
            if (i3 == 0) {
                textView2.setMaxLines(Integer.MAX_VALUE);
                this.mSummaryView.setEllipsize(null);
            } else {
                textView2.setMaxLines(i3);
                this.mSummaryView.setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.iconRedDot = preferenceViewHolder.findViewById(R.id.img_red_dot);
        this.endRedDot = (COUIHintRedDot) preferenceViewHolder.findViewById(R.id.jump_icon_red_dot);
        this.assignRedDot = (COUIHintRedDot) preferenceViewHolder.findViewById(R.id.assignment_red_dot);
        this.assignmentIcon = (COUIRoundImageView) preferenceViewHolder.findViewById(R.id.assignment_icon);
        View view4 = this.iconRedDot;
        if (view4 instanceof COUIHintRedDot) {
            if (this.mIconRedDotMode != 0) {
                ((COUIHintRedDot) view4).mIsLaidOut = true;
                view4.setVisibility(0);
                ((COUIHintRedDot) this.iconRedDot).setPointMode(this.mIconRedDotMode);
                this.iconRedDot.invalidate();
            } else {
                view4.setVisibility(8);
            }
        }
        COUIRoundImageView cOUIRoundImageView = this.assignmentIcon;
        if (cOUIRoundImageView == null) {
            z = false;
        } else {
            Drawable drawable2 = this.mAssignIconRes;
            if (drawable2 != null) {
                cOUIRoundImageView.setImageDrawable(drawable2);
                this.assignmentIcon.setVisibility(0);
                z = true;
            } else {
                cOUIRoundImageView.setVisibility(8);
                z = false;
            }
        }
        if (this.endRedDot != null) {
            int i4 = this.mEndRedDotMode;
            COUIHintRedDot cOUIHintRedDot = this.endRedDot;
            if (i4 != 0) {
                cOUIHintRedDot.mIsLaidOut = true;
                cOUIHintRedDot.setVisibility(0);
                this.endRedDot.setPointMode(this.mEndRedDotMode);
                this.endRedDot.setPointNumber(this.mEndRedDotNum);
                this.endRedDot.invalidate();
                z = true;
            } else {
                cOUIHintRedDot.setVisibility(8);
            }
        }
        if (this.assignRedDot != null) {
            int i5 = this.mAssignRedDotMode;
            COUIHintRedDot cOUIHintRedDot2 = this.assignRedDot;
            if (i5 != 0) {
                cOUIHintRedDot2.mIsLaidOut = true;
                cOUIHintRedDot2.setVisibility(0);
                this.assignRedDot.setPointMode(this.mAssignRedDotMode);
                this.assignRedDot.invalidate();
            } else {
                cOUIHintRedDot2.setVisibility(8);
                z2 = z;
            }
        } else {
            z2 = z;
        }
        COUIHintRedDot cOUIHintRedDot3 = this.assignRedDot;
        if (cOUIHintRedDot3 != null) {
            ((ViewGroup) cOUIHintRedDot3.getParent()).setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // androidx.preference.Preference
    public void onDetached() {
        PreciseClickHelper preciseClickHelper = this.mPreciseHelper;
        if (preciseClickHelper != null) {
            preciseClickHelper.unSet();
            this.mPreciseHelper = null;
        }
        unregisterDependency();
    }

    public void setAssignIconRes(Drawable drawable) {
        if (this.mAssignIconRes != drawable) {
            this.mAssignIconRes = drawable;
            notifyChanged();
        }
    }

    public void setAssignRedDotMode(int i) {
        if (this.mAssignRedDotMode != i) {
            this.mAssignRedDotMode = i;
            notifyChanged();
        }
    }

    public void setAssignment(CharSequence charSequence) {
        if (TextUtils.equals(this.mAssignment, charSequence)) {
            return;
        }
        this.mAssignment = charSequence;
        notifyChanged();
    }

    public void setAssignmentColor(int i) {
        if (this.mAssignmentColor != i) {
            this.mAssignmentColor = i;
            notifyChanged();
        }
    }

    public void setBackgroundAnimationEnabled(boolean z) {
        if (this.mIsBackgroundAnimationEnabled != z) {
            this.mIsBackgroundAnimationEnabled = z;
            notifyChanged();
        }
    }

    public void setBorderRectRadius(int i) {
        if (this.mRadius != i) {
            this.mRadius = i;
            notifyChanged();
        }
    }

    public void setClickStyle(int i) {
        this.mClickStyle = i;
    }

    public void setCouiSummaryLine(int i) {
        if (this.mCouiSummaryLineLimit != i) {
            this.mCouiSummaryLineLimit = i;
            notifyChanged();
        }
    }

    public void setEndRedDotMode(int i) {
        if (this.mEndRedDotMode != i) {
            this.mEndRedDotMode = i;
            notifyChanged();
        }
    }

    public void setEndRedDotNum(int i) {
        if (this.mEndRedDotNum != i) {
            this.mEndRedDotNum = i;
            notifyChanged();
        }
    }

    public void setIconRedDotMode(int i) {
        if (this.mIconRedDotMode != i) {
            this.mIconRedDotMode = i;
            notifyChanged();
        }
    }

    public void setIconStyle(int i) {
        if (i == 0 || i == 1) {
            this.mIconStyle = i;
            notifyChanged();
        }
    }

    public void setIsCustomIconRadius(boolean z) {
        this.mIsCustom = z;
    }

    public void setIsEnableClickSpan(boolean z) {
        this.mIsEnableClickSpan = z;
    }

    @Override // com.coui.appcompat.preference.COUICardSupportInterface
    public void setIsSupportCardUse(boolean z) {
        this.mIsSupportCardUse = z;
    }

    public void setJump(int i) {
        setJump(this.mContext.getResources().getDrawable(i));
    }

    public void setOnPreciseClickListener(PreciseClickHelper.OnPreciseClickListener onPreciseClickListener) {
        this.mPreciseListener = onPreciseClickListener;
        initPreciseHelper$3();
    }

    public void setSelected(boolean z) {
        if (this.mIsSelected != z) {
            this.mIsSelected = z;
            notifyChanged();
        }
    }

    public void setSelectedState(boolean z) {
        this.mIsSelected = z;
    }

    public void setShowDivider(boolean z) {
        if (this.mShowDivider != z) {
            this.mShowDivider = z;
            notifyChanged();
        }
    }

    public void setStatusText1(CharSequence charSequence) {
        if ((charSequence != null || this.mStatusText1 == null) && (charSequence == null || charSequence.equals(this.mStatusText1))) {
            return;
        }
        this.mStatusText1 = charSequence;
        notifyChanged();
    }

    public void setSummaryTextColor(ColorStateList colorStateList) {
        this.mSummaryTextColor = colorStateList;
        notifyChanged();
    }

    public void setTitleColor(ColorStateList colorStateList) {
        if (this.mTitleTextColor != colorStateList) {
            this.mTitleTextColor = colorStateList;
            notifyChanged();
        }
    }

    public void setJump(Drawable drawable) {
        if (this.mJumpRes != drawable) {
            this.mJumpRes = drawable;
            notifyChanged();
        }
    }

    public COUIPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.preferenceStyle);
    }

    public COUIPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIPreference(Context context) {
        this(context, null);
    }
}
