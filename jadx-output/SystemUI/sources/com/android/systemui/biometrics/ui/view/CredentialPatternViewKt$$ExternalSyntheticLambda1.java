package com.android.systemui.biometrics.ui.view;

import com.android.internal.widget.LockPatternView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPatternViewKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        LockPatternView lockPatternView = (LockPatternView) obj;
        lockPatternView.setInStealthMode(z);
        if (!z2) {
            lockPatternView.clearPattern();
        }
        return Unit.INSTANCE;
    }
}
