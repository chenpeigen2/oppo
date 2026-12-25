package com.android.systemui.media.controls.domain.pipeline;

import com.oplus.media.OplusMediaPlayerInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $key;
    final /* synthetic */ OplusMediaPlayerInfo $mediaPlayerInfo;
    final /* synthetic */ String $oldKey;
    int label;
    final /* synthetic */ LegacyMediaDataManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$2(LegacyMediaDataManagerImpl legacyMediaDataManagerImpl, String str, OplusMediaPlayerInfo oplusMediaPlayerInfo, String str2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = legacyMediaDataManagerImpl;
        this.$key = str;
        this.$mediaPlayerInfo = oplusMediaPlayerInfo;
        this.$oldKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$2(this.this$0, this.$key, this.$mediaPlayerInfo, this.$oldKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.this$0;
            String str = this.$key;
            str.getClass();
            OplusMediaPlayerInfo oplusMediaPlayerInfo = this.$mediaPlayerInfo;
            String str2 = this.$oldKey;
            this.label = 1;
            if (LegacyMediaDataManagerImpl.access$loadPlayerMediaDataInBg(legacyMediaDataManagerImpl, str, oplusMediaPlayerInfo, str2, this) == coroutine_suspended) {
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
