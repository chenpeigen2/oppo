package com.oplus.systemui.qs.tiles;

import com.android.systemui.statusbar.policy.RotationLockController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusRotationLockTile$callback$1 implements RotationLockController.RotationLockControllerCallback {
    public /* synthetic */ OplusRotationLockTile this$0;

    @Override // com.android.systemui.statusbar.policy.RotationLockController.RotationLockControllerCallback
    public final void onRotationLockStateChanged(boolean z) {
        this.this$0.refreshState(Boolean.valueOf(z));
    }
}
