package com.android.systemui.biometrics.ui.binder;

import com.android.systemui.biometrics.ui.binder.Spaghetti;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialViewBinder$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Spaghetti.Callback f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.onFallbackOptionPressed(((Integer) obj).intValue());
        return Unit.INSTANCE;
    }
}
