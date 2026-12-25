package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.util.ThemeHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class CheckBoxItem extends Item implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    public boolean checked;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnCheckedChangeListener {
    }

    public CheckBoxItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.checked = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudCheckBoxItem);
        this.checked = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_items_check_box;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public final void onBindView(View view) {
        super.onBindView(view);
        view.setOnClickListener(this);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.sud_items_check_box);
        Context context = view.getContext();
        Logger logger = ThemeHelper.LOG;
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
            checkBox.setClickable(false);
        }
        checkBox.setOnCheckedChangeListener(null);
        checkBox.setChecked(this.checked);
        checkBox.setOnCheckedChangeListener(this);
        checkBox.setEnabled(this.enabled);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.checked = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.checked = !this.checked;
        ((CheckBox) view.findViewById(R.id.sud_items_check_box)).setChecked(this.checked);
    }

    public void setChecked(boolean z) {
        if (this.checked != z) {
            this.checked = z;
            notifyItemChanged();
        }
    }

    public void setCheckedWithoutNotify(boolean z) {
        if (this.checked != z) {
            this.checked = z;
            notifyItemChanged();
        }
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener) {
    }
}
