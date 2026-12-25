package com.google.android.setupdesign.items;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.google.android.material.button.MaterialButton;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.FocusIndicatorDrawable;
import com.google.android.setupdesign.items.ItemInflater;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ButtonBarItem extends AbstractItem implements ItemInflater.ItemParent {
    public final ArrayList buttons;
    public boolean visible;

    public ButtonBarItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.buttons = new ArrayList();
        this.visible = true;
    }

    @Override // com.google.android.setupdesign.items.ItemInflater.ItemParent
    public final void addChild(ItemHierarchy itemHierarchy) {
        if (itemHierarchy instanceof ButtonItem) {
            this.buttons.add((ButtonItem) itemHierarchy);
        } else {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Cannot add non-button item to Button Bar");
        }
    }

    @Override // com.google.android.setupdesign.items.AbstractItem, com.google.android.setupdesign.items.AbstractItemHierarchy, com.google.android.setupdesign.items.ItemHierarchy
    public int getCount() {
        return this.visible ? 1 : 0;
    }

    @Override // com.google.android.setupdesign.items.AbstractItem, com.google.android.setupdesign.items.IItem
    public int getLayoutResource() {
        return R.layout.sud_items_button_bar;
    }

    @Override // com.google.android.setupdesign.items.AbstractItemHierarchy
    public int getViewId() {
        return getId();
    }

    @Override // com.google.android.setupdesign.items.IItem
    public final boolean isEnabled() {
        return false;
    }

    @Override // com.google.android.setupdesign.items.IItem
    public final void onBindView(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        linearLayout.removeAllViews();
        ArrayList arrayList = this.buttons;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ButtonItem buttonItem = (ButtonItem) obj;
            Button button = buttonItem.button;
            if (button == null) {
                Context context = linearLayout.getContext();
                if (buttonItem.theme != 0) {
                    context = new ContextThemeWrapper(context, buttonItem.theme);
                }
                Button materialButton = PartnerConfigHelper.isGlifExpressiveEnabled(context) ? new MaterialButton(context, null, R.attr.sucMaterialTonalButtonStyle) : (Button) LayoutInflater.from(context).inflate(R.layout.sud_button, (ViewGroup) null, false);
                buttonItem.button = materialButton;
                materialButton.setOnClickListener(buttonItem);
            } else if (button.getParent() instanceof ViewGroup) {
                ((ViewGroup) buttonItem.button.getParent()).removeView(buttonItem.button);
            }
            buttonItem.button.setEnabled(buttonItem.enabled);
            buttonItem.button.setText(buttonItem.text);
            buttonItem.button.setId(buttonItem.getViewId());
            if (PartnerConfigHelper.isSuwUseFocusRingEnabled(buttonItem.button.getContext())) {
                Button button2 = buttonItem.button;
                button2.setForeground(new FocusIndicatorDrawable.Builder(button2.getContext()).withVerticalPaddingAdjustment(3).withHorizontalPaddingAdjustment(-1).withCornerRadius(999).build());
            }
            Button button3 = buttonItem.button;
            if (button3 instanceof MaterialButton) {
                ((MaterialButton) button3).setIcon(buttonItem.icon);
            } else {
                button3.setCompoundDrawablesWithIntrinsicBounds(buttonItem.icon, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            linearLayout.addView(buttonItem.button);
        }
        view.setId(getViewId());
    }

    public void setVisible(boolean z) {
        if (this.visible == z) {
            return;
        }
        this.visible = z;
        if (z) {
            notifyItemRangeInserted(0, 1);
        } else {
            notifyItemRangeRemoved(0, 1);
        }
    }
}
