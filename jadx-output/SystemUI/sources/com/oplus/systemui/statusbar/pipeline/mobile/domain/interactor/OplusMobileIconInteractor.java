package com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor;

import java.io.PrintWriter;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusMobileIconInteractor {
    void dump(PrintWriter printWriter, String[] strArr, int i);

    StateFlow getOplusDataConnected();

    StateFlow getOplusIMSModel();

    StateFlow getOplusIsLteType();

    StateFlow getOplusIsNrType();
}
