package com.oplus.keyguard.settings;

import com.android.internal.widget.LockPatternUtils;
import com.oplus.keyguard.settings.SignatureActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SignatureActivity$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SignatureActivity f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SignatureActivity signatureActivity = this.f$0;
        SignatureActivity.Companion companion = SignatureActivity.Companion;
        return new LockPatternUtils(signatureActivity);
    }
}
