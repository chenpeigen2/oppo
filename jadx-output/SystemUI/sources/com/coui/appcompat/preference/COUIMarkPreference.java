package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.preference.CheckBoxPreference;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIMarkPreference extends CheckBoxPreference implements COUICardSupportInterface, COUIRecyclerView.ICOUIDividerDecorationInterface {
    public CharSequence mAssignment;
    public int mAssignmentColor;
    public final int mDividerDefaultHorizontalPadding;
    public final boolean mHasBorder;
    public final int mIconStyle;
    public boolean mIsCustom;
    public boolean mIsEnableClickSpan;
    public boolean mIsSupportCardUse;
    public View mItemView;
    public int mMarkStyle;
    public int mRadius;
    public TextView mTitleView;

    public COUIMarkPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mMarkStyle = 0;
        this.mAssignmentColor = 0;
        this.mIsCustom = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMarkPreference, i, i2);
        this.mMarkStyle = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.mAssignment = typedArrayObtainStyledAttributes.getText(0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i, i2);
        typedArrayObtainStyledAttributes2.getBoolean(13, true);
        this.mIsEnableClickSpan = typedArrayObtainStyledAttributes2.getBoolean(7, false);
        this.mIsSupportCardUse = typedArrayObtainStyledAttributes2.getBoolean(25, true);
        this.mIconStyle = typedArrayObtainStyledAttributes2.getInt(8, 1);
        this.mHasBorder = typedArrayObtainStyledAttributes2.getBoolean(21, false);
        this.mRadius = typedArrayObtainStyledAttributes2.getDimensionPixelSize(26, 14);
        this.mAssignmentColor = typedArrayObtainStyledAttributes2.getInt(2, 0);
        typedArrayObtainStyledAttributes2.recycle();
        this.mDividerDefaultHorizontalPadding = getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_divider_default_horizontal_padding);
        setChecked(true);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public final boolean drawDivider() {
        if (!(this.mItemView instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int positionInGroup = COUICardListHelper.getPositionInGroup(this);
        return positionInGroup == 1 || positionInGroup == 2;
    }

    public CharSequence getAssignment() {
        return this.mAssignment;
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

    public int getMarkStyle() {
        return this.mMarkStyle;
    }

    @Override // com.coui.appcompat.preference.COUICardSupportInterface
    public final boolean isSupportCardUse() {
        return this.mIsSupportCardUse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        this.mItemView = preferenceViewHolder.itemView;
        final View viewFindViewById = preferenceViewHolder.findViewById(R.id.coui_tail_mark);
        this.mItemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.coui.appcompat.preference.COUIMarkPreference.1
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, COUIMarkPreference.this.getContext().getResources().getString(R.string.coui_accessibility_select)));
                KeyEvent.Callback callback = viewFindViewById;
                if ((callback instanceof Checkable) && ((Checkable) callback).isChecked()) {
                    accessibilityNodeInfo.setClickable(false);
                    accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                }
            }
        });
        if (viewFindViewById != 0 && (viewFindViewById instanceof Checkable)) {
            if (this.mMarkStyle == 0) {
                viewFindViewById.setVisibility(0);
                ((Checkable) viewFindViewById).setChecked(this.mChecked);
            } else {
                viewFindViewById.setVisibility(8);
            }
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.coui_head_mark);
        if (viewFindViewById2 != 0 && (viewFindViewById2 instanceof Checkable)) {
            if (this.mMarkStyle == 1) {
                viewFindViewById2.setVisibility(0);
                ((Checkable) viewFindViewById2).setChecked(this.mChecked);
            } else {
                viewFindViewById2.setVisibility(8);
            }
        }
        COUIPreferenceUtils.setIconStyle(preferenceViewHolder, getContext(), this.mRadius, this.mHasBorder, this.mIconStyle, this.mIsCustom);
        this.mTitleView = (TextView) preferenceViewHolder.findViewById(android.R.id.title);
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.img_layout);
        View viewFindViewById4 = preferenceViewHolder.findViewById(android.R.id.icon);
        if (viewFindViewById3 != null) {
            if (viewFindViewById4 != null) {
                viewFindViewById3.setVisibility(viewFindViewById4.getVisibility());
            } else {
                viewFindViewById3.setVisibility(8);
            }
        }
        if (this.mIsEnableClickSpan) {
            COUIPreferenceUtils.setSummaryView(getContext(), preferenceViewHolder);
        }
        COUIPreferenceUtils.bindAssignmentView(preferenceViewHolder, this.mAssignment, this.mAssignmentColor);
        COUICardListHelper.setItemCardBackground(COUICardListHelper.getPositionInGroup(this), preferenceViewHolder.itemView);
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

    public void setBorderRectRadius(int i) {
        if (this.mRadius != i) {
            this.mRadius = i;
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

    public void setMarkStyle(int i) {
        this.mMarkStyle = i;
    }

    public COUIMarkPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Preference_COUI_COUIMarkPreference);
    }

    public COUIMarkPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiMarkPreferenceStyle);
    }

    public COUIMarkPreference(Context context) {
        this(context, null);
    }
}
