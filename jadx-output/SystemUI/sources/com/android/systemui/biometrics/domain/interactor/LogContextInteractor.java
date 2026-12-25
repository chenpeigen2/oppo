package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.IBiometricContextListener;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface LogContextInteractor {
    Job addBiometricContextListener(IBiometricContextListener iBiometricContextListener);

    Flow getDisplayState();

    Flow getFoldState();

    Flow isAod();

    Flow isAwake();

    Flow isHardwareIgnoringTouches();
}
