package com.android.systemui.keyguard.data.repository;

import com.android.systemui.biometrics.AuthController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ AuthController $authController;
    public /* synthetic */ int $selectedUserId;

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // com.android.systemui.biometrics.AuthController.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEnrollStateChanged() {
        /*
            r5 = this;
            com.android.systemui.keyguard.data.repository.BiometricType r0 = com.android.systemui.keyguard.data.repository.BiometricType.UNKNOWN
            int r0 = r5.$selectedUserId
            com.android.systemui.biometrics.AuthController r1 = r5.$authController
            com.android.systemui.common.coroutine.ChannelExt r2 = com.android.systemui.common.coroutine.ChannelExt.INSTANCE
            kotlinx.coroutines.channels.ProducerScope r5 = r5.$$this$callbackFlow
            boolean r3 = r1.isFaceAuthEnrolled(r0)
            if (r3 != 0) goto L1f
            java.util.List r3 = r1.mFaceProps
            r4 = 0
            if (r3 != 0) goto L17
            r0 = r4
            goto L1d
        L17:
            com.android.systemui.biometrics.OplusAuthControllerEx r1 = r1.mOplusAuthController
            boolean r0 = r1.isPalmEnrolled(r0)
        L1d:
            if (r0 == 0) goto L20
        L1f:
            r4 = 1
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            java.lang.String r1 = "BiometricsRepositoryImpl"
            java.lang.String r3 = "Face enrollment changed"
            r2.trySendWithFailureLogging(r5, r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1.onEnrollStateChanged():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    @Override // com.android.systemui.biometrics.AuthController.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEnrollmentsChanged(com.android.systemui.keyguard.data.repository.BiometricType r3, int r4, boolean r5) {
        /*
            r2 = this;
            int r4 = r2.$selectedUserId
            com.android.systemui.biometrics.AuthController r5 = r2.$authController
            com.android.systemui.keyguard.data.repository.BiometricType r0 = com.android.systemui.keyguard.data.repository.BiometricType.FACE
            if (r3 != r0) goto L2d
            com.android.systemui.common.coroutine.ChannelExt r3 = com.android.systemui.common.coroutine.ChannelExt.INSTANCE
            kotlinx.coroutines.channels.ProducerScope r2 = r2.$$this$callbackFlow
            boolean r0 = r5.isFaceAuthEnrolled(r4)
            if (r0 != 0) goto L21
            java.util.List r0 = r5.mFaceProps
            r1 = 0
            if (r0 != 0) goto L19
            r4 = r1
            goto L1f
        L19:
            com.android.systemui.biometrics.OplusAuthControllerEx r5 = r5.mOplusAuthController
            boolean r4 = r5.isPalmEnrolled(r4)
        L1f:
            if (r4 == 0) goto L22
        L21:
            r1 = 1
        L22:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            java.lang.String r5 = "BiometricsRepositoryImpl"
            java.lang.String r0 = "Face enrollment changed"
            r3.trySendWithFailureLogging(r2, r4, r5, r0)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1.onEnrollmentsChanged(com.android.systemui.keyguard.data.repository.BiometricType, int, boolean):void");
    }
}
