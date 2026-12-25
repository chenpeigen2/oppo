package com.oplus.systemui.qs.scenario.domain.tile;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogPage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileInlineProvider$navigationToDetail$detailPage$1 implements ViewDialogPage {
    public String id;
    public /* synthetic */ ScenarioTileInlineProvider this$0;

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogPage, com.oplusos.systemui.common.viewdialog.model.DialogPage
    public String getId() {
        return this.id;
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogPage
    public /* bridge */ /* synthetic */ void onConfigurationChanged(View view, Configuration configuration) {
        super.onConfigurationChanged(view, configuration);
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogPage
    public final View onCreatePageView(Context context, ViewDialogNavigation viewDialogNavigation) {
        return ScenarioTileInlineProvider.access$createInlinePageView(this.this$0, context);
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogPage
    public /* bridge */ /* synthetic */ void updateConfiguration(View view, Configuration configuration) {
        super.updateConfiguration(view, configuration);
    }
}
