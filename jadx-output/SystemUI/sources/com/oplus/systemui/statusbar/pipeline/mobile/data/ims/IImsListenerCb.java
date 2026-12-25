package com.oplus.systemui.statusbar.pipeline.mobile.data.ims;

import android.telephony.ims.feature.MmTelFeature;
import com.android.ims.ImsManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IImsListenerCb {
    default void onImsCapabilitiesStatusChanged(int i, MmTelFeature.MmTelCapabilities mmTelCapabilities, ImsManager imsManager) {
    }

    default void onImsRegistrationStatusChanged(int i, int i2, ImsManager imsManager) {
    }

    default void onImsStatusChanged(int i, int i2, MmTelFeature.MmTelCapabilities mmTelCapabilities, ImsManager imsManager) {
    }
}
