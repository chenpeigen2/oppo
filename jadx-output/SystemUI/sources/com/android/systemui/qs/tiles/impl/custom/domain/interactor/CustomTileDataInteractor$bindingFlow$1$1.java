package com.android.systemui.qs.tiles.impl.custom.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileDefaultsRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CustomTileDataInteractor$bindingFlow$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ QSTileLogger $qsTileLogger;
    final /* synthetic */ UserHandle $user;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CustomTileDataInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$bindingFlow$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        int label;
        final /* synthetic */ CustomTileDataInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserHandle userHandle, CustomTileDataInteractor customTileDataInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = customTileDataInteractor;
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$user, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CustomTileDefaultsRepository customTileDefaultsRepository = this.this$0.defaultsRepository;
            UserHandle userHandle = this.$user;
            userHandle.getClass();
            customTileDefaultsRepository.requestNewDefaults(userHandle, this.this$0.tileSpec.getComponentName(), true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$bindingFlow$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ CustomTileDataInteractor this$0;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.this$0.serviceInteractor.unbind();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTileDataInteractor$bindingFlow$1$1(CustomTileDataInteractor customTileDataInteractor, UserHandle userHandle, QSTileLogger qSTileLogger, Continuation continuation) {
        super(2, continuation);
        this.this$0 = customTileDataInteractor;
        this.$user = userHandle;
        this.$qsTileLogger = qSTileLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CustomTileDataInteractor$bindingFlow$1$1 customTileDataInteractor$bindingFlow$1$1 = new CustomTileDataInteractor$bindingFlow$1$1(this.this$0, this.$user, this.$qsTileLogger, continuation);
        customTileDataInteractor$bindingFlow$1$1.L$0 = obj;
        return customTileDataInteractor$bindingFlow$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CustomTileDataInteractor$bindingFlow$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c8, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r11, r10) != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L31
            if (r2 == r7) goto L2d
            if (r2 == r6) goto L29
            if (r2 == r5) goto L24
            if (r2 != r4) goto L1e
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lcb
        L1e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r3
        L24:
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb0
        L29:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L84
        L2d:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L58
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor r11 = r10.this$0
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor r11 = com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor.access$getServiceInteractor$p(r11)
            android.os.UserHandle r2 = r10.$user
            r2.getClass()
            r11.setUser(r2)
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor r11 = r10.this$0
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor r11 = com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor.access$getCustomTileInteractor$p(r11)
            android.os.UserHandle r2 = r10.$user
            r2.getClass()
            r10.L$0 = r0
            r10.label = r7
            java.lang.Object r11 = r11.initForUser(r2, r10)
            if (r11 != r1) goto L58
            goto Lca
        L58:
            com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r11 = r10.$qsTileLogger
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor r2 = r10.this$0
            com.android.systemui.qs.pipeline.shared.TileSpec$CustomTileSpec r2 = com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor.access$getTileSpec$p(r2)
            android.os.UserHandle r7 = r10.$user
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "onBindingFlow for user:"
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r11.logInfo(r2, r7)
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor r11 = r10.this$0
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor r11 = com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor.access$getServiceInteractor$p(r11)
            r10.L$0 = r0
            r10.label = r6
            java.lang.Object r11 = r11.bindOnStart(r10)
            if (r11 != r1) goto L84
            goto Lca
        L84:
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor r11 = r10.this$0
            com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTilePackageUpdatesRepository r11 = com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor.access$getPackageUpdatesRepository$p(r11)
            android.os.UserHandle r2 = r10.$user
            r2.getClass()
            kotlinx.coroutines.flow.Flow r11 = r11.getPackageChangesForUser(r2)
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$bindingFlow$1$1$1 r2 = new com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$bindingFlow$1$1$1
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor r6 = r10.this$0
            android.os.UserHandle r7 = r10.$user
            r2.<init>(r7, r6, r3)
            kotlinx.coroutines.flow.Flow r11 = kotlinx.coroutines.flow.FlowKt.onEach(r11, r2)
            kotlinx.coroutines.flow.FlowKt.launchIn(r11, r0)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            r10.L$0 = r0
            r10.label = r5
            java.lang.Object r11 = r0.send(r11, r10)
            if (r11 != r1) goto Lb0
            goto Lca
        Lb0:
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$bindingFlow$1$1$2 r11 = new com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$bindingFlow$1$1$2
            com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor r2 = r10.this$0
            r11.<init>()
            r11.this$0 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r2
            r10.label = r4
            java.lang.Object r10 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r11, r10)
            if (r10 != r1) goto Lcb
        Lca:
            return r1
        Lcb:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$bindingFlow$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
