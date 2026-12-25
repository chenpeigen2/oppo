package com.oplus.systemui.qs.pipeline.data.repository;

import android.content.IntentFilter;
import android.os.UserHandle;
import android.util.Log;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.SepTileSpecRepository;
import com.android.systemui.plugins.qs.TileSpecOperate;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.qs.pipeline.data.repository.TileSpecRepository;
import com.android.systemui.qs.pipeline.data.repository.TilesSettingConverter;
import com.android.systemui.qs.pipeline.data.repository.WellBeingAssistantRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.wrapper.content.Intent;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TileSpecSeparateQSRepository implements TileSpecRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TileSpecSeparateQSRepository";
    private final StateFlow isAvailable;
    private final SharedFlow removeTilesFlow;
    private final MutableSharedFlow removedTilesEvents;
    private final CoroutineScope scope;
    private final MutableStateFlow sepTileSpecRepositoryFlow = StateFlowKt.MutableStateFlow(new SepTileSpecRepositoryStub());
    private final SuperPowerSaveRepository superPowerSaveRepository;
    private final ReceiveChannel tilesUpgradePath;
    private final WellBeingAssistantRepository wellBeingAssistantRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ BroadcastDispatcher $broadcastDispatcher;
        int label;
        final /* synthetic */ TileSpecSeparateQSRepository this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$1$3, reason: invalid class name */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ TileSpecSeparateQSRepository this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue = ((Number) obj).intValue();
                LogUtil.i$default(LogUtil.TAG_QS, TileSpecSeparateQSRepository.TAG, ActionsConstraints$$ExternalSyntheticOutline0.m(iIntValue, "user ", " removed!"), null, 8);
                Object objRemoveUser = ((SepTileSpecRepository) this.this$0.sepTileSpecRepositoryFlow.getValue()).removeUser(iIntValue, continuation);
                return objRemoveUser == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveUser : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BroadcastDispatcher broadcastDispatcher, TileSpecSeparateQSRepository tileSpecSeparateQSRepository, Continuation continuation) {
            super(2, continuation);
            this.$broadcastDispatcher = broadcastDispatcher;
            this.this$0 = tileSpecSeparateQSRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$broadcastDispatcher, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(this.$broadcastDispatcher, new IntentFilter(Intent.ACTION_USER_REMOVED), (UserHandle) null, 0, new TileSpecSeparateQSRepository$1$$ExternalSyntheticLambda0(), 14);
                TileSpecSeparateQSRepository tileSpecSeparateQSRepository = this.this$0;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = tileSpecSeparateQSRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                TileSpecSeparateQSRepository$1$invokeSuspend$$inlined$filterNot$1$2 tileSpecSeparateQSRepository$1$invokeSuspend$$inlined$filterNot$1$2 = new TileSpecSeparateQSRepository$1$invokeSuspend$$inlined$filterNot$1$2();
                tileSpecSeparateQSRepository$1$invokeSuspend$$inlined$filterNot$1$2.$this_unsafeFlow = anonymousClass3;
                VarHandle.storeStoreFence();
                Object objCollect = flowBroadcastFlow$default.collect(tileSpecSeparateQSRepository$1$invokeSuspend$$inlined$filterNot$1$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$removeTiles$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C22181 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C22181(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileSpecSeparateQSRepository.this.removeTiles(0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$setSepTileSpecRepository$1, reason: invalid class name and case insensitive filesystem */
    final class C22191 extends SuspendLambda implements Function2 {
        final /* synthetic */ SepTileSpecRepository $repository;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$setSepTileSpecRepository$1$1, reason: invalid class name and collision with other inner class name */
        final class C08481 extends SuspendLambda implements Function2 {
            final /* synthetic */ SepTileSpecRepository $repository;
            int label;
            final /* synthetic */ TileSpecSeparateQSRepository this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$setSepTileSpecRepository$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes4.dex */
            final class C08491 extends SuspendLambda implements Function2 {
                final /* synthetic */ SepTileSpecRepository $repository;
                /* synthetic */ boolean Z$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08491(SepTileSpecRepository sepTileSpecRepository, Continuation continuation) {
                    super(2, continuation);
                    this.$repository = sepTileSpecRepository;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C08491 c08491 = new C08491(this.$repository, continuation);
                    c08491.Z$0 = ((Boolean) obj).booleanValue();
                    return c08491;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((C08491) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    SepTileSpecRepository sepTileSpecRepository = this.$repository;
                    if (sepTileSpecRepository != null) {
                        sepTileSpecRepository.setSuperPowerState(z);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08481(TileSpecSeparateQSRepository tileSpecSeparateQSRepository, SepTileSpecRepository sepTileSpecRepository, Continuation continuation) {
                super(2, continuation);
                this.this$0 = tileSpecSeparateQSRepository;
                this.$repository = sepTileSpecRepository;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08481(this.this$0, this.$repository, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08481) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow superPowerSaveMode = this.this$0.superPowerSaveRepository.getSuperPowerSaveMode();
                    C08491 c08491 = new C08491(this.$repository, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(superPowerSaveMode, c08491, this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$setSepTileSpecRepository$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ SepTileSpecRepository $repository;
            int label;
            final /* synthetic */ TileSpecSeparateQSRepository this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$setSepTileSpecRepository$1$2$1, reason: invalid class name and collision with other inner class name */
            final class C08501 extends SuspendLambda implements Function2 {
                final /* synthetic */ SepTileSpecRepository $repository;
                /* synthetic */ boolean Z$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08501(SepTileSpecRepository sepTileSpecRepository, Continuation continuation) {
                    super(2, continuation);
                    this.$repository = sepTileSpecRepository;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C08501 c08501 = new C08501(this.$repository, continuation);
                    c08501.Z$0 = ((Boolean) obj).booleanValue();
                    return c08501;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((C08501) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    SepTileSpecRepository sepTileSpecRepository = this.$repository;
                    if (sepTileSpecRepository != null) {
                        sepTileSpecRepository.setWillBeingState(z);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(TileSpecSeparateQSRepository tileSpecSeparateQSRepository, SepTileSpecRepository sepTileSpecRepository, Continuation continuation) {
                super(2, continuation);
                this.this$0 = tileSpecSeparateQSRepository;
                this.$repository = sepTileSpecRepository;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, this.$repository, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow wellBeingAssistantMode = this.this$0.wellBeingAssistantRepository.getWellBeingAssistantMode();
                    C08501 c08501 = new C08501(this.$repository, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(wellBeingAssistantMode, c08501, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22191(SepTileSpecRepository sepTileSpecRepository, Continuation continuation) {
            super(2, continuation);
            this.$repository = sepTileSpecRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C22191 c22191 = TileSpecSeparateQSRepository.this.new C22191(this.$repository, continuation);
            c22191.L$0 = obj;
            return c22191;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22191) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C08481(TileSpecSeparateQSRepository.this, this.$repository, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(TileSpecSeparateQSRepository.this, this.$repository, null), 3);
            return Unit.INSTANCE;
        }
    }

    public TileSpecSeparateQSRepository(OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, SuperPowerSaveRepository superPowerSaveRepository, WellBeingAssistantRepository wellBeingAssistantRepository, CoroutineScope coroutineScope, BroadcastDispatcher broadcastDispatcher) {
        this.superPowerSaveRepository = superPowerSaveRepository;
        this.wellBeingAssistantRepository = wellBeingAssistantRepository;
        this.scope = coroutineScope;
        this.isAvailable = oplusSeparateNotificationAndQSState.getEnableSeparateNotificationAndQS();
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
        this.removedTilesEvents = mutableSharedFlowMutableSharedFlow$default;
        this.removeTilesFlow = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(broadcastDispatcher, this, null), 3);
        this.tilesUpgradePath = ChannelKt.Channel$default(0, 7, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$processSepTileSpecsFlow(com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository r4, int r5, com.android.systemui.plugins.qs.SepTileSpecRepository r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$processSepTileSpecsFlow$1
            if (r0 == 0) goto L16
            r0 = r7
            com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$processSepTileSpecsFlow$1 r0 = (com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$processSepTileSpecsFlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$processSepTileSpecsFlow$1 r0 = new com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$processSepTileSpecsFlow$1
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r4 = r0.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L30
            java.lang.Object r5 = r0.L$0
            com.android.systemui.plugins.qs.SepTileSpecRepository r5 = (com.android.systemui.plugins.qs.SepTileSpecRepository) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4b
        L30:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L37:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r4
            r0.I$0 = r5
            r0.label = r2
            java.lang.Object r4 = r6.tilesSpecs(r5, r0)
            if (r4 != r7) goto L4b
            return r7
        L4b:
            kotlinx.coroutines.flow.Flow r4 = (kotlinx.coroutines.flow.Flow) r4
            com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$processSepTileSpecsFlow$$inlined$map$1 r5 = new com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$processSepTileSpecsFlow$$inlined$map$1
            r5.<init>()
            r5.$this_unsafeTransform$inlined = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository.access$processSepTileSpecsFlow(com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository, int, com.android.systemui.plugins.qs.SepTileSpecRepository, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object addTile(int i, TileSpec tileSpec, int i2, Continuation continuation) {
        Object objAddTile;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileSpecSeparateQSRepository-->".concat("addTile: " + i + " " + tileSpec));
        }
        return (!(tileSpec instanceof TileSpec.Invalid) && (objAddTile = ((SepTileSpecRepository) this.sepTileSpecRepositoryFlow.getValue()).addTile(i, tileSpec.getSpec(), i2, continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objAddTile : Unit.INSTANCE;
    }

    public final SharedFlow getRemoveTilesFlow() {
        return this.removeTilesFlow;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public ReceiveChannel getTilesUpgradePath() {
        return this.tilesUpgradePath;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public StateFlow isAvailable() {
        return this.isAvailable;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object modifyTiles(int i, List<? extends TileSpec> list, List<? extends TileSpecOperate> list2, Continuation continuation) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileSpecSeparateQSRepository-->".concat("modifyTiles: tiles=" + list + ", operates=" + list2 + " for Use(" + i + ")"));
        }
        Object objOperateTiles = ((SepTileSpecRepository) this.sepTileSpecRepositoryFlow.getValue()).operateTiles(i, list2, continuation);
        return objOperateTiles == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOperateTiles : Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object prependDefault(int i, Continuation continuation) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "prependDefault: ", "TileSpecSeparateQSRepository-->", "SystemUi--QuickSettings");
        }
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object reconcileRestore(RestoreData restoreData, Set<? extends TileSpec> set, Continuation continuation) {
        boolean z = restoreData.getSepRestoredTiles() == null;
        String sepRestoredTiles = restoreData.getSepRestoredTiles();
        if (sepRestoredTiles == null) {
            sepRestoredTiles = TilesSettingConverter.INSTANCE.toSpecString(restoreData.getRestoredTiles());
        }
        String str = sepRestoredTiles;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileSpecSeparateQSRepository-->".concat("reconcileRestore: restoreFromQsSettings=" + z + ", autoAdded=" + set));
        }
        SepTileSpecRepository sepTileSpecRepository = (SepTileSpecRepository) this.sepTileSpecRepositoryFlow.getValue();
        int userId = restoreData.getUserId();
        Set<? extends TileSpec> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileSpec) it.next()).getSpec());
        }
        Set<String> set3 = CollectionsKt___CollectionsKt.toSet(arrayList);
        Set<TileSpec> restoredAutoAddedTiles = restoreData.getRestoredAutoAddedTiles();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(restoredAutoAddedTiles, 10));
        Iterator<T> it2 = restoredAutoAddedTiles.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((TileSpec) it2.next()).getSpec());
        }
        Object objReconcileRestore = sepTileSpecRepository.reconcileRestore(userId, str, z, set3, CollectionsKt___CollectionsKt.toSet(arrayList2), continuation);
        return objReconcileRestore == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objReconcileRestore : Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object removePackage(String str, int i, Continuation continuation) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileSpecSeparateQSRepository-->".concat("removePackage: packageName=" + str + " userId=" + i));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d7, code lost:
    
        if (((com.android.systemui.plugins.qs.SepTileSpecRepository) r8.sepTileSpecRepositoryFlow.getValue()).removeTiles(r9, r2, r0) == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object removeTiles(int r9, java.util.Collection<? extends com.android.systemui.qs.pipeline.shared.TileSpec> r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository.C22181
            if (r0 == 0) goto L13
            r0 = r11
            com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$removeTiles$1 r0 = (com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository.C22181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$removeTiles$1 r0 = new com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository$removeTiles$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L35
            java.lang.Object r8 = r0.L$1
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r8 = r0.L$0
            java.util.Collection r8 = (java.util.Collection) r8
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lda
        L35:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L3c:
            int r9 = r0.I$0
            java.lang.Object r10 = r0.L$1
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r2 = r0.L$0
            java.util.Collection r2 = (java.util.Collection) r2
            kotlin.ResultKt.throwOnFailure(r11)
            r7 = r2
            r2 = r10
            r10 = r7
            goto Lb8
        L4d:
            kotlin.ResultKt.throwOnFailure(r11)
            boolean r11 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r11 == 0) goto L72
            java.lang.String r11 = "QuickSettings"
            boolean r11 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r11)
            if (r11 == 0) goto L72
            int r11 = r10.size()
            java.lang.String r2 = " "
            java.lang.String r5 = "TileSpecSeparateQSRepository-->"
            java.lang.String r6 = "removeTiles: "
            java.lang.String r11 = com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m(r6, r9, r11, r2, r5)
            java.lang.String r2 = "SystemUi--QuickSettings"
            android.util.Log.d(r2, r11)
        L72:
            r11 = r10
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r2 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r11, r5)
            r2.<init>(r5)
            java.util.Iterator r11 = r11.iterator()
        L84:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto L98
            java.lang.Object r5 = r11.next()
            com.android.systemui.qs.pipeline.shared.TileSpec r5 = (com.android.systemui.qs.pipeline.shared.TileSpec) r5
            java.lang.String r5 = r5.getSpec()
            r2.add(r5)
            goto L84
        L98:
            boolean r11 = r2.isEmpty()
            if (r11 != 0) goto Lb8
            kotlinx.coroutines.flow.MutableSharedFlow r11 = r8.removedTilesEvents
            com.oplus.systemui.qs.pipeline.data.repository.RemovedTilesEvent r5 = new com.oplus.systemui.qs.pipeline.data.repository.RemovedTilesEvent
            r5.<init>(r9, r2)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$0 = r6
            r0.L$1 = r2
            r0.I$0 = r9
            r0.label = r4
            java.lang.Object r11 = r11.emit(r5, r0)
            if (r11 != r1) goto Lb8
            goto Ld9
        Lb8:
            kotlinx.coroutines.flow.MutableStateFlow r8 = r8.sepTileSpecRepositoryFlow
            java.lang.Object r8 = r8.getValue()
            com.android.systemui.plugins.qs.SepTileSpecRepository r8 = (com.android.systemui.plugins.qs.SepTileSpecRepository) r8
            r11 = r2
            java.util.Collection r11 = (java.util.Collection) r11
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r10
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r8 = r8.removeTiles(r9, r11, r0)
            if (r8 != r1) goto Lda
        Ld9:
            return r1
        Lda:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.pipeline.data.repository.TileSpecSeparateQSRepository.removeTiles(int, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object resetToDefault(int i, Continuation continuation) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "resetToDefault: ", "TileSpecSeparateQSRepository-->", "SystemUi--QuickSettings");
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void setSepTileSpecRepository(SepTileSpecRepository sepTileSpecRepository) {
        this.sepTileSpecRepositoryFlow.setValue(sepTileSpecRepository == null ? new SepTileSpecRepositoryStub() : sepTileSpecRepository);
        BuildersKt.launch$default(this.scope, null, null, new C22191(sepTileSpecRepository, null), 3);
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object setTiles(int i, List<? extends TileSpec> list, Continuation continuation) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("setTiles: ", i, list.size(), " ", "TileSpecSeparateQSRepository-->"));
        }
        SepTileSpecRepository sepTileSpecRepository = (SepTileSpecRepository) this.sepTileSpecRepositoryFlow.getValue();
        List<? extends TileSpec> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileSpec) it.next()).getSpec());
        }
        Object tiles = sepTileSpecRepository.setTiles(i, arrayList, continuation);
        return tiles == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? tiles : Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.TileSpecRepository
    public Object tilesSpecs(int i, Continuation continuation) {
        return FlowKt.transformLatest(this.sepTileSpecRepositoryFlow, new TileSpecSeparateQSRepository$tilesSpecs$$inlined$flatMapLatest$1(null, this, i));
    }
}
