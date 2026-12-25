package com.android.systemui.shared.rotation;

import android.content.Intent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RotationButtonController$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ RotationButtonController f$0;
    public /* synthetic */ Intent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RotationButtonController rotationButtonController = this.f$0;
        Intent intent = this.f$1;
        rotationButtonController.getClass();
        if (intent == null) {
            return;
        }
        rotationButtonController.mDocked = intent.getIntExtra("android.intent.extra.DOCK_STATE", 0) != 0;
    }
}
