package com.oplus.systemui.qs.scenario.domain.adapter;

import android.view.View;
import com.oplus.systemui.privacy.dialog.QSPrivacyDialogElement;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrivacyDialogHomePageAdapter$clickListener$1 implements View.OnClickListener {
    public /* synthetic */ PrivacyDialogHomePageAdapter this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        QSPrivacyDialogElement qSPrivacyDialogElement = tag instanceof QSPrivacyDialogElement ? (QSPrivacyDialogElement) tag : null;
        if (qSPrivacyDialogElement == null) {
            LogUtil.e$default(LogUtil.TAG_QS, "PrivacyDialogHomePageAdapter", "onClick: element is null, ignore", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, "PrivacyDialogHomePageAdapter", "onClick: navigate to detail page for " + qSPrivacyDialogElement, null, 8);
        FeatureOption.INSTANCE.getClass();
        boolean zIsExpRegion = FeatureOption.isExpRegion();
        PrivacyDialogHomePageAdapter privacyDialogHomePageAdapter = this.this$0;
        if (zIsExpRegion) {
            privacyDialogHomePageAdapter.navigation.navigateTo(this.this$0.detailPageAdapterFactory.create(this.this$0.navigation, qSPrivacyDialogElement));
        } else {
            privacyDialogHomePageAdapter.navigation.startActivity(qSPrivacyDialogElement.getPackageName(), qSPrivacyDialogElement.getNavigationIntent(), qSPrivacyDialogElement.getUserId(), view);
        }
    }
}
