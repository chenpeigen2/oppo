package com.android.settingslib.bluetooth.hearingdevices.metrics;

import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HearingDeviceLocalDataManager$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ HearingDeviceLocalDataManager f$0;
    public /* synthetic */ Map f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        HearingDeviceLocalDataManager hearingDeviceLocalDataManager = this.f$0;
        Map map = this.f$1;
        String str = (String) obj;
        HearingDeviceLocalDataManager.Data data = (HearingDeviceLocalDataManager.Data) obj2;
        hearingDeviceLocalDataManager.getClass();
        HearingDeviceLocalDataManager.Data data2 = (HearingDeviceLocalDataManager.Data) map.get(str);
        if ((data2 == null || !data2.equals(data)) && hearingDeviceLocalDataManager.mListener != null) {
            ListeningExecutorService listeningExecutorService = hearingDeviceLocalDataManager.mListenerExecutor;
            HearingDeviceLocalDataManager$$ExternalSyntheticLambda2 hearingDeviceLocalDataManager$$ExternalSyntheticLambda2 = new HearingDeviceLocalDataManager$$ExternalSyntheticLambda2(0);
            hearingDeviceLocalDataManager$$ExternalSyntheticLambda2.f$0 = hearingDeviceLocalDataManager;
            hearingDeviceLocalDataManager$$ExternalSyntheticLambda2.f$1 = str;
            hearingDeviceLocalDataManager$$ExternalSyntheticLambda2.f$2 = data;
            VarHandle.storeStoreFence();
            ((MoreExecutors.ListeningDecorator) listeningExecutorService).execute(hearingDeviceLocalDataManager$$ExternalSyntheticLambda2);
        }
    }
}
