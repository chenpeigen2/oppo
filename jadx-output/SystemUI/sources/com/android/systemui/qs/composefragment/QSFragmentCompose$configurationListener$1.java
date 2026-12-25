package com.android.systemui.qs.composefragment;

import android.content.res.Configuration;
import android.view.View;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSFragmentCompose$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ QSFragmentCompose this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        View view = this.this$0.getView();
        if (view != null) {
            view.dispatchConfigurationChanged(configuration);
        }
    }
}
