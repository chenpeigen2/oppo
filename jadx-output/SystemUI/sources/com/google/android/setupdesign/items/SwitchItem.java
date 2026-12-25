package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.android.systemui.R;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.util.ThemeHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SwitchItem extends Item implements CompoundButton.OnCheckedChangeListener {
    public boolean checked;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnCheckedChangeListener {
    }

    public SwitchItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.checked = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudSwitchItem);
        this.checked = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_items_switch;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public void onBindView(View view) {
        super.onBindView(view);
        SwitchCompat switchCompat = (SwitchCompat) view.findViewById(R.id.sud_items_switch);
        switchCompat.setOnCheckedChangeListener(null);
        switchCompat.setChecked(this.checked);
        Context context = view.getContext();
        Logger logger = ThemeHelper.LOG;
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context) && (switchCompat instanceof MaterialSwitch)) {
            ((MaterialSwitch) switchCompat).setThumbIconDrawable(switchCompat.getContext().getDrawable(R.drawable.sud_ic_switch_selector_expressive));
        }
        switchCompat.setOnCheckedChangeListener(this);
        switchCompat.setEnabled(this.enabled);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.checked = z;
        Context context = compoundButton.getContext();
        Logger logger = ThemeHelper.LOG;
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context) && (compoundButton instanceof MaterialSwitch)) {
            ((MaterialSwitch) compoundButton).setThumbIconDrawable(compoundButton.getContext().getDrawable(R.drawable.sud_ic_switch_selector_expressive));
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
