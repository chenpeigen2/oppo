package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PrivacyConfig$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PrivacyConfig.Companion companion = PrivacyConfig.Companion;
        return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().createOplusPrivacyConfigEx();
    }
}
