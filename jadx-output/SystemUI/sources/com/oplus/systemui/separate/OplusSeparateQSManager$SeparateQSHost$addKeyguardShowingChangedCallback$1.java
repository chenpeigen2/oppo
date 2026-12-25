package com.oplus.systemui.separate;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSeparateQSManager$SeparateQSHost$addKeyguardShowingChangedCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ Function0 $callback;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        this.$callback.invoke();
    }
}
