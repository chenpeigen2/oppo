package com.android.systemui.controls.start;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.UserManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.domain.interactor.PackageChangeInteractor;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.panels.AuthorizedPanelsRepository;
import com.android.systemui.controls.panels.SelectedComponentRepository;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ControlsStartable implements CoreStartable {
    private final AuthorizedPanelsRepository authorizedPanelsRepository;
    private final CoroutineDispatcher bgDispatcher;
    private final BroadcastDispatcher broadcastDispatcher;
    private final ControlsComponent controlsComponent;
    private final Executor executor;
    private final PackageChangeInteractor packageChangeInteractor;
    private Job packageJob;
    private final CoroutineScope scope;
    private final SelectedComponentRepository selectedComponentRepository;
    private final UserManager userManager;
    private final UserTracker userTracker;
    private final ControlsStartable$userTrackerCallback$1 userTrackerCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.start.ControlsStartable$onBootCompleted$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ ControlsStartable $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            ControlsStartable.access$startForUser(this.$tmp0);
        }
    }

    public ControlsStartable(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Executor executor, ControlsComponent controlsComponent, UserTracker userTracker, AuthorizedPanelsRepository authorizedPanelsRepository, SelectedComponentRepository selectedComponentRepository, PackageChangeInteractor packageChangeInteractor, UserManager userManager, BroadcastDispatcher broadcastDispatcher) {
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.executor = executor;
        this.controlsComponent = controlsComponent;
        this.userTracker = userTracker;
        this.authorizedPanelsRepository = authorizedPanelsRepository;
        this.selectedComponentRepository = selectedComponentRepository;
        this.packageChangeInteractor = packageChangeInteractor;
        this.userManager = userManager;
        this.broadcastDispatcher = broadcastDispatcher;
        ControlsStartable$userTrackerCallback$1 controlsStartable$userTrackerCallback$1 = new ControlsStartable$userTrackerCallback$1();
        controlsStartable$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = controlsStartable$userTrackerCallback$1;
    }

    public static final void access$startForUser(final ControlsStartable controlsStartable) {
        ControlsServiceInfo controlsServiceInfo;
        Object obj;
        ((ControlsListingControllerImpl) controlsStartable.getControlsListingController()).forceReload();
        if (((SelectedComponentRepositoryImpl) controlsStartable.selectedComponentRepository).shouldAddDefaultComponent() && Intrinsics.areEqual(controlsStartable.getControlsController().getPreferredSelection(), SelectedItem.Companion.getEMPTY_SELECTION())) {
            List<ControlsServiceInfo> currentServices = controlsStartable.getControlsListingController().getCurrentServices();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : currentServices) {
                if (((ControlsServiceInfo) obj2).getPanelActivity() != null) {
                    arrayList.add(obj2);
                }
            }
            Iterator<T> it = controlsStartable.authorizedPanelsRepository.getPreferredPackages().iterator();
            while (true) {
                if (!it.hasNext()) {
                    controlsServiceInfo = null;
                    break;
                }
                String str = (String) it.next();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                    if (Intrinsics.areEqual(((ControlsServiceInfo) obj).componentName.getPackageName(), str)) {
                        break;
                    }
                }
                controlsServiceInfo = (ControlsServiceInfo) obj;
                if (controlsServiceInfo != null) {
                    break;
                }
            }
            if (controlsServiceInfo != null) {
                controlsStartable.getControlsController().setPreferredSelection(new SelectedItem.PanelItem(controlsServiceInfo.loadLabel(), controlsServiceInfo.componentName));
            }
        }
        if (controlsStartable.userManager.isUserUnlocked(controlsStartable.userTracker.getUserId())) {
            controlsStartable.bindToPanelInternal();
        } else {
            BroadcastDispatcher.registerReceiver$default(controlsStartable.broadcastDispatcher, new BroadcastReceiver() { // from class: com.android.systemui.controls.start.ControlsStartable$bindToPanel$1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    if (this.this$0.userManager.isUserUnlocked(this.this$0.userTracker.getUserId())) {
                        this.this$0.bindToPanelInternal();
                        this.this$0.broadcastDispatcher.unregisterReceiver(this);
                    }
                }
            }, new IntentFilter("android.intent.action.USER_UNLOCKED"), controlsStartable.executor, controlsStartable.userTracker.getUserHandle(), 0, 48);
        }
        Job job = controlsStartable.packageJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        Flow flowPackageChanged = controlsStartable.packageChangeInteractor.packageChanged(controlsStartable.userTracker.getUserHandle(), null);
        ControlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1 controlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1 = new ControlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1();
        controlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1.$this_unsafeTransform$inlined = flowPackageChanged;
        VarHandle.storeStoreFence();
        ControlsStartable$monitorPackageUninstall$$inlined$filter$1 controlsStartable$monitorPackageUninstall$$inlined$filter$1 = new ControlsStartable$monitorPackageUninstall$$inlined$filter$1();
        controlsStartable$monitorPackageUninstall$$inlined$filter$1.$this_unsafeTransform$inlined = controlsStartable$monitorPackageUninstall$$inlined$filterIsInstance$1;
        controlsStartable$monitorPackageUninstall$$inlined$filter$1.this$0 = controlsStartable;
        VarHandle.storeStoreFence();
        controlsStartable.packageJob = FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(controlsStartable$monitorPackageUninstall$$inlined$filter$1, new ControlsStartable$monitorPackageUninstall$2(controlsStartable, null)), controlsStartable.bgDispatcher), controlsStartable.scope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ControlsController getControlsController() {
        return this.controlsComponent.getControlsController().get();
    }

    private final ControlsListingController getControlsListingController() {
        return this.controlsComponent.getControlsListingController().get();
    }

    public final void bindToPanelInternal() {
        Object obj;
        SelectedItem preferredSelection = getControlsController().getPreferredSelection();
        List<ControlsServiceInfo> currentServices = getControlsListingController().getCurrentServices();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : currentServices) {
            if (((ControlsServiceInfo) obj2).getPanelActivity() != null) {
                arrayList.add(obj2);
            }
        }
        if (preferredSelection instanceof SelectedItem.PanelItem) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (Intrinsics.areEqual(((ControlsServiceInfo) obj).componentName, ((SelectedItem.PanelItem) preferredSelection).getComponentName())) {
                    break;
                }
            }
            if (obj != null) {
                getControlsController().bindComponentForPanel(((SelectedItem.PanelItem) preferredSelection).getComponentName());
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        if (this.controlsComponent.featureEnabled) {
            Executor executor = this.executor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$tmp0 = this;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
            this.userTracker.addCallback(this.userTrackerCallback, this.executor);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
