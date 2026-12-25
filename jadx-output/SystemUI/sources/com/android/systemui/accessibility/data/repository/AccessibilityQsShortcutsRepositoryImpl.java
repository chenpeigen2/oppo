package com.android.systemui.accessibility.data.repository;

import android.content.ComponentName;
import android.content.Context;
import android.util.SparseArray;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccessibilityQsShortcutsRepositoryImpl implements AccessibilityQsShortcutsRepository {
    public static final String LOG_TAG = "AccessibilityQsShortcutsRepository";
    private final StateFlow a11yUserInitializationCompleteState;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final AccessibilityManager manager;
    private final MutableStateFlow pendingExecution = StateFlowKt.MutableStateFlow(null);
    private final SparseArray<UserA11yQsShortcutsRepository> userA11yQsShortcutsRepositories;
    private final UserA11yQsShortcutsRepository.Factory userA11yQsShortcutsRepositoryFactory;
    public static final Companion Companion = new Companion();
    private static final Map<String, ComponentName> TILE_SPEC_TO_COMPONENT_MAPPING = MapsKt__MapsKt.mapOf(TuplesKt.to("color_correction", AccessibilityShortcutController.DALTONIZER_TILE_COMPONENT_NAME), TuplesKt.to("inversion", AccessibilityShortcutController.COLOR_INVERSION_TILE_COMPONENT_NAME), TuplesKt.to("onehanded", AccessibilityShortcutController.ONE_HANDED_TILE_COMPONENT_NAME), TuplesKt.to("reduce_brightness", AccessibilityShortcutController.REDUCE_BRIGHT_COLORS_TILE_SERVICE_COMPONENT_NAME), TuplesKt.to("font_scaling", AccessibilityShortcutController.FONT_SIZE_TILE_COMPONENT_NAME), TuplesKt.to("hearing_devices", AccessibilityShortcutController.ACCESSIBILITY_HEARING_AIDS_TILE_COMPONENT_NAME));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$1$1, reason: invalid class name and collision with other inner class name */
        final class C00711 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ AccessibilityQsShortcutsRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00711(AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = accessibilityQsShortcutsRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00711 c00711 = new C00711(this.this$0, continuation);
                c00711.L$0 = obj;
                return c00711;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00711) create((Integer) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Integer num = (Integer) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.this$0.pendingExecution.getValue();
                    if (pair == null) {
                        return Unit.INSTANCE;
                    }
                    Context context = (Context) pair.component1();
                    List<? extends TileSpec> list = (List) pair.component2();
                    int userId = context.getUserId();
                    if (num != null && userId == num.intValue()) {
                        AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(num);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(context);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                        this.label = 1;
                        if (accessibilityQsShortcutsRepositoryImpl.notifyAccessibilityManagerTilesChanged(context, list, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AccessibilityQsShortcutsRepositoryImpl.this.new AnonymousClass1(continuation);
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
                StateFlow stateFlow = AccessibilityQsShortcutsRepositoryImpl.this.a11yUserInitializationCompleteState;
                C00711 c00711 = new C00711(AccessibilityQsShortcutsRepositoryImpl.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(stateFlow, c00711, this) == coroutine_suspended) {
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
    public final class Companion {
        public final Map<String, ComponentName> getTILE_SPEC_TO_COMPONENT_MAPPING() {
            return AccessibilityQsShortcutsRepositoryImpl.TILE_SPEC_TO_COMPONENT_MAPPING;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$notifyAccessibilityManagerTilesChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C11781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C11781(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccessibilityQsShortcutsRepositoryImpl.this.notifyAccessibilityManagerTilesChanged(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$notifyAccessibilityManagerTilesChanged$3, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<ComponentName> $newTiles;
        final /* synthetic */ Context $userContext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Context context, List list, Continuation continuation) {
            super(2, continuation);
            this.$userContext = context;
            this.$newTiles = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AccessibilityQsShortcutsRepositoryImpl.this.new AnonymousClass3(this.$userContext, this.$newTiles, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AccessibilityQsShortcutsRepositoryImpl.this.manager.notifyQuickSettingsTilesChanged(this.$userContext.getUserId(), this.$newTiles);
            return Unit.INSTANCE;
        }
    }

    public AccessibilityQsShortcutsRepositoryImpl(AccessibilityManager accessibilityManager, UserA11yQsShortcutsRepository.Factory factory, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.manager = accessibilityManager;
        this.userA11yQsShortcutsRepositoryFactory = factory;
        this.backgroundDispatcher = coroutineDispatcher;
        this.applicationScope = coroutineScope;
        this.a11yUserInitializationCompleteState = FlowKt.stateIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 1), null);
        BuildersKt.launch$default(coroutineScope, coroutineDispatcher, null, new AnonymousClass1(null), 2);
        this.userA11yQsShortcutsRepositories = new SparseArray<>();
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepository
    public SharedFlow a11yQsShortcutTargets(int i) {
        SharedFlow targets;
        synchronized (this.userA11yQsShortcutsRepositories) {
            try {
                if (!this.userA11yQsShortcutsRepositories.contains(i)) {
                    this.userA11yQsShortcutsRepositories.put(i, this.userA11yQsShortcutsRepositoryFactory.create(i));
                }
                targets = this.userA11yQsShortcutsRepositories.get(i).getTargets();
            } catch (Throwable th) {
                throw th;
            }
        }
        return targets;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
    
        if (r10.emit(r13, r0) == r1) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0163, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r4, r5, r0) != r1) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepository
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object notifyAccessibilityManagerTilesChanged(android.content.Context r11, java.util.List<? extends com.android.systemui.qs.pipeline.shared.TileSpec> r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl.notifyAccessibilityManagerTilesChanged(android.content.Context, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
