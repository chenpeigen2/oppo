package com.android.systemui.dreams.data.repository;

import android.app.DreamManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.dreams.shared.model.DreamPlaylistModel;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.utils.UserScopedService;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.SharingStartedKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamRepositoryImpl implements DreamRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "DreamRepository";
    private final MutableStateFlow _dreamSwitcherDialogShowing;
    private final CoroutineDispatcher bgDispatcher;
    private final CoroutineScope bgScope;
    private final Context context;
    private final Flow dreamManager;
    private final Flow dreamState;
    private final StateFlow dreamSwitcherDialogShowing;
    private final TableLogBuffer tableLogBuffer;
    private final UserContextProvider userContextProvider;
    private final Flow userHandle;
    private final UserScopedService userScopedDreamManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.data.repository.DreamRepositoryImpl$setActiveDream$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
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
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DreamRepositoryImpl.this.setActiveDream(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.data.repository.DreamRepositoryImpl$setActiveDream$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ComponentName $componentName;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserHandle userHandle, ComponentName componentName, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
            this.$componentName = componentName;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DreamRepositoryImpl.this.new AnonymousClass2(this.$user, this.$componentName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            DreamRepositoryImpl dreamRepositoryImpl = DreamRepositoryImpl.this;
            UserHandle userHandle = this.$user;
            try {
                return Boxing.boxBoolean(((DreamManager) dreamRepositoryImpl.userScopedDreamManager.forUser(userHandle)).setActiveDreamComponent(this.$componentName));
            } catch (Exception e) {
                if (!(e instanceof RemoteException) && !(e.getCause() instanceof RemoteException)) {
                    throw e;
                }
                Log.e(DreamRepositoryImpl.TAG, "Failed to set active dream", e);
                return boolBoxBoolean;
            }
        }
    }

    public DreamRepositoryImpl(CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, TableLogBuffer tableLogBuffer, UserScopedService userScopedService, UserContextProvider userContextProvider, UserRepository userRepository, Context context) {
        this.bgDispatcher = coroutineDispatcher;
        this.bgScope = coroutineScope;
        this.tableLogBuffer = tableLogBuffer;
        this.userScopedDreamManager = userScopedService;
        this.userContextProvider = userContextProvider;
        this.context = context;
        StateFlow selectedUser = userRepository.getSelectedUser();
        DreamRepositoryImpl$special$$inlined$map$1 dreamRepositoryImpl$special$$inlined$map$1 = new DreamRepositoryImpl$special$$inlined$map$1();
        dreamRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = selectedUser;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(dreamRepositoryImpl$special$$inlined$map$1);
        this.userHandle = flowDistinctUntilChanged;
        DreamRepositoryImpl$special$$inlined$map$2 dreamRepositoryImpl$special$$inlined$map$2 = new DreamRepositoryImpl$special$$inlined$map$2(0);
        dreamRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        dreamRepositoryImpl$special$$inlined$map$2.receiver$inlined = userScopedService;
        VarHandle.storeStoreFence();
        this.dreamManager = dreamRepositoryImpl$special$$inlined$map$2;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._dreamSwitcherDialogShowing = MutableStateFlow;
        this.dreamSwitcherDialogShowing = FlowKt.asStateFlow(MutableStateFlow);
        Flow flowTransformLatest = FlowKt.transformLatest(dreamRepositoryImpl$special$$inlined$map$2, new DreamRepositoryImpl$special$$inlined$flatMapLatest$1(this, null));
        DreamRepositoryImpl$special$$inlined$map$2 dreamRepositoryImpl$special$$inlined$map$22 = new DreamRepositoryImpl$special$$inlined$map$2(1);
        dreamRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = flowTransformLatest;
        dreamRepositoryImpl$special$$inlined$map$22.receiver$inlined = this;
        VarHandle.storeStoreFence();
        DreamPlaylistModel.Companion companion = DreamPlaylistModel.Companion;
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(dreamRepositoryImpl$special$$inlined$map$22, tableLogBuffer, "dreamState", companion.getEMPTY());
        SharingStarted.Companion companion2 = SharingStarted.Companion;
        Duration.Companion companion3 = Duration.Companion;
        this.dreamState = FlowExtKt.stateInTraced(flowLogDiffsForTable, "DreamRepository#dreamState", coroutineScope, SharingStartedKt.m11156WhileSubscribed5qebJ5I(companion2, DurationKt.toDuration(5, DurationUnit.SECONDS), Duration.Companion.m11109getINFINITEUwyO8pc()), companion.getEMPTY());
    }

    @Override // com.android.systemui.dreams.data.repository.DreamRepository
    public Flow getDreamState() {
        return this.dreamState;
    }

    @Override // com.android.systemui.dreams.data.repository.DreamRepository
    public StateFlow getDreamSwitcherDialogShowing() {
        return this.dreamSwitcherDialogShowing;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.dreams.data.repository.DreamRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object setActiveDream(android.content.ComponentName r6, android.os.UserHandle r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.dreams.data.repository.DreamRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.dreams.data.repository.DreamRepositoryImpl$setActiveDream$1 r0 = (com.android.systemui.dreams.data.repository.DreamRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.dreams.data.repository.DreamRepositoryImpl$setActiveDream$1 r0 = new com.android.systemui.dreams.data.repository.DreamRepositoryImpl$setActiveDream$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 != r4) goto L46
            java.lang.Object r5 = r0.L$6
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$5
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$4
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$3
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$1
            android.os.UserHandle r5 = (android.os.UserHandle) r5
            java.lang.Object r5 = r0.L$0
            android.content.ComponentName r5 = (android.content.ComponentName) r5
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L46:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L4c:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = r5.bgDispatcher
            com.android.systemui.dreams.data.repository.DreamRepositoryImpl$setActiveDream$2 r2 = new com.android.systemui.dreams.data.repository.DreamRepositoryImpl$setActiveDream$2
            r2.<init>(r7, r6, r3)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r5
            java.lang.String r5 = "DreamRepository#setActiveDream"
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$2 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$3 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$4 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$5 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$6 = r5
            r5 = 0
            r0.I$0 = r5
            r0.I$1 = r5
            r0.I$2 = r5
            r0.I$3 = r5
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r5 != r1) goto L94
            return r1
        L94:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dreams.data.repository.DreamRepositoryImpl.setActiveDream(android.content.ComponentName, android.os.UserHandle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.dreams.data.repository.DreamRepository
    public void setSwitcherDialogShowing(boolean z) {
        Object value;
        MutableStateFlow mutableStateFlow = this._dreamSwitcherDialogShowing;
        do {
            value = mutableStateFlow.getValue();
            ((Boolean) value).getClass();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, Boolean.valueOf(z)));
    }
}
