package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.SwitchPreference;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.support.preference.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUISwitchPreference extends SwitchPreference implements COUICardSupportInterface, COUIRecyclerView.ICOUIDividerDecorationInterface {
    public CharSequence mAssignment;
    public int mAssignmentColor;
    public final int mDividerDefaultHorizontalPadding;
    public final boolean mHasBorder;
    public boolean mHasRedDot;
    public final int mIconStyle;
    public boolean mIsCustom;
    public boolean mIsEnableClickSpan;
    public boolean mIsSupportCardUse;
    public View mItemView;
    public final Listener mListener;
    public int mRadius;
    public int mSwitchBarCheckedColor;
    public COUISwitch mSwitchView;
    public CharSequence mTitle;
    public TextView mTitleView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Listener implements CompoundButton.OnCheckedChangeListener {
        public /* synthetic */ COUISwitchPreference this$0;

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            COUISwitchPreference cOUISwitchPreference = this.this$0;
            if (cOUISwitchPreference.mChecked == z) {
                return;
            }
            if (cOUISwitchPreference.getOnPreferenceChangeListener() == null ? true : cOUISwitchPreference.getOnPreferenceChangeListener().onPreferenceChange(cOUISwitchPreference, Boolean.valueOf(z))) {
                this.this$0.setChecked(z);
            } else {
                compoundButton.setChecked(!z);
            }
        }
    }

    public COUISwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        Listener listener = new Listener();
        listener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mListener = listener;
        this.mAssignmentColor = 0;
        this.mIsCustom = false;
        this.mSwitchBarCheckedColor = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i, i2);
        this.mIsEnableClickSpan = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.mAssignment = typedArrayObtainStyledAttributes.getText(1);
        this.mAssignmentColor = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.mIsSupportCardUse = typedArrayObtainStyledAttributes.getBoolean(25, true);
        this.mIconStyle = typedArrayObtainStyledAttributes.getInt(8, 1);
        this.mHasBorder = typedArrayObtainStyledAttributes.getBoolean(21, false);
        this.mRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(26, 14);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUISwitchPreference, i, i2);
        this.mHasRedDot = typedArrayObtainStyledAttributes2.getBoolean(0, false);
        typedArrayObtainStyledAttributes2.recycle();
        this.mDividerDefaultHorizontalPadding = getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_divider_default_horizontal_padding);
        this.mTitle = getTitle();
        context.getResources().getDimensionPixelOffset(R.dimen.coui_dot_diameter_small);
        context.getResources().getDimensionPixelOffset(R.dimen.coui_switch_preference_dot_margin_start);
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

    @Override // com.coui.appcompat.preference.COUICardSupportInterface
    public final boolean isSupportCardUse() {
        return this.mIsSupportCardUse;
    }

    @Override // androidx.preference.SwitchPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        this.mItemView = preferenceViewHolder.itemView;
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.coui_preference);
        if (viewFindViewById != null) {
            viewFindViewById.setSoundEffectsEnabled(false);
            viewFindViewById.setHapticFeedbackEnabled(false);
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(android.R.id.switch_widget);
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.jump_icon_red_dot);
        if (viewFindViewById2 instanceof COUISwitch) {
            COUISwitch cOUISwitch = (COUISwitch) viewFindViewById2;
            cOUISwitch.setOnCheckedChangeListener(this.mListener);
            cOUISwitch.setVerticalScrollBarEnabled(false);
            this.mSwitchView = cOUISwitch;
            int i = this.mSwitchBarCheckedColor;
            if (i != -1) {
                cOUISwitch.setBarCheckedColor(i);
            }
            View view = this.mItemView;
            if (view != null) {
                COUISwitchPreference$$ExternalSyntheticLambda0 cOUISwitchPreference$$ExternalSyntheticLambda0 = new COUISwitchPreference$$ExternalSyntheticLambda0();
                cOUISwitchPreference$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                view.setOnTouchListener(new COUISwitchTouchEventDelegate(cOUISwitch, view, cOUISwitchPreference$$ExternalSyntheticLambda0));
            }
        }
        super.onBindViewHolder(preferenceViewHolder);
        if (this.mIsEnableClickSpan) {
            COUIPreferenceUtils.setSummaryView(getContext(), preferenceViewHolder);
        }
        COUIPreferenceUtils.setIconStyle(preferenceViewHolder, getContext(), this.mRadius, this.mHasBorder, this.mIconStyle, this.mIsCustom);
        View viewFindViewById4 = preferenceViewHolder.findViewById(R.id.img_layout);
        View viewFindViewById5 = preferenceViewHolder.itemView.findViewById(android.R.id.icon);
        if (viewFindViewById4 != null) {
            if (viewFindViewById5 != null) {
                viewFindViewById4.setVisibility(viewFindViewById5.getVisibility());
            } else {
                viewFindViewById4.setVisibility(8);
            }
        }
        TextView textView = (TextView) preferenceViewHolder.findViewById(android.R.id.title);
        this.mTitleView = textView;
        textView.setText(this.mTitle);
        if (viewFindViewById3 != null) {
            if (this.mHasRedDot) {
                COUIHintRedDot cOUIHintRedDot = (COUIHintRedDot) viewFindViewById3;
                cOUIHintRedDot.mIsLaidOut = true;
                viewFindViewById3.setVisibility(0);
                cOUIHintRedDot.setPointMode(1);
            } else {
                viewFindViewById3.setVisibility(8);
            }
            viewFindViewById3.invalidate();
        }
        COUIPreferenceUtils.bindAssignmentView(preferenceViewHolder, this.mAssignment, this.mAssignmentColor);
        COUICardListHelper.setItemCardBackground(COUICardListHelper.getPositionInGroup(this), preferenceViewHolder.itemView);
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void onClick() {
        COUISwitch cOUISwitch = this.mSwitchView;
        if (cOUISwitch == null || !(cOUISwitch.mIsDraggingStarted || cOUISwitch.mIsAttachAnimRunning)) {
            setPlaySound(true);
            setPerformFeedBack(true);
            super.onClick();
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

    public void setBorderRectRadius(int i) {
        if (this.mRadius != i) {
            this.mRadius = i;
            notifyChanged();
        }
    }

    public void setHasRedDot(boolean z) {
        if (this.mHasRedDot != z) {
            this.mHasRedDot = z;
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

    public void setPerformFeedBack(boolean z) {
        COUISwitch cOUISwitch = this.mSwitchView;
        if (cOUISwitch != null) {
            cOUISwitch.setTactileFeedbackEnabled(z);
        }
    }

    public void setPlaySound(boolean z) {
        COUISwitch cOUISwitch = this.mSwitchView;
        if (cOUISwitch != null) {
            cOUISwitch.setShouldPlaySound(z);
        }
    }

    public final void setSwitchBarCheckedColor(int i) {
        this.mSwitchBarCheckedColor = i;
    }

    @Override // androidx.preference.Preference
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.mTitle = getTitle();
    }

    public COUISwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.switchPreferenceStyle);
    }

    public COUISwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUISwitchPreference(Context context) {
        this(context, null);
    }
}
