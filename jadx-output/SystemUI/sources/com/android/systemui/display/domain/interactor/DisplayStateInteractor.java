package com.android.systemui.display.domain.interactor;

import android.content.res.Configuration;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DisplayStateInteractor {
    StateFlow getCurrentRotation();

    Flow getDisplayChanges();

    StateFlow isDefaultDisplayOff();

    StateFlow isExtraLargeScreen();

    Flow isFolded();

    StateFlow isInRearDisplayMode();

    StateFlow isLargeScreen();

    StateFlow isWideScreen();

    void onConfigurationChanged(Configuration configuration);
}
