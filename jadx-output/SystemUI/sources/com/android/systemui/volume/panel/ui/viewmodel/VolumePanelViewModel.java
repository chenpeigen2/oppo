package com.android.systemui.volume.panel.ui.viewmodel;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.UserHandle;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import com.android.systemui.volume.VolumePanelDialogReceiver;
import com.android.systemui.volume.domain.startable.AudioModeLoggerStartable;
import com.android.systemui.volume.panel.dagger.VolumePanelComponent;
import com.android.systemui.volume.panel.dagger.factory.VolumePanelComponentFactory;
import com.android.systemui.volume.panel.domain.interactor.ComponentsInteractor;
import com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor;
import com.android.systemui.volume.panel.shared.VolumePanelLogger;
import com.android.systemui.volume.panel.ui.composable.ComponentsFactory;
import com.android.systemui.volume.panel.ui.layout.ComponentsLayout;
import com.android.systemui.volume.panel.ui.layout.ComponentsLayoutKt;
import com.android.systemui.volume.panel.ui.layout.ComponentsLayoutManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelViewModel implements Dumpable {
    private final StateFlow componentsLayout;
    private final DumpManager dumpManager;
    private final VolumePanelLogger logger;
    private final VolumePanelComponent volumePanelComponent;
    private final VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor;
    private final StateFlow volumePanelState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumePanelViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            VolumePanelViewModel.this.dismissPanel$1();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Factory {
        private final BroadcastDispatcher broadcastDispatcher;
        private final ConfigurationController configurationController;
        private final Context context;
        private final VolumePanelComponentFactory daggerComponentFactory;
        private final DumpManager dumpManager;
        private final VolumePanelLogger logger;
        private final VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor;

        public Factory(Context context, VolumePanelComponentFactory volumePanelComponentFactory, ConfigurationController configurationController, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, VolumePanelLogger volumePanelLogger, VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor) {
            this.context = context;
            this.daggerComponentFactory = volumePanelComponentFactory;
            this.configurationController = configurationController;
            this.broadcastDispatcher = broadcastDispatcher;
            this.dumpManager = dumpManager;
            this.logger = volumePanelLogger;
            this.volumePanelGlobalStateInteractor = volumePanelGlobalStateInteractor;
        }

        public final VolumePanelViewModel create(CoroutineScope coroutineScope) {
            return new VolumePanelViewModel(this.context.getResources(), coroutineScope, this.daggerComponentFactory, this.configurationController, this.broadcastDispatcher, this.dumpManager, this.logger, this.volumePanelGlobalStateInteractor);
        }
    }

    public VolumePanelViewModel(Resources resources, CoroutineScope coroutineScope, VolumePanelComponentFactory volumePanelComponentFactory, ConfigurationController configurationController, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, VolumePanelLogger volumePanelLogger, VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor) {
        this.dumpManager = dumpManager;
        this.logger = volumePanelLogger;
        this.volumePanelGlobalStateInteractor = volumePanelGlobalStateInteractor;
        VolumePanelComponent volumePanelComponentCreate = volumePanelComponentFactory.create(this, coroutineScope);
        this.volumePanelComponent = volumePanelComponentCreate;
        Flow flowOnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new VolumePanelViewModel$volumePanelState$1(resources, null));
        VolumePanelViewModel$special$$inlined$map$1 volumePanelViewModel$special$$inlined$map$1 = new VolumePanelViewModel$special$$inlined$map$1();
        volumePanelViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        volumePanelViewModel$special$$inlined$map$1.$resources$inlined = resources;
        volumePanelViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        CoroutineScope scope = getScope();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(volumePanelViewModel$special$$inlined$map$1, scope, companion.getEagerly(), new VolumePanelState(resources.getConfiguration().orientation, resources.getBoolean(R.bool.volume_panel_is_large_screen)));
        this.volumePanelState = stateFlowStateIn;
        this.componentsLayout = FlowKt.stateIn(FlowKt.combine(getComponentsInteractor().getComponents(), stateFlowStateIn, new VolumePanelViewModel$componentsLayout$1(this, null)), getScope(), companion.getEagerly(), null);
        BuildersKt.launch(getScope(), EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new VolumePanelViewModel$special$$inlined$launchAndDispose$default$1(this, null));
        Iterator<T> it = volumePanelComponentCreate.volumePanelStartables().iterator();
        while (it.hasNext()) {
            ((AudioModeLoggerStartable) it.next()).start();
        }
        FlowKt.launchIn(FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter(VolumePanelDialogReceiver.DISMISS_ACTION), (UserHandle) null, 0, (String) null, 14), new AnonymousClass3(null)), getScope());
    }

    private final ComponentsInteractor getComponentsInteractor() {
        return this.volumePanelComponent.componentsInteractor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComponentsLayoutManager getComponentsLayoutManager() {
        return this.volumePanelComponent.componentsLayoutManager();
    }

    private final CoroutineScope getScope() {
        return this.volumePanelComponent.coroutineScope();
    }

    public final void dismissPanel$1() {
        this.volumePanelGlobalStateInteractor.setVisible(false);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("volumePanelState=", this.volumePanelState.getValue(), printWriter);
        ComponentsLayout componentsLayout = (ComponentsLayout) this.componentsLayout.getValue();
        ActionReceiver$$ExternalSyntheticOutline1.m("componentsLayout=", componentsLayout != null ? ComponentsLayoutKt.toLogString(componentsLayout) : null, printWriter);
    }

    public final ComponentsFactory getComponentsFactory() {
        return this.volumePanelComponent.componentsFactory();
    }

    public final StateFlow getComponentsLayout() {
        return this.componentsLayout;
    }

    public final StateFlow getVolumePanelState() {
        return this.volumePanelState;
    }
}
