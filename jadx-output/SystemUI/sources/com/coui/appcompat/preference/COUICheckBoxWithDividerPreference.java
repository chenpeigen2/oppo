package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.CheckBoxPreference;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.poplist.PreciseClickHelper;
import com.support.preference.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICheckBoxWithDividerPreference extends CheckBoxPreference implements COUICardSupportInterface, COUIRecyclerView.ICOUIDividerDecorationInterface {
    public CharSequence mAssignment;
    public int mAssignmentColor;
    public LinearLayout mCheckBoxLayout;
    public final int mDividerDefaultHorizontalPadding;
    public boolean mIsSupportCardUse;
    public View mItemView;
    public LinearLayout mMainLayout;
    public PreciseClickHelper mPreciseHelper;
    public PreciseClickHelper.OnPreciseClickListener mPreciseListener;
    public TextView mTitleView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUICheckBoxWithDividerPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUICheckBoxWithDividerPreference this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        private final void onClick$com$coui$appcompat$preference$COUICheckBoxWithDividerPreference$1(View view) {
        }

        private final void onClick$com$coui$appcompat$preference$COUICheckBoxWithDividerPreference$4(View view) {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 1:
                    this.this$0.onClick();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUICheckBoxWithDividerPreference$3, reason: invalid class name */
    public final class AnonymousClass3 implements PreciseClickHelper.OnPreciseClickListener {
        public /* synthetic */ COUICheckBoxWithDividerPreference this$0;

        @Override // com.coui.appcompat.poplist.PreciseClickHelper.OnPreciseClickListener
        public final void onClick(View view, int i, int i2) {
            this.this$0.mPreciseListener.onClick(view, i, i2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMainLayoutClickListener {
    }

    public COUICheckBoxWithDividerPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mAssignmentColor = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreference, i, i2);
        this.mAssignment = typedArrayObtainStyledAttributes.getText(0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i, i2);
        this.mIsSupportCardUse = typedArrayObtainStyledAttributes2.getBoolean(25, true);
        this.mAssignmentColor = typedArrayObtainStyledAttributes.getInt(2, 0);
        typedArrayObtainStyledAttributes2.recycle();
        this.mDividerDefaultHorizontalPadding = getContext().getResources().getDimensionPixelSize(R.dimen.coui_preference_divider_default_horizontal_padding);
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
    public /* bridge */ /* synthetic */ View getDividerEndAlignView() {
        return super.getDividerEndAlignView();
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

    public OnMainLayoutClickListener getOnMainLayoutClickListener() {
        return null;
    }

    public final void initPreciseHelper() {
        if (this.mMainLayout == null || this.mPreciseListener == null) {
            return;
        }
        PreciseClickHelper preciseClickHelper = this.mPreciseHelper;
        if (preciseClickHelper != null) {
            preciseClickHelper.unSet();
            this.mPreciseHelper = null;
        }
        LinearLayout linearLayout = this.mMainLayout;
        if (linearLayout != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            linearLayout.setOnClickListener(anonymousClass1);
        }
        LinearLayout linearLayout2 = this.mMainLayout;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        PreciseClickHelper preciseClickHelper2 = new PreciseClickHelper(linearLayout2, anonymousClass3);
        this.mPreciseHelper = preciseClickHelper2;
        preciseClickHelper2.setup();
    }

    @Override // com.coui.appcompat.preference.COUICardSupportInterface
    public final boolean isSupportCardUse() {
        return this.mIsSupportCardUse;
    }

    @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        LinearLayout linearLayout = (LinearLayout) preferenceViewHolder.itemView.findViewById(R.id.main_layout);
        this.mMainLayout = linearLayout;
        View view = preferenceViewHolder.itemView;
        if ((view instanceof COUICardListSelectedItemLayout) && linearLayout != null) {
            ((COUICardListSelectedItemLayout) view).setMainLayoutToSetExtraPadding(linearLayout);
        }
        this.mItemView = preferenceViewHolder.itemView;
        View viewFindViewById = preferenceViewHolder.findViewById(android.R.id.checkbox);
        View viewFindViewById2 = preferenceViewHolder.findViewById(android.R.id.icon);
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.img_layout);
        if (viewFindViewById3 != null) {
            if (viewFindViewById2 != null) {
                viewFindViewById3.setVisibility(viewFindViewById2.getVisibility());
            } else {
                viewFindViewById3.setVisibility(8);
            }
        }
        int i = 0;
        if (viewFindViewById != null && (viewFindViewById instanceof COUICheckBox)) {
            ((COUICheckBox) viewFindViewById).setState(this.mChecked ? 2 : 0);
        }
        this.mTitleView = (TextView) preferenceViewHolder.findViewById(android.R.id.title);
        initPreciseHelper();
        LinearLayout linearLayout2 = this.mMainLayout;
        if (linearLayout2 != null) {
            if (this.mPreciseListener == null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                linearLayout2.setOnClickListener(anonymousClass1);
            }
            this.mMainLayout.setClickable(this.mSelectable);
        }
        LinearLayout linearLayout3 = (LinearLayout) preferenceViewHolder.itemView.findViewById(R.id.check_box_layout);
        this.mCheckBoxLayout = linearLayout3;
        if (linearLayout3 != null) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.this$0 = this;
            VarHandle.storeStoreFence();
            linearLayout3.setOnClickListener(anonymousClass12);
            this.mCheckBoxLayout.setClickable(this.mSelectable);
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

    @Override // com.coui.appcompat.preference.COUICardSupportInterface
    public void setIsSupportCardUse(boolean z) {
        this.mIsSupportCardUse = z;
    }

    public void setOnMainLayoutListener(OnMainLayoutClickListener onMainLayoutClickListener) {
    }

    public void setOnPreciseClickListener(PreciseClickHelper.OnPreciseClickListener onPreciseClickListener) {
        this.mPreciseListener = onPreciseClickListener;
        initPreciseHelper();
    }

    public COUICheckBoxWithDividerPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiCheckBoxWithDividerPreferenceStyle);
    }

    public COUICheckBoxWithDividerPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Preference_COUI_COUICheckBoxWithDividerPreference);
    }

    public COUICheckBoxWithDividerPreference(Context context) {
        this(context, null);
    }
}
