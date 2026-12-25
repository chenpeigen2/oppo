package com.android.systemui.qs.deprecated.customize;

import android.os.Bundle;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.qs.deprecated.QuickQSPanelController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IQSCustomizerController {
    default void restoreInstanceState(Bundle bundle) {
    }

    default void saveInstanceState(Bundle bundle) {
    }

    void setContainerController(QSContainerController qSContainerController);

    default void setQs(QS qs) {
    }

    default void showWorkTileAnime(int i, boolean z, QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController) {
    }
}
