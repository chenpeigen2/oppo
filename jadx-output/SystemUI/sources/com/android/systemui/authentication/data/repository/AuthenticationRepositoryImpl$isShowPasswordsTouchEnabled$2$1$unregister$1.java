package com.android.systemui.authentication.data.repository;

import android.content.Context;
import android.text.ShowSecretsSetting;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1$unregister$1 implements Runnable {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context $userContext;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$$this$callbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(ShowSecretsSetting.shouldShowTouchInput(this.$userContext)));
                break;
            default:
                this.$$this$callbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(ShowSecretsSetting.shouldShowPhysicalInput(this.$userContext)));
                break;
        }
    }
}
