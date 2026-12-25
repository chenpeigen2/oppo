package com.android.systemui.unfold.updates;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceFoldStateProvider$timeoutRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DeviceFoldStateProvider deviceFoldStateProvider = (DeviceFoldStateProvider) this.this$0;
                deviceFoldStateProvider.notifyFoldUpdate(deviceFoldStateProvider.lastHingeAngle, 2);
                break;
            default:
                ((Function0) this.this$0).invoke();
                break;
        }
    }
}
