package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.shared.model.PromptKind;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PromptViewModelKt {
    public static final String getCredentialString(Context context, PromptKind promptKind) {
        return context.getString(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptViewModel().getCredentialKindText(promptKind));
    }
}
