package com.google.android.setupdesign.items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.util.DescriptionStyler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated
/* loaded from: classes7.dex */
public class DescriptionItem extends Item {
    public boolean partnerDescriptionHeavyStyle;
    public boolean partnerDescriptionLightStyle;

    public DescriptionItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.partnerDescriptionHeavyStyle = false;
        this.partnerDescriptionLightStyle = false;
    }

    @Override // com.google.android.setupdesign.items.Item, com.google.android.setupdesign.items.IItem
    public final void onBindView(View view) {
        super.onBindView(view);
        TextView textView = (TextView) view.findViewById(R.id.sud_items_title);
        if (this.partnerDescriptionHeavyStyle) {
            DescriptionStyler.applyPartnerCustomizationHeavyStyle(textView);
        } else if (this.partnerDescriptionLightStyle) {
            DescriptionStyler.applyPartnerCustomizationLightStyle(textView);
        }
    }

    public void setPartnerDescriptionStyle(FrameLayout frameLayout) {
        if (frameLayout instanceof GlifLayout) {
            this.partnerDescriptionHeavyStyle = ((GlifLayout) frameLayout).shouldApplyPartnerHeavyThemeResource();
        }
        if (frameLayout instanceof PartnerCustomizationLayout) {
            this.partnerDescriptionLightStyle = ((PartnerCustomizationLayout) frameLayout).shouldApplyPartnerResource();
        }
        notifyItemChanged();
    }
}
