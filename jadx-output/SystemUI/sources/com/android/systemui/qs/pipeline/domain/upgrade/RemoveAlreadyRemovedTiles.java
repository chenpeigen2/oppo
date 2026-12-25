package com.android.systemui.qs.pipeline.domain.upgrade;

import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RemoveAlreadyRemovedTiles implements CustomTileAddedUpgrade {
    private final CurrentTilesInteractor currentTilesInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoveAlreadyRemovedTiles.this.upgradeForUser(null, 0, this);
        }
    }

    public RemoveAlreadyRemovedTiles(CurrentTilesInteractor currentTilesInteractor) {
        this.currentTilesInteractor = currentTilesInteractor;
    }

    @Override // com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedUpgrade
    public int getVersion() {
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedUpgrade
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object upgradeForUser(com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$1 r0 = (com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$1 r0 = new com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L31
            int r8 = r0.I$0
            java.lang.Object r6 = r0.L$0
            r7 = r6
            com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository r7 = (com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L73
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor r9 = r6.currentTilesInteractor
            kotlinx.coroutines.flow.StateFlow r9 = r9.getCurrentTiles()
            com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$$inlined$filter$1 r2 = new com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$$inlined$filter$1
            r2.<init>()
            r2.$this_unsafeTransform$inlined = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor r6 = r6.currentTilesInteractor
            kotlinx.coroutines.flow.StateFlow r6 = r6.getUserId()
            com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$$inlined$filter$2 r9 = new com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$$inlined$filter$2
            r9.<init>()
            r9.$this_unsafeTransform$inlined = r6
            r9.$userId$inlined = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$currentTiles$3 r6 = new com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$currentTiles$3
            r5 = 3
            r6.<init>(r5, r3)
            kotlinx.coroutines.flow.Flow r6 = kotlinx.coroutines.flow.FlowKt.flowCombine(r2, r9, r6)
            r0.L$0 = r7
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.first(r6, r0)
            if (r9 != r1) goto L73
            return r1
        L73:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r1 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r9, r0)
            r6.<init>(r1)
            java.util.Iterator r9 = r9.iterator()
        L84:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L98
            java.lang.Object r1 = r9.next()
            com.android.systemui.qs.pipeline.domain.model.TileModel r1 = (com.android.systemui.qs.pipeline.domain.model.TileModel) r1
            com.android.systemui.qs.pipeline.shared.TileSpec r1 = r1.getSpec()
            r6.add(r1)
            goto L84
        L98:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r1 = r6.size()
            r2 = 0
            r3 = r2
        La3:
            if (r3 >= r1) goto Lb3
            java.lang.Object r4 = r6.get(r3)
            int r3 = r3 + 1
            boolean r5 = r4 instanceof com.android.systemui.qs.pipeline.shared.TileSpec.CustomTileSpec
            if (r5 == 0) goto La3
            r9.add(r4)
            goto La3
        Lb3:
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r9, r0)
            r6.<init>(r0)
            int r0 = r9.size()
        Lc0:
            if (r2 >= r0) goto Ld2
            java.lang.Object r1 = r9.get(r2)
            int r2 = r2 + 1
            com.android.systemui.qs.pipeline.shared.TileSpec$CustomTileSpec r1 = (com.android.systemui.qs.pipeline.shared.TileSpec.CustomTileSpec) r1
            android.content.ComponentName r1 = r1.getComponentName()
            r6.add(r1)
            goto Lc0
        Ld2:
            r7.removeNonCurrentTiles(r6, r8)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles.upgradeForUser(com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
