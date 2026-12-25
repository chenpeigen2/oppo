package androidx.compose.runtime;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisposableEffectScope {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.runtime.DisposableEffectScope$onDispose$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements DisposableEffectResult {
        public /* synthetic */ Function0 $onDisposeEffect;

        @Override // androidx.compose.runtime.DisposableEffectResult
        public final void dispose() {
            this.$onDisposeEffect.invoke();
        }
    }

    public final DisposableEffectResult onDispose(Function0 function0) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onDisposeEffect = function0;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
