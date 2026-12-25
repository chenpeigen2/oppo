package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import android.app.AppOpsManager;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AvControlsChipInteractorImpl$_sensorAccessList$1$listener$1 implements AppOpsManager.OnOpActiveChangedListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // android.app.AppOpsManager.OnOpActiveChangedListener
    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }

    public final void onOpActiveChanged(String str, int i, String str2, String str3, int i2, boolean z, int i3, int i4) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }
}
