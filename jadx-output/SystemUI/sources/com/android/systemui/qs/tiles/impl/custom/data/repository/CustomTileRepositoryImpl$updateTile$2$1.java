package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.os.UserHandle;
import android.service.quicksettings.Tile;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CustomTileRepositoryImpl$updateTile$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Tile $tileToUpdate;
    final /* synthetic */ UserHandle $user;
    int label;
    final /* synthetic */ CustomTileRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTileRepositoryImpl$updateTile$2$1(CustomTileRepositoryImpl customTileRepositoryImpl, UserHandle userHandle, Tile tile, Continuation continuation) {
        super(2, continuation);
        this.this$0 = customTileRepositoryImpl;
        this.$user = userHandle;
        this.$tileToUpdate = tile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CustomTileRepositoryImpl$updateTile$2$1(this.this$0, this.$user, this.$tileToUpdate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CustomTileRepositoryImpl$updateTile$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.customTileStatePersister.persistState(CustomTileRepositoryImpl.access$getKey(this.this$0, this.$user), this.$tileToUpdate);
        return Unit.INSTANCE;
    }
}
