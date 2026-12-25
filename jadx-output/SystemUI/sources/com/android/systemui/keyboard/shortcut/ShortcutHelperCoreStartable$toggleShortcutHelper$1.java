package com.android.systemui.keyboard.shortcut;

import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ShortcutHelperCoreStartable$toggleShortcutHelper$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ Integer $deviceId;
    int label;
    final /* synthetic */ ShortcutHelperCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperCoreStartable$toggleShortcutHelper$1(ShortcutHelperCoreStartable shortcutHelperCoreStartable, Integer num, Continuation continuation) {
        super(1, continuation);
        this.this$0 = shortcutHelperCoreStartable;
        this.$deviceId = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new ShortcutHelperCoreStartable$toggleShortcutHelper$1(this.this$0, this.$deviceId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ShortcutHelperCoreStartable$toggleShortcutHelper$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ShortcutHelperStateRepository shortcutHelperStateRepository = this.this$0.stateRepository;
            Integer num = this.$deviceId;
            this.label = 1;
            if (shortcutHelperStateRepository.toggle(num, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
