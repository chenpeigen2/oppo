package com.android.settingslib.bluetooth;

import com.android.systemui.accessibility.floatingmenu.MenuInfoRepository$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HearingAidDeviceManager$$ExternalSyntheticLambda5 implements BiConsumer {
    public /* synthetic */ int f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.f$0;
        Map map = HearingAidDeviceManager.mConnectionStatusListeners;
        HearingAidDeviceManager$$ExternalSyntheticLambda8 hearingAidDeviceManager$$ExternalSyntheticLambda8 = new HearingAidDeviceManager$$ExternalSyntheticLambda8();
        hearingAidDeviceManager$$ExternalSyntheticLambda8.f$0 = (MenuInfoRepository$$ExternalSyntheticLambda1) obj;
        hearingAidDeviceManager$$ExternalSyntheticLambda8.f$1 = i;
        VarHandle.storeStoreFence();
        ((Executor) obj2).execute(hearingAidDeviceManager$$ExternalSyntheticLambda8);
    }
}
