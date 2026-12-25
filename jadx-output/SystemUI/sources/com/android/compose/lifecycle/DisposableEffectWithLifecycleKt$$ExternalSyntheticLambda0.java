package com.android.compose.lifecycle;

import androidx.compose.runtime.DisposableEffectScope;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Lifecycle f$0;
    public /* synthetic */ Lifecycle.State f$1;
    public /* synthetic */ Function1 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DisposableEffectWithLifecycleKt.disposableEffectWithLifecycle((DisposableEffectScope) obj, this.f$0, this.f$1, this.f$2);
            case 1:
                return DisposableEffectWithLifecycleKt.disposableEffectWithLifecycle((DisposableEffectScope) obj, this.f$0, this.f$1, this.f$2);
            case 2:
                return DisposableEffectWithLifecycleKt.disposableEffectWithLifecycle((DisposableEffectScope) obj, this.f$0, this.f$1, this.f$2);
            default:
                return DisposableEffectWithLifecycleKt.disposableEffectWithLifecycle((DisposableEffectScope) obj, this.f$0, this.f$1, this.f$2);
        }
    }
}
