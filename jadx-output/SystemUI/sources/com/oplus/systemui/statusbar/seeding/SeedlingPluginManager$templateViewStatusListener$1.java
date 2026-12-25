package com.oplus.systemui.statusbar.seeding;

import android.os.Bundle;
import com.android.systemui.plugins.template.ITemplateViewWrapper;
import com.android.systemui.plugins.template.TemplateProxy;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingPluginManager$templateViewStatusListener$1 implements TemplateProxy.Listener {
    @Override // com.android.systemui.plugins.template.TemplateProxy.Listener
    public final void onLoadFailure(int i, String str) {
    }

    @Override // com.android.systemui.plugins.template.TemplateProxy.Listener
    public final void onLoadSuccess(ITemplateViewWrapper iTemplateViewWrapper) {
        LogUtil.i$default(LogUtil.TAG_AOD, "SeedlingPluginManager", "onLoadSuccess. view:" + iTemplateViewWrapper, null, 8);
    }

    @Override // com.android.systemui.plugins.template.TemplateProxy.Listener
    public final void onStatusChanged(String str, Bundle bundle) {
    }

    @Override // com.android.systemui.plugins.template.TemplateProxy.Listener
    public final void onUpdateFailure(int i, String str) {
    }

    @Override // com.android.systemui.plugins.template.TemplateProxy.Listener
    public final void onUpdateSuccess() {
    }
}
