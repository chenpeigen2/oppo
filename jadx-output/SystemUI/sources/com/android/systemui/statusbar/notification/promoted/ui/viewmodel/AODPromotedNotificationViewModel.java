package com.android.systemui.statusbar.notification.promoted.ui.viewmodel;

import android.util.IndentingPrintWriter;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.AODPromotedNotificationInteractor;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.systemui.util.kotlin.ActivatableFlowDumper;
import com.android.systemui.util.kotlin.ActivatableFlowDumperImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AODPromotedNotificationViewModel extends HydratedActivatable implements ActivatableFlowDumper {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(AODPromotedNotificationViewModel.class, "content", "getContent()Lcom/android/systemui/statusbar/notification/promoted/shared/model/PromotedNotificationContentModel;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, AODPromotedNotificationViewModel.class, "audiblyAlertedIconVisible", "getAudiblyAlertedIconVisible()Z", 0), new PropertyReference1Impl(AODPromotedNotificationViewModel.class, "useLowFrequencyMode", "getUseLowFrequencyMode()Z", 0)};
    public static final Companion Companion = new Companion();
    public static final long RECENTLY_ALERTED_THRESHOLD;
    public final /* synthetic */ ActivatableFlowDumperImpl $$delegate_0;
    private final ReadOnlyProperty audiblyAlertedIconVisible$delegate;
    private final Flow audiblyAlertedIconVisibleFlow;
    private final Flow audiblyAlertedIconVisibleUntil;
    private final ReadOnlyProperty content$delegate;
    private final Flow contentFlow;
    private final ReadOnlyProperty useLowFrequencyMode$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AODPromotedNotificationViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.promoted.ui.viewmodel.AODPromotedNotificationViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.promoted.ui.viewmodel.AODPromotedNotificationViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AODPromotedNotificationViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AODPromotedNotificationViewModel aODPromotedNotificationViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = aODPromotedNotificationViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    AODPromotedNotificationViewModel aODPromotedNotificationViewModel = this.this$0;
                    this.label = 1;
                    if (aODPromotedNotificationViewModel.activateFlowDumper(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AODPromotedNotificationViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(AODPromotedNotificationViewModel.this, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        RECENTLY_ALERTED_THRESHOLD = DurationKt.toDuration(30, DurationUnit.SECONDS);
    }

    public AODPromotedNotificationViewModel(AODPromotedNotificationInteractor aODPromotedNotificationInteractor, SystemClock systemClock, DumpManager dumpManager) {
        super(3, null, false);
        this.$$delegate_0 = new ActivatableFlowDumperImpl(dumpManager, "AODPromotedNotificationViewModel");
        Flow content = aODPromotedNotificationInteractor.getContent();
        this.contentFlow = content;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(content, (Flow) null);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.content$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        Flow content2 = aODPromotedNotificationInteractor.getContent();
        AODPromotedNotificationViewModel$special$$inlined$map$1 aODPromotedNotificationViewModel$special$$inlined$map$1 = new AODPromotedNotificationViewModel$special$$inlined$map$1();
        aODPromotedNotificationViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = content2;
        VarHandle.storeStoreFence();
        Flow flowDumpWhileCollecting = dumpWhileCollecting(FlowKt.distinctUntilChanged(aODPromotedNotificationViewModel$special$$inlined$map$1), "audiblyAlertedIconVisibleUntil");
        this.audiblyAlertedIconVisibleUntil = flowDumpWhileCollecting;
        Flow flowDumpWhileCollecting2 = dumpWhileCollecting(FlowKt.distinctUntilChanged(LatestConflatedKt.transformLatestConflated(flowDumpWhileCollecting, new AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1(systemClock, null))), "audiblyAlertedIconVisible");
        this.audiblyAlertedIconVisibleFlow = flowDumpWhileCollecting2;
        Boolean bool = Boolean.FALSE;
        this.audiblyAlertedIconVisible$delegate = hydratedStateOf(flowDumpWhileCollecting2, (Flow) bool).provideDelegate(this, kPropertyArr[1]);
        this.useLowFrequencyMode$delegate = hydratedStateOf(aODPromotedNotificationInteractor.getUseLowFrequencyMode(), (Flow) bool).provideDelegate(this, kPropertyArr[2]);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper
    public Object activateFlowDumper(Continuation continuation) {
        return this.$$delegate_0.activateFlowDumper(continuation);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        this.$$delegate_0.dump(printWriter, strArr);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public void dumpFlows(IndentingPrintWriter indentingPrintWriter) {
        this.$$delegate_0.dumpFlows(indentingPrintWriter);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends SharedFlow> F dumpReplayCache(F f, String str) {
        return (F) this.$$delegate_0.dumpReplayCache(f, str);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends StateFlow> F dumpValue(F f, String str) {
        return (F) this.$$delegate_0.dumpValue(f, str);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public <T> Flow dumpWhileCollecting(Flow flow, String str) {
        return this.$$delegate_0.dumpWhileCollecting(flow, str);
    }

    public final boolean getAudiblyAlertedIconVisible() {
        return ((Boolean) this.audiblyAlertedIconVisible$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final PromotedNotificationContentModel getContent() {
        return (PromotedNotificationContentModel) this.content$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean getUseLowFrequencyMode() {
        return ((Boolean) this.useLowFrequencyMode$delegate.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
