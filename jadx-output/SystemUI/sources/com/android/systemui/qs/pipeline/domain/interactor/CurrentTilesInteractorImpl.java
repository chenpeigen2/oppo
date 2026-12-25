package com.android.systemui.qs.pipeline.domain.interactor;

import android.content.ComponentName;
import android.content.Intent;
import android.os.UserHandle;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.nano.SystemUIProtoDump;
import com.android.systemui.plugins.qs.QSFactory;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.TileStateToProtoKt;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.external.CustomTileStatePersister;
import com.android.systemui.qs.external.TileLifecycleManager;
import com.android.systemui.qs.external.TileServiceKey;
import com.android.systemui.qs.nano.QsTileState;
import com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository;
import com.android.systemui.qs.pipeline.data.repository.HsuTilesRepository;
import com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepository;
import com.android.systemui.qs.pipeline.data.repository.MinimumTilesRepository;
import com.android.systemui.qs.pipeline.data.repository.TileSpecRepository;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import com.android.systemui.qs.pipeline.shared.QSPipelineFlagsRepository;
import com.android.systemui.qs.pipeline.shared.QSPipelineLoggerEx;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.qs.tiles.base.ui.model.NewQSTileFactory;
import com.android.systemui.retail.data.repository.RetailModeRepository;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserMode;
import dagger.Lazy;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CurrentTilesInteractorImpl implements CurrentTilesInteractor {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final MutableStateFlow _currentSpecsAndTiles;
    private final MutableStateFlow _userContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private final StateFlow currentTiles;
    private final MutableStateFlow currentUser;
    private final CustomTileAddedRepository customTileAddedRepository;
    private final CustomTileStatePersister customTileStatePersister;
    private final QSPipelineFlagsRepository featureFlags;
    private final HsuTilesRepository hsuTilesRepository;
    private final HeadlessSystemUserMode hsum;
    private final InstalledTilesComponentRepository installedTilesComponentRepository;
    private final CurrentTilesInteractorEx interactorEx;
    private final StateFlow isCurrentUserHeadlessSystemUser;
    private final QSPipelineLogger logger;
    private final QSPipelineLoggerEx loggerEx;
    private final CoroutineDispatcher mainDispatcher;
    private final MinimumTilesRepository minimumTilesRepository;
    private final Lazy newQSTileFactory;
    private final RetailModeRepository retailModeRepository;
    private final CoroutineScope scope;
    private final Map<TileSpec, TileOrNotInstalled> specsToTiles;
    private final QSFactory tileFactory;
    private final TileLifecycleManager.Factory tileLifecycleManagerFactory;
    private final TileSpecRepository tileSpecRepository;
    private final Flow userAndTiles;
    private final StateFlow userContext;
    private final StateFlow userId;
    private final UserRepository userRepository;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TileOrNotInstalled {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class NotInstalled implements TileOrNotInstalled {
            public static final NotInstalled INSTANCE = new NotInstalled();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes2.dex */
        public final class Tile implements TileOrNotInstalled {
            private final QSTile tile;

            /* renamed from: constructor-impl, reason: not valid java name */
            public static QSTile m6512constructorimpl(QSTile qSTile) {
                return qSTile;
            }

            public final boolean equals(Object obj) {
                return (obj instanceof Tile) && Intrinsics.areEqual(this.tile, ((Tile) obj).tile);
            }

            public final QSTile getTile() {
                return this.tile;
            }

            public final int hashCode() {
                return this.tile.hashCode();
            }

            public final String toString() {
                return "Tile(tile=" + this.tile + ")";
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ QSTile m6513unboximpl() {
                return this.tile;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$addTile$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $position;
        final /* synthetic */ TileSpec $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TileSpec tileSpec, int i, Continuation continuation) {
            super(2, continuation);
            this.$spec = tileSpec;
            this.$position = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CurrentTilesInteractorImpl.this.new AnonymousClass1(this.$spec, this.$position, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
        
            if (r6.addTile(r1, r3, r4, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L58
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L39
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r6 = com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.this
                kotlinx.coroutines.flow.StateFlow r6 = r6.getCurrentTiles()
                com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$addTile$1$invokeSuspend$$inlined$filter$1 r1 = new com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$addTile$1$invokeSuspend$$inlined$filter$1
                r1.<init>()
                r1.$this_unsafeTransform$inlined = r6
                java.lang.invoke.VarHandle.storeStoreFence()
                r5.label = r3
                java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r1, r5)
                if (r6 != r0) goto L39
                goto L57
            L39:
                com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r6 = com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.this
                com.android.systemui.qs.pipeline.data.repository.TileSpecRepository r6 = com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.access$getTileSpecRepository$p(r6)
                com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r1 = com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.this
                com.android.systemui.user.data.repository.UserRepository r1 = com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.access$getUserRepository$p(r1)
                android.content.pm.UserInfo r1 = r1.getSelectedUserInfo()
                int r1 = r1.id
                com.android.systemui.qs.pipeline.shared.TileSpec r3 = r5.$spec
                int r4 = r5.$position
                r5.label = r2
                java.lang.Object r5 = r6.addTile(r1, r3, r4, r5)
                if (r5 != r0) goto L58
            L57:
                return r0
            L58:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$removeTiles$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Collection<TileSpec> $specs;
        final /* synthetic */ int $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Collection collection, Continuation continuation) {
            super(2, continuation);
            this.$user = i;
            this.$specs = collection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CurrentTilesInteractorImpl.this.new AnonymousClass2(this.$user, this.$specs, continuation);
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
                TileSpecRepository tileSpecRepository = CurrentTilesInteractorImpl.this.tileSpecRepository;
                int i2 = this.$user;
                Collection<TileSpec> collection = this.$specs;
                this.label = 1;
                if (tileSpecRepository.removeTiles(i2, collection, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$resetTiles$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15051 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        public C15051(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CurrentTilesInteractorImpl.this.new C15051(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15051) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List currentTilesSpecs;
            int i;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                currentTilesSpecs = CurrentTilesInteractorImpl.this.getCurrentTilesSpecs();
                int iIntValue = ((Number) CurrentTilesInteractorImpl.this.currentUser.getValue()).intValue();
                TileSpecRepository tileSpecRepository = CurrentTilesInteractorImpl.this.tileSpecRepository;
                this.L$0 = currentTilesSpecs;
                this.I$0 = iIntValue;
                this.label = 1;
                Object objResetToDefault = tileSpecRepository.resetToDefault(iIntValue, this);
                if (objResetToDefault == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = iIntValue;
                obj = objResetToDefault;
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                currentTilesSpecs = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) currentTilesSpecs, (Iterable) obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listMinus) {
                if (obj2 instanceof TileSpec.CustomTileSpec) {
                    arrayList.add(obj2);
                }
            }
            CurrentTilesInteractorImpl currentTilesInteractorImpl = CurrentTilesInteractorImpl.this;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList.get(i3);
                i3++;
                ComponentName componentName = ((TileSpec.CustomTileSpec) obj3).getComponentName();
                int i4 = CurrentTilesInteractorImpl.$r8$clinit;
                currentTilesInteractorImpl.onCustomTileRemoved(i, componentName);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$setTiles$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15062 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<TileSpec> $specs;
        final /* synthetic */ int $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15062(int i, List list, Continuation continuation) {
            super(2, continuation);
            this.$user = i;
            this.$specs = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CurrentTilesInteractorImpl.this.new C15062(this.$user, this.$specs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15062) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TileSpecRepository tileSpecRepository = CurrentTilesInteractorImpl.this.tileSpecRepository;
                int i2 = this.$user;
                List<TileSpec> list = this.$specs;
                this.label = 1;
                if (tileSpecRepository.setTiles(i2, list, this) == coroutine_suspended) {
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

    public CurrentTilesInteractorImpl(TileSpecRepository tileSpecRepository, InstalledTilesComponentRepository installedTilesComponentRepository, UserRepository userRepository, MinimumTilesRepository minimumTilesRepository, RetailModeRepository retailModeRepository, CustomTileStatePersister customTileStatePersister, Lazy lazy, QSFactory qSFactory, CustomTileAddedRepository customTileAddedRepository, TileLifecycleManager.Factory factory, UserTracker userTracker, HeadlessSystemUserMode headlessSystemUserMode, HsuTilesRepository hsuTilesRepository, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, CoroutineScope coroutineScope, QSPipelineLogger qSPipelineLogger, QSPipelineFlagsRepository qSPipelineFlagsRepository, CurrentTilesInteractorEx currentTilesInteractorEx, QSPipelineLoggerEx qSPipelineLoggerEx) {
        this.tileSpecRepository = tileSpecRepository;
        this.installedTilesComponentRepository = installedTilesComponentRepository;
        this.userRepository = userRepository;
        this.minimumTilesRepository = minimumTilesRepository;
        this.retailModeRepository = retailModeRepository;
        this.customTileStatePersister = customTileStatePersister;
        this.newQSTileFactory = lazy;
        this.tileFactory = qSFactory;
        this.customTileAddedRepository = customTileAddedRepository;
        this.tileLifecycleManagerFactory = factory;
        this.userTracker = userTracker;
        this.hsum = headlessSystemUserMode;
        this.hsuTilesRepository = hsuTilesRepository;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.scope = coroutineScope;
        this.logger = qSPipelineLogger;
        this.featureFlags = qSPipelineFlagsRepository;
        this.interactorEx = currentTilesInteractorEx;
        this.loggerEx = qSPipelineLoggerEx;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._currentSpecsAndTiles = MutableStateFlow;
        this.currentTiles = FlowKt.asStateFlow(MutableStateFlow);
        this.specsToTiles = new LinkedHashMap();
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(Integer.valueOf(userTracker.getUserId()));
        this.currentUser = MutableStateFlow2;
        this.userId = FlowKt.asStateFlow(MutableStateFlow2);
        this.isCurrentUserHeadlessSystemUser = userRepository.isCurrentUserHeadlessSystemUser();
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(userTracker.getUserContext());
        this._userContext = MutableStateFlow3;
        this.userContext = FlowKt.asStateFlow(MutableStateFlow3);
        this.userAndTiles = FlowKt.flowOn(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(FlowKt.distinctUntilChanged(FlowKt.transformLatest(MutableStateFlow2, new CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1(this, null))), new UserTilesAndComponents(-1, CollectionsKt__CollectionsKt.emptyList(), SetsKt__SetsKt.emptySet()), new CurrentTilesInteractorImpl$userAndTiles$2(3, null)), coroutineDispatcher2);
        if (currentTilesInteractorEx.isNeedTileCollection()) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new CurrentTilesInteractorImpl$startTileCollection$1(this, null), 7);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (r5.hsuTilesRepository.isTileAllowed(r6) == false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$createTile(com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r5, com.android.systemui.qs.pipeline.shared.TileSpec r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1 r0 = (com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1 r0 = new com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$1
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            if (r2 == 0) goto L52
            r6 = 1
            if (r2 == r6) goto L3a
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$0
            com.android.systemui.qs.pipeline.shared.TileSpec r6 = (com.android.systemui.qs.pipeline.shared.TileSpec) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L67
        L34:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L3a:
            java.lang.Object r6 = r0.L$0
            com.android.systemui.qs.pipeline.shared.TileSpec r6 = (com.android.systemui.qs.pipeline.shared.TileSpec) r6
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L55
            com.android.systemui.qs.pipeline.data.repository.HsuTilesRepository r7 = r5.hsuTilesRepository
            boolean r7 = r7.isTileAllowed(r6)
            if (r7 != 0) goto L55
            goto L85
        L52:
            kotlin.ResultKt.throwOnFailure(r7)
        L55:
            kotlinx.coroutines.CoroutineDispatcher r7 = r5.mainDispatcher
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$tile$1 r2 = new com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$createTile$tile$1
            r2.<init>(r5, r6, r4)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L67
            return r1
        L67:
            com.android.systemui.plugins.qs.QSTile r7 = (com.android.systemui.plugins.qs.QSTile) r7
            java.lang.String r0 = "innerFake_device"
            java.lang.String r1 = r6.getSpec()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L86
            com.oplusos.systemui.common.feature.QSFeatureOption r0 = com.oplusos.systemui.common.feature.QSFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.QSFeatureOption.isSupportMyDevice()
            if (r0 != 0) goto L86
            if (r7 == 0) goto L85
            r7.destroy()
        L85:
            return r4
        L86:
            if (r7 != 0) goto L8e
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r5 = r5.logger
            r5.logTileNotFoundInFactory(r6)
            return r4
        L8e:
            boolean r0 = r7.isAvailable()
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r5 = r5.logger
            if (r0 != 0) goto L9f
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$TileDestroyedReason r0 = com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger.TileDestroyedReason.NEW_TILE_NOT_AVAILABLE
            r5.logTileDestroyed(r6, r0)
            r7.destroy()
            return r4
        L9f:
            r5.logTileCreated(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl.access$createTile(com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl, com.android.systemui.qs.pipeline.shared.TileSpec, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final QSTile access$processExistingTile(CurrentTilesInteractorImpl currentTilesInteractorImpl, TileSpec tileSpec, TileOrNotInstalled tileOrNotInstalled, int i) {
        if (tileOrNotInstalled instanceof TileOrNotInstalled.NotInstalled) {
            return null;
        }
        if (!(tileOrNotInstalled instanceof TileOrNotInstalled.Tile)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        QSTile qSTileM6513unboximpl = ((TileOrNotInstalled.Tile) tileOrNotInstalled).m6513unboximpl();
        if (qSTileM6513unboximpl.isDestroyed()) {
            currentTilesInteractorImpl.logger.logTileDestroyedIgnored(tileSpec);
            return null;
        }
        if (!currentTilesInteractorImpl.hsuTilesRepository.isTileAllowed(tileSpec)) {
            currentTilesInteractorImpl.logger.logTileDestroyed(tileSpec, QSPipelineLogger.TileDestroyedReason.TILE_NOT_ALLOWED_FOR_HSU);
            qSTileM6513unboximpl.destroy();
            return null;
        }
        if (!qSTileM6513unboximpl.isAvailable()) {
            currentTilesInteractorImpl.logger.logTileDestroyed(tileSpec, QSPipelineLogger.TileDestroyedReason.EXISTING_TILE_NOT_AVAILABLE);
            qSTileM6513unboximpl.destroy();
            return null;
        }
        if (qSTileM6513unboximpl instanceof CustomTile) {
            CustomTile customTile = (CustomTile) qSTileM6513unboximpl;
            if (customTile.getUser() != i) {
                customTile.destroy();
                currentTilesInteractorImpl.logger.logTileDestroyed(tileSpec, QSPipelineLogger.TileDestroyedReason.CUSTOM_TILE_USER_CHANGED);
                return null;
            }
        } else if (qSTileM6513unboximpl.getCurrentTileUser() != i) {
            qSTileM6513unboximpl.userSwitch(i);
            currentTilesInteractorImpl.logger.logTileUserChanged(tileSpec, i);
            return qSTileM6513unboximpl;
        }
        return qSTileM6513unboximpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMinTiles() {
        if (this.retailModeRepository.getInRetailMode()) {
            return 1;
        }
        return this.minimumTilesRepository.getMinNumberOfTiles();
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public void addTile(TileSpec tileSpec, int i) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, this.backgroundDispatcher, null, new AnonymousClass1(tileSpec, i, null), 5);
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public QSTile createTileSync(TileSpec tileSpec) {
        QSTile qSTileCreateTile = this.featureFlags.getTilesEnabled() ? ((NewQSTileFactory) this.newQSTileFactory.get()).createTile(tileSpec.getSpec()) : null;
        return qSTileCreateTile == null ? this.tileFactory.createTile(tileSpec.getSpec()) : qSTileCreateTile;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("CurrentTileInteractorImpl:");
        printWriter.println("User: " + getUserId().getValue());
        Iterable iterable = (Iterable) getCurrentTiles().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileModel) it.next()).getTile());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof Dumpable) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            ((Dumpable) obj2).dump(printWriter, strArr);
        }
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor, com.android.systemui.ProtoDumpable
    public void dumpProto(SystemUIProtoDump systemUIProtoDump, String[] strArr) {
        Iterable iterable = (Iterable) getCurrentTiles().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileModel) it.next()).getTile().getState());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            QSTile.State state = (QSTile.State) obj;
            QsTileState proto = state != null ? TileStateToProtoKt.toProto(state) : null;
            if (proto != null) {
                arrayList2.add(proto);
            }
        }
        systemUIProtoDump.tiles = (QsTileState[]) arrayList2.toArray(new QsTileState[0]);
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public /* bridge */ /* synthetic */ List getCurrentQSTiles() {
        return super.getCurrentQSTiles();
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public StateFlow getCurrentTiles() {
        return this.currentTiles;
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public /* bridge */ /* synthetic */ List getCurrentTilesSpecs() {
        return super.getCurrentTilesSpecs();
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public Flow getUserAndTiles() {
        return this.userAndTiles;
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public StateFlow getUserContext() {
        return this.userContext;
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public StateFlow getUserId() {
        return this.userId;
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public StateFlow isCurrentUserHeadlessSystemUser() {
        return this.isCurrentUserHeadlessSystemUser;
    }

    public final void onCustomTileRemoved(int i, ComponentName componentName) {
        TileLifecycleManager tileLifecycleManagerCreate = this.tileLifecycleManagerFactory.create(new Intent().setComponent(componentName), UserHandle.of(i));
        tileLifecycleManagerCreate.onStopListening();
        tileLifecycleManagerCreate.onTileRemoved();
        this.customTileStatePersister.removeState(new TileServiceKey(componentName, i));
        this.customTileAddedRepository.setTileAdded(componentName, i, false);
        tileLifecycleManagerCreate.flushMessagesAndUnbind();
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public void removeTiles(Collection<? extends TileSpec> collection) {
        Set set = CollectionsKt___CollectionsKt.toSet(getCurrentTilesSpecs());
        int iIntValue = ((Number) this.currentUser.getValue()).intValue();
        Set set2 = set;
        Collection<? extends TileSpec> collection2 = collection;
        Set setIntersect = CollectionsKt___CollectionsKt.intersect(set2, collection2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setIntersect) {
            if (obj instanceof TileSpec.CustomTileSpec) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            onCustomTileRemoved(iIntValue, ((TileSpec.CustomTileSpec) obj2).getComponentName());
        }
        if (CollectionsKt___CollectionsKt.intersect(set2, collection2).isEmpty()) {
            return;
        }
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass2(iIntValue, collection, null), 7);
    }

    public final void resetTiles() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C15051(null), 7);
    }

    @Override // com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor
    public void setTiles(List<? extends TileSpec> list) {
        List currentTilesSpecs = getCurrentTilesSpecs();
        int iIntValue = ((Number) this.currentUser.getValue()).intValue();
        if (Intrinsics.areEqual(currentTilesSpecs, list)) {
            return;
        }
        List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) currentTilesSpecs, (Iterable) list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMinus) {
            if (obj instanceof TileSpec.CustomTileSpec) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            onCustomTileRemoved(iIntValue, ((TileSpec.CustomTileSpec) obj2).getComponentName());
        }
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C15062(iIntValue, list, null), 7);
    }
}
