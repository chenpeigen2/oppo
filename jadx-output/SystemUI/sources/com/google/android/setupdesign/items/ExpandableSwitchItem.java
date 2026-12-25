package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.util.LayoutStyler;
import com.google.android.setupdesign.view.CheckableLinearLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ExpandableSwitchItem extends SwitchItem implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    public final AnonymousClass1 accessibilityDelegate;
    public final boolean canExpanded;
    public CharSequence collapsedSummary;
    public final int contentContainerTalkbackId;
    public CharSequence expandedSummary;
    public boolean isExpanded;
    public final boolean isSwitchItem;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.setupdesign.items.ExpandableSwitchItem$1] */
    public ExpandableSwitchItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isExpanded = false;
        this.canExpanded = true;
        this.isSwitchItem = true;
        this.contentContainerTalkbackId = View.generateViewId();
        this.accessibilityDelegate = new AccessibilityDelegateCompat() { // from class: com.google.android.setupdesign.items.ExpandableSwitchItem.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                int id = view.getId();
                ExpandableSwitchItem expandableSwitchItem = ExpandableSwitchItem.this;
                if (id == R.id.sud_items_summary_container) {
                    accessibilityNodeInfoCompat.setUniqueId(Integer.toString(expandableSwitchItem.contentContainerTalkbackId));
                }
                accessibilityNodeInfoCompat.addAction(expandableSwitchItem.isExpanded ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i != 262144 && i != 524288) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                ExpandableSwitchItem.this.setExpanded(!r1.isExpanded);
                return true;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudExpandableSwitchItem);
        this.collapsedSummary = typedArrayObtainStyledAttributes.getText(0);
        this.expandedSummary = typedArrayObtainStyledAttributes.getText(1);
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
            setLayoutResource(R.layout.sud_items_expandable_switch_expressive);
            setIconGravity(typedArrayObtainStyledAttributes.getInt(7, 16));
        } else {
            setIconGravity(typedArrayObtainStyledAttributes.getInt(7, 48));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public CharSequence getCollapsedSummary() {
        return this.collapsedSummary;
    }

    @Override // com.google.android.setupdesign.items.SwitchItem, com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_items_expandable_switch;
    }

    public CharSequence getExpandedSummary() {
        return this.expandedSummary;
    }

    @Override // com.google.android.setupdesign.items.Item
    public CharSequence getSummary() {
        return this.isExpanded ? getExpandedSummary() : getCollapsedSummary();
    }

    @Override // com.google.android.setupdesign.items.SwitchItem, com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public final void onBindView(View view) {
        super.onBindView(view);
        view.setClickable(false);
        if (PartnerConfigHelper.isGlifExpressiveEnabled(view.getContext())) {
            View viewFindViewById = view.findViewById(R.id.sud_items_more_info);
            View viewFindViewById2 = view.findViewById(R.id.sud_items_summary_container);
            if (viewFindViewById2 != null) {
                if (this.canExpanded) {
                    viewFindViewById2.setOnClickListener(this);
                }
                ViewCompat.setAccessibilityDelegate(viewFindViewById2, this.accessibilityDelegate);
            }
            if (viewFindViewById != null && !this.canExpanded) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById3 = view.findViewById(R.id.sud_items_switch);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(this.isSwitchItem ? 0 : 4);
            }
        } else {
            View viewFindViewById4 = view.findViewById(R.id.sud_items_expandable_switch_content);
            viewFindViewById4.setOnClickListener(this);
            if (viewFindViewById4 instanceof CheckableLinearLayout) {
                CheckableLinearLayout checkableLinearLayout = (CheckableLinearLayout) viewFindViewById4;
                checkableLinearLayout.setChecked(this.isExpanded);
                checkableLinearLayout.setAccessibilityLiveRegion(this.isExpanded ? 1 : 0);
                ViewCompat.setAccessibilityDelegate(checkableLinearLayout, this.accessibilityDelegate);
            }
            LayoutStyler.applyPartnerCustomizationLayoutPaddingStyle(viewFindViewById4);
        }
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(new int[]{android.R.attr.textColorPrimary});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        if (colorStateList != null) {
            TextView textView = (TextView) view.findViewById(R.id.sud_items_title);
            for (Drawable drawable : textView.getCompoundDrawables()) {
                if (drawable != null) {
                    drawable.setColorFilter(colorStateList.getDefaultColor(), PorterDuff.Mode.SRC_IN);
                }
            }
            for (Drawable drawable2 : textView.getCompoundDrawablesRelative()) {
                if (drawable2 != null) {
                    drawable2.setColorFilter(colorStateList.getDefaultColor(), PorterDuff.Mode.SRC_IN);
                }
            }
        }
        view.setFocusable(false);
        TextView textView2 = (TextView) view.findViewById(R.id.sud_items_more_info);
        if (textView2 != null) {
            if (this.isExpanded) {
                textView2.setText(R.string.sud_less_info);
            } else {
                textView2.setText(R.string.sud_more_info);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (!PartnerConfigHelper.isGlifExpressiveEnabled(view.getContext())) {
            setExpanded(!this.isExpanded);
            return;
        }
        if (view.getId() == R.id.sud_items_summary_container) {
            setExpanded(!this.isExpanded);
            TextView textView = (TextView) view.findViewById(R.id.sud_items_summary);
            if (textView != null) {
                textView.setText(getSummary());
            }
            TextView textView2 = (TextView) view.findViewById(R.id.sud_items_more_info);
            if (textView2 != null) {
                if (this.isExpanded) {
                    textView2.setText(R.string.sud_less_info);
                } else {
                    textView2.setText(R.string.sud_more_info);
                }
            }
        }
    }

    public void setCollapsedSummary(CharSequence charSequence) {
        this.collapsedSummary = charSequence;
        if (this.isExpanded) {
            return;
        }
        notifyChanged();
    }

    public void setExpanded(boolean z) {
        if (this.isExpanded == z) {
            return;
        }
        this.isExpanded = z;
        notifyItemChanged();
    }

    public void setExpandedSummary(CharSequence charSequence) {
        this.expandedSummary = charSequence;
        if (this.isExpanded) {
            notifyChanged();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.setupdesign.items.ExpandableSwitchItem$1] */
    public ExpandableSwitchItem(Context context) {
        this.checked = false;
        this.isExpanded = false;
        this.canExpanded = true;
        this.isSwitchItem = true;
        this.contentContainerTalkbackId = View.generateViewId();
        this.accessibilityDelegate = new AccessibilityDelegateCompat() { // from class: com.google.android.setupdesign.items.ExpandableSwitchItem.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                int id = view.getId();
                ExpandableSwitchItem expandableSwitchItem = ExpandableSwitchItem.this;
                if (id == R.id.sud_items_summary_container) {
                    accessibilityNodeInfoCompat.setUniqueId(Integer.toString(expandableSwitchItem.contentContainerTalkbackId));
                }
                accessibilityNodeInfoCompat.addAction(expandableSwitchItem.isExpanded ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i != 262144 && i != 524288) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                ExpandableSwitchItem.this.setExpanded(!r1.isExpanded);
                return true;
            }
        };
        if (!PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
            setIconGravity(48);
        } else {
            setLayoutResource(R.layout.sud_items_expandable_switch_expressive);
            setIconGravity(16);
        }
    }
}
