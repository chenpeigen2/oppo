package com.android.settingslib.bluetooth;

import com.android.systemui.accessibility.floatingmenu.MenuInfoRepository$$ExternalSyntheticLambda1;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HearingAidDeviceManager$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ MenuInfoRepository$$ExternalSyntheticLambda1 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MenuInfoRepository$$ExternalSyntheticLambda1 menuInfoRepository$$ExternalSyntheticLambda1 = this.f$0;
        int i = this.f$1;
        Map map = HearingAidDeviceManager.mConnectionStatusListeners;
        menuInfoRepository$$ExternalSyntheticLambda1.f$0.mSettingsContentsCallback.mHearingDeviceStatusData.postValue(Integer.valueOf(i));
    }
}
