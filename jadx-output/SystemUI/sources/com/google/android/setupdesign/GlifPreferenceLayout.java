package com.google.android.setupdesign;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.template.RecyclerMixin;
import com.google.android.setupdesign.util.ThemeHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class GlifPreferenceLayout extends GlifRecyclerLayout {
    public GlifPreferenceLayout(Context context) {
        super(context);
    }

    @Override // com.google.android.setupdesign.GlifRecyclerLayout, com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public final ViewGroup findContainer(int i) {
        if (i == 0) {
            i = R.id.sud_layout_content;
        }
        return super.findContainer(i);
    }

    @Override // com.google.android.setupdesign.GlifRecyclerLayout, com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public final View onInflateTemplate(LayoutInflater layoutInflater, int i) {
        if (i == 0) {
            i = GlifLayout.isEmbeddedActivityOnePaneEnabled(getContext()) ? isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_preference_embedded_template : R.layout.sud_glif_preference_embedded_template : isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_preference_template : PartnerConfigHelper.isForceTwoPaneEnabled(getContext()) ? R.layout.sud_glif_preference_template_two_pane : R.layout.sud_glif_preference_template;
        }
        return super.onInflateTemplate(layoutInflater, i);
    }

    @Override // com.google.android.setupdesign.GlifRecyclerLayout, com.google.android.setupcompat.internal.TemplateLayout
    public final void onTemplateInflated() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = PartnerConfigHelper.isForceTwoPaneEnabled(getContext()) ? R.layout.sud_glif_preference_recycler_view_compat_two_pane : R.layout.sud_glif_preference_recycler_view;
        Context context = getContext();
        Logger logger = ThemeHelper.LOG;
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
            i = R.layout.sud_glif_expressive_preference_recycler_view;
        }
        this.recyclerMixin = new RecyclerMixin(this, (RecyclerView) layoutInflaterFrom.inflate(i, (ViewGroup) this, false));
    }

    public GlifPreferenceLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GlifPreferenceLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
