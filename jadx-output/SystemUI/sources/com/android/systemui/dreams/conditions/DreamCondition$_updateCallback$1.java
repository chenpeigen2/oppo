package com.android.systemui.dreams.conditions;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamCondition$_updateCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ DreamCondition this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDreamingStateChanged(boolean z) {
        this.this$0.updateCondition(z);
    }
}
