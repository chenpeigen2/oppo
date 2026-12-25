package com.android.systemui.biometrics;

import android.hardware.biometrics.PromptInfo;
import android.util.Log;
import android.util.StatsEvent;
import android.util.StatsLog;
import com.android.internal.logging.InstanceId;
import com.oplus.transition.OplusAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricPromptLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BiometricPromptLogger";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020 A[PHI: r0
  0x0020: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:14:0x001e, B:17:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e A[PHI: r2
  0x002e: PHI (r2v3 int) = (r2v0 int), (r2v1 int), (r2v2 int) binds: [B:23:0x002c, B:26:0x0031, B:32:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logPromptEnd(com.android.internal.logging.InstanceId r4, int r5, int r6) {
        /*
            r3 = this;
            if (r4 != 0) goto La
            java.lang.String r3 = "BiometricPromptLogger"
            java.lang.String r4 = "Failed to log PromptEnd - SessionId null"
            android.util.Log.d(r3, r4)
            return
        La:
            int r3 = r4.getId()
            r4 = 20
            if (r4 > r5) goto L19
            r4 = 24
            if (r5 >= r4) goto L19
            r4 = 10
            goto L52
        L19:
            r4 = 1
            if (r5 != r4) goto L1d
            goto L52
        L1d:
            r0 = 2
            if (r5 != r0) goto L22
        L20:
            r4 = r0
            goto L52
        L22:
            r0 = 3
            if (r5 != r0) goto L26
            goto L20
        L26:
            r1 = 4
            if (r5 != r1) goto L2b
            r4 = r1
            goto L52
        L2b:
            r2 = 5
            if (r5 != r2) goto L30
        L2e:
            r4 = r2
            goto L52
        L30:
            r2 = 6
            if (r5 != r2) goto L34
            goto L2e
        L34:
            r2 = 7
            if (r5 != r2) goto L47
            if (r6 == r4) goto L44
            if (r6 == r0) goto L41
            if (r6 == r1) goto L3e
            goto L2e
        L3e:
            r4 = 13
            goto L52
        L41:
            r4 = 11
            goto L52
        L44:
            r4 = 12
            goto L52
        L47:
            r4 = 8
            if (r5 != r4) goto L4c
            goto L52
        L4c:
            r4 = 9
            if (r5 != r4) goto L51
            goto L52
        L51:
            r4 = 0
        L52:
            r5 = 1156(0x484, float:1.62E-42)
            com.android.systemui.shared.system.SysUiStatsLog.write(r5, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.BiometricPromptLogger.logPromptEnd(com.android.internal.logging.InstanceId, int, int):void");
    }

    public final void logPromptEvent(InstanceId instanceId, int i, int i2) {
        if (instanceId == null) {
            Log.d(TAG, "Failed to log PromptEvent - SessionId null");
            return;
        }
        int id = instanceId.getId();
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(1155);
        builderNewBuilder.writeInt(id);
        builderNewBuilder.writeInt(i);
        builderNewBuilder.writeInt(i2);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }

    public final void logPromptStart(InstanceId instanceId, PromptInfo promptInfo) {
        if (instanceId == null) {
            Log.d(TAG, "Failed to log PromptStart - SessionId null");
            return;
        }
        int authenticators = promptInfo.getAuthenticators();
        boolean z = (32768 & authenticators) != 0;
        boolean z2 = (authenticators & 255) != 0;
        boolean z3 = (authenticators & 15) != 0;
        boolean z4 = (authenticators & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0;
        CharSequence title = promptInfo.getTitle();
        boolean z5 = !(title == null || title.length() == 0);
        CharSequence subtitle = promptInfo.getSubtitle();
        boolean z6 = !(subtitle == null || subtitle.length() == 0);
        CharSequence description = promptInfo.getDescription();
        boolean z7 = !(description == null || description.length() == 0);
        CharSequence negativeButtonText = promptInfo.getNegativeButtonText();
        boolean z8 = !(negativeButtonText == null || negativeButtonText.length() == 0);
        int id = instanceId.getId();
        boolean zIsDeviceCredentialAllowed = promptInfo.isDeviceCredentialAllowed();
        boolean zIsConfirmationRequested = promptInfo.isConfirmationRequested();
        boolean z9 = promptInfo.getContentView() != null;
        int size = promptInfo.getFallbackOptions().size();
        boolean zIsIdentityCheckActive = promptInfo.isIdentityCheckActive();
        boolean zIsSystemCaller = promptInfo.isSystemCaller();
        int identityCheckInactiveReason = promptInfo.getIdentityCheckInactiveReason();
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(1154);
        builderNewBuilder.writeInt(id);
        builderNewBuilder.writeBoolean(zIsDeviceCredentialAllowed);
        builderNewBuilder.writeBoolean(z);
        builderNewBuilder.writeBoolean(z2);
        builderNewBuilder.writeBoolean(z3);
        builderNewBuilder.writeBoolean(z4);
        builderNewBuilder.writeBoolean(zIsConfirmationRequested);
        builderNewBuilder.writeBoolean(z5);
        builderNewBuilder.writeBoolean(z6);
        builderNewBuilder.writeBoolean(z7);
        builderNewBuilder.writeBoolean(z9);
        builderNewBuilder.writeBoolean(z8);
        builderNewBuilder.writeInt(size);
        builderNewBuilder.writeBoolean(zIsIdentityCheckActive);
        builderNewBuilder.writeBoolean(zIsSystemCaller);
        builderNewBuilder.writeInt(identityCheckInactiveReason);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }
}
