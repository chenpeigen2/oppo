package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.os.UserHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CustomTilePackageUpdatesRepositoryImpl$getPackageChangesForUser$1$1$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ UserHandle $user;
    int label;
    final /* synthetic */ CustomTilePackageUpdatesRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTilePackageUpdatesRepositoryImpl$getPackageChangesForUser$1$1$1(CustomTilePackageUpdatesRepositoryImpl customTilePackageUpdatesRepositoryImpl, UserHandle userHandle, Continuation continuation) {
        super(3, continuation);
        this.this$0 = customTilePackageUpdatesRepositoryImpl;
        this.$user = userHandle;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new CustomTilePackageUpdatesRepositoryImpl$getPackageChangesForUser$1$1$1(this.this$0, this.$user, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Map map = this.this$0.perUserCache;
        CustomTilePackageUpdatesRepositoryImpl customTilePackageUpdatesRepositoryImpl = this.this$0;
        UserHandle userHandle = this.$user;
        synchronized (map) {
            customTilePackageUpdatesRepositoryImpl.perUserCache.remove(userHandle);
        }
        return Unit.INSTANCE;
    }
}
