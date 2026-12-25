package com.android.systemui.biometrics.domain.interactor;

import android.graphics.PointF;
import android.util.Log;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.display.domain.interactor.DisplayTypeInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PeripheralFpsInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PeripheralFpsInteractor";
    private final ConfigurationInteractor configurationInteractor;
    private final DisplayTypeInteractor displayTypeInteractor;
    private final FingerprintPropertyInteractor fingerprintPropertyInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PeripheralFpsInteractor(ConfigurationInteractor configurationInteractor, FingerprintPropertyInteractor fingerprintPropertyInteractor, DisplayTypeInteractor displayTypeInteractor) {
        this.configurationInteractor = configurationInteractor;
        this.fingerprintPropertyInteractor = fingerprintPropertyInteractor;
        this.displayTypeInteractor = displayTypeInteractor;
    }

    public static /* synthetic */ void getLocationForRippleEffect$annotations() {
    }

    public final ConfigurationInteractor getConfigurationInteractor() {
        return this.configurationInteractor;
    }

    public final DisplayTypeInteractor getDisplayTypeInteractor() {
        return this.displayTypeInteractor;
    }

    public final FingerprintPropertyInteractor getFingerprintPropertyInteractor() {
        return this.fingerprintPropertyInteractor;
    }

    public final Flow getLocationForRippleEffect() {
        Log.w(TAG, "locationForRippleEffect should not be used when standalone_fingerprint_lock_screen_ux_fix is disabled");
        return FlowKt.flowOf(new PointF(0.0f, 0.0f));
    }

    public final Flow isSupported() {
        return FlowKt.flowOf(Boolean.FALSE);
    }
}
