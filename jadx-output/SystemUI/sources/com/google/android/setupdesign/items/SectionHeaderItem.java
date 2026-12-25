package com.google.android.setupdesign.items;

import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupdesign.util.LayoutStyler;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SectionHeaderItem extends Item {
    @Override // com.google.android.setupdesign.items.Item
    public int getDefaultLayoutResource() {
        return R.layout.sud_items_section_header;
    }

    @Override // com.google.android.setupdesign.items.IItem
    public final boolean isGroupDivider() {
        return true;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public final void onBindView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.sud_items_title);
        if (getTitleColor() != 0) {
            textView.setTextColor(getTitleColor());
        }
        textView.setText(getTitle());
        TextView textView2 = (TextView) view.findViewById(R.id.sud_items_summary);
        CharSequence summary = getSummary();
        if (summary == null || summary.length() <= 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(summary);
            textView2.setVisibility(0);
        }
        view.setId(getViewId());
        view.findViewById(R.id.sud_items_icon_container).setVisibility(8);
        view.setContentDescription(getContentDescription());
        view.setClickable(false);
        view.setFocusable(false);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        new ViewCompat.AnonymousClass2(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 2).set(view, Boolean.TRUE);
        if (PartnerConfigHelper.isGlifExpressiveEnabled(view.getContext())) {
            return;
        }
        LayoutStyler.applyPartnerCustomizationLayoutPaddingStyle(view);
    }
}
