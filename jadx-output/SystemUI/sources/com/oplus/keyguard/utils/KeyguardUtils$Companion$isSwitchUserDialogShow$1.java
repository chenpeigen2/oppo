package com.oplus.keyguard.utils;

import android.content.DialogInterface;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardUtils$Companion$isSwitchUserDialogShow$1 implements DialogInterface.OnDismissListener {
    public static final KeyguardUtils$Companion$isSwitchUserDialogShow$1 INSTANCE = new KeyguardUtils$Companion$isSwitchUserDialogShow$1();

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().showOrHideFingerprintIconTemporarily(true, "SwitchUser dialog dismiss");
    }
}
