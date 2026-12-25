package com.android.mechanics.debug;

import com.android.mechanics.MotionValueState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MotionValueDebuggerKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MotionValueDebugController f$0;
    public /* synthetic */ MotionValueState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DisposableHandle disposableHandleRegister = this.f$0.register(this.f$1);
        MotionValueDebuggerKt$DebugEffect$lambda$6$lambda$5$$inlined$onDispose$1 motionValueDebuggerKt$DebugEffect$lambda$6$lambda$5$$inlined$onDispose$1 = new MotionValueDebuggerKt$DebugEffect$lambda$6$lambda$5$$inlined$onDispose$1();
        motionValueDebuggerKt$DebugEffect$lambda$6$lambda$5$$inlined$onDispose$1.$handle$inlined = disposableHandleRegister;
        VarHandle.storeStoreFence();
        return motionValueDebuggerKt$DebugEffect$lambda$6$lambda$5$$inlined$onDispose$1;
    }
}
