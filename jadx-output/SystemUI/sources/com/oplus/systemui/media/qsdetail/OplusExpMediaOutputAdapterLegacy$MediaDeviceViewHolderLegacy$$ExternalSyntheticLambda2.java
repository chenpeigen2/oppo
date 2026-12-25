package com.oplus.systemui.media.qsdetail;

import android.graphics.drawable.Icon;
import com.android.settingslib.media.MediaDevice;
import com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy f$0;
    public /* synthetic */ MediaDevice f$1;

    @Override // java.lang.Runnable
    public final void run() {
        OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy = this.f$0;
        MediaDevice mediaDevice = this.f$1;
        OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = OplusExpMediaOutputAdapterLegacy.this;
        Icon icon$1 = oplusExpMediaOutputAdapterLegacy.getMController().getDeviceIconCompat(mediaDevice).toIcon$1();
        Executor executor = oplusExpMediaOutputAdapterLegacy.mMainExecutor;
        OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda5 oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda5 = new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda5();
        oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda5.f$0 = mediaDeviceViewHolderLegacy;
        oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda5.f$1 = mediaDevice;
        oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda5.f$2 = icon$1;
        VarHandle.storeStoreFence();
        executor.execute(oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda5);
    }
}
