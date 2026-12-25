package com.android.systemui.qs.pipeline.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class TileSpecSettingsRepository$getTileRepositoryForUser$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $userId;
    final /* synthetic */ UserTileSpecRepository $userTileRepository;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TileSpecSettingsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileSpecSettingsRepository$getTileRepositoryForUser$2$1(UserTileSpecRepository userTileSpecRepository, TileSpecSettingsRepository tileSpecSettingsRepository, int i, Continuation continuation) {
        super(2, continuation);
        this.$userTileRepository = userTileSpecRepository;
        this.this$0 = tileSpecSettingsRepository;
        this.$userId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TileSpecSettingsRepository$getTileRepositoryForUser$2$1(this.$userTileRepository, this.this$0, this.$userId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileSpecSettingsRepository$getTileRepositoryForUser$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0075, code lost:
    
        if (r5.send(r6, r7) == r0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[PHI: r1 r8
  0x0047: PHI (r1v1 kotlinx.coroutines.channels.ChannelIterator) = (r1v4 kotlinx.coroutines.channels.ChannelIterator), (r1v7 kotlinx.coroutines.channels.ChannelIterator) binds: [B:13:0x0044, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE]
  0x0047: PHI (r8v4 java.lang.Object) = (r8v12 java.lang.Object), (r8v0 java.lang.Object) binds: [B:13:0x0044, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0075 -> B:7:0x001a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1c
            java.lang.Object r1 = r7.L$1
            com.android.systemui.qs.pipeline.shared.TilesUpgradePath r1 = (com.android.systemui.qs.pipeline.shared.TilesUpgradePath) r1
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r8)
        L1a:
            r8 = r1
            goto L37
        L1c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r2
        L22:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L47
        L2a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r8 = r7.$userTileRepository
            kotlinx.coroutines.channels.ReceiveChannel r8 = r8.getTilesUpgradePath()
            kotlinx.coroutines.channels.ChannelIterator r8 = r8.iterator()
        L37:
            r7.L$0 = r8
            r7.L$1 = r2
            r7.label = r4
            r1 = r8
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
            java.lang.Object r8 = r1.hasNext(r7)
            if (r8 != r0) goto L47
            goto L77
        L47:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L78
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
            java.lang.Object r8 = r1.next()
            com.android.systemui.qs.pipeline.shared.TilesUpgradePath r8 = (com.android.systemui.qs.pipeline.shared.TilesUpgradePath) r8
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository r5 = r7.this$0
            kotlinx.coroutines.channels.Channel r5 = com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository.access$get_tilesUpgradePath$p(r5)
            int r6 = r7.$userId
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            kotlin.Pair r6 = kotlin.TuplesKt.to(r8, r6)
            r7.L$0 = r1
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$1 = r8
            r7.label = r3
            java.lang.Object r8 = r5.send(r6, r7)
            if (r8 != r0) goto L1a
        L77:
            return r0
        L78:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$getTileRepositoryForUser$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
