package com.android.systemui.unfold.updates;

import com.android.systemui.unfold.updates.FoldStateProvider;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceFoldStateProvider f$0;

    public /* synthetic */ DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DeviceFoldStateProvider deviceFoldStateProvider = this.f$0;
        switch (i) {
            case 0:
                if (!deviceFoldStateProvider.isFolded && !deviceFoldStateProvider.isUnfoldHandled) {
                    Iterator it = deviceFoldStateProvider.outputListeners.iterator();
                    while (it.hasNext()) {
                        ((FoldStateProvider.FoldUpdatesListener) it.next()).onUnfoldedScreenAvailable();
                    }
                    deviceFoldStateProvider.isUnfoldHandled = true;
                }
                break;
            case 1:
                deviceFoldStateProvider.isScreenOn = false;
                DeviceFoldStateProvider.access$updateHingeAngleProviderState(deviceFoldStateProvider);
                break;
            default:
                deviceFoldStateProvider.isScreenOn = true;
                DeviceFoldStateProvider.access$updateHingeAngleProviderState(deviceFoldStateProvider);
                break;
        }
        return Unit.INSTANCE;
    }
}
