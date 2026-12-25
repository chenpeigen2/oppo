package com.android.settingslib.devicestate;

import android.provider.Settings;
import com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DeviceStateAutoRotateSettingManagerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DeviceStateAutoRotateSettingManagerImpl f$0;
    public /* synthetic */ DeviceStateAutoRotateSettingManagerImpl.AnonymousClass1 f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DeviceStateAutoRotateSettingManagerImpl deviceStateAutoRotateSettingManagerImpl = this.f$0;
        ((AndroidSecureSettings) deviceStateAutoRotateSettingManagerImpl.mSecureSettings).mContentResolver.registerContentObserver(Settings.Secure.getUriFor("device_state_rotation_lock"), false, this.f$1, -2);
    }
}
