package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.util.settings.SecureSettings;
import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserAutoAddRepository {
    public static final Companion Companion = new Companion();
    private static final String DELIMITER = ",";
    private static final String SETTING = "qs_auto_tiles";
    public StateFlow _autoAdded;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher bgDispatcher;
    private final MutableSharedFlow changeEvents = SharedFlowKt.MutableSharedFlow$default(0, 10, null, 5);
    private final QSPipelineLogger logger;
    private final SecureSettings secureSettings;
    public final int userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ChangeAction {
        Set<TileSpec> apply(Set<? extends TileSpec> set);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        UserAutoAddRepository create(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MarkTile implements ChangeAction {
        private final TileSpec tileSpec;

        public MarkTile(TileSpec tileSpec) {
            this.tileSpec = tileSpec;
        }

        @Override // com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.ChangeAction
        public Set<TileSpec> apply(Set<? extends TileSpec> set) {
            Set<TileSpec> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set);
            mutableSet.add(this.tileSpec);
            return mutableSet;
        }

        public final TileSpec component1() {
            return this.tileSpec;
        }

        public final MarkTile copy(TileSpec tileSpec) {
            return new MarkTile(tileSpec);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MarkTile) && Intrinsics.areEqual(this.tileSpec, ((MarkTile) obj).tileSpec);
        }

        public final TileSpec getTileSpec() {
            return this.tileSpec;
        }

        public final int hashCode() {
            return this.tileSpec.hashCode();
        }

        public String toString() {
            return "MarkTile(tileSpec=" + this.tileSpec + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RestoreTiles implements ChangeAction {
        private final RestoreData restoredData;

        public RestoreTiles(RestoreData restoreData) {
            this.restoredData = restoreData;
        }

        @Override // com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.ChangeAction
        public Set<TileSpec> apply(Set<? extends TileSpec> set) {
            return SetsKt___SetsKt.plus((Set) set, (Iterable) this.restoredData.getRestoredAutoAddedTiles());
        }

        public final RestoreData component1() {
            return this.restoredData;
        }

        public final RestoreTiles copy(RestoreData restoreData) {
            return new RestoreTiles(restoreData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RestoreTiles) && Intrinsics.areEqual(this.restoredData, ((RestoreTiles) obj).restoredData);
        }

        public final RestoreData getRestoredData() {
            return this.restoredData;
        }

        public final int hashCode() {
            return this.restoredData.hashCode();
        }

        public String toString() {
            return "RestoreTiles(restoredData=" + this.restoredData + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UnmarkTile implements ChangeAction {
        private final TileSpec tileSpec;

        public UnmarkTile(TileSpec tileSpec) {
            this.tileSpec = tileSpec;
        }

        @Override // com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.ChangeAction
        public Set<TileSpec> apply(Set<? extends TileSpec> set) {
            Set<TileSpec> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set);
            mutableSet.remove(this.tileSpec);
            return mutableSet;
        }

        public final TileSpec component1() {
            return this.tileSpec;
        }

        public final UnmarkTile copy(TileSpec tileSpec) {
            return new UnmarkTile(tileSpec);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UnmarkTile) && Intrinsics.areEqual(this.tileSpec, ((UnmarkTile) obj).tileSpec);
        }

        public final TileSpec getTileSpec() {
            return this.tileSpec;
        }

        public final int hashCode() {
            return this.tileSpec.hashCode();
        }

        public String toString() {
            return "UnmarkTile(tileSpec=" + this.tileSpec + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAutoAddRepository.this.autoAdded(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = UserAutoAddRepository.this.new AnonymousClass3((Continuation) obj3);
            anonymousClass3.L$0 = (Set) obj;
            anonymousClass3.L$1 = (ChangeAction) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set<? extends TileSpec> set = (Set) this.L$0;
            ChangeAction changeAction = (ChangeAction) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Set<TileSpec> setApply = changeAction.apply(set);
            UserAutoAddRepository userAutoAddRepository = UserAutoAddRepository.this;
            if (changeAction instanceof RestoreTiles) {
                userAutoAddRepository.logger.logAutoAddTilesRestoredReconciled(userAutoAddRepository.userId, setApply);
            }
            return setApply;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$load$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserAutoAddRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Companion companion = UserAutoAddRepository.Companion;
            String stringForUser = UserAutoAddRepository.this.secureSettings.getStringForUser(UserAutoAddRepository.SETTING, UserAutoAddRepository.this.userId);
            if (stringForUser == null) {
                stringForUser = "";
            }
            companion.getClass();
            return TilesSettingConverter.INSTANCE.toTilesSet(stringForUser);
        }
    }

    public UserAutoAddRepository(int i, SecureSettings secureSettings, QSPipelineLogger qSPipelineLogger, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.userId = i;
        this.secureSettings = secureSettings;
        this.logger = qSPipelineLogger;
        this.applicationScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
    }

    public static final Object access$store(UserAutoAddRepository userAutoAddRepository, Set set, Continuation continuation) {
        userAutoAddRepository.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!(((TileSpec) obj) instanceof TileSpec.Invalid)) {
                arrayList.add(obj);
            }
        }
        Object objWithContext = BuildersKt.withContext(userAutoAddRepository.bgDispatcher, new UserAutoAddRepository$store$2(userAutoAddRepository, CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, new PropertyReference1Impl() { // from class: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$store$toStore$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj2) {
                return ((TileSpec) obj2).getSpec();
            }
        }, 30), null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object autoAdded(kotlin.coroutines.Continuation r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$1 r0 = (com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$1 r0 = new com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L31
            java.lang.Object r0 = r0.L$0
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository r0 = (com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L83
        L31:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r5
        L37:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
            java.lang.Object r4 = r0.L$0
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository r4 = (com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository) r4
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5a
        L43:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.flow.StateFlow r13 = r12._autoAdded
            if (r13 != 0) goto L96
            kotlinx.coroutines.flow.MutableSharedFlow r2 = r12.changeEvents
            r0.L$0 = r12
            r0.L$1 = r2
            r0.label = r4
            java.lang.Object r13 = r12.load(r0)
            if (r13 != r1) goto L59
            goto L81
        L59:
            r4 = r12
        L5a:
            r6 = r13
            java.util.Set r6 = (java.util.Set) r6
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r7 = r12.logger
            int r8 = r12.userId
            r7.logAutoAddTilesParsed(r8, r6)
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$3 r6 = new com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$3
            r6.<init>(r5)
            kotlinx.coroutines.flow.Flow r13 = kotlinx.coroutines.flow.FlowKt.scan(r2, r13, r6)
            kotlinx.coroutines.CoroutineDispatcher r2 = r12.bgDispatcher
            kotlinx.coroutines.flow.Flow r13 = kotlinx.coroutines.flow.FlowKt.flowOn(r13, r2)
            kotlinx.coroutines.CoroutineScope r2 = r12.applicationScope
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r13 = kotlinx.coroutines.flow.FlowKt.stateIn(r13, r2, r0)
            if (r13 != r1) goto L82
        L81:
            return r1
        L82:
            r0 = r4
        L83:
            kotlinx.coroutines.flow.StateFlow r13 = (kotlinx.coroutines.flow.StateFlow) r13
            kotlinx.coroutines.CoroutineScope r6 = r12.applicationScope
            kotlinx.coroutines.CoroutineDispatcher r8 = r12.bgDispatcher
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1 r10 = new com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1
            r10.<init>(r12, r5, r13)
            r11 = 5
            r7 = 0
            r9 = 0
            com.android.app.tracing.coroutines.CoroutineTracingKt.launchTraced$default(r6, r7, r8, r9, r10, r11)
            r0._autoAdded = r13
        L96:
            kotlinx.coroutines.flow.StateFlow r12 = r12._autoAdded
            if (r12 != 0) goto L9b
            return r5
        L9b:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.autoAdded(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object load(ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(null), continuationImpl);
    }

    public final Object markTileAdded(TileSpec tileSpec, Continuation continuation) {
        Object objEmit;
        return (!(tileSpec instanceof TileSpec.Invalid) && (objEmit = this.changeEvents.emit(new MarkTile(tileSpec), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objEmit : Unit.INSTANCE;
    }

    public final Object reconcileRestore(RestoreData restoreData, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new RestoreTiles(restoreData), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final Object unmarkTileAdded(TileSpec tileSpec, Continuation continuation) {
        Object objEmit;
        return (!(tileSpec instanceof TileSpec.Invalid) && (objEmit = this.changeEvents.emit(new UnmarkTile(tileSpec), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objEmit : Unit.INSTANCE;
    }
}
