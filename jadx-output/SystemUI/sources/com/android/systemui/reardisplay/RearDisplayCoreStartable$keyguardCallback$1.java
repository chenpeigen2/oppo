package com.android.systemui.reardisplay;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RearDisplayCoreStartable$keyguardCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ RearDisplayCoreStartable this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        this.this$0.keyguardVisible.setValue(Boolean.valueOf(z));
    }
}
