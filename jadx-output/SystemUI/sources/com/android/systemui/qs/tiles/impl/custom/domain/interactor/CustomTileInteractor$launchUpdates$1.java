package com.android.systemui.qs.tiles.impl.custom.domain.interactor;

import android.os.UserHandle;
import android.service.quicksettings.Tile;
import com.android.systemui.qs.tiles.impl.custom.data.model.CustomTileDefaults;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CustomTileInteractor$launchUpdates$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserHandle $user;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CustomTileInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor$launchUpdates$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ CustomTileInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CustomTileInteractor customTileInteractor, UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.this$0 = customTileInteractor;
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$user, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Tile) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x006f, code lost:
        
            if (r5.updateWithTile(r4, r2, r8, r7) == r1) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                android.service.quicksettings.Tile r0 = (android.service.quicksettings.Tile) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L2d
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r8)
                goto L72
            L16:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L1d:
                java.lang.Object r2 = r7.L$3
                android.service.quicksettings.Tile r2 = (android.service.quicksettings.Tile) r2
                java.lang.Object r4 = r7.L$2
                android.os.UserHandle r4 = (android.os.UserHandle) r4
                java.lang.Object r5 = r7.L$1
                com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository r5 = (com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository) r5
                kotlin.ResultKt.throwOnFailure(r8)
                goto L56
            L2d:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor r8 = r7.this$0
                com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository r5 = com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor.access$getCustomTileRepository$p(r8)
                android.os.UserHandle r8 = r7.$user
                com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor r2 = r7.this$0
                com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository r2 = com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor.access$getCustomTileRepository$p(r2)
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r6
                r7.L$1 = r5
                r7.L$2 = r8
                r7.L$3 = r0
                r7.label = r4
                java.lang.Object r2 = r2.isTileActive(r7)
                if (r2 != r1) goto L53
                goto L71
            L53:
                r4 = r8
                r8 = r2
                r2 = r0
            L56:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r0
                r0 = 0
                r7.L$1 = r0
                r7.L$2 = r0
                r7.L$3 = r0
                r7.label = r3
                java.lang.Object r7 = r5.updateWithTile(r4, r2, r8, r7)
                if (r7 != r1) goto L72
            L71:
                return r1
            L72:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor$launchUpdates$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor$launchUpdates$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ CustomTileInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CustomTileInteractor customTileInteractor, UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.this$0 = customTileInteractor;
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$user, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CustomTileDefaults) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x006f, code lost:
        
            if (r5.updateWithDefaults(r4, r2, r8, r7) == r1) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                com.android.systemui.qs.tiles.impl.custom.data.model.CustomTileDefaults r0 = (com.android.systemui.qs.tiles.impl.custom.data.model.CustomTileDefaults) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L2d
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r8)
                goto L72
            L16:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L1d:
                java.lang.Object r2 = r7.L$3
                com.android.systemui.qs.tiles.impl.custom.data.model.CustomTileDefaults r2 = (com.android.systemui.qs.tiles.impl.custom.data.model.CustomTileDefaults) r2
                java.lang.Object r4 = r7.L$2
                android.os.UserHandle r4 = (android.os.UserHandle) r4
                java.lang.Object r5 = r7.L$1
                com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository r5 = (com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository) r5
                kotlin.ResultKt.throwOnFailure(r8)
                goto L56
            L2d:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor r8 = r7.this$0
                com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository r5 = com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor.access$getCustomTileRepository$p(r8)
                android.os.UserHandle r8 = r7.$user
                com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor r2 = r7.this$0
                com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository r2 = com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor.access$getCustomTileRepository$p(r2)
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r6
                r7.L$1 = r5
                r7.L$2 = r8
                r7.L$3 = r0
                r7.label = r4
                java.lang.Object r2 = r2.isTileActive(r7)
                if (r2 != r1) goto L53
                goto L71
            L53:
                r4 = r8
                r8 = r2
                r2 = r0
            L56:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r0
                r0 = 0
                r7.L$1 = r0
                r7.L$2 = r0
                r7.L$3 = r0
                r7.label = r3
                java.lang.Object r7 = r5.updateWithDefaults(r4, r2, r8, r7)
                if (r7 != r1) goto L72
            L71:
                return r1
            L72:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor$launchUpdates$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTileInteractor$launchUpdates$1(CustomTileInteractor customTileInteractor, UserHandle userHandle, Continuation continuation) {
        super(2, continuation);
        this.this$0 = customTileInteractor;
        this.$user = userHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CustomTileInteractor$launchUpdates$1 customTileInteractor$launchUpdates$1 = new CustomTileInteractor$launchUpdates$1(this.this$0, this.$user, continuation);
        customTileInteractor$launchUpdates$1.L$0 = obj;
        return customTileInteractor$launchUpdates$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CustomTileInteractor$launchUpdates$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(this.this$0.tileUpdates, new AnonymousClass1(this.this$0, this.$user, null)), this.this$0.backgroundContext), coroutineScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(this.this$0.defaultsRepository.defaults(this.$user), new AnonymousClass2(this.this$0, this.$user, null)), this.this$0.backgroundContext), coroutineScope);
        return Unit.INSTANCE;
    }
}
