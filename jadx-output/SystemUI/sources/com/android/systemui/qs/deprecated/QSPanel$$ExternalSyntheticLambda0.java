package com.android.systemui.qs.deprecated;

import android.content.res.Configuration;
import com.android.systemui.qs.deprecated.QSPanel;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSPanel$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ Configuration f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Configuration configuration = this.f$0;
        int i = QSPanel.$r8$clinit;
        ((QSPanelControllerBase$$ExternalSyntheticLambda1) ((QSPanel.OnConfigurationChangedListener) obj)).f$0.mConfigurationListener.onConfigChanged(configuration);
    }
}
