package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import com.android.systemui.globalactions.domain.interactor.GlobalActionsInteractor;
import com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState;
import com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel;
import com.android.systemui.globalactions.ui.viewmodel.LockGlobalActionViewModel;
import com.android.systemui.globalactions.ui.viewmodel.LogoutGlobalActionViewModel;
import com.android.systemui.globalactions.ui.viewmodel.RestartGlobalActionViewModel;
import com.android.systemui.globalactions.ui.viewmodel.ShutdownGlobalActionViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PowerMenuViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final List<GlobalActionViewModel> actions;
    private final Logger logger;
    private final ReadOnlyProperty visibleActions$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        PowerMenuViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = PowerMenuViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Iterator it = PowerMenuViewModel.this.actions.iterator();
            while (it.hasNext()) {
                BuildersKt.launch$default(coroutineScope, null, null, new PowerMenuViewModel$onActivated$2$1$1((GlobalActionViewModel) it.next(), null), 3);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PowerMenuViewModel.class, "visibleActions", "getVisibleActions()Ljava/util/List;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public PowerMenuViewModel(LockGlobalActionViewModel.Factory factory, LogoutGlobalActionViewModel.Factory factory2, RestartGlobalActionViewModel.Factory factory3, ShutdownGlobalActionViewModel.Factory factory4, GlobalActionsInteractor globalActionsInteractor, LogBuffer logBuffer) {
        super(3, null, false);
        this.logger = new Logger(logBuffer, "PowerMenuViewModel");
        this.actions = CollectionsKt__CollectionsKt.listOf((Object[]) new GlobalActionViewModel[]{factory.create(), factory2.create(), factory3.create(), factory4.create()});
        Flow availableGlobalActions = globalActionsInteractor.getAvailableGlobalActions();
        PowerMenuViewModel$special$$inlined$map$1 powerMenuViewModel$special$$inlined$map$1 = new PowerMenuViewModel$special$$inlined$map$1();
        powerMenuViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = availableGlobalActions;
        powerMenuViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.visibleActions$delegate = hydratedStateOf(FlowKt.onEach(powerMenuViewModel$special$$inlined$map$1, new PowerMenuViewModel$visibleActions$3(this, null)), (Flow) CollectionsKt__CollectionsKt.emptyList()).provideDelegate(this, $$delegatedProperties[0]);
    }

    public final List<GlobalActionUiState.Visible> getVisibleActions() {
        return (List) this.visibleActions$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
