package com.android.systemui.statusbar.core;

import android.content.res.Resources;
import android.view.Display;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.log.MultiDisplayStatusBarLogger;
import com.android.systemui.statusbar.data.repository.LightBarControllerStore;
import com.android.systemui.statusbar.data.repository.PrivacyDotWindowControllerStore;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MultiDisplayStatusBarStarter implements CoreStartable {
    private final CoroutineScope applicationScope;
    private final DisplayRepository displayRepository;
    private final LightBarControllerStore lightBarControllerStore;
    private final MultiDisplayStatusBarLogger logger;
    private final MultiDisplayStatusBarOrchestratorStore multiDisplayStatusBarOrchestratorStore;
    private final PrivacyDotWindowControllerStore privacyDotWindowControllerStore;
    private final StatusBarInitializerStore statusBarInitializerStore;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.core.MultiDisplayStatusBarStarter$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.core.MultiDisplayStatusBarStarter$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C04491 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ MultiDisplayStatusBarStarter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04491(MultiDisplayStatusBarStarter multiDisplayStatusBarStarter, Continuation continuation) {
                super(3, continuation);
                this.this$0 = multiDisplayStatusBarStarter;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C04491 c04491 = new C04491(this.this$0, (Continuation) obj3);
                c04491.L$0 = (Set) obj;
                c04491.L$1 = (Set) obj2;
                return c04491.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Set<Integer> set = (Set) this.L$0;
                Set<Integer> set2 = (Set) this.L$1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.logger.logDisplaysWithSystemDecorationsChange(set, set2);
                return SetsKt___SetsKt.minus((Set) set2, (Iterable) set);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.core.MultiDisplayStatusBarStarter$start$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MultiDisplayStatusBarStarter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(MultiDisplayStatusBarStarter multiDisplayStatusBarStarter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = multiDisplayStatusBarStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object value = this.this$0.displayRepository.getDisplayIdsWithSystemDecorations().getValue();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.label = 1;
                    if (flowCollector.emit(value, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.core.MultiDisplayStatusBarStarter$start$1$3, reason: invalid class name */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ MultiDisplayStatusBarStarter this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                Display display;
                Set<Integer> set = (Set) obj;
                MultiDisplayStatusBarStarter multiDisplayStatusBarStarter = this.this$0;
                multiDisplayStatusBarStarter.logger.logNewDisplaysWithSystemDecorations(set);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : set) {
                    int iIntValue = ((Number) obj2).intValue();
                    if (iIntValue == 0 || (display = multiDisplayStatusBarStarter.displayRepository.getDisplay(iIntValue)) == null || display.getType() != 1) {
                        arrayList.add(obj2);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    MultiDisplayStatusBarStarter.access$createAndStartComponentsForDisplay(multiDisplayStatusBarStarter, ((Number) obj3).intValue());
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MultiDisplayStatusBarStarter.this.new AnonymousClass1(continuation);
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
                Flow flowOnStart = FlowKt.onStart(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(MultiDisplayStatusBarStarter.this.displayRepository.getDisplayIdsWithSystemDecorations(), new C04491(MultiDisplayStatusBarStarter.this, null)), new AnonymousClass2(MultiDisplayStatusBarStarter.this, null));
                MultiDisplayStatusBarStarter multiDisplayStatusBarStarter = MultiDisplayStatusBarStarter.this;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = multiDisplayStatusBarStarter;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowOnStart.collect(anonymousClass3, this) == coroutine_suspended) {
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

    public MultiDisplayStatusBarStarter(CoroutineScope coroutineScope, MultiDisplayStatusBarOrchestratorStore multiDisplayStatusBarOrchestratorStore, DisplayRepository displayRepository, StatusBarInitializerStore statusBarInitializerStore, PrivacyDotWindowControllerStore privacyDotWindowControllerStore, LightBarControllerStore lightBarControllerStore, MultiDisplayStatusBarLogger multiDisplayStatusBarLogger) {
        this.applicationScope = coroutineScope;
        this.multiDisplayStatusBarOrchestratorStore = multiDisplayStatusBarOrchestratorStore;
        this.displayRepository = displayRepository;
        this.statusBarInitializerStore = statusBarInitializerStore;
        this.privacyDotWindowControllerStore = privacyDotWindowControllerStore;
        this.lightBarControllerStore = lightBarControllerStore;
        this.logger = multiDisplayStatusBarLogger;
    }

    public static final void access$createAndStartComponentsForDisplay(MultiDisplayStatusBarStarter multiDisplayStatusBarStarter, int i) throws Resources.NotFoundException {
        multiDisplayStatusBarStarter.logger.logCreatingAndStartingComponents(i);
        StatusBarOrchestrator statusBarOrchestrator = (StatusBarOrchestrator) multiDisplayStatusBarStarter.multiDisplayStatusBarOrchestratorStore.forDisplay(i);
        if (statusBarOrchestrator != null) {
            statusBarOrchestrator.start();
        }
        StatusBarInitializer statusBarInitializer = (StatusBarInitializer) multiDisplayStatusBarStarter.statusBarInitializerStore.forDisplay(i);
        if (statusBarInitializer != null) {
            ((StatusBarInitializerImpl) statusBarInitializer).start();
        }
        multiDisplayStatusBarStarter.lightBarControllerStore.forDisplay(i);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
