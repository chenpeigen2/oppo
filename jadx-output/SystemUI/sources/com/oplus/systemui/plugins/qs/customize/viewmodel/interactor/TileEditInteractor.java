package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.Dumpable;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.DataConvertorKt;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.DeformAlgHelper;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgHelper;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository;
import com.oplus.systemui.plugins.qs.customize.viewmodel.IntentTarget;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.IStepStatus;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.LocationAlgSession;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.StepStatus;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TileEditInteractor implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TileEditInteractor";
    private GridInfoEntity gridInfo;
    private Job job;
    private final LocationAlgSession locationAlgSession = new LocationAlgSession();
    private final CoroutineScope mainScope;
    private Pair<? extends List<TileConfig>, ? extends List<TileConfig>> originTiles;
    private final TileConfigRepoSwitcher repoSwitcherInteractor;
    private final SeparateQsTileListLogBuffer separateQsTileLogger;
    private ISepTileConfigRepository tileConfigRepoInEdit;
    private StateFlow tileConfigs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$checkTiles$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileEditInteractor.this.checkTiles(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$dragEnd$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21861 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C21861(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileEditInteractor.this.dragEnd(false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$enterEditMode$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$enterEditMode$2$2, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes8.dex */
        final class C08172 extends SuspendLambda implements Function2 {
            final /* synthetic */ GridInfoEntity $localGridInfo;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08172(GridInfoEntity gridInfoEntity, Continuation continuation) {
                super(2, continuation);
                this.$localGridInfo = gridInfoEntity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C08172 c08172 = new C08172(this.$localGridInfo, continuation);
                c08172.L$0 = obj;
                return c08172;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08172) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                LocationAlgHelper.refreshPageUseInfos(DataConvertorKt.mergeTwoCols(this.$localGridInfo), DataConvertorKt.mergeTwoCols((List<TileConfig>) pair.getFirst()));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TileEditInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00f1, code lost:
        
            if (com.android.app.tracing.coroutines.flow.FlowExtKt.collectLatestTraced(r1, r5, r8) != r0) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instructions count: 247
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$exitEditMode$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C21871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C21871(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TileEditInteractor.this.exitEditMode(this);
        }
    }

    public TileEditInteractor(TileConfigRepoSwitcher tileConfigRepoSwitcher, CoroutineScope coroutineScope, SeparateQsTileListLogBuffer separateQsTileListLogBuffer) {
        this.repoSwitcherInteractor = tileConfigRepoSwitcher;
        this.mainScope = coroutineScope;
        this.separateQsTileLogger = separateQsTileListLogBuffer;
    }

    public final Object addTile(String str, int i, Loc loc, SpanSize spanSize, Continuation continuation) {
        Object objAddTileWithLoc;
        SeparateQsTileListLogBuffer separateQsTileListLogBuffer = this.separateQsTileLogger;
        ISepTileConfigRepository iSepTileConfigRepository = this.tileConfigRepoInEdit;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "[addTileWithLoc] ", str, ", targetPageIndex=", ", repo=");
        sbM4621m.append(iSepTileConfigRepository);
        separateQsTileListLogBuffer.logTile(TAG, sbM4621m.toString());
        ISepTileConfigRepository iSepTileConfigRepository2 = this.tileConfigRepoInEdit;
        return (iSepTileConfigRepository2 == null || (objAddTileWithLoc = iSepTileConfigRepository2.addTileWithLoc(str, i, loc, spanSize, false, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objAddTileWithLoc;
    }

    public final Object addTileNonLoc(String str, int i, Continuation continuation) {
        Object objAddTilesNonLoc;
        SeparateQsTileListLogBuffer separateQsTileListLogBuffer = this.separateQsTileLogger;
        ISepTileConfigRepository iSepTileConfigRepository = this.tileConfigRepoInEdit;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "[addTileNonLoc] ", str, ", position=", ", repo=");
        sbM4621m.append(iSepTileConfigRepository);
        separateQsTileListLogBuffer.logTile(TAG, sbM4621m.toString());
        ISepTileConfigRepository iSepTileConfigRepository2 = this.tileConfigRepoInEdit;
        return (iSepTileConfigRepository2 == null || (objAddTilesNonLoc = iSepTileConfigRepository2.addTilesNonLoc(CollectionsKt__CollectionsJVMKt.listOf(str), i, false, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objAddTilesNonLoc;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkTiles(kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$checkTiles$1 r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$checkTiles$1 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$checkTiles$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L33
            java.lang.Object r9 = r0.L$1
            kotlin.Pair r9 = (kotlin.Pair) r9
            java.lang.Object r9 = r0.L$0
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb8
        L33:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        L39:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.internal.Ref$BooleanRef r10 = new kotlin.jvm.internal.Ref$BooleanRef
            r10.<init>()
            r10.element = r4
            kotlinx.coroutines.flow.StateFlow r2 = r9.tileConfigs
            if (r2 == 0) goto L65
            java.lang.Object r2 = r2.getValue()
            kotlin.Pair r2 = (kotlin.Pair) r2
            if (r2 == 0) goto L65
            com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r5 = r9.gridInfo
            if (r5 == 0) goto L65
            com.oplus.systemui.plugins.qs.customize.data.algorithm.TileCheckHelper r6 = com.oplus.systemui.plugins.qs.customize.data.algorithm.TileCheckHelper.INSTANCE
            java.lang.Object r2 = r2.getFirst()
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.List r2 = kotlin.collections.CollectionsKt___CollectionsKt.toMutableList(r2)
            boolean r2 = r6.checkTiles(r2, r5)
            r10.element = r2
        L65:
            boolean r2 = r10.element
            if (r2 != 0) goto Lb8
            kotlin.Pair<? extends java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig>, ? extends java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig>> r2 = r9.originTiles
            if (r2 == 0) goto Lb8
            kotlinx.coroutines.flow.StateFlow r5 = r9.tileConfigs
            if (r5 == 0) goto L78
            java.lang.Object r5 = r5.getValue()
            kotlin.Pair r5 = (kotlin.Pair) r5
            goto L79
        L78:
            r5 = r3
        L79:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "[checkTiles] fail setTileConfigs tiles: "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r6 = 8
            java.lang.String r7 = "QuickSettings"
            java.lang.String r8 = "TileEditInteractor"
            com.oplusos.systemui.common.util.LogUtil.i$default(r7, r8, r5, r3, r6)
            com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository r9 = r9.tileConfigRepoInEdit
            if (r9 == 0) goto Lb8
            java.lang.Object r3 = r2.getFirst()
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r5 = r2.getSecond()
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r10
            r10 = 0
            r0.I$0 = r10
            r0.label = r4
            java.lang.Object r9 = r9.setTileConfigs(r3, r5, r0)
            if (r9 != r1) goto Lb8
            return r1
        Lb8:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor.checkTiles(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object clipTileSize(String str, SpanSize spanSize, boolean z, Continuation continuation) {
        Object objClipSize;
        TileConfigRepoSwitcher tileConfigRepoSwitcher = this.repoSwitcherInteractor;
        ISepTileConfigRepository editTileConfigRepo = z ? tileConfigRepoSwitcher.getEditTileConfigRepo() : tileConfigRepoSwitcher.getSrcTileConfigRepo();
        return (editTileConfigRepo == null || (objClipSize = editTileConfigRepo.clipSize(str, spanSize, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objClipSize;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deform(int r5, com.oplusos.systemui.common.model.SpanSize r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L2f
            java.lang.String r0 = "QuickSettings"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L2f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[deform] draggingIndex="
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = ", size="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "TileEditInteractor-->"
            java.lang.String r0 = r1.concat(r0)
            java.lang.String r1 = "SystemUi--QuickSettings"
            android.util.Log.d(r1, r0)
        L2f:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.LocationAlgSession r0 = r4.locationAlgSession
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.IStepStatus r0 = r0.last()
            r1 = 0
            if (r0 == 0) goto L47
            java.util.List r2 = r0.getTiles()
            int r3 = r0.getIndex()
            java.lang.Object r2 = r2.get(r3)
            com.oplus.systemui.plugins.qs.customize.data.model.TileConfig r2 = (com.oplus.systemui.plugins.qs.customize.data.model.TileConfig) r2
            goto L48
        L47:
            r2 = r1
        L48:
            if (r2 == 0) goto L4f
            com.oplusos.systemui.common.model.SpanSize r3 = r2.getSize()
            goto L50
        L4f:
            r3 = r1
        L50:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 == 0) goto L71
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.LocationAlgSession r5 = r4.locationAlgSession
            r5.pop()
            com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository r4 = r4.tileConfigRepoInEdit
            if (r4 == 0) goto Lb8
            java.util.List r5 = r0.getTiles()
            java.lang.Object r4 = r4.setTileConfigs(r5, r1, r7)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L6e
            return r4
        L6e:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L71:
            kotlinx.coroutines.flow.StateFlow r3 = r4.tileConfigs
            if (r3 == 0) goto L84
            java.lang.Object r3 = r3.getValue()
            kotlin.Pair r3 = (kotlin.Pair) r3
            if (r3 == 0) goto L84
            java.lang.Object r3 = r3.getFirst()
            java.util.List r3 = (java.util.List) r3
            goto L85
        L84:
            r3 = r1
        L85:
            if (r3 == 0) goto La5
            if (r0 == 0) goto L9b
            int r0 = r0.getIndex()
            if (r0 != r5) goto L9b
            if (r2 == 0) goto L95
            com.oplusos.systemui.common.model.SpanSize r1 = r2.getSize()
        L95:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r0 != 0) goto La5
        L9b:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.LocationAlgSession r0 = r4.locationAlgSession
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.StepStatus r1 = new com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.StepStatus
            r1.<init>(r3, r5)
            r0.push(r1)
        La5:
            com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository r4 = r4.tileConfigRepoInEdit
            if (r4 == 0) goto Lb8
            r0 = 0
            java.lang.Object r4 = r4.deform(r5, r6, r0, r7)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto Lb5
            return r4
        Lb5:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        Lb8:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor.deform(int, com.oplusos.systemui.common.model.SpanSize, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object drag(int i, Loc loc, Continuation continuation) {
        Pair pair;
        List list;
        Object objDragItem;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileEditInteractor-->".concat("[drag] draggingIndex=" + i + ", toLoc=" + loc));
        }
        IStepStatus iStepStatusLast = this.locationAlgSession.last();
        StateFlow stateFlow = this.tileConfigs;
        if (stateFlow == null || (pair = (Pair) stateFlow.getValue()) == null || (list = (List) pair.getFirst()) == null) {
            return Unit.INSTANCE;
        }
        if (iStepStatusLast == null || iStepStatusLast.getIndex() != i || !Intrinsics.areEqual(iStepStatusLast.getTiles().get(iStepStatusLast.getIndex()).getLocation(), loc)) {
            this.locationAlgSession.push(new StepStatus(list, i));
        }
        ISepTileConfigRepository iSepTileConfigRepository = this.tileConfigRepoInEdit;
        return (iSepTileConfigRepository == null || (objDragItem = iSepTileConfigRepository.dragItem(i, loc, false, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objDragItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object dragEnd(boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor.dragEnd(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void dragStart(int i) {
        Pair pair;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "[dragStart] draggingIndex=", "TileEditInteractor-->", "SystemUi--QuickSettings");
        }
        StateFlow stateFlow = this.tileConfigs;
        if (stateFlow == null || (pair = (Pair) stateFlow.getValue()) == null) {
            return;
        }
        this.locationAlgSession.startDrag((List) pair.getFirst(), i);
    }

    @Override // com.oplus.systemui.plugins.qs.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("  TileEditInteractor:");
        printWriter.println("  stepStackList: " + this.locationAlgSession.getStackList());
        StateFlow stateFlow = this.tileConfigs;
        printWriter.println("  currentTiles: " + (stateFlow != null ? (Pair) stateFlow.getValue() : null));
        printWriter.println("  originTiles: " + this.originTiles);
    }

    public final Object enterEditMode(Continuation continuation) {
        this.job = CoroutineTracingKt.launchTraced$default(this.mainScope, "TileEditInteractor-launch-enterEditMode", Dispatchers.getMain(), null, new AnonymousClass2(null), 4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        if (r8.persistAllToSrcRepo(r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object exitEditMode(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor.C21871
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$exitEditMode$1 r0 = (com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor.C21871) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$exitEditMode$1 r0 = new com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor$exitEditMode$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            goto L81
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r6
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6c
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L63
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r8 == 0) goto L56
            java.lang.String r8 = "QuickSettings"
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r8)
            if (r8 == 0) goto L56
            java.lang.String r8 = "SystemUi--QuickSettings"
            java.lang.String r2 = "TileEditInteractor-->[exitEditMode]"
            android.util.Log.d(r8, r2)
        L56:
            com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository r8 = r7.tileConfigRepoInEdit
            if (r8 == 0) goto L63
            r0.label = r5
            java.lang.Object r8 = r8.removeEmptyPage(r0)
            if (r8 != r1) goto L63
            goto L80
        L63:
            r0.label = r4
            java.lang.Object r8 = r7.checkTiles(r0)
            if (r8 != r1) goto L6c
            goto L80
        L6c:
            com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository r8 = r7.tileConfigRepoInEdit
            boolean r2 = r8 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository
            if (r2 == 0) goto L75
            com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository r8 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepMemTileConfigRepository) r8
            goto L76
        L75:
            r8 = r6
        L76:
            if (r8 == 0) goto L81
            r0.label = r3
            java.lang.Object r8 = r8.persistAllToSrcRepo(r0)
            if (r8 != r1) goto L81
        L80:
            return r1
        L81:
            r7.tileConfigRepoInEdit = r6
            kotlinx.coroutines.Job r8 = r7.job
            if (r8 == 0) goto L8c
            kotlinx.coroutines.Job$Key r0 = kotlinx.coroutines.Job.Key
            r8.cancel(r6)
        L8c:
            r7.tileConfigs = r6
            r7.gridInfo = r6
            r7.originTiles = r6
            com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgHelper.clearPageUsesInfos()
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor.exitEditMode(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<SpanSize> getActualSupportSize(int i) {
        Pair pair;
        List list;
        List<TileConfig> mutableList;
        GridInfoEntity gridInfoEntity;
        StateFlow stateFlow = this.tileConfigs;
        if (stateFlow == null || (pair = (Pair) stateFlow.getValue()) == null || (list = (List) pair.getFirst()) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null || (gridInfoEntity = this.gridInfo) == null) {
            return null;
        }
        return DeformAlgHelper.INSTANCE.getActualSupportSize(mutableList, mutableList.get(i), gridInfoEntity);
    }

    public final SeparateQsTileListLogBuffer getSeparateQsTileLogger() {
        return this.separateQsTileLogger;
    }

    public final Object moveTile(String str, int i, Loc loc, Continuation continuation) {
        Object objMoveTile;
        SeparateQsTileListLogBuffer separateQsTileListLogBuffer = this.separateQsTileLogger;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "[moveTile] ", str, ", dstPosition=", ", dstLoc=");
        sbM4621m.append(loc);
        separateQsTileListLogBuffer.logTile(sbM4621m.toString());
        ISepTileConfigRepository iSepTileConfigRepository = this.tileConfigRepoInEdit;
        return (iSepTileConfigRepository == null || (objMoveTile = iSepTileConfigRepository.moveTile(CollectionsKt__CollectionsJVMKt.listOf(str), i, loc, false, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objMoveTile;
    }

    public final Object onCellNumChanged(int i, int i2, Continuation continuation) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("[onCellNumChanged] ", i, i2, " * ", "TileEditInteractor-->"));
        }
        Object objChangeGridInfo = this.repoSwitcherInteractor.getSrcTileConfigRepo().changeGridInfo(i, i2, continuation);
        return objChangeGridInfo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objChangeGridInfo : Unit.INSTANCE;
    }

    public final Object removeTiles(Collection<String> collection, IntentTarget intentTarget, Continuation continuation) {
        Object objRemoveTiles;
        this.separateQsTileLogger.logTile(TAG, "[removeTiles] " + collection + ", target=" + intentTarget + ", repo=" + this.tileConfigRepoInEdit);
        ISepTileConfigRepository iSepTileConfigRepository = this.tileConfigRepoInEdit;
        return (iSepTileConfigRepository == null || (objRemoveTiles = iSepTileConfigRepository.removeTiles(collection, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objRemoveTiles;
    }

    public final Object swapTile(String str, String str2, Continuation continuation) {
        Object objSwapTile;
        this.separateQsTileLogger.logTile("[swapTile] specOfPersonalArea=" + str + ", specOfOthersArea=" + str2);
        ISepTileConfigRepository iSepTileConfigRepository = this.tileConfigRepoInEdit;
        return (iSepTileConfigRepository == null || (objSwapTile = iSepTileConfigRepository.swapTile(str, str2, false, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objSwapTile;
    }

    public final Object drag(int i, int i2, Continuation continuation) {
        ISepTileConfigRepository iSepTileConfigRepository = this.tileConfigRepoInEdit;
        if (iSepTileConfigRepository != null) {
            Object objDragItem = iSepTileConfigRepository.dragItem(i, i2, false, continuation);
            return objDragItem == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDragItem : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
