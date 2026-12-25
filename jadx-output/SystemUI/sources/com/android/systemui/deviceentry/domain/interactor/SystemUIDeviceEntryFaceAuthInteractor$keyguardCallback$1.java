package com.android.systemui.deviceentry.domain.interactor;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SystemUIDeviceEntryFaceAuthInteractor$keyguardCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardBouncerFullyShowingChanged(boolean z) {
        this.this$0.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN, false);
    }
}
