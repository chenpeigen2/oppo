package com.google.android.setupdesign.items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.google.android.setupdesign.view.InfoFooterView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InfoFooterItem extends Item {
    public InfoFooterItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_info_footer_item;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public final boolean isEnabled() {
        return false;
    }

    @Override // com.google.android.setupdesign.items.IItem
    public final boolean isGroupDivider() {
        return true;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public void onBindView(View view) {
        if (view instanceof InfoFooterView) {
            InfoFooterView infoFooterView = (InfoFooterView) view;
            infoFooterView.setTitle(getTitle());
            infoFooterView.setIcon(getIcon());
        }
    }
}
