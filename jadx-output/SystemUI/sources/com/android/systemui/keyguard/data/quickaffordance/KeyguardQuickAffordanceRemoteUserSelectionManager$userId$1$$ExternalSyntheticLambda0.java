package com.android.systemui.keyguard.data.quickaffordance;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardQuickAffordanceRemoteUserSelectionManager f$0;
    public /* synthetic */ KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardQuickAffordanceRemoteUserSelectionManager keyguardQuickAffordanceRemoteUserSelectionManager = this.f$0;
        keyguardQuickAffordanceRemoteUserSelectionManager.userTracker.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
