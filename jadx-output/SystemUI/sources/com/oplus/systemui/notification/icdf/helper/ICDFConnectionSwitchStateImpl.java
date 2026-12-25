package com.oplus.systemui.notification.icdf.helper;

import android.content.Context;
import com.oplus.systemui.common.observer.ICDFSmartConnectionSwitchObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ICDFConnectionSwitchStateImpl implements ICDFConnectionSwitchState {
    private final Context context;

    public ICDFConnectionSwitchStateImpl(Context context) {
        this.context = context;
    }

    @Override // com.oplus.systemui.notification.icdf.helper.ICDFConnectionSwitchState
    public boolean getConnectionPadSwitchOn() {
        ICDFSmartConnectionSwitchObserver companion = ICDFSmartConnectionSwitchObserver.Companion.getInstance();
        if (companion != null) {
            return companion.getConnectionPadSwitchOn();
        }
        return false;
    }

    @Override // com.oplus.systemui.notification.icdf.helper.ICDFConnectionSwitchState
    public boolean getConnectionPcSwitchOn() {
        ICDFSmartConnectionSwitchObserver companion = ICDFSmartConnectionSwitchObserver.Companion.getInstance();
        if (companion != null) {
            return companion.getConnectionPCSwitchOn();
        }
        return false;
    }
}
