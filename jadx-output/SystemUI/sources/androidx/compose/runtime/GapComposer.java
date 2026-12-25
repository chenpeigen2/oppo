package androidx.compose.runtime;

import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.composer.GroupKind;
import androidx.compose.runtime.composer.gapbuffer.GapAnchor;
import androidx.compose.runtime.composer.gapbuffer.GapAnchorKt;
import androidx.compose.runtime.composer.gapbuffer.KeyInfo;
import androidx.compose.runtime.composer.gapbuffer.SlotReader;
import androidx.compose.runtime.composer.gapbuffer.SlotTable;
import androidx.compose.runtime.composer.gapbuffer.SlotTableKt;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeListKt;
import androidx.compose.runtime.composer.gapbuffer.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.composer.gapbuffer.changelist.FixupList;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.PersistentCompositionLocalMapKt;
import androidx.compose.runtime.internal.Trace;
import androidx.compose.runtime.snapshots.ListUtilsKt;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.tooling.ComposeStackTrace;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt;
import androidx.compose.runtime.tooling.ComposeStackTraceFrame;
import androidx.compose.runtime.tooling.ComposeStackTraceKt;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import androidx.compose.runtime.tooling.CompositionErrorContextKt;
import androidx.compose.runtime.tooling.CompositionObserver;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GapComposer extends InternalComposer {
    private CompositionData _compositionData;
    private final Set<RememberObserver> abandonSet;
    private final Applier applier;
    private final CoroutineContext applyCoroutineContext;
    private final ComposerChangeListWriter changeListWriter;
    private Changes changes;
    public int childrenComposing;
    public long compositeKeyHashCode;
    private final CompositionImpl composition;
    public int compositionToken;
    private ChangeList deferredChanges;
    private final GapComposer$derivedStateObserver$1 derivedStateObserver;
    private final CompositionErrorContextImpl errorContext;
    public boolean forceRecomposeScopes;
    public int groupNodeCount;
    private GapAnchor insertAnchor;
    private FixupList insertFixups;
    private SlotTable insertTable;
    public boolean inserting;
    private final ArrayList<RecomposeScopeImpl> invalidateStack;
    public boolean isComposing;
    private Changes lateChanges;
    private int[] nodeCountOverrides;
    private MutableIntIntMap nodeCountVirtualOverrides;
    public boolean nodeExpected;
    public int nodeIndex;
    private final CompositionObserverHolder observerHolder;
    private final CompositionContext parentContext;
    private GapPending pending;
    private PersistentCompositionLocalMap providerCache;
    private MutableIntObjectMap providerUpdates;
    public boolean providersInvalid;
    public int rGroupIndex;
    private SlotReader reader;
    public boolean reusing;
    private ShouldPauseCallback shouldPauseCallback;
    private final SlotTable slotTable;
    public boolean sourceMarkersEnabled;
    private SlotWriter writer;
    public boolean writerHasAProvider;
    private final ArrayList<GapPending> pendingStack = Stack.m2595constructorimpl(new ArrayList());
    private final IntStack parentStateStack = new IntStack();
    private final List<Invalidation> invalidations = new ArrayList();
    private final IntStack entersStack = new IntStack();
    private PersistentCompositionLocalMap rootProvider = PersistentCompositionLocalMapKt.persistentCompositionLocalHashMapOf();
    private final IntStack providersInvalidStack = new IntStack();
    public int reusingGroup = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CompositionContextHolder implements RememberObserver {
        private final CompositionContextImpl ref;

        public CompositionContextHolder(CompositionContextImpl compositionContextImpl) {
            this.ref = compositionContextImpl;
        }

        public final CompositionContextImpl getRef() {
            return this.ref;
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onAbandoned() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onForgotten() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onRemembered() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CompositionContextImpl extends CompositionContext {
        public final boolean collectingParameterInformation;
        public final boolean collectingSourceInformation;
        public final long compositeKeyHashCode;
        private Set<Set<CompositionData>> inspectionTables;
        private final CompositionObserverHolder observerHolder;
        private final MutableScatterSet composers = ScatterSetKt.mutableScatterSetOf();
        private final MutableState compositionLocalScope$delegate = SnapshotStateKt.mutableStateOf(PersistentCompositionLocalMapKt.persistentCompositionLocalHashMapOf(), SnapshotStateKt.referentialEqualityPolicy());

        public CompositionContextImpl(long j, boolean z, boolean z2, CompositionObserverHolder compositionObserverHolder) {
            this.compositeKeyHashCode = j;
            this.collectingParameterInformation = z;
            this.collectingSourceInformation = z2;
            this.observerHolder = compositionObserverHolder;
        }

        private final PersistentCompositionLocalMap getCompositionLocalScope() {
            return (PersistentCompositionLocalMap) this.compositionLocalScope$delegate.getValue();
        }

        private final void setCompositionLocalScope(PersistentCompositionLocalMap persistentCompositionLocalMap) {
            this.compositionLocalScope$delegate.setValue(persistentCompositionLocalMap);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void composeInitial$runtime(ControlledComposition controlledComposition, Function2 function2) {
            GapComposer.this.parentContext.composeInitial$runtime(controlledComposition, function2);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public ScatterSet composeInitialPaused$runtime(ControlledComposition controlledComposition, ShouldPauseCallback shouldPauseCallback, Function2 function2) {
            return GapComposer.this.parentContext.composeInitialPaused$runtime(controlledComposition, shouldPauseCallback, function2);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void deletedMovableContent$runtime(MovableContentStateReference movableContentStateReference) {
            GapComposer.this.parentContext.deletedMovableContent$runtime(movableContentStateReference);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void dispose() {
            /*
                r15 = this;
                androidx.collection.MutableScatterSet r0 = r15.composers
                boolean r0 = r0.isNotEmpty()
                if (r0 == 0) goto L6d
                java.util.Set<java.util.Set<androidx.compose.runtime.tooling.CompositionData>> r0 = r15.inspectionTables
                if (r0 == 0) goto L68
                androidx.collection.MutableScatterSet r1 = r15.composers
                java.lang.Object[] r2 = r1.elements
                long[] r1 = r1.metadata
                int r3 = r1.length
                int r3 = r3 + (-2)
                if (r3 < 0) goto L68
                r4 = 0
                r5 = r4
            L19:
                r6 = r1[r5]
                long r8 = ~r6
                r10 = 7
                long r8 = r8 << r10
                long r8 = r8 & r6
                r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r8 = r8 & r10
                int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r8 == 0) goto L63
                int r8 = r5 - r3
                int r8 = ~r8
                int r8 = r8 >>> 31
                r9 = 8
                int r8 = 8 - r8
                r10 = r4
            L33:
                if (r10 >= r8) goto L61
                r11 = 255(0xff, double:1.26E-321)
                long r11 = r11 & r6
                r13 = 128(0x80, double:6.3E-322)
                int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r11 >= 0) goto L5d
                int r11 = r5 << 3
                int r11 = r11 + r10
                r11 = r2[r11]
                androidx.compose.runtime.GapComposer r11 = (androidx.compose.runtime.GapComposer) r11
                java.util.Iterator r12 = r0.iterator()
            L49:
                boolean r13 = r12.hasNext()
                if (r13 == 0) goto L5d
                java.lang.Object r13 = r12.next()
                java.util.Set r13 = (java.util.Set) r13
                androidx.compose.runtime.tooling.CompositionData r14 = r11.getCompositionData()
                r13.remove(r14)
                goto L49
            L5d:
                long r6 = r6 >> r9
                int r10 = r10 + 1
                goto L33
            L61:
                if (r8 != r9) goto L68
            L63:
                if (r5 == r3) goto L68
                int r5 = r5 + 1
                goto L19
            L68:
                androidx.collection.MutableScatterSet r15 = r15.composers
                r15.clear()
            L6d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.CompositionContextImpl.dispose():void");
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void doneComposing$runtime() {
            GapComposer gapComposer = GapComposer.this;
            gapComposer.childrenComposing--;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public boolean getCollectingCallByInformation$runtime() {
            return GapComposer.this.parentContext.getCollectingCallByInformation$runtime();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public boolean getCollectingParameterInformation$runtime() {
            return this.collectingParameterInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public boolean getCollectingSourceInformation$runtime() {
            return this.collectingSourceInformation;
        }

        public final MutableScatterSet getComposers() {
            return this.composers;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public long getCompositeKeyHashCode$runtime() {
            return this.compositeKeyHashCode;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public Composition getComposition$runtime() {
            return GapComposer.this.getComposition();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public PersistentCompositionLocalMap getCompositionLocalScope$runtime() {
            return getCompositionLocalScope();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public CoroutineContext getEffectCoroutineContext() {
            return GapComposer.this.parentContext.getEffectCoroutineContext();
        }

        public final Set<Set<CompositionData>> getInspectionTables() {
            return this.inspectionTables;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public CompositionObserverHolder getObserverHolder$runtime() {
            return this.observerHolder;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public boolean getStackTraceEnabled$runtime() {
            return GapComposer.this.parentContext.getStackTraceEnabled$runtime();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void insertMovableContent$runtime(MovableContentStateReference movableContentStateReference) {
            GapComposer.this.parentContext.insertMovableContent$runtime(movableContentStateReference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void invalidate$runtime(ControlledComposition controlledComposition) {
            GapComposer gapComposer = GapComposer.this;
            gapComposer.parentContext.invalidate$runtime(gapComposer.getComposition());
            gapComposer.parentContext.invalidate$runtime(controlledComposition);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void invalidateScope$runtime(RecomposeScopeImpl recomposeScopeImpl) {
            GapComposer.this.parentContext.invalidateScope$runtime(recomposeScopeImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void movableContentStateReleased$runtime(MovableContentStateReference movableContentStateReference, MovableContentState movableContentState, Applier applier) {
            GapComposer.this.parentContext.movableContentStateReleased$runtime(movableContentStateReference, movableContentState, applier);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public MovableContentState movableContentStateResolve$runtime(MovableContentStateReference movableContentStateReference) {
            return GapComposer.this.parentContext.movableContentStateResolve$runtime(movableContentStateReference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public ScatterSet recomposePaused$runtime(ControlledComposition controlledComposition, ShouldPauseCallback shouldPauseCallback, ScatterSet scatterSet) {
            return GapComposer.this.parentContext.recomposePaused$runtime(controlledComposition, shouldPauseCallback, scatterSet);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void recordInspectionTable$runtime(Set<CompositionData> set) {
            Set hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(set);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void registerComposer$runtime(Composer composer) {
            super.registerComposer$runtime((GapComposer) composer);
            this.composers.add(composer);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void registerComposition$runtime(ControlledComposition controlledComposition) {
            GapComposer.this.parentContext.registerComposition$runtime(controlledComposition);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void reportPausedScope$runtime(RecomposeScopeImpl recomposeScopeImpl) {
            GapComposer.this.parentContext.reportPausedScope$runtime(recomposeScopeImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void reportRemovedComposition$runtime(ControlledComposition controlledComposition) {
            GapComposer.this.parentContext.reportRemovedComposition$runtime(controlledComposition);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public CancellationHandle scheduleFrameEndCallback(Function0 function0) {
            return GapComposer.this.parentContext.scheduleFrameEndCallback(function0);
        }

        public final void setInspectionTables(Set<Set<CompositionData>> set) {
            this.inspectionTables = set;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void startComposing$runtime() {
            GapComposer.this.childrenComposing++;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void unregisterComposer$runtime(Composer composer) {
            Set<Set<CompositionData>> set = this.inspectionTables;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(((GapComposer) composer).getCompositionData());
                }
            }
            if (composer instanceof GapComposer) {
                this.composers.remove(composer);
            }
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void unregisterComposition$runtime(ControlledComposition controlledComposition) {
            GapComposer.this.parentContext.unregisterComposition$runtime(controlledComposition);
        }

        public final void updateCompositionLocalScope(PersistentCompositionLocalMap persistentCompositionLocalMap) {
            setCompositionLocalScope(persistentCompositionLocalMap);
        }
    }

    public static Unit $r8$lambda$xdEknx7hB5DqeRit6nECrWw5JbA(GapComposer gapComposer, ChangeList changeList, SlotReader slotReader, MovableContentStateReference movableContentStateReference) {
        ComposerChangeListWriter composerChangeListWriter = gapComposer.changeListWriter;
        ChangeList changeList2 = composerChangeListWriter.getChangeList();
        try {
            composerChangeListWriter.setChangeList(changeList);
            SlotReader slotReader2 = gapComposer.reader;
            int[] iArr = gapComposer.nodeCountOverrides;
            MutableIntObjectMap mutableIntObjectMap = gapComposer.providerUpdates;
            gapComposer.nodeCountOverrides = null;
            gapComposer.providerUpdates = null;
            try {
                gapComposer.reader = slotReader;
                ComposerChangeListWriter composerChangeListWriter2 = gapComposer.changeListWriter;
                boolean implicitRootStart = composerChangeListWriter2.getImplicitRootStart();
                try {
                    composerChangeListWriter2.setImplicitRootStart(false);
                    gapComposer.invokeMovableContentLambda(movableContentStateReference.getContent$runtime(), movableContentStateReference.getLocals$runtime(), movableContentStateReference.getParameter$runtime(), true);
                    composerChangeListWriter.setChangeList(changeList2);
                    return Unit.INSTANCE;
                } finally {
                    composerChangeListWriter2.setImplicitRootStart(implicitRootStart);
                }
            } finally {
                gapComposer.reader = slotReader2;
                gapComposer.nodeCountOverrides = iArr;
                gapComposer.providerUpdates = mutableIntObjectMap;
            }
        } catch (Throwable th) {
            composerChangeListWriter.setChangeList(changeList2);
            throw th;
        }
    }

    public GapComposer(Applier applier, CompositionContext compositionContext, SlotTable slotTable, Set<RememberObserver> set, Changes changes, Changes changes2, CompositionObserverHolder compositionObserverHolder, CompositionImpl compositionImpl) {
        this.applier = applier;
        this.parentContext = compositionContext;
        this.slotTable = slotTable;
        this.abandonSet = set;
        this.changes = changes;
        this.lateChanges = changes2;
        this.observerHolder = compositionObserverHolder;
        this.composition = compositionImpl;
        this.sourceMarkersEnabled = compositionContext.getCollectingSourceInformation$runtime() || compositionContext.getCollectingCallByInformation$runtime();
        GapComposer$derivedStateObserver$1 gapComposer$derivedStateObserver$1 = new GapComposer$derivedStateObserver$1();
        gapComposer$derivedStateObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.derivedStateObserver = gapComposer$derivedStateObserver$1;
        this.invalidateStack = Stack.m2595constructorimpl(new ArrayList());
        SlotReader slotReaderOpenReader = slotTable.openReader();
        slotReaderOpenReader.close();
        this.reader = slotReaderOpenReader;
        SlotTable slotTable2 = new SlotTable();
        if (compositionContext.getCollectingSourceInformation$runtime()) {
            slotTable2.collectSourceInformation();
        }
        if (compositionContext.getCollectingCallByInformation$runtime()) {
            slotTable2.collectCalledByInformation();
        }
        this.insertTable = slotTable2;
        SlotWriter slotWriterOpenWriter = slotTable2.openWriter();
        slotWriterOpenWriter.close(true);
        this.writer = slotWriterOpenWriter;
        this.changeListWriter = new ComposerChangeListWriter(this, ChangeListKt.asGapBufferChangeList(this.changes));
        SlotReader slotReaderOpenReader2 = this.insertTable.openReader();
        try {
            GapAnchor gapAnchorAnchor = slotReaderOpenReader2.anchor(0);
            slotReaderOpenReader2.close();
            this.insertAnchor = gapAnchorAnchor;
            this.insertFixups = new FixupList();
            this.errorContext = new CompositionErrorContextImpl(this);
            CoroutineContext effectCoroutineContext = compositionContext.getEffectCoroutineContext();
            CoroutineContext errorContext$runtime = getErrorContext$runtime();
            this.applyCoroutineContext = effectCoroutineContext.plus(errorContext$runtime == null ? EmptyCoroutineContext.INSTANCE : errorContext$runtime);
        } catch (Throwable th) {
            slotReaderOpenReader2.close();
            throw th;
        }
    }

    public static /* synthetic */ void getCompositeKeyHashCode$annotations() {
    }

    public static /* synthetic */ void getDefaultsInvalid$annotations() {
    }

    public static /* synthetic */ void getInserting$annotations() {
    }

    public static /* synthetic */ void getSkipping$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.runtime.MovableContentStateReference reportFreeMovableContent$movableContentReferenceFor(androidx.compose.runtime.GapComposer r13, int r14) {
        /*
            androidx.compose.runtime.composer.gapbuffer.SlotReader r0 = r13.reader
            int r0 = r0.groupKey(r14)
            androidx.compose.runtime.composer.gapbuffer.SlotReader r1 = r13.reader
            java.lang.Object r1 = r1.groupObjectKey(r14)
            r2 = 126665345(0x78cc281, float:2.1179178E-34)
            r3 = 0
            if (r0 != r2) goto L90
            boolean r0 = r1 instanceof androidx.compose.runtime.MovableContent
            if (r0 == 0) goto L90
            androidx.compose.runtime.composer.gapbuffer.SlotReader r0 = r13.reader
            boolean r0 = r0.containsMark(r14)
            if (r0 == 0) goto L2e
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            reportFreeMovableContent$movableContentReferenceFor$traverseGroups(r13, r0, r14)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L2e
            r12 = r0
            goto L2f
        L2e:
            r12 = r3
        L2f:
            androidx.compose.runtime.composer.gapbuffer.SlotReader r0 = r13.reader
            java.lang.Object r0 = r0.groupObjectKey(r14)
            r5 = r0
            androidx.compose.runtime.MovableContent r5 = (androidx.compose.runtime.MovableContent) r5
            androidx.compose.runtime.composer.gapbuffer.SlotReader r0 = r13.reader
            r1 = 0
            java.lang.Object r6 = r0.groupGet(r14, r1)
            androidx.compose.runtime.composer.gapbuffer.SlotReader r0 = r13.reader
            androidx.compose.runtime.composer.gapbuffer.GapAnchor r9 = r0.anchor(r14)
            androidx.compose.runtime.composer.gapbuffer.SlotReader r0 = r13.reader
            int r0 = r0.groupSize(r14)
            int r0 = r0 + r14
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.List<androidx.compose.runtime.Invalidation> r1 = r13.invalidations
            int r2 = androidx.compose.runtime.GapComposerKt.findLocation(r14, r1)
            if (r2 >= 0) goto L5c
            int r2 = r2 + 1
            int r2 = -r2
        L5c:
            int r3 = r1.size()
            if (r2 >= r3) goto L80
            java.lang.Object r3 = r1.get(r2)
            androidx.compose.runtime.Invalidation r3 = (androidx.compose.runtime.Invalidation) r3
            int r4 = r3.getLocation()
            if (r4 >= r0) goto L80
            androidx.compose.runtime.RecomposeScopeImpl r4 = r3.getScope()
            java.lang.Object r3 = r3.getInstances()
            kotlin.Pair r3 = kotlin.TuplesKt.to(r4, r3)
            r10.add(r3)
            int r2 = r2 + 1
            goto L5c
        L80:
            androidx.compose.runtime.MovableContentStateReference r4 = new androidx.compose.runtime.MovableContentStateReference
            androidx.compose.runtime.CompositionImpl r7 = r13.getComposition()
            androidx.compose.runtime.composer.gapbuffer.SlotTable r8 = r13.slotTable
            androidx.compose.runtime.PersistentCompositionLocalMap r11 = r13.currentCompositionLocalScope(r14)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
        L90:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.reportFreeMovableContent$movableContentReferenceFor(androidx.compose.runtime.GapComposer, int):androidx.compose.runtime.MovableContentStateReference");
    }

    public static final void reportFreeMovableContent$movableContentReferenceFor$traverseGroups(GapComposer gapComposer, List list, int i) {
        int iGroupSize = gapComposer.reader.groupSize(i) + i;
        int iGroupSize2 = i + 1;
        while (iGroupSize2 < iGroupSize) {
            if (gapComposer.reader.hasMark(iGroupSize2)) {
                MovableContentStateReference movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor = reportFreeMovableContent$movableContentReferenceFor(gapComposer, iGroupSize2);
                if (movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor != null) {
                    list.add(movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor);
                }
            } else if (gapComposer.reader.containsMark(iGroupSize2)) {
                reportFreeMovableContent$movableContentReferenceFor$traverseGroups(gapComposer, list, iGroupSize2);
            }
            iGroupSize2 += gapComposer.reader.groupSize(iGroupSize2);
        }
    }

    public static final int reportFreeMovableContent$reportGroup(GapComposer gapComposer, int i, int i2, boolean z, int i3) {
        long[] jArr;
        long[] jArr2;
        int i4;
        SlotReader slotReader = gapComposer.reader;
        int i5 = 0;
        if (slotReader.hasMark(i2)) {
            int iGroupKey = slotReader.groupKey(i2);
            Object objGroupObjectKey = slotReader.groupObjectKey(i2);
            if (iGroupKey == 126665345 && (objGroupObjectKey instanceof MovableContent)) {
                MovableContentStateReference movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor = reportFreeMovableContent$movableContentReferenceFor(gapComposer, i2);
                if (movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor != null) {
                    gapComposer.parentContext.deletedMovableContent$runtime(movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor);
                    gapComposer.changeListWriter.recordSlotEditing();
                    gapComposer.changeListWriter.releaseMovableGroupAtCurrent(gapComposer.getComposition(), gapComposer.parentContext, movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor);
                }
                if (!z || i2 == i) {
                    return slotReader.nodeCount(i2);
                }
                gapComposer.changeListWriter.endNodeMovementAndDeleteNode(i3, i2);
                return 0;
            }
            if (iGroupKey == 206 && Intrinsics.areEqual(objGroupObjectKey, ComposerKt.getReference())) {
                Object objGroupGet = slotReader.groupGet(i2, 0);
                RememberObserverHolder rememberObserverHolder = objGroupGet instanceof RememberObserverHolder ? (RememberObserverHolder) objGroupGet : null;
                Object wrapped = rememberObserverHolder != null ? rememberObserverHolder.getWrapped() : null;
                CompositionContextHolder compositionContextHolder = wrapped instanceof CompositionContextHolder ? (CompositionContextHolder) wrapped : null;
                if (compositionContextHolder != null) {
                    MutableScatterSet composers = compositionContextHolder.getRef().getComposers();
                    Object[] objArr = composers.elements;
                    long[] jArr3 = composers.metadata;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr3[i6];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8;
                                int i8 = 8 - ((~(i6 - length)) >>> 31);
                                int i9 = i5;
                                while (i9 < i8) {
                                    if ((255 & j) < 128) {
                                        GapComposer gapComposer2 = (GapComposer) objArr[(i6 << 3) + i9];
                                        if (gapComposer2.slotTable.containsMark()) {
                                            gapComposer2.getComposition().updateMovingInvalidations$runtime();
                                            ChangeList changeList = new ChangeList();
                                            gapComposer2.setDeferredChanges$runtime(changeList);
                                            SlotReader slotReaderOpenReader = gapComposer2.slotTable.openReader();
                                            try {
                                                gapComposer2.reader = slotReaderOpenReader;
                                                i4 = i7;
                                                ComposerChangeListWriter composerChangeListWriter = gapComposer2.changeListWriter;
                                                ChangeList changeList2 = composerChangeListWriter.getChangeList();
                                                try {
                                                    composerChangeListWriter.setChangeList(changeList);
                                                    gapComposer2.reportFreeMovableContent(0);
                                                    ComposerChangeListWriter composerChangeListWriter2 = gapComposer2.changeListWriter;
                                                    composerChangeListWriter2.pushPendingUpsAndDowns();
                                                    jArr2 = jArr3;
                                                    if (composerChangeListWriter2.startedGroup) {
                                                        composerChangeListWriter2.skipToEndOfCurrentGroup();
                                                        composerChangeListWriter2.endRoot();
                                                    }
                                                } finally {
                                                }
                                            } finally {
                                                slotReaderOpenReader.close();
                                            }
                                        } else {
                                            jArr2 = jArr3;
                                            i4 = i7;
                                        }
                                        gapComposer.parentContext.reportRemovedComposition$runtime(gapComposer2.getComposition());
                                    } else {
                                        jArr2 = jArr3;
                                        i4 = i7;
                                    }
                                    j >>= i4;
                                    i9++;
                                    i7 = i4;
                                    jArr3 = jArr2;
                                }
                                jArr = jArr3;
                                if (i8 != i7) {
                                    break;
                                }
                            } else {
                                jArr = jArr3;
                            }
                            if (i6 == length) {
                                break;
                            }
                            i6++;
                            jArr3 = jArr;
                            i5 = 0;
                        }
                    }
                }
                return slotReader.nodeCount(i2);
            }
            if (!slotReader.isNode(i2)) {
                return slotReader.nodeCount(i2);
            }
        } else if (slotReader.containsMark(i2)) {
            int iGroupSize = slotReader.groupSize(i2) + i2;
            int iReportFreeMovableContent$reportGroup = 0;
            for (int iGroupSize2 = i2 + 1; iGroupSize2 < iGroupSize; iGroupSize2 += slotReader.groupSize(iGroupSize2)) {
                boolean zIsNode = slotReader.isNode(iGroupSize2);
                if (zIsNode) {
                    gapComposer.changeListWriter.realizeNodeMovementOperations();
                    gapComposer.changeListWriter.moveDown(slotReader.node(iGroupSize2));
                }
                iReportFreeMovableContent$reportGroup += reportFreeMovableContent$reportGroup(gapComposer, i, iGroupSize2, zIsNode || z, zIsNode ? 0 : i3 + iReportFreeMovableContent$reportGroup);
                if (zIsNode) {
                    gapComposer.changeListWriter.realizeNodeMovementOperations();
                    gapComposer.changeListWriter.moveUp();
                }
            }
            if (!slotReader.isNode(i2)) {
                return iReportFreeMovableContent$reportGroup;
            }
        } else if (!slotReader.isNode(i2)) {
            return slotReader.nodeCount(i2);
        }
        return 1;
    }

    public final void abortRoot() {
        cleanUpCompose();
        this.pendingStack.clear();
        this.parentStateStack.tos = 0;
        this.entersStack.tos = 0;
        this.providersInvalidStack.tos = 0;
        this.providerUpdates = null;
        this.insertFixups.clear();
        this.compositeKeyHashCode = 0L;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
        this.reusingGroup = -1;
        if (!this.reader.getClosed()) {
            this.reader.close();
        }
        if (this.writer.getClosed()) {
            return;
        }
        forceFreshInsertTable();
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public <V, T> void apply(V v, Function2 function2) {
        if (getInserting()) {
            this.insertFixups.updateNode(v, function2);
        } else {
            this.changeListWriter.updateNode(v, function2);
        }
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public CompositionContext buildContext() {
        GapComposer gapComposer;
        startGroup(FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_LEFT, ComposerKt.getReference());
        if (getInserting()) {
            SlotWriter.markGroup$default(this.writer);
        }
        Object objNextSlot = nextSlot();
        RememberObserverHolder reusableGapRememberObserverHolder = objNextSlot instanceof RememberObserverHolder ? (RememberObserverHolder) objNextSlot : null;
        if (reusableGapRememberObserverHolder == null) {
            gapComposer = this;
            reusableGapRememberObserverHolder = new ReusableGapRememberObserverHolder(new CompositionContextHolder(gapComposer.new CompositionContextImpl(getCompositeKeyHashCode(), this.forceRecomposeScopes, getSourceMarkersEnabled$runtime(), getComposition().getObserverHolder$runtime())), -1);
            gapComposer.updateValue(reusableGapRememberObserverHolder);
        } else {
            gapComposer = this;
        }
        CompositionContextHolder compositionContextHolder = (CompositionContextHolder) reusableGapRememberObserverHolder.getWrapped();
        compositionContextHolder.getRef().updateCompositionLocalScope(gapComposer.currentCompositionLocalScope());
        gapComposer.end(false);
        return compositionContextHolder.getRef();
    }

    public final <T> T cache(boolean z, Function0 function0) {
        T t = (T) nextSlotForCache();
        if (t != Composer.Companion.getEmpty() && !z) {
            return t;
        }
        T t2 = (T) function0.invoke();
        updateCachedValue(t2);
        return t2;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(float f) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Float) && f == ((Number) objNextSlot).floatValue()) {
            return false;
        }
        updateValue(Float.valueOf(f));
        return true;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public boolean changedInstance(Object obj) {
        if (nextSlot() == obj) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    @Override // androidx.compose.runtime.InternalComposer
    public final void changesApplied$runtime() {
        this.providerUpdates = null;
    }

    public final void cleanUpCompose() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compositeKeyHashCode = 0L;
        this.nodeExpected = false;
        this.changeListWriter.resetTransientState();
        this.invalidateStack.clear();
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    @Override // androidx.compose.runtime.Composer
    public final void collectParameterInformation() {
        this.forceRecomposeScopes = true;
        setSourceMarkersEnabled$runtime(true);
        this.slotTable.collectSourceInformation();
        this.insertTable.collectSourceInformation();
        this.writer.updateToTableMaps();
    }

    @Override // androidx.compose.runtime.InternalComposer
    /* renamed from: composeContent--ZbOJvo$runtime, reason: not valid java name */
    public void mo2585composeContentZbOJvo$runtime(MutableScatterMap mutableScatterMap, Function2 function2, ShouldPauseCallback shouldPauseCallback) {
        if (!this.changes.isEmpty()) {
            ComposerKt.composeImmediateRuntimeError("Expected applyChanges() to have been called");
        }
        this.shouldPauseCallback = shouldPauseCallback;
        try {
            m2586doComposeaFTiNEg(mutableScatterMap, function2);
        } finally {
            this.shouldPauseCallback = null;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public <T> T consume(CompositionLocal compositionLocal) {
        return (T) CompositionLocalMapKt.read(currentCompositionLocalScope(), compositionLocal);
    }

    public final void createFreshInsertTable() {
        if (!this.writer.getClosed()) {
            ComposerKt.composeImmediateRuntimeError("Check failed");
        }
        forceFreshInsertTable();
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public <T> void createNode(Function0 function0) {
        if (!this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
        if (!getInserting()) {
            ComposerKt.composeImmediateRuntimeError("createNode() can only be called when inserting");
        }
        int i = this.parentStateStack.slots[r0.tos - 1];
        SlotWriter slotWriter = this.writer;
        GapAnchor gapAnchorAnchor = slotWriter.anchor(slotWriter.getParent());
        this.groupNodeCount++;
        this.insertFixups.createAndInsertNode(function0, i, gapAnchorAnchor);
    }

    public final PersistentCompositionLocalMap currentCompositionLocalScope(int i) {
        PersistentCompositionLocalMap persistentCompositionLocalMap;
        if (getInserting() && this.writerHasAProvider) {
            int parent = this.writer.getParent();
            while (parent > 0) {
                if (this.writer.groupKey(parent) == 202 && Intrinsics.areEqual(this.writer.groupObjectKey(parent), ComposerKt.getCompositionLocalMap())) {
                    PersistentCompositionLocalMap persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) this.writer.groupAux(parent);
                    this.providerCache = persistentCompositionLocalMap2;
                    return persistentCompositionLocalMap2;
                }
                parent = this.writer.parent(parent);
            }
        }
        if (this.reader.getSize() > 0) {
            while (i > 0) {
                if (this.reader.groupKey(i) == 202 && Intrinsics.areEqual(this.reader.groupObjectKey(i), ComposerKt.getCompositionLocalMap())) {
                    MutableIntObjectMap mutableIntObjectMap = this.providerUpdates;
                    if (mutableIntObjectMap == null || (persistentCompositionLocalMap = (PersistentCompositionLocalMap) mutableIntObjectMap.get(i)) == null) {
                        persistentCompositionLocalMap = (PersistentCompositionLocalMap) this.reader.groupAux(i);
                    }
                    this.providerCache = persistentCompositionLocalMap;
                    return persistentCompositionLocalMap;
                }
                i = this.reader.parent(i);
            }
        }
        PersistentCompositionLocalMap persistentCompositionLocalMap3 = this.rootProvider;
        this.providerCache = persistentCompositionLocalMap3;
        return persistentCompositionLocalMap3;
    }

    public final ComposeStackTrace currentStackTrace() {
        if (!this.parentContext.getStackTraceEnabled$runtime()) {
            return null;
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        SlotWriter slotWriter = this.writer;
        listCreateListBuilder.addAll(ComposeStackTraceBuilderKt.buildTrace(slotWriter, null, slotWriter.getCurrentGroup(), null));
        listCreateListBuilder.addAll(ComposeStackTraceBuilderKt.buildTrace(this.reader));
        listCreateListBuilder.addAll(parentStackTrace$runtime());
        return new ComposeStackTrace(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), getSourceMarkersEnabled$runtime());
    }

    @Override // androidx.compose.runtime.InternalComposer
    public final void deactivate$runtime() {
        this.invalidateStack.clear();
        this.invalidations.clear();
        this.changes.clear();
        this.providerUpdates = null;
    }

    @Override // androidx.compose.runtime.Composer
    public final void deactivateToEndGroup(boolean z) {
        if (this.groupNodeCount != 0) {
            ComposerKt.composeImmediateRuntimeError("No nodes can be emitted before calling deactivateToEndGroup");
        }
        if (getInserting()) {
            return;
        }
        SlotReader slotReader = this.reader;
        if (!z) {
            this.groupNodeCount = slotReader.getParentNodes();
            this.reader.skipToGroupEnd();
            return;
        }
        int currentGroup = slotReader.getCurrentGroup();
        int currentEnd = this.reader.getCurrentEnd();
        this.changeListWriter.deactivateCurrentGroup();
        GapComposerKt.access$removeRange(currentGroup, currentEnd, this.invalidations);
        this.reader.skipToGroupEnd();
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public final void disableSourceInformation() {
        setSourceMarkersEnabled$runtime(false);
    }

    @Override // androidx.compose.runtime.InternalComposer
    public final void dispose$runtime() {
        Trace trace = Trace.INSTANCE;
        Object objBeginSection = trace.beginSection("Compose:Composer.dispose");
        try {
            this.parentContext.unregisterComposer$runtime(this);
            deactivate$runtime();
            getApplier().clear();
            trace.endSection(objBeginSection);
        } catch (Throwable th) {
            Trace.INSTANCE.endSection(objBeginSection);
            throw th;
        }
    }

    /* renamed from: doCompose-aFTiNEg, reason: not valid java name */
    public final void m2586doComposeaFTiNEg(MutableScatterMap mutableScatterMap, Function2 function2) {
        if (this.isComposing) {
            ComposerKt.composeImmediateRuntimeError("Reentrant composition is not supported");
        }
        CompositionObserver compositionObserverCurrent = this.observerHolder.current();
        Trace trace = Trace.INSTANCE;
        Object objBeginSection = trace.beginSection("Compose:recompose");
        try {
            this.compositionToken = Long.hashCode(SnapshotKt.currentSnapshot().getSnapshotId());
            this.providerUpdates = null;
            mo2589updateComposerInvalidationsRY85e9Y$runtime(mutableScatterMap);
            this.nodeIndex = 0;
            this.isComposing = true;
            if (compositionObserverCurrent != null) {
                compositionObserverCurrent.onBeginComposition(getComposition());
            }
            try {
                startRoot();
                Object objNextSlot = nextSlot();
                if (objNextSlot != function2 && function2 != null) {
                    updateValue(function2);
                }
                GapComposer$derivedStateObserver$1 gapComposer$derivedStateObserver$1 = this.derivedStateObserver;
                MutableVector mutableVectorDerivedStateObservers = SnapshotStateKt.derivedStateObservers();
                try {
                    mutableVectorDerivedStateObservers.add(gapComposer$derivedStateObserver$1);
                    if (function2 != null) {
                        startGroup(200, ComposerKt.getInvocation());
                        Expect_jvmKt.invokeComposable(this, function2);
                        end(false);
                    } else if (!this.providersInvalid || objNextSlot == null || objNextSlot.equals(Composer.Companion.getEmpty())) {
                        skipCurrentGroup();
                    } else {
                        startGroup(200, ComposerKt.getInvocation());
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, objNextSlot);
                        Expect_jvmKt.invokeComposable(this, (Function2) objNextSlot);
                        end(false);
                    }
                    mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
                    endRoot();
                    if (compositionObserverCurrent != null) {
                        compositionObserverCurrent.onEndComposition(getComposition());
                    }
                    this.isComposing = false;
                    this.invalidations.clear();
                    createFreshInsertTable();
                    trace.endSection(objBeginSection);
                } catch (Throwable th) {
                    mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.getSize() - 1);
                    throw th;
                }
            } finally {
            }
        } catch (Throwable th2) {
            Trace.INSTANCE.endSection(objBeginSection);
            throw th2;
        }
    }

    public final void doRecordDownsFor(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        doRecordDownsFor(this.reader.parent(i), i2);
        if (this.reader.isNode(i)) {
            this.changeListWriter.moveDown(this.reader.node(i));
        }
    }

    public final void end(boolean z) {
        long jRotateRight;
        long j;
        int remainingSlots;
        List<KeyInfo> list;
        List<KeyInfo> list2;
        Set set;
        MutableScatterSet mutableScatterSet;
        long jRotateRight2;
        long j2;
        int i = this.parentStateStack.slots[r1.tos - 2] - 1;
        if (getInserting()) {
            int parent = this.writer.getParent();
            int iGroupKey = this.writer.groupKey(parent);
            Object objGroupObjectKey = this.writer.groupObjectKey(parent);
            Object objGroupAux = this.writer.groupAux(parent);
            if (objGroupObjectKey != null) {
                int iOrdinal = objGroupObjectKey instanceof Enum ? ((Enum) objGroupObjectKey).ordinal() : objGroupObjectKey.hashCode();
                jRotateRight2 = Long.rotateRight(getCompositeKeyHashCode(), 3);
                j2 = iOrdinal;
            } else if (objGroupAux == null || iGroupKey != 207 || objGroupAux.equals(Composer.Companion.getEmpty())) {
                jRotateRight2 = Long.rotateRight(getCompositeKeyHashCode() ^ i, 3);
                j2 = iGroupKey;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(objGroupAux.hashCode() ^ Long.rotateRight(getCompositeKeyHashCode() ^ i, 3), 3);
            }
            this.compositeKeyHashCode = Long.rotateRight(jRotateRight2 ^ j2, 3);
        } else {
            int parent2 = this.reader.getParent();
            int iGroupKey2 = this.reader.groupKey(parent2);
            Object objGroupObjectKey2 = this.reader.groupObjectKey(parent2);
            Object objGroupAux2 = this.reader.groupAux(parent2);
            if (objGroupObjectKey2 != null) {
                int iOrdinal2 = objGroupObjectKey2 instanceof Enum ? ((Enum) objGroupObjectKey2).ordinal() : objGroupObjectKey2.hashCode();
                jRotateRight = Long.rotateRight(getCompositeKeyHashCode(), 3);
                j = iOrdinal2;
            } else if (objGroupAux2 == null || iGroupKey2 != 207 || objGroupAux2.equals(Composer.Companion.getEmpty())) {
                jRotateRight = Long.rotateRight(getCompositeKeyHashCode() ^ i, 3);
                j = iGroupKey2;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(objGroupAux2.hashCode() ^ Long.rotateRight(getCompositeKeyHashCode() ^ i, 3), 3);
            }
            this.compositeKeyHashCode = Long.rotateRight(jRotateRight ^ j, 3);
        }
        int i2 = this.groupNodeCount;
        GapPending gapPending = this.pending;
        if (gapPending != null && gapPending.getKeyInfos().size() > 0) {
            List<KeyInfo> keyInfos = gapPending.getKeyInfos();
            List<KeyInfo> used = gapPending.getUsed();
            Set setFastToSet = ListUtilsKt.fastToSet(used);
            MutableScatterSet mutableScatterSetMutableScatterSetOf = ScatterSetKt.mutableScatterSetOf();
            int size = used.size();
            int size2 = keyInfos.size();
            int i3 = 0;
            int i4 = 0;
            int iUpdatedNodeCountOf = 0;
            while (i3 < size2) {
                KeyInfo keyInfo = keyInfos.get(i3);
                if (setFastToSet.contains(keyInfo)) {
                    list = keyInfos;
                    if (!mutableScatterSetMutableScatterSetOf.contains(keyInfo)) {
                        if (i4 < size) {
                            KeyInfo keyInfo2 = used.get(i4);
                            if (keyInfo2 != keyInfo) {
                                int iNodePositionOf = gapPending.nodePositionOf(keyInfo2);
                                mutableScatterSetMutableScatterSetOf.add(keyInfo2);
                                if (iNodePositionOf != iUpdatedNodeCountOf) {
                                    int iUpdatedNodeCountOf2 = gapPending.updatedNodeCountOf(keyInfo2);
                                    ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
                                    int startIndex = gapPending.getStartIndex() + iNodePositionOf;
                                    list2 = used;
                                    int startIndex2 = gapPending.getStartIndex() + iUpdatedNodeCountOf;
                                    if (iUpdatedNodeCountOf2 > 0) {
                                        set = setFastToSet;
                                        int i5 = composerChangeListWriter.moveCount;
                                        if (i5 > 0) {
                                            mutableScatterSet = mutableScatterSetMutableScatterSetOf;
                                            if (composerChangeListWriter.moveFrom == startIndex - i5 && composerChangeListWriter.moveTo == startIndex2 - i5) {
                                                composerChangeListWriter.moveCount = i5 + iUpdatedNodeCountOf2;
                                            }
                                        } else {
                                            mutableScatterSet = mutableScatterSetMutableScatterSetOf;
                                        }
                                        composerChangeListWriter.realizeNodeMovementOperations();
                                        composerChangeListWriter.moveFrom = startIndex;
                                        composerChangeListWriter.moveTo = startIndex2;
                                        composerChangeListWriter.moveCount = iUpdatedNodeCountOf2;
                                    } else {
                                        set = setFastToSet;
                                        mutableScatterSet = mutableScatterSetMutableScatterSetOf;
                                        composerChangeListWriter.getClass();
                                    }
                                    gapPending.registerMoveNode(iNodePositionOf, iUpdatedNodeCountOf, iUpdatedNodeCountOf2);
                                } else {
                                    list2 = used;
                                    set = setFastToSet;
                                    mutableScatterSet = mutableScatterSetMutableScatterSetOf;
                                }
                            } else {
                                list2 = used;
                                set = setFastToSet;
                                mutableScatterSet = mutableScatterSetMutableScatterSetOf;
                                i3++;
                            }
                            i4++;
                            iUpdatedNodeCountOf += gapPending.updatedNodeCountOf(keyInfo2);
                            keyInfos = list;
                            setFastToSet = set;
                            used = list2;
                            mutableScatterSetMutableScatterSetOf = mutableScatterSet;
                        }
                    }
                    keyInfos = list;
                } else {
                    this.changeListWriter.removeNode(gapPending.getStartIndex() + gapPending.nodePositionOf(keyInfo), keyInfo.getNodes());
                    gapPending.updateNodeCount(keyInfo.getLocation(), 0);
                    this.changeListWriter.moveReaderRelativeTo(keyInfo.getLocation());
                    this.reader.reposition(keyInfo.getLocation());
                    reportFreeMovableContent(this.reader.getCurrentGroup());
                    this.changeListWriter.removeCurrentGroup();
                    this.reader.skipGroup();
                    list = keyInfos;
                    GapComposerKt.access$removeRange(keyInfo.getLocation(), this.reader.groupSize(keyInfo.getLocation()) + keyInfo.getLocation(), this.invalidations);
                }
                i3++;
                keyInfos = list;
            }
            this.changeListWriter.realizeNodeMovementOperations();
            if (keyInfos.size() > 0) {
                this.changeListWriter.moveReaderRelativeTo(this.reader.getGroupEnd());
                this.reader.skipToGroupEnd();
            }
        }
        boolean inserting = getInserting();
        if (!inserting && (remainingSlots = this.reader.getRemainingSlots()) > 0) {
            this.changeListWriter.trimValues(remainingSlots);
        }
        int i6 = this.nodeIndex;
        while (true) {
            SlotReader slotReader = this.reader;
            if (slotReader.getInEmpty() || slotReader.currentGroup == slotReader.currentEnd) {
                break;
            }
            int currentGroup = this.reader.getCurrentGroup();
            reportFreeMovableContent(this.reader.getCurrentGroup());
            this.changeListWriter.removeCurrentGroup();
            this.changeListWriter.removeNode(i6, this.reader.skipGroup());
            GapComposerKt.access$removeRange(currentGroup, this.reader.getCurrentGroup(), this.invalidations);
        }
        if (inserting) {
            if (z) {
                this.insertFixups.endNodeInsert();
                i2 = 1;
            }
            if (this.reader.emptyCount <= 0) {
                PreconditionsKt.throwIllegalArgumentException("Unbalanced begin/end empty");
            }
            r3.emptyCount--;
            int parent3 = this.writer.getParent();
            this.writer.endGroup();
            if (!this.reader.getInEmpty()) {
                int i7 = (-2) - parent3;
                this.writer.endInsert();
                this.writer.close(true);
                GapAnchor gapAnchor = this.insertAnchor;
                boolean zIsEmpty = this.insertFixups.isEmpty();
                ComposerChangeListWriter composerChangeListWriter2 = this.changeListWriter;
                SlotTable slotTable = this.insertTable;
                if (zIsEmpty) {
                    composerChangeListWriter2.insertSlots(gapAnchor, slotTable);
                } else {
                    composerChangeListWriter2.insertSlots(gapAnchor, slotTable, this.insertFixups);
                    this.insertFixups = new FixupList();
                }
                this.inserting = false;
                if (this.slotTable.groupsSize != 0) {
                    updateNodeCount(i7, 0);
                    updateNodeCountOverrides(i7, i2);
                }
            }
        } else {
            if (z) {
                this.changeListWriter.moveUp();
            }
            this.changeListWriter.endCurrentGroup();
            int parent4 = this.reader.getParent();
            if (i2 != updatedNodeCount(parent4)) {
                updateNodeCountOverrides(parent4, i2);
            }
            if (z) {
                i2 = 1;
            }
            this.reader.endGroup();
            this.changeListWriter.realizeNodeMovementOperations();
        }
        GapPending gapPendingRemove = this.pendingStack.remove(r3.size() - 1);
        if (gapPendingRemove != null && !inserting) {
            gapPendingRemove.setGroupIndex(gapPendingRemove.getGroupIndex() + 1);
        }
        this.pending = gapPendingRemove;
        this.nodeIndex = this.parentStateStack.pop() + i2;
        this.rGroupIndex = this.parentStateStack.pop();
        this.groupNodeCount = this.parentStateStack.pop() + i2;
    }

    @Override // androidx.compose.runtime.Composer
    public final void endDefaults() {
        end(false);
        RecomposeScopeImpl currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime();
        if (currentRecomposeScope$runtime == null || !currentRecomposeScope$runtime.getUsed()) {
            return;
        }
        currentRecomposeScope$runtime.setDefaultsInScope(true);
    }

    @Override // androidx.compose.runtime.Composer
    public final void endMovableGroup() {
        end(false);
    }

    @Override // androidx.compose.runtime.Composer
    public final void endNode() {
        end(true);
    }

    @Override // androidx.compose.runtime.Composer
    public final void endProvider() {
        end(false);
        end(false);
        int iPop = this.providersInvalidStack.pop();
        int i = GapComposerKt.$r8$clinit;
        this.providersInvalid = iPop != 0;
        this.providerCache = null;
    }

    @Override // androidx.compose.runtime.Composer
    public final void endProviders() {
        end(false);
        end(false);
        int iPop = this.providersInvalidStack.pop();
        int i = GapComposerKt.$r8$clinit;
        this.providersInvalid = iPop != 0;
        this.providerCache = null;
    }

    @Override // androidx.compose.runtime.Composer
    public final void endReplaceGroup() {
        end(false);
    }

    @Override // androidx.compose.runtime.Composer
    public final void endReplaceableGroup() {
        end(false);
    }

    @Override // androidx.compose.runtime.Composer
    public ScopeUpdateScope endRestartGroup() {
        RecomposeScopeImpl recomposeScopeImplRemove;
        GapAnchor gapAnchorAnchor;
        RecomposeScopeImpl recomposeScopeImpl = null;
        if (this.invalidateStack.isEmpty()) {
            recomposeScopeImplRemove = null;
        } else {
            recomposeScopeImplRemove = this.invalidateStack.remove(r0.size() - 1);
        }
        if (recomposeScopeImplRemove != null) {
            recomposeScopeImplRemove.setRequiresRecompose(false);
            CompositionObserver compositionObserverCurrent = this.observerHolder.current();
            if (compositionObserverCurrent != null) {
                compositionObserverCurrent.onScopeExit(recomposeScopeImplRemove);
            }
            Function1 function1End = recomposeScopeImplRemove.end(this.compositionToken);
            if (function1End != null) {
                this.changeListWriter.endCompositionScope(function1End, getComposition());
            }
            if (recomposeScopeImplRemove.getResuming()) {
                recomposeScopeImplRemove.setResuming(false);
                this.changeListWriter.endResumingScope(recomposeScopeImplRemove);
                recomposeScopeImplRemove.setReusing(false);
                if (recomposeScopeImplRemove.getResetReusing()) {
                    recomposeScopeImplRemove.setResetReusing(false);
                    if (this.reusingGroup == this.reader.getParent()) {
                        this.reusing = false;
                        this.reusingGroup = -1;
                    }
                }
            }
        }
        if (recomposeScopeImplRemove != null && !recomposeScopeImplRemove.getSkipped$runtime() && (recomposeScopeImplRemove.getUsed() || this.forceRecomposeScopes)) {
            if (recomposeScopeImplRemove.getAnchor() == null) {
                if (getInserting()) {
                    SlotWriter slotWriter = this.writer;
                    gapAnchorAnchor = slotWriter.anchor(slotWriter.getParent());
                } else {
                    SlotReader slotReader = this.reader;
                    gapAnchorAnchor = slotReader.anchor(slotReader.getParent());
                }
                recomposeScopeImplRemove.setAnchor(gapAnchorAnchor);
            }
            recomposeScopeImplRemove.setDefaultsInvalid(false);
            recomposeScopeImpl = recomposeScopeImplRemove;
        }
        end(false);
        return recomposeScopeImpl;
    }

    @Override // androidx.compose.runtime.Composer
    public final void endReusableGroup() {
        if (this.reusing && this.reader.getParent() == this.reusingGroup) {
            this.reusingGroup = -1;
            this.reusing = false;
        }
        end(false);
    }

    @Override // androidx.compose.runtime.InternalComposer
    public final void endReuseFromRoot$runtime() {
        if (this.isComposing || this.reusingGroup != 0) {
            PreconditionsKt.throwIllegalArgumentException("Cannot disable reuse from root if it was caused by other groups");
        }
        this.reusingGroup = -1;
        this.reusing = false;
    }

    public final void endRoot() {
        end(false);
        this.parentContext.doneComposing$runtime();
        end(false);
        this.changeListWriter.endRoot();
        this.changeListWriter.finalizeComposition();
        if (!this.pendingStack.isEmpty()) {
            ComposerKt.composeImmediateRuntimeError("Start/end imbalance");
        }
        cleanUpCompose();
        this.reader.close();
        int iPop = this.providersInvalidStack.pop();
        int i = GapComposerKt.$r8$clinit;
        this.providersInvalid = iPop != 0;
    }

    public final void enterGroup(boolean z, GapPending gapPending) {
        this.pendingStack.add(this.pending);
        this.pending = gapPending;
        this.parentStateStack.push(this.groupNodeCount);
        this.parentStateStack.push(this.rGroupIndex);
        this.parentStateStack.push(this.nodeIndex);
        if (z) {
            this.nodeIndex = 0;
        }
        this.groupNodeCount = 0;
        this.rGroupIndex = 0;
    }

    public final void forceFreshInsertTable() {
        SlotTable slotTable = new SlotTable();
        if (getSourceMarkersEnabled$runtime()) {
            slotTable.collectSourceInformation();
        }
        if (this.parentContext.getCollectingCallByInformation$runtime()) {
            slotTable.collectCalledByInformation();
        }
        this.insertTable = slotTable;
        SlotWriter slotWriterOpenWriter = slotTable.openWriter();
        slotWriterOpenWriter.close(true);
        this.writer = slotWriterOpenWriter;
    }

    @Override // androidx.compose.runtime.Composer
    public Applier getApplier() {
        return this.applier;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public CoroutineContext getApplyCoroutineContext() {
        return this.applyCoroutineContext;
    }

    @Override // androidx.compose.runtime.InternalComposer
    public boolean getAreChildrenComposing$runtime() {
        return this.childrenComposing > 0;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public long getCompositeKeyHashCode() {
        return this.compositeKeyHashCode;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public CompositionData getCompositionData() {
        CompositionData compositionData = this._compositionData;
        if (compositionData != null) {
            return compositionData;
        }
        GapCompositionDataImpl gapCompositionDataImpl = new GapCompositionDataImpl(getComposition());
        this._compositionData = gapCompositionDataImpl;
        return gapCompositionDataImpl;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public /* bridge */ /* synthetic */ int getCompoundKeyHash() {
        return super.getCompoundKeyHash();
    }

    @Override // androidx.compose.runtime.Composer
    public CompositionLocalMap getCurrentCompositionLocalMap() {
        return currentCompositionLocalScope();
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public int getCurrentMarker() {
        return getInserting() ? -this.writer.getParent() : this.reader.getParent();
    }

    @Override // androidx.compose.runtime.InternalComposer
    public RecomposeScopeImpl getCurrentRecomposeScope$runtime() {
        ArrayList<RecomposeScopeImpl> arrayList = this.invalidateStack;
        if (this.childrenComposing != 0 || arrayList.isEmpty()) {
            return null;
        }
        return (RecomposeScopeImpl) OpaqueKey$$ExternalSyntheticOutline0.m(arrayList, 1);
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public boolean getDefaultsInvalid() {
        RecomposeScopeImpl currentRecomposeScope$runtime;
        return !getSkipping() || this.providersInvalid || ((currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime()) != null && currentRecomposeScope$runtime.getDefaultsInvalid());
    }

    @Override // androidx.compose.runtime.InternalComposer
    public CompositionErrorContextImpl getErrorContext$runtime() {
        if (this.parentContext.getStackTraceEnabled$runtime()) {
            return this.errorContext;
        }
        return null;
    }

    public final boolean getHasInvalidations() {
        return !this.invalidations.isEmpty();
    }

    @Override // androidx.compose.runtime.InternalComposer
    public boolean getHasPendingChanges$runtime() {
        return !this.changes.isEmpty();
    }

    public final SlotTable getInsertTable$runtime() {
        return this.insertTable;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public boolean getInserting() {
        return this.inserting;
    }

    public final SlotReader getReader$runtime() {
        return this.reader;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public RecomposeScope getRecomposeScope() {
        return getCurrentRecomposeScope$runtime();
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public Object getRecomposeScopeIdentity() {
        RecomposeScopeImpl currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime();
        if (currentRecomposeScope$runtime != null) {
            return currentRecomposeScope$runtime.getAnchor();
        }
        return null;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public boolean getSkipping() {
        RecomposeScopeImpl currentRecomposeScope$runtime;
        return (getInserting() || this.reusing || this.providersInvalid || (currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime()) == null || currentRecomposeScope$runtime.getRequiresRecompose()) ? false : true;
    }

    @Override // androidx.compose.runtime.InternalComposer
    public boolean getSourceMarkersEnabled$runtime() {
        return this.sourceMarkersEnabled;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void insertMovableContent(MovableContent movableContent, Object obj) {
        invokeMovableContentLambda(movableContent, currentCompositionLocalScope(), obj, false);
    }

    public final void insertMovableContentGuarded(List list) throws Throwable {
        ComposerChangeListWriter composerChangeListWriter;
        ComposerChangeListWriter composerChangeListWriter2;
        Anchor anchor$runtime;
        SlotReader slotReaderOpenReader;
        SlotReader slotReader;
        MutableIntObjectMap mutableIntObjectMap;
        int[] iArr;
        int i;
        ComposerChangeListWriter composerChangeListWriter3;
        int i2;
        SlotStorage slotStorage$runtime;
        List list2 = list;
        ComposerChangeListWriter composerChangeListWriter4 = this.changeListWriter;
        ChangeList changeListAsGapBufferChangeList = ChangeListKt.asGapBufferChangeList(this.lateChanges);
        ChangeList changeList = composerChangeListWriter4.getChangeList();
        try {
            composerChangeListWriter4.setChangeList(changeListAsGapBufferChangeList);
            this.changeListWriter.resetSlots();
            int size = list2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                try {
                    Pair pair = (Pair) list2.get(i4);
                    MovableContentStateReference movableContentStateReference = (MovableContentStateReference) pair.component1();
                    MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) pair.component2();
                    GapAnchor gapAnchorAsGapAnchor = GapAnchorKt.asGapAnchor(movableContentStateReference.getAnchor$runtime());
                    SlotTable slotTableAsGapBufferSlotTable = SlotTableKt.asGapBufferSlotTable(movableContentStateReference.getSlotStorage$runtime());
                    int iAnchorIndex = slotTableAsGapBufferSlotTable.anchorIndex(gapAnchorAsGapAnchor);
                    IntRef intRef = new IntRef();
                    this.changeListWriter.determineMovableContentNodeIndex(intRef, gapAnchorAsGapAnchor);
                    if (movableContentStateReference2 == null) {
                        if (slotTableAsGapBufferSlotTable == this.insertTable) {
                            createFreshInsertTable();
                        }
                        slotReaderOpenReader = slotTableAsGapBufferSlotTable.openReader();
                        try {
                            slotReaderOpenReader.reposition(iAnchorIndex);
                            this.changeListWriter.writersReaderDelta = iAnchorIndex;
                            ChangeList changeList2 = new ChangeList();
                            GapComposer$$ExternalSyntheticLambda2 gapComposer$$ExternalSyntheticLambda2 = new GapComposer$$ExternalSyntheticLambda2();
                            gapComposer$$ExternalSyntheticLambda2.f$0 = this;
                            gapComposer$$ExternalSyntheticLambda2.f$1 = changeList2;
                            gapComposer$$ExternalSyntheticLambda2.f$2 = slotReaderOpenReader;
                            gapComposer$$ExternalSyntheticLambda2.f$3 = movableContentStateReference;
                            VarHandle.storeStoreFence();
                            recomposeMovableContent(null, null, null, CollectionsKt__CollectionsKt.emptyList(), gapComposer$$ExternalSyntheticLambda2);
                            this.changeListWriter.includeOperationsIn(changeList2, intRef);
                            slotReaderOpenReader.close();
                            composerChangeListWriter2 = composerChangeListWriter4;
                            i = size;
                            i2 = i4;
                        } finally {
                        }
                    } else {
                        MovableContentState movableContentStateMovableContentStateResolve$runtime = this.parentContext.movableContentStateResolve$runtime(movableContentStateReference2);
                        SlotTable slotTableAsGapBufferSlotTable2 = (movableContentStateMovableContentStateResolve$runtime == null || (slotStorage$runtime = movableContentStateMovableContentStateResolve$runtime.getSlotStorage$runtime()) == null) ? null : SlotTableKt.asGapBufferSlotTable(slotStorage$runtime);
                        SlotTable slotTableAsGapBufferSlotTable3 = slotTableAsGapBufferSlotTable2 == null ? SlotTableKt.asGapBufferSlotTable(movableContentStateReference2.getSlotStorage$runtime()) : slotTableAsGapBufferSlotTable2;
                        if (slotTableAsGapBufferSlotTable2 == null || (anchor$runtime = slotTableAsGapBufferSlotTable2.anchor(i3)) == null) {
                            anchor$runtime = movableContentStateReference2.getAnchor$runtime();
                        }
                        GapAnchor gapAnchorAsGapAnchor2 = GapAnchorKt.asGapAnchor(anchor$runtime);
                        int i5 = GapComposerKt.$r8$clinit;
                        ArrayList arrayList = new ArrayList();
                        slotReaderOpenReader = slotTableAsGapBufferSlotTable3.openReader();
                        try {
                            GapComposerKt.collectNodesFrom$lambda$0$collectFromGroup(slotReaderOpenReader, arrayList, slotTableAsGapBufferSlotTable3.anchorIndex(gapAnchorAsGapAnchor2));
                            slotReaderOpenReader.close();
                            if (!arrayList.isEmpty()) {
                                this.changeListWriter.copyNodesToNewAnchorLocation(arrayList, intRef);
                                SlotTable slotTable = this.slotTable;
                                if (slotTableAsGapBufferSlotTable == slotTable) {
                                    int iAnchorIndex2 = slotTable.anchorIndex(gapAnchorAsGapAnchor);
                                    updateNodeCount(iAnchorIndex2, updatedNodeCount(iAnchorIndex2) + arrayList.size());
                                }
                            }
                            this.changeListWriter.copySlotTableToAnchorLocation(movableContentStateMovableContentStateResolve$runtime, this.parentContext, movableContentStateReference2, movableContentStateReference);
                            SlotReader slotReaderOpenReader2 = slotTableAsGapBufferSlotTable3.openReader();
                            try {
                                SlotReader slotReader2 = this.reader;
                                int[] iArr2 = this.nodeCountOverrides;
                                MutableIntObjectMap mutableIntObjectMap2 = this.providerUpdates;
                                this.nodeCountOverrides = null;
                                this.providerUpdates = null;
                                try {
                                    this.reader = slotReaderOpenReader2;
                                    int iAnchorIndex3 = slotTableAsGapBufferSlotTable3.anchorIndex(GapAnchorKt.asGapAnchor(gapAnchorAsGapAnchor2));
                                    slotReaderOpenReader2.reposition(iAnchorIndex3);
                                    this.changeListWriter.writersReaderDelta = iAnchorIndex3;
                                    ChangeList changeList3 = new ChangeList();
                                    ComposerChangeListWriter composerChangeListWriter5 = this.changeListWriter;
                                    ChangeList changeList4 = composerChangeListWriter5.getChangeList();
                                    try {
                                        composerChangeListWriter5.setChangeList(changeList3);
                                        ComposerChangeListWriter composerChangeListWriter6 = this.changeListWriter;
                                        i = size;
                                        boolean implicitRootStart = composerChangeListWriter6.getImplicitRootStart();
                                        try {
                                            composerChangeListWriter6.setImplicitRootStart(false);
                                            ControlledComposition composition$runtime = movableContentStateReference2.getComposition$runtime();
                                            ControlledComposition composition$runtime2 = movableContentStateReference.getComposition$runtime();
                                            Integer numValueOf = Integer.valueOf(slotReaderOpenReader2.getCurrentGroup());
                                            List invalidations$runtime = movableContentStateReference2.getInvalidations$runtime();
                                            try {
                                                GapComposer$$ExternalSyntheticLambda3 gapComposer$$ExternalSyntheticLambda3 = new GapComposer$$ExternalSyntheticLambda3();
                                                gapComposer$$ExternalSyntheticLambda3.f$0 = this;
                                                gapComposer$$ExternalSyntheticLambda3.f$1 = movableContentStateReference;
                                                VarHandle.storeStoreFence();
                                                int i6 = i4;
                                                mutableIntObjectMap = mutableIntObjectMap2;
                                                i2 = i6;
                                                slotReader = slotReaderOpenReader2;
                                                iArr = iArr2;
                                                composerChangeListWriter2 = composerChangeListWriter4;
                                                composerChangeListWriter3 = composerChangeListWriter6;
                                                try {
                                                    recomposeMovableContent(composition$runtime, composition$runtime2, numValueOf, invalidations$runtime, gapComposer$$ExternalSyntheticLambda3);
                                                    try {
                                                        composerChangeListWriter3.setImplicitRootStart(implicitRootStart);
                                                        try {
                                                            composerChangeListWriter5.setChangeList(changeList4);
                                                            this.changeListWriter.includeOperationsIn(changeList3, intRef);
                                                            try {
                                                                this.reader = slotReader2;
                                                                this.nodeCountOverrides = iArr;
                                                                this.providerUpdates = mutableIntObjectMap;
                                                                try {
                                                                    slotReader.close();
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    composerChangeListWriter = composerChangeListWriter2;
                                                                    composerChangeListWriter.setChangeList(changeList);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                slotReader.close();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            this.reader = slotReader2;
                                                            this.nodeCountOverrides = iArr;
                                                            this.providerUpdates = mutableIntObjectMap;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        composerChangeListWriter5.setChangeList(changeList4);
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    composerChangeListWriter3.setImplicitRootStart(implicitRootStart);
                                                    throw th;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                mutableIntObjectMap = mutableIntObjectMap2;
                                                slotReader = slotReaderOpenReader2;
                                                composerChangeListWriter3 = composerChangeListWriter6;
                                                iArr = iArr2;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            mutableIntObjectMap = mutableIntObjectMap2;
                                            slotReader = slotReaderOpenReader2;
                                            iArr = iArr2;
                                            composerChangeListWriter3 = composerChangeListWriter6;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        mutableIntObjectMap = mutableIntObjectMap2;
                                        slotReader = slotReaderOpenReader2;
                                        iArr = iArr2;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    mutableIntObjectMap = mutableIntObjectMap2;
                                    slotReader = slotReaderOpenReader2;
                                    iArr = iArr2;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                slotReader = slotReaderOpenReader2;
                            }
                        } catch (Throwable th11) {
                            throw th11;
                        }
                    }
                    this.changeListWriter.skipToEndOfCurrentGroup();
                    i4 = i2 + 1;
                    list2 = list;
                    size = i;
                    composerChangeListWriter4 = composerChangeListWriter2;
                    i3 = 0;
                } catch (Throwable th12) {
                    th = th12;
                    composerChangeListWriter2 = composerChangeListWriter4;
                }
            }
            ComposerChangeListWriter composerChangeListWriter7 = composerChangeListWriter4;
            this.changeListWriter.endMovableContentPlacement();
            this.changeListWriter.writersReaderDelta = 0;
            composerChangeListWriter7.setChangeList(changeList);
        } catch (Throwable th13) {
            th = th13;
            composerChangeListWriter = composerChangeListWriter4;
        }
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void insertMovableContentReferences(List<Pair<MovableContentStateReference, MovableContentStateReference>> list) {
        Trace trace = Trace.INSTANCE;
        Object objBeginSection = trace.beginSection("Compose:insertMovableContent");
        try {
            try {
                insertMovableContentGuarded(list);
                cleanUpCompose();
                trace.endSection(objBeginSection);
            } catch (Throwable th) {
                abortRoot();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.INSTANCE.endSection(objBeginSection);
            throw th2;
        }
    }

    public final void invokeMovableContentLambda(MovableContent movableContent, PersistentCompositionLocalMap persistentCompositionLocalMap, Object obj, boolean z) {
        startMovableGroup(126665345, movableContent);
        nextSlot();
        updateValue(obj);
        long compositeKeyHashCode = getCompositeKeyHashCode();
        try {
            this.compositeKeyHashCode = 126665345L;
            if (getInserting()) {
                SlotWriter.markGroup$default(this.writer);
            }
            boolean z2 = (getInserting() || Intrinsics.areEqual(this.reader.getGroupAux(), persistentCompositionLocalMap)) ? false : true;
            if (z2) {
                recordProviderUpdate(persistentCompositionLocalMap);
            }
            m2588startAzEfcrM(202, ComposerKt.getCompositionLocalMap(), GroupKind.Companion.m2633getGroup9udXigM(), persistentCompositionLocalMap);
            this.providerCache = null;
            if (!getInserting() || z) {
                boolean z3 = this.providersInvalid;
                this.providersInvalid = z2;
                GapComposer$$ExternalSyntheticLambda4 gapComposer$$ExternalSyntheticLambda4 = new GapComposer$$ExternalSyntheticLambda4();
                gapComposer$$ExternalSyntheticLambda4.f$0 = movableContent;
                gapComposer$$ExternalSyntheticLambda4.f$1 = obj;
                VarHandle.storeStoreFence();
                Expect_jvmKt.invokeComposable(this, ComposableLambdaKt.composableLambdaInstance(-59194059, true, gapComposer$$ExternalSyntheticLambda4));
                this.providersInvalid = z3;
            } else {
                this.writerHasAProvider = true;
                SlotWriter slotWriter = this.writer;
                this.parentContext.insertMovableContent$runtime(new MovableContentStateReference(movableContent, obj, getComposition(), this.insertTable, slotWriter.anchor(slotWriter.parent(slotWriter.getParent())), CollectionsKt__CollectionsKt.emptyList(), currentCompositionLocalScope(), null));
            }
        } catch (Throwable th) {
            try {
                GapComposer$$ExternalSyntheticLambda5 gapComposer$$ExternalSyntheticLambda5 = new GapComposer$$ExternalSyntheticLambda5(0);
                gapComposer$$ExternalSyntheticLambda5.f$0 = this;
                VarHandle.storeStoreFence();
                throw ComposeStackTraceKt.attachComposeStackTrace(th, gapComposer$$ExternalSyntheticLambda5);
            } finally {
                end(false);
                this.providerCache = null;
                this.compositeKeyHashCode = compositeKeyHashCode;
                end(false);
            }
        }
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public Object joinKey(Object obj, Object obj2) {
        Object key = GapComposerKt.getKey(this.reader.getGroupObjectKey(), obj, obj2);
        return key == null ? new JoinedKey(obj, obj2) : key;
    }

    public final Object nextSlot() {
        if (!getInserting()) {
            Object next = this.reader.next();
            return (!this.reusing || (next instanceof ReusableRememberObserverHolder)) ? next : Composer.Companion.getEmpty();
        }
        if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        return Composer.Companion.getEmpty();
    }

    public final Object nextSlotForCache() {
        if (!getInserting()) {
            Object next = this.reader.next();
            return (!this.reusing || (next instanceof ReusableRememberObserverHolder)) ? next instanceof RememberObserverHolder ? ((RememberObserverHolder) next).getWrapped() : next : Composer.Companion.getEmpty();
        }
        if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        return Composer.Companion.getEmpty();
    }

    @Override // androidx.compose.runtime.InternalComposer
    public int parentKey$runtime() {
        if (getInserting()) {
            SlotWriter slotWriter = this.writer;
            return slotWriter.groupKey(slotWriter.getParent());
        }
        SlotReader slotReader = this.reader;
        return slotReader.groupKey(slotReader.getParent());
    }

    @Override // androidx.compose.runtime.InternalComposer
    public List<ComposeStackTraceFrame> parentStackTrace$runtime() {
        Integer numFindSubcompositionContextGroup;
        Composition composition$runtime = this.parentContext.getComposition$runtime();
        CompositionImpl compositionImpl = composition$runtime instanceof CompositionImpl ? (CompositionImpl) composition$runtime : null;
        if (compositionImpl != null && (numFindSubcompositionContextGroup = ComposeStackTraceBuilderKt.findSubcompositionContextGroup(SlotTableKt.asGapBufferSlotTable(compositionImpl.getSlotStorage$runtime()), this.parentContext)) != null) {
            SlotReader slotReaderOpenReader = SlotTableKt.asGapBufferSlotTable(compositionImpl.getSlotStorage$runtime()).openReader();
            try {
                List<ComposeStackTraceFrame> listTraceForGroup = ComposeStackTraceBuilderKt.traceForGroup(slotReaderOpenReader, numFindSubcompositionContextGroup.intValue(), 0);
                slotReaderOpenReader.close();
                return CollectionsKt___CollectionsKt.plus((Collection) listTraceForGroup, (Iterable) compositionImpl.getComposer$runtime().parentStackTrace$runtime());
            } catch (Throwable th) {
                slotReaderOpenReader.close();
                throw th;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.compose.runtime.InternalComposer
    public void prepareCompose$runtime(Function0 function0) {
        if (this.isComposing) {
            ComposerKt.composeImmediateRuntimeError("Preparing a composition while composing is not supported");
        }
        this.isComposing = true;
        try {
            function0.invoke();
        } finally {
            this.isComposing = false;
        }
    }

    public final int rGroupIndexOf(int i) {
        int iParent = this.reader.parent(i) + 1;
        int i2 = 0;
        while (iParent < i) {
            if (!this.reader.hasObjectKey(iParent)) {
                i2++;
            }
            iParent += this.reader.groupSize(iParent);
        }
        return i2;
    }

    @Override // androidx.compose.runtime.InternalComposer
    /* renamed from: recompose-aFTiNEg$runtime, reason: not valid java name */
    public boolean mo2587recomposeaFTiNEg$runtime(MutableScatterMap mutableScatterMap, ShouldPauseCallback shouldPauseCallback) {
        if (!this.changes.isEmpty()) {
            ComposerKt.composeImmediateRuntimeError("Expected applyChanges() to have been called");
        }
        if (mutableScatterMap.getSize() <= 0 && this.invalidations.isEmpty()) {
            return false;
        }
        this.shouldPauseCallback = shouldPauseCallback;
        try {
            m2586doComposeaFTiNEg(mutableScatterMap, null);
            this.shouldPauseCallback = null;
            return !this.changes.isEmpty();
        } catch (Throwable th) {
            this.shouldPauseCallback = null;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042 A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #0 {all -> 0x0029, blocks: (B:3:0x0005, B:5:0x0013, B:7:0x0025, B:11:0x002f, B:10:0x002b, B:14:0x0036, B:16:0x003c, B:18:0x0042), top: B:23:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object recomposeMovableContent(androidx.compose.runtime.ControlledComposition r7, androidx.compose.runtime.ControlledComposition r8, java.lang.Integer r9, java.util.List r10, kotlin.jvm.functions.Function0 r11) {
        /*
            r6 = this;
            boolean r0 = r6.isComposing
            int r1 = r6.nodeIndex
            r2 = 1
            r6.isComposing = r2     // Catch: java.lang.Throwable -> L29
            r2 = 0
            r6.nodeIndex = r2     // Catch: java.lang.Throwable -> L29
            r3 = r10
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> L29
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L29
        L11:
            if (r2 >= r3) goto L32
            java.lang.Object r4 = r10.get(r2)     // Catch: java.lang.Throwable -> L29
            kotlin.Pair r4 = (kotlin.Pair) r4     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r4.component1()     // Catch: java.lang.Throwable -> L29
            androidx.compose.runtime.RecomposeScopeImpl r5 = (androidx.compose.runtime.RecomposeScopeImpl) r5     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r4.component2()     // Catch: java.lang.Throwable -> L29
            if (r4 == 0) goto L2b
            r6.tryImminentInvalidation$runtime(r5, r4)     // Catch: java.lang.Throwable -> L29
            goto L2f
        L29:
            r7 = move-exception
            goto L4b
        L2b:
            r4 = 0
            r6.tryImminentInvalidation$runtime(r5, r4)     // Catch: java.lang.Throwable -> L29
        L2f:
            int r2 = r2 + 1
            goto L11
        L32:
            if (r7 == 0) goto L42
            if (r9 == 0) goto L3b
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> L29
            goto L3c
        L3b:
            r9 = -1
        L3c:
            java.lang.Object r7 = r7.delegateInvalidations(r8, r9, r11)     // Catch: java.lang.Throwable -> L29
            if (r7 != 0) goto L46
        L42:
            java.lang.Object r7 = r11.invoke()     // Catch: java.lang.Throwable -> L29
        L46:
            r6.isComposing = r0
            r6.nodeIndex = r1
            return r7
        L4b:
            r6.isComposing = r0
            r6.nodeIndex = r1
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.recomposeMovableContent(androidx.compose.runtime.ControlledComposition, androidx.compose.runtime.ControlledComposition, java.lang.Integer, java.util.List, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void recomposeToGroupEnd() {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.recomposeToGroupEnd():void");
    }

    public final void recordProviderUpdate(PersistentCompositionLocalMap persistentCompositionLocalMap) {
        MutableIntObjectMap mutableIntObjectMap = this.providerUpdates;
        if (mutableIntObjectMap == null) {
            mutableIntObjectMap = new MutableIntObjectMap((Object) null);
            this.providerUpdates = mutableIntObjectMap;
        }
        mutableIntObjectMap.set(this.reader.getCurrentGroup(), persistentCompositionLocalMap);
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void recordSideEffect(Function0 function0) {
        this.changeListWriter.sideEffect(function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void recordUpsAndDowns(int r7, int r8, int r9) {
        /*
            r6 = this;
            androidx.compose.runtime.composer.gapbuffer.SlotReader r0 = r6.reader
            int r1 = androidx.compose.runtime.GapComposerKt.$r8$clinit
            if (r7 != r8) goto L7
            goto L1c
        L7:
            if (r7 == r9) goto L6d
            if (r8 != r9) goto Ld
            goto L6d
        Ld:
            int r1 = r0.parent(r7)
            if (r1 != r8) goto L16
            r9 = r8
            goto L6d
        L16:
            int r1 = r0.parent(r8)
            if (r1 != r7) goto L1e
        L1c:
            r9 = r7
            goto L6d
        L1e:
            int r1 = r0.parent(r7)
            int r2 = r0.parent(r8)
            if (r1 != r2) goto L2d
            int r9 = r0.parent(r7)
            goto L6d
        L2d:
            r1 = 0
            r2 = r7
            r3 = r1
        L30:
            if (r2 <= 0) goto L3b
            if (r2 == r9) goto L3b
            int r2 = r0.parent(r2)
            int r3 = r3 + 1
            goto L30
        L3b:
            r2 = r8
            r4 = r1
        L3d:
            if (r2 <= 0) goto L48
            if (r2 == r9) goto L48
            int r2 = r0.parent(r2)
            int r4 = r4 + 1
            goto L3d
        L48:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4c:
            if (r2 >= r9) goto L55
            int r5 = r0.parent(r5)
            int r2 = r2 + 1
            goto L4c
        L55:
            int r4 = r4 - r3
            r9 = r8
        L57:
            if (r1 >= r4) goto L60
            int r9 = r0.parent(r9)
            int r1 = r1 + 1
            goto L57
        L60:
            r1 = r9
            r9 = r5
        L62:
            if (r9 == r1) goto L6d
            int r9 = r0.parent(r9)
            int r1 = r0.parent(r1)
            goto L62
        L6d:
            if (r7 <= 0) goto L81
            if (r7 == r9) goto L81
            boolean r1 = r0.isNode(r7)
            if (r1 == 0) goto L7c
            androidx.compose.runtime.composer.gapbuffer.changelist.ComposerChangeListWriter r1 = r6.changeListWriter
            r1.moveUp()
        L7c:
            int r7 = r0.parent(r7)
            goto L6d
        L81:
            r6.doRecordDownsFor(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.recordUpsAndDowns(int, int, int):void");
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void recordUsed(RecomposeScope recomposeScope) {
        RecomposeScopeImpl recomposeScopeImpl = recomposeScope instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) recomposeScope : null;
        if (recomposeScopeImpl != null) {
            recomposeScopeImpl.setUsed(true);
        }
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public Object rememberedValue() {
        return nextSlotForCache();
    }

    public final void reportFreeMovableContent(int i) {
        boolean zIsNode = this.reader.isNode(i);
        if (zIsNode) {
            this.changeListWriter.realizeNodeMovementOperations();
            this.changeListWriter.moveDown(this.reader.node(i));
        }
        reportFreeMovableContent$reportGroup(this, i, i, zIsNode, 0);
        this.changeListWriter.realizeNodeMovementOperations();
        if (zIsNode) {
            this.changeListWriter.moveUp();
        }
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public CancellationHandle scheduleFrameEndCallback(Function0 function0) {
        return this.parentContext.scheduleFrameEndCallback(function0);
    }

    public void setDeferredChanges$runtime(ChangeList changeList) {
        this.deferredChanges = changeList;
    }

    public final void setInsertTable$runtime(SlotTable slotTable) {
        this.insertTable = slotTable;
    }

    public final void setReader$runtime(SlotReader slotReader) {
        this.reader = slotReader;
    }

    public void setSourceMarkersEnabled$runtime(boolean z) {
        this.sourceMarkersEnabled = z;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean shouldExecute(boolean z, int i) {
        RecomposeScopeImpl currentRecomposeScope$runtime;
        if ((i & 1) == 0 && (getInserting() || this.reusing)) {
            ShouldPauseCallback shouldPauseCallback = this.shouldPauseCallback;
            if (shouldPauseCallback != null && (currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime()) != null && shouldPauseCallback.shouldPause() && !currentRecomposeScope$runtime.getResuming()) {
                currentRecomposeScope$runtime.setUsed(true);
                currentRecomposeScope$runtime.setReusing(this.reusing);
                currentRecomposeScope$runtime.setPaused(true);
                this.changeListWriter.rememberPausingScope(currentRecomposeScope$runtime);
                this.parentContext.reportPausedScope$runtime(currentRecomposeScope$runtime);
                return false;
            }
        } else if (!z && getSkipping()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void skipCurrentGroup() {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.skipCurrentGroup():void");
    }

    @Override // androidx.compose.runtime.Composer
    public final void skipToGroupEnd() {
        if (this.groupNodeCount != 0) {
            ComposerKt.composeImmediateRuntimeError("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (getInserting()) {
            return;
        }
        RecomposeScopeImpl currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime();
        if (currentRecomposeScope$runtime != null) {
            currentRecomposeScope$runtime.scopeSkipped();
        }
        if (!this.invalidations.isEmpty()) {
            recomposeToGroupEnd();
        } else {
            this.groupNodeCount = this.reader.getParentNodes();
            this.reader.skipToGroupEnd();
        }
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void sourceInformation(String str) {
        if (getInserting() && getSourceMarkersEnabled$runtime()) {
            this.writer.recordGroupSourceInformation(str);
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final void sourceInformationMarkerEnd() {
        if (getInserting() && getSourceMarkersEnabled$runtime()) {
            this.writer.recordGrouplessCallSourceInformationEnd();
        }
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void sourceInformationMarkerStart(int i, String str) {
        if (getInserting() && getSourceMarkersEnabled$runtime()) {
            this.writer.recordGrouplessCallSourceInformationStart(i, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    @Override // androidx.compose.runtime.InternalComposer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.runtime.tooling.ComposeStackTrace stackTraceForValue$runtime(java.lang.Object r3) {
        /*
            r2 = this;
            androidx.compose.runtime.composer.gapbuffer.SlotTable r0 = r2.slotTable
            androidx.compose.runtime.GapComposer$$ExternalSyntheticLambda1 r1 = new androidx.compose.runtime.GapComposer$$ExternalSyntheticLambda1
            r1.<init>()
            r1.f$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.runtime.tooling.ObjectLocation r3 = androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt.findLocation(r0, r1)
            if (r3 == 0) goto L39
            int r0 = r3.group
            java.lang.Integer r3 = r3.component2()
            androidx.compose.runtime.composer.gapbuffer.SlotTable r1 = r2.slotTable
            androidx.compose.runtime.composer.gapbuffer.SlotReader r1 = r1.openReader()
            java.util.List r3 = androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt.traceForGroup(r1, r0, r3)     // Catch: java.lang.Throwable -> L34
            r1.close()
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.List r0 = r2.parentStackTrace$runtime()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r3 = kotlin.collections.CollectionsKt___CollectionsKt.plus(r3, r0)
            if (r3 == 0) goto L39
            goto L3d
        L34:
            r2 = move-exception
            r1.close()
            throw r2
        L39:
            java.util.List r3 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        L3d:
            androidx.compose.runtime.tooling.ComposeStackTrace r0 = new androidx.compose.runtime.tooling.ComposeStackTrace
            boolean r2 = r2.getSourceMarkersEnabled$runtime()
            r0.<init>(r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.stackTraceForValue$runtime(java.lang.Object):androidx.compose.runtime.tooling.ComposeStackTrace");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /* renamed from: start-AzEfcrM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2588startAzEfcrM(int r11, java.lang.Object r12, int r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.m2588startAzEfcrM(int, java.lang.Object, int, java.lang.Object):void");
    }

    @Override // androidx.compose.runtime.Composer
    public final void startDefaults() {
        m2588startAzEfcrM(-127, null, GroupKind.Companion.m2633getGroup9udXigM(), null);
    }

    public final void startGroup(int i, Object obj) {
        m2588startAzEfcrM(i, obj, GroupKind.Companion.m2633getGroup9udXigM(), null);
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void startMovableGroup(int i, Object obj) {
        m2588startAzEfcrM(i, obj, GroupKind.Companion.m2633getGroup9udXigM(), null);
    }

    @Override // androidx.compose.runtime.Composer
    public final void startNode() {
        m2588startAzEfcrM(125, null, GroupKind.Companion.m2634getNode9udXigM(), null);
        this.nodeExpected = true;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void startProvider(ProvidedValue providedValue) {
        PersistentCompositionLocalMap persistentCompositionLocalMapCurrentCompositionLocalScope = currentCompositionLocalScope();
        startGroup(201, ComposerKt.getProvider());
        Object objRememberedValue = rememberedValue();
        ValueHolder valueHolder = Intrinsics.areEqual(objRememberedValue, Composer.Companion.getEmpty()) ? null : (ValueHolder) objRememberedValue;
        CompositionLocal compositionLocal = providedValue.getCompositionLocal();
        ValueHolder valueHolderUpdatedStateOf$runtime = compositionLocal.updatedStateOf$runtime(providedValue, valueHolder);
        boolean zAreEqual = Intrinsics.areEqual(valueHolderUpdatedStateOf$runtime, valueHolder);
        if (!zAreEqual) {
            updateRememberedValue(valueHolderUpdatedStateOf$runtime);
        }
        boolean z = true;
        boolean z2 = false;
        if (getInserting()) {
            if (providedValue.getCanOverride() || !CompositionLocalMapKt.contains(persistentCompositionLocalMapCurrentCompositionLocalScope, compositionLocal)) {
                persistentCompositionLocalMapCurrentCompositionLocalScope = persistentCompositionLocalMapCurrentCompositionLocalScope.putValue(compositionLocal, valueHolderUpdatedStateOf$runtime);
            }
            this.writerHasAProvider = true;
        } else {
            SlotReader slotReader = this.reader;
            PersistentCompositionLocalMap persistentCompositionLocalMap = (PersistentCompositionLocalMap) slotReader.groupAux(slotReader.getCurrentGroup());
            if (!(getSkipping() && zAreEqual) && (providedValue.getCanOverride() || !CompositionLocalMapKt.contains(persistentCompositionLocalMapCurrentCompositionLocalScope, compositionLocal))) {
                persistentCompositionLocalMapCurrentCompositionLocalScope = persistentCompositionLocalMapCurrentCompositionLocalScope.putValue(compositionLocal, valueHolderUpdatedStateOf$runtime);
            } else if ((zAreEqual && !this.providersInvalid) || !this.providersInvalid) {
                persistentCompositionLocalMapCurrentCompositionLocalScope = persistentCompositionLocalMap;
            }
            if (!this.reusing && persistentCompositionLocalMap == persistentCompositionLocalMapCurrentCompositionLocalScope) {
                z = false;
            }
            z2 = z;
        }
        if (z2 && !getInserting()) {
            recordProviderUpdate(persistentCompositionLocalMapCurrentCompositionLocalScope);
        }
        IntStack intStack = this.providersInvalidStack;
        boolean z3 = this.providersInvalid;
        int i = GapComposerKt.$r8$clinit;
        intStack.push(z3 ? 1 : 0);
        this.providersInvalid = z2;
        this.providerCache = persistentCompositionLocalMapCurrentCompositionLocalScope;
        m2588startAzEfcrM(202, ComposerKt.getCompositionLocalMap(), GroupKind.Companion.m2633getGroup9udXigM(), persistentCompositionLocalMapCurrentCompositionLocalScope);
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void startProviders(ProvidedValue[] providedValueArr) {
        PersistentCompositionLocalMap persistentCompositionLocalMapBuild;
        PersistentCompositionLocalMap persistentCompositionLocalMapCurrentCompositionLocalScope = currentCompositionLocalScope();
        startGroup(201, ComposerKt.getProvider());
        boolean z = true;
        boolean z2 = false;
        if (getInserting()) {
            PersistentCompositionLocalMap persistentCompositionLocalMapUpdateCompositionMap = CompositionLocalMapKt.updateCompositionMap(providedValueArr, persistentCompositionLocalMapCurrentCompositionLocalScope, PersistentCompositionLocalMapKt.persistentCompositionLocalHashMapOf());
            PersistentCompositionLocalMap.Builder builder = persistentCompositionLocalMapCurrentCompositionLocalScope.builder();
            builder.putAll(persistentCompositionLocalMapUpdateCompositionMap);
            persistentCompositionLocalMapBuild = builder.build();
            startGroup(204, ComposerKt.getProviderMaps());
            nextSlot();
            updateValue(persistentCompositionLocalMapBuild);
            nextSlot();
            updateValue(persistentCompositionLocalMapUpdateCompositionMap);
            end(false);
            this.writerHasAProvider = true;
        } else {
            PersistentCompositionLocalMap persistentCompositionLocalMap = (PersistentCompositionLocalMap) this.reader.groupGet(0);
            PersistentCompositionLocalMap persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) this.reader.groupGet(1);
            PersistentCompositionLocalMap persistentCompositionLocalMapUpdateCompositionMap2 = CompositionLocalMapKt.updateCompositionMap(providedValueArr, persistentCompositionLocalMapCurrentCompositionLocalScope, persistentCompositionLocalMap2);
            if (getSkipping() && !this.reusing && Intrinsics.areEqual(persistentCompositionLocalMap2, persistentCompositionLocalMapUpdateCompositionMap2)) {
                this.groupNodeCount = this.reader.skipGroup() + this.groupNodeCount;
                persistentCompositionLocalMapBuild = persistentCompositionLocalMap;
            } else {
                PersistentCompositionLocalMap.Builder builder2 = persistentCompositionLocalMapCurrentCompositionLocalScope.builder();
                builder2.putAll(persistentCompositionLocalMapUpdateCompositionMap2);
                persistentCompositionLocalMapBuild = builder2.build();
                startGroup(204, ComposerKt.getProviderMaps());
                nextSlot();
                updateValue(persistentCompositionLocalMapBuild);
                nextSlot();
                updateValue(persistentCompositionLocalMapUpdateCompositionMap2);
                end(false);
                if (!this.reusing && Intrinsics.areEqual(persistentCompositionLocalMapBuild, persistentCompositionLocalMap)) {
                    z = false;
                }
                z2 = z;
            }
        }
        if (z2 && !getInserting()) {
            recordProviderUpdate(persistentCompositionLocalMapBuild);
        }
        IntStack intStack = this.providersInvalidStack;
        boolean z3 = this.providersInvalid;
        int i = GapComposerKt.$r8$clinit;
        intStack.push(z3 ? 1 : 0);
        this.providersInvalid = z2;
        this.providerCache = persistentCompositionLocalMapBuild;
        m2588startAzEfcrM(202, ComposerKt.getCompositionLocalMap(), GroupKind.Companion.m2633getGroup9udXigM(), persistentCompositionLocalMapBuild);
    }

    public final void startReaderGroup(Object obj, boolean z) {
        if (z) {
            this.reader.startNode();
            return;
        }
        if (obj != null && this.reader.getGroupAux() != obj) {
            this.changeListWriter.updateAuxData(obj);
        }
        this.reader.startGroup();
    }

    @Override // androidx.compose.runtime.Composer
    public final void startReplaceGroup(int i) {
        if (this.pending != null) {
            m2588startAzEfcrM(i, null, GroupKind.Companion.m2633getGroup9udXigM(), null);
            return;
        }
        if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ i, 3) ^ this.rGroupIndex;
        this.rGroupIndex++;
        SlotReader slotReader = this.reader;
        if (getInserting()) {
            slotReader.emptyCount++;
            this.writer.startGroup(i, Composer.Companion.getEmpty());
            enterGroup(false, null);
            return;
        }
        if (slotReader.getGroupKey() == i && !slotReader.getHasObjectKey()) {
            slotReader.startGroup();
            enterGroup(false, null);
            return;
        }
        if (!slotReader.getInEmpty() && slotReader.currentGroup != slotReader.currentEnd) {
            int i2 = this.nodeIndex;
            int currentGroup = slotReader.getCurrentGroup();
            reportFreeMovableContent(this.reader.getCurrentGroup());
            this.changeListWriter.removeCurrentGroup();
            this.changeListWriter.removeNode(i2, slotReader.skipGroup());
            GapComposerKt.access$removeRange(currentGroup, slotReader.getCurrentGroup(), this.invalidations);
        }
        slotReader.emptyCount++;
        this.inserting = true;
        this.providerCache = null;
        if (this.writer.getClosed()) {
            SlotWriter slotWriterOpenWriter = this.insertTable.openWriter();
            this.writer = slotWriterOpenWriter;
            slotWriterOpenWriter.skipToGroupEnd();
            this.writerHasAProvider = false;
            this.providerCache = null;
        }
        SlotWriter slotWriter = this.writer;
        slotWriter.beginInsert();
        int currentGroup2 = slotWriter.getCurrentGroup();
        slotWriter.startGroup(i, Composer.Companion.getEmpty());
        this.insertAnchor = slotWriter.anchor(currentGroup2);
        enterGroup(false, null);
    }

    @Override // androidx.compose.runtime.Composer
    public final void startReplaceableGroup(int i) {
        m2588startAzEfcrM(i, null, GroupKind.Companion.m2633getGroup9udXigM(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    @Override // androidx.compose.runtime.Composer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.runtime.Composer startRestartGroup(int r4) {
        /*
            r3 = this;
            r3.startReplaceGroup(r4)
            boolean r4 = r3.getInserting()
            if (r4 == 0) goto L2b
            androidx.compose.runtime.RecomposeScopeImpl r4 = new androidx.compose.runtime.RecomposeScopeImpl
            androidx.compose.runtime.CompositionImpl r0 = r3.getComposition()
            r4.<init>(r0)
            java.util.ArrayList<androidx.compose.runtime.RecomposeScopeImpl> r0 = r3.invalidateStack
            r0.add(r4)
            r3.updateValue(r4)
            int r0 = r3.compositionToken
            r4.start(r0)
            androidx.compose.runtime.CompositionObserverHolder r0 = r3.observerHolder
            androidx.compose.runtime.tooling.CompositionObserver r0 = r0.current()
            if (r0 == 0) goto Lb5
            r0.onScopeEnter(r4)
            return r3
        L2b:
            java.util.List<androidx.compose.runtime.Invalidation> r4 = r3.invalidations
            androidx.compose.runtime.composer.gapbuffer.SlotReader r0 = r3.reader
            int r0 = r0.getParent()
            int r0 = androidx.compose.runtime.GapComposerKt.findLocation(r0, r4)
            if (r0 < 0) goto L40
            java.lang.Object r4 = r4.remove(r0)
            androidx.compose.runtime.Invalidation r4 = (androidx.compose.runtime.Invalidation) r4
            goto L41
        L40:
            r4 = 0
        L41:
            androidx.compose.runtime.composer.gapbuffer.SlotReader r0 = r3.reader
            java.lang.Object r0 = r0.next()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L60
            androidx.compose.runtime.RecomposeScopeImpl r0 = new androidx.compose.runtime.RecomposeScopeImpl
            androidx.compose.runtime.CompositionImpl r1 = r3.getComposition()
            r0.<init>(r1)
            r3.updateValue(r0)
            goto L62
        L60:
            androidx.compose.runtime.RecomposeScopeImpl r0 = (androidx.compose.runtime.RecomposeScopeImpl) r0
        L62:
            r1 = 0
            r2 = 1
            if (r4 != 0) goto L74
            boolean r4 = r0.getForcedRecompose()
            if (r4 == 0) goto L6f
            r0.setForcedRecompose(r1)
        L6f:
            if (r4 == 0) goto L72
            goto L74
        L72:
            r4 = r1
            goto L75
        L74:
            r4 = r2
        L75:
            r0.setRequiresRecompose(r4)
            java.util.ArrayList<androidx.compose.runtime.RecomposeScopeImpl> r4 = r3.invalidateStack
            r4.add(r0)
            int r4 = r3.compositionToken
            r0.start(r4)
            androidx.compose.runtime.CompositionObserverHolder r4 = r3.observerHolder
            androidx.compose.runtime.tooling.CompositionObserver r4 = r4.current()
            if (r4 == 0) goto L8d
            r4.onScopeEnter(r0)
        L8d:
            boolean r4 = r0.getPaused()
            if (r4 == 0) goto Lb5
            r0.setPaused(r1)
            r0.setResuming(r2)
            androidx.compose.runtime.composer.gapbuffer.changelist.ComposerChangeListWriter r4 = r3.changeListWriter
            r4.startResumingScope(r0)
            boolean r4 = r3.reusing
            if (r4 != 0) goto Lb5
            boolean r4 = r0.getReusing()
            if (r4 == 0) goto Lb5
            r3.reusing = r2
            androidx.compose.runtime.composer.gapbuffer.SlotReader r4 = r3.reader
            int r4 = r4.getParent()
            r3.reusingGroup = r4
            r0.setResetReusing(r2)
        Lb5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.startRestartGroup(int):androidx.compose.runtime.Composer");
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void startReusableGroup(int i, Object obj) {
        if (!getInserting() && this.reader.getGroupKey() == i && !Intrinsics.areEqual(this.reader.getGroupAux(), obj) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.getCurrentGroup();
            this.reusing = true;
        }
        m2588startAzEfcrM(i, null, GroupKind.Companion.m2633getGroup9udXigM(), obj);
    }

    @Override // androidx.compose.runtime.Composer
    public final void startReusableNode() {
        m2588startAzEfcrM(125, null, GroupKind.Companion.m2635getReusableNode9udXigM(), null);
        this.nodeExpected = true;
    }

    public final void startRoot() {
        this.rGroupIndex = 0;
        this.reader = this.slotTable.openReader();
        GroupKind.Companion companion = GroupKind.Companion;
        m2588startAzEfcrM(100, null, companion.m2633getGroup9udXigM(), null);
        this.parentContext.startComposing$runtime();
        PersistentCompositionLocalMap compositionLocalScope$runtime = this.parentContext.getCompositionLocalScope$runtime();
        IntStack intStack = this.providersInvalidStack;
        boolean z = this.providersInvalid;
        int i = GapComposerKt.$r8$clinit;
        intStack.push(z ? 1 : 0);
        this.providersInvalid = changed(compositionLocalScope$runtime);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = this.parentContext.getCollectingParameterInformation$runtime();
        }
        if (!getSourceMarkersEnabled$runtime()) {
            setSourceMarkersEnabled$runtime(this.parentContext.getCollectingSourceInformation$runtime());
        }
        if (getSourceMarkersEnabled$runtime()) {
            compositionLocalScope$runtime = compositionLocalScope$runtime.putValue(CompositionErrorContextKt.getLocalCompositionErrorContext(), new StaticValueHolder(getErrorContext$runtime()));
        }
        this.rootProvider = compositionLocalScope$runtime;
        Set<CompositionData> set = (Set) CompositionLocalMapKt.read(compositionLocalScope$runtime, InspectionTablesKt.getLocalInspectionTables());
        if (set != null) {
            set.add(getCompositionData());
            this.parentContext.recordInspectionTable$runtime(set);
        }
        m2588startAzEfcrM(Long.hashCode(this.parentContext.getCompositeKeyHashCode$runtime()), null, companion.m2633getGroup9udXigM(), null);
    }

    @Override // androidx.compose.runtime.InternalComposer
    public boolean tryImminentInvalidation$runtime(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        Anchor anchor = recomposeScopeImpl.getAnchor();
        if (anchor == null) {
            return false;
        }
        int indexFor = GapAnchorKt.asGapAnchor(anchor).toIndexFor(this.reader.getTable$runtime());
        if (!this.isComposing || indexFor < this.reader.getCurrentGroup()) {
            return false;
        }
        List<Invalidation> list = this.invalidations;
        int iFindLocation = GapComposerKt.findLocation(indexFor, list);
        if (iFindLocation < 0) {
            int i = -(iFindLocation + 1);
            if (!(obj instanceof DerivedState)) {
                obj = null;
            }
            list.add(i, new Invalidation(recomposeScopeImpl, indexFor, obj));
            return true;
        }
        Invalidation invalidation = list.get(iFindLocation);
        if (!(obj instanceof DerivedState)) {
            invalidation.setInstances(null);
            return true;
        }
        Object instances = invalidation.getInstances();
        if (instances == null) {
            invalidation.setInstances(obj);
            return true;
        }
        if (instances instanceof MutableScatterSet) {
            ((MutableScatterSet) instances).add(obj);
            return true;
        }
        invalidation.setInstances(ScatterSetKt.mutableScatterSetOf(instances, obj));
        return true;
    }

    public final void updateCachedValue(Object obj) {
        if (obj instanceof RememberObserver) {
            GapRememberObserverHolder gapRememberObserverHolder = new GapRememberObserverHolder((RememberObserver) obj, this.rGroupIndex - 1);
            if (getInserting()) {
                this.changeListWriter.remember(gapRememberObserverHolder);
            }
            this.abandonSet.add(obj);
            obj = gapRememberObserverHolder;
        }
        updateValue(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    @Override // androidx.compose.runtime.InternalComposer
    /* renamed from: updateComposerInvalidations-RY85e9Y$runtime, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo2589updateComposerInvalidationsRY85e9Y$runtime(androidx.collection.MutableScatterMap r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.util.List<androidx.compose.runtime.Invalidation> r2 = r0.invalidations
            int r2 = kotlin.collections.CollectionsKt__CollectionsKt.getLastIndex(r2)
        La:
            r4 = -1
            if (r4 >= r2) goto L47
            java.util.List<androidx.compose.runtime.Invalidation> r4 = r0.invalidations
            java.lang.Object r4 = r4.get(r2)
            androidx.compose.runtime.Invalidation r4 = (androidx.compose.runtime.Invalidation) r4
            androidx.compose.runtime.RecomposeScopeImpl r5 = r4.getScope()
            androidx.compose.runtime.Anchor r5 = r5.getAnchor()
            if (r5 == 0) goto L24
            androidx.compose.runtime.composer.gapbuffer.GapAnchor r3 = androidx.compose.runtime.composer.gapbuffer.GapAnchorKt.asGapAnchor(r5)
            goto L25
        L24:
            r3 = 0
        L25:
            if (r3 == 0) goto L3f
            boolean r5 = r3.getValid()
            if (r5 == 0) goto L3f
            int r5 = r4.getLocation()
            int r6 = r3.getLocation$runtime()
            if (r5 == r6) goto L44
            int r3 = r3.getLocation$runtime()
            r4.setLocation(r3)
            goto L44
        L3f:
            java.util.List<androidx.compose.runtime.Invalidation> r3 = r0.invalidations
            r3.remove(r2)
        L44:
            int r2 = r2 + (-1)
            goto La
        L47:
            java.lang.Object[] r2 = r1.keys
            java.lang.Object[] r4 = r1.values
            long[] r1 = r1.metadata
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto Lab
            r7 = 0
        L53:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto La6
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L6d:
            if (r12 >= r10) goto La4
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto La0
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r2[r13]
            r13 = r4[r13]
            androidx.compose.runtime.RecomposeScopeImpl r14 = (androidx.compose.runtime.RecomposeScopeImpl) r14
            androidx.compose.runtime.Anchor r15 = r14.getAnchor()
            if (r15 == 0) goto La0
            androidx.compose.runtime.composer.gapbuffer.GapAnchor r15 = androidx.compose.runtime.composer.gapbuffer.GapAnchorKt.asGapAnchor(r15)
            if (r15 == 0) goto La0
            int r15 = r15.getLocation$runtime()
            java.util.List<androidx.compose.runtime.Invalidation> r3 = r0.invalidations
            androidx.compose.runtime.ScopeInvalidated r6 = androidx.compose.runtime.ScopeInvalidated.INSTANCE
            if (r13 != r6) goto L98
            r13 = 0
        L98:
            androidx.compose.runtime.Invalidation r6 = new androidx.compose.runtime.Invalidation
            r6.<init>(r14, r15, r13)
            r3.add(r6)
        La0:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L6d
        La4:
            if (r10 != r11) goto Lab
        La6:
            if (r7 == r5) goto Lab
            int r7 = r7 + 1
            goto L53
        Lab:
            java.util.List<androidx.compose.runtime.Invalidation> r0 = r0.invalidations
            java.util.Comparator r1 = androidx.compose.runtime.GapComposerKt.access$getInvalidationLocationAscending$p()
            kotlin.collections.CollectionsKt__MutableCollectionsJVMKt.sortWith(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.GapComposer.mo2589updateComposerInvalidationsRY85e9Y$runtime(androidx.collection.MutableScatterMap):void");
    }

    public final void updateNodeCount(int i, int i2) {
        if (updatedNodeCount(i) != i2) {
            if (i < 0) {
                MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
                if (mutableIntIntMap == null) {
                    mutableIntIntMap = new MutableIntIntMap();
                    this.nodeCountVirtualOverrides = mutableIntIntMap;
                }
                mutableIntIntMap.set(i, i2);
                return;
            }
            int[] iArr = this.nodeCountOverrides;
            if (iArr == null) {
                int size = this.reader.getSize();
                int[] iArr2 = new int[size];
                ArraysKt___ArraysJvmKt.fill(iArr2, -1, 0, size);
                this.nodeCountOverrides = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void updateNodeCountOverrides(int i, int i2) {
        int iUpdatedNodeCount = updatedNodeCount(i);
        if (iUpdatedNodeCount != i2) {
            int i3 = i2 - iUpdatedNodeCount;
            int size = this.pendingStack.size() - 1;
            while (i != -1) {
                int iUpdatedNodeCount2 = updatedNodeCount(i) + i3;
                updateNodeCount(i, iUpdatedNodeCount2);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        GapPending gapPending = this.pendingStack.get(i4);
                        if (gapPending != null && gapPending.updateNodeCount(i, iUpdatedNodeCount2)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                SlotReader slotReader = this.reader;
                if (i < 0) {
                    i = slotReader.getParent();
                } else if (slotReader.isNode(i)) {
                    return;
                } else {
                    i = this.reader.parent(i);
                }
            }
        }
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public void updateRememberedValue(Object obj) {
        updateCachedValue(obj);
    }

    public final void updateValue(Object obj) {
        if (getInserting()) {
            this.writer.update(obj);
            return;
        }
        if (!this.reader.getHadNext()) {
            ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
            SlotReader slotReader = this.reader;
            composerChangeListWriter.appendValue(slotReader.anchor(slotReader.getParent()), obj);
            return;
        }
        int groupSlotIndex = this.reader.getGroupSlotIndex() - 1;
        boolean pastParent = this.changeListWriter.getPastParent();
        ComposerChangeListWriter composerChangeListWriter2 = this.changeListWriter;
        if (!pastParent) {
            composerChangeListWriter2.updateValue(obj, groupSlotIndex);
        } else {
            SlotReader slotReader2 = this.reader;
            composerChangeListWriter2.updateAnchoredValue(obj, slotReader2.anchor(slotReader2.getParent()), groupSlotIndex);
        }
    }

    public final int updatedNodeCount(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.reader.nodeCount(i) : i2;
        }
        MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
        if (mutableIntIntMap == null || !mutableIntIntMap.containsKey(i)) {
            return 0;
        }
        return mutableIntIntMap.get(i);
    }

    @Override // androidx.compose.runtime.Composer
    public final void useNode() {
        if (!this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
        if (getInserting()) {
            ComposerKt.composeImmediateRuntimeError("useNode() called while inserting");
        }
        SlotReader slotReader = this.reader;
        Object objNode = slotReader.node(slotReader.getParent());
        this.changeListWriter.moveDown(objNode);
        if (this.reusing && (objNode instanceof ComposeNodeLifecycleCallback)) {
            this.changeListWriter.useNode(objNode);
        }
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public CompositionImpl getComposition() {
        return this.composition;
    }

    @Override // androidx.compose.runtime.InternalComposer
    public ChangeList getDeferredChanges$runtime() {
        return this.deferredChanges;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(char c) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Character) && c == ((Character) objNextSlot).charValue()) {
            return false;
        }
        updateValue(Character.valueOf(c));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(boolean z) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Boolean) && z == ((Boolean) objNextSlot).booleanValue()) {
            return false;
        }
        updateValue(Boolean.valueOf(z));
        return true;
    }

    @Override // androidx.compose.runtime.InternalComposer, androidx.compose.runtime.Composer
    public boolean changed(Object obj) {
        if (Intrinsics.areEqual(nextSlot(), obj)) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(long j) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Long) && j == ((Number) objNextSlot).longValue()) {
            return false;
        }
        updateValue(Long.valueOf(j));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(int i) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Integer) && i == ((Number) objNextSlot).intValue()) {
            return false;
        }
        updateValue(Integer.valueOf(i));
        return true;
    }

    public final PersistentCompositionLocalMap currentCompositionLocalScope() {
        PersistentCompositionLocalMap persistentCompositionLocalMap = this.providerCache;
        return persistentCompositionLocalMap != null ? persistentCompositionLocalMap : currentCompositionLocalScope(this.reader.getParent());
    }
}
