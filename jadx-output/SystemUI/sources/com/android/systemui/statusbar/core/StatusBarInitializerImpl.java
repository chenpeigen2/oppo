package com.android.systemui.statusbar.core;

import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.R;
import com.android.systemui.log.MultiDisplayStatusBarLogger;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarInitializerImpl implements StatusBarInitializer {
    private HomeStatusBarComponent component;
    private final HomeStatusBarComponent.Factory componentFactory;
    public final int displayId;
    public boolean initialized;
    private final Set<StatusBarInitializer.StatusBarViewLifecycleListener> lifecycleListeners;
    private final MultiDisplayStatusBarLogger logger;
    private final StatusBarModePerDisplayRepository statusBarModePerDisplayRepository;
    private final StatusBarRootFactory statusBarRootFactory;
    private StatusBarInitializer.OnStatusBarViewUpdatedListener statusBarViewUpdatedListener;
    private final StatusBarWindowController statusBarWindowController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends StatusBarInitializer.Factory {
        @Override // com.android.systemui.statusbar.core.StatusBarInitializer.Factory
        /* synthetic */ StatusBarInitializer create(int i, StatusBarWindowController statusBarWindowController, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, StatusBarRootFactory statusBarRootFactory, HomeStatusBarComponent.Factory factory);

        @Override // com.android.systemui.statusbar.core.StatusBarInitializer.Factory
        StatusBarInitializerImpl create(int i, StatusBarWindowController statusBarWindowController, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, StatusBarRootFactory statusBarRootFactory, HomeStatusBarComponent.Factory factory);
    }

    public static Unit $r8$lambda$M0juRZImFOo_ig0j_iUWhyyW628(StatusBarInitializerImpl statusBarInitializerImpl, ViewGroup viewGroup) {
        HomeStatusBarComponent homeStatusBarComponentCreate = statusBarInitializerImpl.componentFactory.create((PhoneStatusBarView) viewGroup.findViewById(R.id.status_bar), statusBarInitializerImpl.statusBarWindowController);
        homeStatusBarComponentCreate.init();
        StatusBarInitializer.OnStatusBarViewUpdatedListener statusBarViewUpdatedListener = statusBarInitializerImpl.getStatusBarViewUpdatedListener();
        if (statusBarViewUpdatedListener != null) {
            ((StatusBarOrchestrator$setUpAutoHide$1) statusBarViewUpdatedListener).onStatusBarViewUpdated(homeStatusBarComponentCreate.getPhoneStatusBarViewController(), homeStatusBarComponentCreate.getPhoneStatusBarTransitions());
        }
        statusBarInitializerImpl.statusBarModePerDisplayRepository.onStatusBarViewInitialized(homeStatusBarComponentCreate);
        Iterator<T> it = statusBarInitializerImpl.lifecycleListeners.iterator();
        while (it.hasNext()) {
            ((StatusBarInitializer.StatusBarViewLifecycleListener) it.next()).onStatusBarViewInitialized(homeStatusBarComponentCreate);
        }
        statusBarInitializerImpl.component = homeStatusBarComponentCreate;
        return Unit.INSTANCE;
    }

    public StatusBarInitializerImpl(int i, StatusBarWindowController statusBarWindowController, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, StatusBarRootFactory statusBarRootFactory, HomeStatusBarComponent.Factory factory, Set<StatusBarInitializer.StatusBarViewLifecycleListener> set, MultiDisplayStatusBarLogger multiDisplayStatusBarLogger) {
        this.displayId = i;
        this.statusBarWindowController = statusBarWindowController;
        this.statusBarModePerDisplayRepository = statusBarModePerDisplayRepository;
        this.statusBarRootFactory = statusBarRootFactory;
        this.componentFactory = factory;
        this.lifecycleListeners = set;
        this.logger = multiDisplayStatusBarLogger;
    }

    public final boolean getInitialized() {
        return this.initialized;
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer
    public StatusBarInitializer.OnStatusBarViewUpdatedListener getStatusBarViewUpdatedListener() {
        return this.statusBarViewUpdatedListener;
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer
    public void setStatusBarViewUpdatedListener(StatusBarInitializer.OnStatusBarViewUpdatedListener onStatusBarViewUpdatedListener) {
        this.statusBarViewUpdatedListener = onStatusBarViewUpdatedListener;
        HomeStatusBarComponent homeStatusBarComponent = this.component;
        if (homeStatusBarComponent == null || onStatusBarViewUpdatedListener == null) {
            return;
        }
        ((StatusBarOrchestrator$setUpAutoHide$1) onStatusBarViewUpdatedListener).onStatusBarViewUpdated(homeStatusBarComponent.getPhoneStatusBarViewController(), homeStatusBarComponent.getPhoneStatusBarTransitions());
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.initialized = true;
        MultiDisplayStatusBarLogger multiDisplayStatusBarLogger = this.logger;
        int i = this.displayId;
        multiDisplayStatusBarLogger.logCreatingStatusBarRootView(i);
        StatusBarRootFactory statusBarRootFactory = this.statusBarRootFactory;
        ViewGroup viewGroup = (ViewGroup) ((StatusBarWindowControllerImpl) this.statusBarWindowController).getBackgroundView();
        StatusBarInitializerImpl$$ExternalSyntheticLambda0 statusBarInitializerImpl$$ExternalSyntheticLambda0 = new StatusBarInitializerImpl$$ExternalSyntheticLambda0();
        statusBarInitializerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComposeView composeViewCreate = statusBarRootFactory.create(viewGroup, statusBarInitializerImpl$$ExternalSyntheticLambda0);
        this.logger.logCreatedStatusBarRootView(i);
        ((ViewGroup) ((StatusBarWindowControllerImpl) this.statusBarWindowController).getBackgroundView()).addView(composeViewCreate);
        this.logger.logStatusBarRootViewAddedToWindow(i);
    }

    public final void stop() {
        HomeStatusBarComponent homeStatusBarComponent = this.component;
        if (homeStatusBarComponent == null) {
            return;
        }
        Iterator<T> it = this.lifecycleListeners.iterator();
        while (it.hasNext()) {
            ((StatusBarInitializer.StatusBarViewLifecycleListener) it.next()).onStatusBarViewDestroyed(homeStatusBarComponent);
        }
    }
}
