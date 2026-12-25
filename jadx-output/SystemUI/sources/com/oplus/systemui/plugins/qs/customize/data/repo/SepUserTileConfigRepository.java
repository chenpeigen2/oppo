package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.TileSpecOperate;
import com.oplus.systemui.plugins.qs.Dumpable;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig;
import com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.OperateTile;
import com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.RemoveTiles;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SepUserTileConfigRepository implements ISepTileConfigRepository, Dumpable, ISepTileConfigCtrlA, ISepTileConfigCtrlB, ISepTileConfigCtrlAB {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SepUserTileConfigRepository";
    public final /* synthetic */ SepTileConfigCtrlADefault $$delegate_0;
    public final /* synthetic */ SepTileConfigCtrlBDefault $$delegate_1;
    public final /* synthetic */ SepTileConfigCtrlABDefault $$delegate_2;
    public MutableStateFlow _gridInfo;
    public StateFlow _tileUiConfigs;
    private final CoroutineDispatcher bgDispatcher;
    private final MutableSharedFlow changeEvents;
    public volatile boolean defaultTilesMatched;
    private final CoroutineScope mainScope;
    private final SepTileMatchedStateSharedPreferenceRepository matchedStateRepository;
    private final Mutex mutex = MutexKt.Mutex(false);
    private final MutableStateFlow persistFlow = FlowExtKt.traceAs(StateFlowKt.MutableStateFlow(null), "SepUserTileConfigRepository-persistFlow");
    private final OplusSeparateQSPlugin.IStub pluginStub;
    private final SepDefaultGridInfoRepository sepDefaultGridInfoRepository;
    private final SepDefaultTileSpecRepository sepDefaultTileSpecRepo;
    private final SepEditDBTileRepository sepEditDBTileRepository;
    private final SepRestoreTileConfig sepRestoreTileConfig;
    private final SeparateQsTileListLogBuffer separateQsTileLogger;
    private final SepStaticTileConfigRepository staticTileConfigRepo;
    public final int userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x016c  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01d8  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01ba -> B:62:0x01bf). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final java.lang.Object access$parseSortedList(com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.Companion r16, java.util.List r17, kotlin.jvm.functions.Function2 r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
            /*
                Method dump skipped, instructions count: 475
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.Companion.access$parseSortedList(com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$Companion, java.util.List, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
        }

        public static Pair parsePreAndPost(SepTileEntity sepTileEntity) {
            String expandInfo = sepTileEntity.getExpandInfo();
            List listSplit$default = expandInfo != null ? StringsKt__StringsKt.split$default(expandInfo, new String[]{","}, 0, 6) : null;
            return (listSplit$default == null || listSplit$default.size() != 2) ? new Pair("null", "null") : new Pair(listSplit$default.get(0), listSplit$default.get(1));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        SepUserTileConfigRepository create(int i, MutableSharedFlow mutableSharedFlow);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$changeGridInfo$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return SepUserTileConfigRepository.this.changeGridInfo(0, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$changeGridInfo$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ GridInfoEntity $gridEntity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(GridInfoEntity gridInfoEntity, Continuation continuation) {
            super(2, continuation);
            this.$gridEntity = gridInfoEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SepUserTileConfigRepository.this.new AnonymousClass3(this.$gridEntity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepEditDBTileRepository sepEditDBTileRepository = SepUserTileConfigRepository.this.sepEditDBTileRepository;
                GridInfoEntity gridInfoEntity = this.$gridEntity;
                this.label = 1;
                if (sepEditDBTileRepository.insertGridInfo(gridInfoEntity, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$copyToMemRepo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C21581 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C21581(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.copyToMemRepo(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$createMapperRepo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21591 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C21591(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.createMapperRepo(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$gridInfo$1, reason: invalid class name and case insensitive filesystem */
    final class C21601 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C21601(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.gridInfo(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTileUiConfigIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    final class C21611 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C21611(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.loadTileUiConfigIfNeeded(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromDb$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C21621 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C21621(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.loadTilesFromDb(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromDb$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C21633 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21633(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SepUserTileConfigRepository.this.new C21633(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21633) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0088, code lost:
        
            if (r2 == r1) goto L44;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00f3  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x016b  */
        /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Iterable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x014c -> B:35:0x0155). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 511
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21633.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromDbOrDefault$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C21641 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C21641(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.loadTilesFromDbOrDefault(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromDefault$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C21651 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public C21651(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.loadTilesFromDefault(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromQsSettings$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C21661 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C21661(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.loadTilesFromQsSettings(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromQsSettings$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SepUserTileConfigRepository.this.new AnonymousClass2(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<String> mutableList;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) SepUserTileConfigRepository.this.pluginStub.getInitQsSettingsState(this.$userId));
                boolean zIsEmpty = mutableList.isEmpty();
                SepUserTileConfigRepository sepUserTileConfigRepository = SepUserTileConfigRepository.this;
                if (zIsEmpty) {
                    sepUserTileConfigRepository.separateQsTileLogger.logTile("[loadTilesFromQsSettings] qsSettingInitState is empty");
                    return new Pair(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
                }
                SepRestoreTileConfig sepRestoreTileConfig = sepUserTileConfigRepository.sepRestoreTileConfig;
                MutableStateFlow mutableStateFlow = SepUserTileConfigRepository.this._gridInfo;
                GridInfoEntity gridInfoEntity = (GridInfoEntity) (mutableStateFlow != null ? mutableStateFlow : null).getValue();
                this.L$0 = SpillingKt.nullOutSpilledVariable(mutableList);
                this.label = 1;
                SepRestoreTileConfig.Companion companion = SepRestoreTileConfig.Companion;
                obj = sepRestoreTileConfig.loadTilesFromQsSettings(mutableList, gridInfoEntity, true, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Object obj2 = this.L$1;
                ResultKt.throwOnFailure(obj);
                return obj2;
            }
            mutableList = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) obj;
            MutableStateFlow mutableStateFlow2 = SepUserTileConfigRepository.this.persistFlow;
            List listPlus = CollectionsKt___CollectionsKt.plus((Collection) pair.getFirst(), (Iterable) pair.getSecond());
            this.L$0 = SpillingKt.nullOutSpilledVariable(mutableList);
            this.L$1 = obj;
            this.L$2 = SpillingKt.nullOutSpilledVariable(pair);
            this.I$0 = 0;
            this.label = 2;
            return mutableStateFlow2.emit(listPlus, this) == coroutine_suspended ? coroutine_suspended : obj;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$prependDefault$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21671 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C21671(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.prependDefault(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$reconcileRestore$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21681 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C21681(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.reconcileRestore(null, false, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$tileConfigs$1, reason: invalid class name and case insensitive filesystem */
    final class C21691 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C21691(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepUserTileConfigRepository.this.tileConfigs(this);
        }
    }

    public SepUserTileConfigRepository(int i, SepDefaultGridInfoRepository sepDefaultGridInfoRepository, SepDefaultTileSpecRepository sepDefaultTileSpecRepository, SepStaticTileConfigRepository sepStaticTileConfigRepository, SepEditDBTileRepository sepEditDBTileRepository, OplusSeparateQSPlugin.IStub iStub, SepTileMatchedStateSharedPreferenceRepository sepTileMatchedStateSharedPreferenceRepository, SepRestoreTileConfig sepRestoreTileConfig, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, MutableSharedFlow mutableSharedFlow, SeparateQsTileListLogBuffer separateQsTileListLogBuffer) {
        this.$$delegate_0 = new SepTileConfigCtrlADefault(mutableSharedFlow, sepStaticTileConfigRepository);
        this.$$delegate_1 = new SepTileConfigCtrlBDefault(mutableSharedFlow, sepStaticTileConfigRepository);
        this.$$delegate_2 = new SepTileConfigCtrlABDefault(mutableSharedFlow, sepStaticTileConfigRepository);
        this.userId = i;
        this.sepDefaultGridInfoRepository = sepDefaultGridInfoRepository;
        this.sepDefaultTileSpecRepo = sepDefaultTileSpecRepository;
        this.staticTileConfigRepo = sepStaticTileConfigRepository;
        this.sepEditDBTileRepository = sepEditDBTileRepository;
        this.pluginStub = iStub;
        this.matchedStateRepository = sepTileMatchedStateSharedPreferenceRepository;
        this.sepRestoreTileConfig = sepRestoreTileConfig;
        this.mainScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.changeEvents = mutableSharedFlow;
        this.separateQsTileLogger = separateQsTileListLogBuffer;
        this.defaultTilesMatched = sepTileMatchedStateSharedPreferenceRepository.isMatched(i);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "SepUserTileConfigRepository-launch-startCollectPersistFlow", coroutineDispatcher, null, new SepUserTileConfigRepository$startCollectPersistFlow$1(this, null), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$loadGridInfoFromDBOrDefault(com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository r4, int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadGridInfoFromDBOrDefault$1
            if (r0 == 0) goto L16
            r0 = r6
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadGridInfoFromDBOrDefault$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadGridInfoFromDBOrDefault$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadGridInfoFromDBOrDefault$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadGridInfoFromDBOrDefault$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            int r5 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository r6 = r4.sepEditDBTileRepository
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.queryGridInfo(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r6 = (com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity) r6
            com.oplus.systemui.plugins.qs.customize.data.repo.SepDefaultGridInfoRepository r4 = r4.sepDefaultGridInfoRepository
            java.util.List r4 = r4.getDefaultGridInfo()
            if (r6 != 0) goto L69
            com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r6 = new com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity
            r0 = 0
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Object r4 = r4.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = java.lang.Integer.parseInt(r4)
            r6.<init>(r5, r0, r4)
        L69:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.access$loadGridInfoFromDBOrDefault(com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    private final Pair<List<String>, List<String>> getDefaultTiles() {
        return this.sepDefaultTileSpecRepo.getDefaultTileSpecs();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object addTileWithLoc(String str, int i, Loc loc, SpanSize spanSize, boolean z, Continuation continuation) {
        return this.$$delegate_0.addTileWithLoc(str, i, loc, spanSize, z, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlB
    public Object addTilesNonLoc(Collection<String> collection, int i, boolean z, Continuation continuation) {
        return this.$$delegate_1.addTilesNonLoc(collection, i, z, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0106, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r11, r4, r0) != r1) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef A[PHI: r2 r9 r10
  0x00ef: PHI (r2v12 com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity) = 
  (r2v11 com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity)
  (r2v16 com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity)
 binds: [B:49:0x00ec, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r9v4 int) = (r9v3 int), (r9v7 int) binds: [B:49:0x00ec, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r10v4 int) = (r10v3 int), (r10v7 int) binds: [B:49:0x00ec, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object changeGridInfo(int r9, int r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.changeGridInfo(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object clipSize(String str, SpanSize spanSize, Continuation continuation) {
        return this.$$delegate_0.clipSize(str, spanSize, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object copyToMemRepo(kotlin.coroutines.Continuation r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21581
            if (r0 == 0) goto L13
            r0 = r13
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$copyToMemRepo$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21581) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$copyToMemRepo$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$copyToMemRepo$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L30
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r13)
            goto L3c
        L2a:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r13)
            r0.label = r3
            java.lang.Object r13 = r12.loadTileUiConfigIfNeeded(r0)
            if (r13 != r1) goto L3c
            return r1
        L3c:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository r5 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository
            kotlinx.coroutines.flow.StateFlow r13 = r12._tileUiConfigs
            if (r13 != 0) goto L43
            r13 = r4
        L43:
            java.lang.Object r13 = r13.getValue()
            r7 = r13
            kotlin.Pair r7 = (kotlin.Pair) r7
            kotlinx.coroutines.flow.MutableStateFlow r13 = r12._gridInfo
            if (r13 != 0) goto L4f
            r13 = r4
        L4f:
            java.lang.Object r13 = r13.getValue()
            r8 = r13
            com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r8 = (com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity) r8
            kotlinx.coroutines.CoroutineScope r9 = r12.mainScope
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository r10 = r12.staticTileConfigRepo
            r13 = 0
            r0 = 7
            kotlinx.coroutines.flow.MutableSharedFlow r11 = kotlinx.coroutines.flow.SharedFlowKt.MutableSharedFlow$default(r13, r13, r4, r0)
            r6 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.copyToMemRepo(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createMapperRepo(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21591
            if (r0 == 0) goto L13
            r0 = r6
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$createMapperRepo$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21591) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$createMapperRepo$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$createMapperRepo$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3c
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r6 = r5.tileConfigs(r0)
            if (r6 != r1) goto L3c
            return r1
        L3c:
            kotlinx.coroutines.flow.Flow r6 = (kotlinx.coroutines.flow.Flow) r6
            kotlinx.coroutines.flow.MutableStateFlow r0 = r5._gridInfo
            if (r0 != 0) goto L43
            goto L44
        L43:
            r3 = r0
        L44:
            kotlinx.coroutines.CoroutineScope r5 = r5.mainScope
            com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository
            r0.<init>(r6, r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.createMapperRepo(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object deform(int i, SpanSize spanSize, boolean z, Continuation continuation) {
        return this.$$delegate_0.deform(i, spanSize, z, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlB
    public Object dragItem(int i, int i2, boolean z, Continuation continuation) {
        return this.$$delegate_1.dragItem(i, i2, z, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(TAG);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  userId: ", this.userId, printWriter);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  defaultMatched: ", this.defaultTilesMatched);
        StateFlow stateFlow = this._tileUiConfigs;
        if (stateFlow != null) {
            if (stateFlow == null) {
                stateFlow = null;
            }
            DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  tiles: ", stateFlow.getValue(), printWriter);
        }
        MutableStateFlow mutableStateFlow = this._gridInfo;
        if (mutableStateFlow != null) {
            DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  gridInfo: ", (mutableStateFlow != null ? mutableStateFlow : null).getValue(), printWriter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigFlow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object gridInfo(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21601
            if (r0 == 0) goto L13
            r0 = r6
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$gridInfo$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21601) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$gridInfo$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$gridInfo$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3c
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r6 = r5.loadTileUiConfigIfNeeded(r0)
            if (r6 != r1) goto L3c
            return r1
        L3c:
            kotlinx.coroutines.flow.MutableStateFlow r5 = r5._gridInfo
            if (r5 != 0) goto L41
            return r3
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.gridInfo(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8 A[Catch: all -> 0x005f, TryCatch #3 {all -> 0x005f, blocks: (B:22:0x005a, B:48:0x00d1, B:49:0x00e2, B:51:0x00e8, B:53:0x00ff, B:56:0x010b, B:57:0x010f), top: B:76:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadTileUiConfigIfNeeded(kotlin.coroutines.jvm.internal.ContinuationImpl r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.loadTileUiConfigIfNeeded(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadTilesFromDb(int r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21621
            if (r0 == 0) goto L13
            r0 = r10
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromDb$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21621) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromDb$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromDb$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = "SepUserTileConfigRepository-->"
            java.lang.String r5 = "SystemUi--QuickSettings"
            java.lang.String r6 = "QuickSettings"
            r7 = 1
            if (r2 == 0) goto L36
            if (r2 != r7) goto L30
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5c
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L36:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r10 == 0) goto L4a
            boolean r10 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
            if (r10 == 0) goto L4a
            java.lang.String r10 = "[loadTilesFromDb] for "
            com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0.m(r9, r10, r4, r5)
        L4a:
            kotlinx.coroutines.CoroutineDispatcher r10 = r8.bgDispatcher
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromDb$3 r2 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromDb$3
            r2.<init>(r9, r3)
            r0.I$0 = r9
            r0.label = r7
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0)
            if (r10 != r1) goto L5c
            return r1
        L5c:
            r8 = r10
            kotlin.Pair r8 = (kotlin.Pair) r8
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r9 == 0) goto L8a
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
            if (r9 == 0) goto L8a
            java.lang.Object r9 = r8.getFirst()
            java.util.List r9 = (java.util.List) r9
            int r9 = r9.size()
            java.lang.Object r8 = r8.getSecond()
            java.util.List r8 = (java.util.List) r8
            int r8 = r8.size()
            java.lang.String r0 = "[loadTilesFromDb] result first.size="
            java.lang.String r1 = ", second.size="
            java.lang.String r8 = com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m(r0, r9, r8, r1, r4)
            android.util.Log.d(r5, r8)
        L8a:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.loadTilesFromDb(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadTilesFromDbOrDefault(int r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.loadTilesFromDbOrDefault(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0126 -> B:34:0x0127). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x01e5 -> B:49:0x01e6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadTilesFromDefault(int r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.loadTilesFromDefault(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadTilesFromQsSettings(int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21661
            if (r0 == 0) goto L13
            r0 = r7
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromQsSettings$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21661) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromQsSettings$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromQsSettings$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L45
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = r5.bgDispatcher
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromQsSettings$2 r2 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$loadTilesFromQsSettings$2
            r2.<init>(r6, r3)
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            r6 = r7
            kotlin.Pair r6 = (kotlin.Pair) r6
            com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer r5 = r5.separateQsTileLogger
            java.lang.Object r0 = r6.getFirst()
            java.util.List r0 = (java.util.List) r0
            int r0 = r0.size()
            java.lang.Object r6 = r6.getSecond()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            java.lang.String r1 = "[loadTilesFromQsSettings] result first.size="
            java.lang.String r2 = ", second.size="
            java.lang.String r6 = androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0.m(r0, r6, r1, r2)
            java.lang.String r0 = "SepUserTileConfigRepository"
            r5.logTile(r0, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.loadTilesFromQsSettings(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object moveTile(List<String> list, int i, Loc loc, boolean z, Continuation continuation) {
        return this.$$delegate_2.moveTile(list, i, loc, z, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object operateTiles(List<? extends TileSpecOperate> list, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new OperateTile(list, !this.defaultTilesMatched), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00fe, code lost:
    
        if (r1.emit(r4, r2) == r3) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00cf -> B:23:0x00d0). Please report as a decompilation issue!!! */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object prependDefault(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.prependDefault(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x01b2, code lost:
    
        if (restoreTileConfig(r9, r10, r3, r11) == r2) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object reconcileRestore(java.lang.String r17, boolean r18, java.util.Set<java.lang.String> r19, java.util.Set<java.lang.String> r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.reconcileRestore(java.lang.String, boolean, java.util.Set, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object removeEmptyPage(Continuation continuation) {
        return this.$$delegate_0.removeEmptyPage(continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object removeTiles(Collection<String> collection, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new RemoveTiles(collection, !this.defaultTilesMatched), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object restoreTileConfig(List<TileConfig> list, List<TileConfig> list2, boolean z, Continuation continuation) {
        this.separateQsTileLogger.logTile(TAG, "fromQsSettings=" + z + ", tileConfigs.size=" + (list != null ? Boxing.boxInt(list.size()) : null) + ", invalidLocTiles.size=" + (list2 != null ? Boxing.boxInt(list2.size()) : null));
        if (z) {
            updateMatchedState(false);
        }
        Object tileConfigs = setTileConfigs(list, list2, continuation);
        return tileConfigs == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? tileConfigs : Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object setTileConfigs(List<TileConfig> list, List<TileConfig> list2, Continuation continuation) {
        return this.$$delegate_2.setTileConfigs(list, list2, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object setTiles(List<String> list, Continuation continuation) {
        return this.$$delegate_2.setTiles(list, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object swapTile(String str, String str2, boolean z, Continuation continuation) {
        return this.$$delegate_2.swapTile(str, str2, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigFlow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object tileConfigs(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21691
            if (r0 == 0) goto L13
            r0 = r6
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$tileConfigs$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.C21691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$tileConfigs$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository$tileConfigs$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3c
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r6 = r5.loadTileUiConfigIfNeeded(r0)
            if (r6 != r1) goto L3c
            return r1
        L3c:
            kotlinx.coroutines.flow.StateFlow r5 = r5._tileUiConfigs
            if (r5 != 0) goto L41
            return r3
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.tileConfigs(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void updateMatchedState(boolean z) {
        int i = this.userId;
        boolean z2 = this.defaultTilesMatched;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("updateMatchedState: ", i, " new=", " old=", z);
        sbM.append(z2);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
        if (this.defaultTilesMatched != z) {
            this.defaultTilesMatched = z;
            this.matchedStateRepository.setMatched(this.userId, z);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository, com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlA
    public Object dragItem(int i, Loc loc, boolean z, Continuation continuation) {
        return this.$$delegate_0.dragItem(i, loc, z, continuation);
    }
}
