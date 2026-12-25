package com.oplus.systemui.keyguard.clockstyle;

import android.os.IBinder;
import com.oplus.keyguard.IOplusKeyguardStyleServiceCallback;
import com.oplus.systemui.aod.display.SmoothTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class KeyguardStyleServiceCallbackImpl implements IOplusKeyguardStyleServiceCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardStyleServiceCallbackImpl";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    @Override // com.oplus.keyguard.IOplusKeyguardStyleServiceCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCall(java.lang.String r12, android.os.Bundle r13) {
        /*
            r11 = this;
            if (r12 == 0) goto Lc1
            int r0 = r12.hashCode()
            r1 = -1421617188(0xffffffffab43d7dc, float:-6.957748E-13)
            r2 = 6
            r3 = 5
            r4 = 4
            r5 = 1
            r6 = 3
            r7 = 2
            java.lang.String r8 = "anim"
            java.lang.String r9 = "uiState"
            r10 = 0
            if (r0 == r1) goto L85
            r1 = -1360543304(0xffffffffaee7c1b8, float:-1.0539075E-10)
            if (r0 == r1) goto L61
            r1 = 2098392406(0x7d12ed56, float:1.2206225E37)
            if (r0 == r1) goto L23
            goto Lc1
        L23:
            java.lang.String r0 = "onUiStateChanged"
            boolean r12 = r12.equals(r0)
            if (r12 != 0) goto L2e
            goto Lc1
        L2e:
            if (r13 == 0) goto Lc1
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r12 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE
            int r0 = r13.getInt(r9, r10)
            boolean r13 = r13.getBoolean(r8, r10)
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r1 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.KEYGUARD
            if (r0 != r7) goto L40
        L3e:
            r12 = r1
            goto L5d
        L40:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r7 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.WORKSHOP_AOD
            if (r0 != r6) goto L46
            r12 = r7
            goto L5d
        L46:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r6 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.UNLOCK
            if (r0 != r5) goto L4c
            r12 = r6
            goto L5d
        L4c:
            if (r0 != 0) goto L4f
            goto L5d
        L4f:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r12 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.NORMAL_AOD
            if (r0 != r4) goto L54
            goto L5d
        L54:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r12 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD
            if (r0 != r3) goto L59
            goto L5d
        L59:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r12 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.AOD_OFF
            if (r0 != r2) goto L3e
        L5d:
            r11.onUiStateChanged(r12, r13)
            return
        L61:
            java.lang.String r0 = "requestUiDeBurnin"
            boolean r12 = r12.equals(r0)
            if (r12 != 0) goto L6b
            goto Lc1
        L6b:
            if (r13 == 0) goto Lc1
            java.lang.String r12 = "translationX"
            int r12 = r13.getInt(r12)
            java.lang.String r0 = "translationY"
            int r0 = r13.getInt(r0)
            java.lang.String r1 = "duration"
            int r13 = r13.getInt(r1)
            r11.requestUiDeBurnin(r12, r0, r13)
            return
        L85:
            java.lang.String r0 = "onSameUiStateChanged"
            boolean r12 = r12.equals(r0)
            if (r12 != 0) goto L8f
            goto Lc1
        L8f:
            if (r13 == 0) goto Lc1
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r12 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE
            int r0 = r13.getInt(r9, r10)
            boolean r13 = r13.getBoolean(r8, r10)
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r1 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.KEYGUARD
            if (r0 != r7) goto La1
        L9f:
            r12 = r1
            goto Lbe
        La1:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r7 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.WORKSHOP_AOD
            if (r0 != r6) goto La7
            r12 = r7
            goto Lbe
        La7:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r6 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.UNLOCK
            if (r0 != r5) goto Lad
            r12 = r6
            goto Lbe
        Lad:
            if (r0 != 0) goto Lb0
            goto Lbe
        Lb0:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r12 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.NORMAL_AOD
            if (r0 != r4) goto Lb5
            goto Lbe
        Lb5:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r12 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD
            if (r0 != r3) goto Lba
            goto Lbe
        Lba:
            com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r12 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.AOD_OFF
            if (r0 != r2) goto L9f
        Lbe:
            r11.onSameUiStateChanged(r12, r13)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl.onCall(java.lang.String, android.os.Bundle):void");
    }

    public void onSameUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
    }

    public abstract void onUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z);

    public void requestUiDeBurnin(int i, int i2, int i3) {
    }
}
