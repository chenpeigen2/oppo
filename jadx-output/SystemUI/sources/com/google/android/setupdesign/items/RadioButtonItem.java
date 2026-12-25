package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.FocusIndicatorDrawable;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.util.ThemeHelper;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class RadioButtonItem extends Item implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    public final AnonymousClass1 accessibilityDelegate;
    public boolean checked;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnCheckedChangeListener {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.setupdesign.items.RadioButtonItem$1] */
    public RadioButtonItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.accessibilityDelegate = new AccessibilityDelegateCompat() { // from class: com.google.android.setupdesign.items.RadioButtonItem.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName("android.widget.RadioButton");
                accessibilityNodeInfoCompat.setCheckable(true);
                RadioButtonItem radioButtonItem = RadioButtonItem.this;
                accessibilityNodeInfoCompat.setChecked(radioButtonItem.checked);
                CharSequence title = radioButtonItem.getTitle();
                CharSequence summary = radioButtonItem.getSummary();
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(title)) {
                    sb.append(title);
                }
                if (!TextUtils.isEmpty(summary)) {
                    if (sb.length() > 0) {
                        sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
                    }
                    sb.append(summary);
                }
                if (sb.length() > 0) {
                    accessibilityNodeInfoCompat.setText(sb.toString());
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i != 16 || RadioButtonItem.this.checked) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                view.performClick();
                return true;
            }
        };
        this.checked = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudRadioButtonItem);
        this.checked = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_items_radio_button;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public final void onBindView(View view) {
        super.onBindView(view);
        view.setOnClickListener(this);
        MaterialRadioButton materialRadioButton = (MaterialRadioButton) view.findViewById(R.id.sud_items_radio_button);
        Context context = view.getContext();
        Logger logger = ThemeHelper.LOG;
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
            materialRadioButton.setClickable(false);
        }
        materialRadioButton.setOnCheckedChangeListener(null);
        materialRadioButton.setChecked(this.checked);
        materialRadioButton.setOnCheckedChangeListener(this);
        materialRadioButton.setEnabled(this.enabled);
        if (PartnerConfigHelper.isSuwUseFocusRingEnabled(view.getContext())) {
            materialRadioButton.setForeground(new FocusIndicatorDrawable.Builder(materialRadioButton.getContext()).withHorizontalOffset(8).withHorizontalPaddingAdjustment(6).withVerticalPaddingAdjustment(6).withCornerRadius(999).build());
        }
        ViewCompat.setAccessibilityDelegate(view, this.accessibilityDelegate);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.checked = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z = this.checked;
        if (!z) {
            this.checked = !z;
            ((MaterialRadioButton) view.findViewById(R.id.sud_items_radio_button)).setChecked(this.checked);
        }
    }

    public void setChecked(boolean z) {
        if (this.checked != z) {
            this.checked = z;
            notifyItemChanged();
        }
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener) {
    }
}
