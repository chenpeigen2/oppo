package com.android.systemui.statusbar.core;

import android.content.Context;
import android.os.RemoteException;
import android.view.Display;
import android.view.WindowInsets;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.RegisterStatusBarResult;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.CoreStartable;
import com.android.systemui.InitController;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommandQueueInitializer implements CoreStartable {
    private final IStatusBarService barService;
    private final CommandQueue commandQueue;
    private final Lazy commandQueueCallbacksLazy;
    private final Context context;
    private final PerDisplayRepository displaySubcomponentRepo;
    private final InitController initController;
    private final NavigationBarController navigationBarController;

    public CommandQueueInitializer(Context context, CommandQueue commandQueue, Lazy lazy, PerDisplayRepository perDisplayRepository, InitController initController, IStatusBarService iStatusBarService, NavigationBarController navigationBarController) {
        this.context = context;
        this.commandQueue = commandQueue;
        this.commandQueueCallbacksLazy = lazy;
        this.displaySubcomponentRepo = perDisplayRepository;
        this.initController = initController;
        this.barService = iStatusBarService;
        this.navigationBarController = navigationBarController;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() throws NumberFormatException {
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent;
        StatusBarModePerDisplayRepository statusBarModeRepo;
        try {
            Map mapRegisterStatusBarForAllDisplays = this.barService.registerStatusBarForAllDisplays(this.commandQueue);
            mapRegisterStatusBarForAllDisplays.getClass();
            RegisterStatusBarResult registerStatusBarResult = (RegisterStatusBarResult) mapRegisterStatusBarForAllDisplays.get("0");
            if (registerStatusBarResult != null) {
                NavigationBarControllerImpl navigationBarControllerImpl = (NavigationBarControllerImpl) this.navigationBarController;
                DisplayTracker displayTracker = navigationBarControllerImpl.mDisplayTracker;
                boolean zInitializeTaskbarIfNecessary = navigationBarControllerImpl.initializeTaskbarIfNecessary();
                for (Display display : displayTracker.getAllDisplays()) {
                    if (!zInitializeTaskbarIfNecessary || display.getDisplayId() != displayTracker.getDefaultDisplayId()) {
                        navigationBarControllerImpl.createNavigationBar(display, null, registerStatusBarResult);
                    }
                }
                int size = registerStatusBarResult.mIcons.size();
                for (int i = 0; i < size; i++) {
                    this.commandQueue.setIcon((String) registerStatusBarResult.mIcons.keyAt(i), (StatusBarIcon) registerStatusBarResult.mIcons.valueAt(i));
                }
            }
            for (Map.Entry entry : mapRegisterStatusBarForAllDisplays.entrySet()) {
                String str = (String) entry.getKey();
                RegisterStatusBarResult registerStatusBarResult2 = (RegisterStatusBarResult) entry.getValue();
                int i2 = Integer.parseInt(str);
                if ((registerStatusBarResult2.mTransientBarTypes & WindowInsets.Type.statusBars()) != 0 && (systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.displaySubcomponentRepo.get(i2)) != null && (statusBarModeRepo = systemUIDisplaySubcomponent.getStatusBarModeRepo()) != null) {
                    ((StatusBarModePerDisplayRepositoryImpl) statusBarModeRepo).showTransient$1();
                }
                CommandQueue.Callbacks callbacks = (CommandQueue.Callbacks) this.commandQueueCallbacksLazy.get();
                callbacks.onSystemBarAttributesChanged(i2, registerStatusBarResult2.mAppearance, registerStatusBarResult2.mAppearanceRegions, registerStatusBarResult2.mNavbarColorManagedByIme, registerStatusBarResult2.mBehavior, registerStatusBarResult2.mRequestedVisibleTypes, registerStatusBarResult2.mPackageName, registerStatusBarResult2.mLetterboxDetails);
                callbacks.setImeWindowStatus(i2, registerStatusBarResult2.mImeWindowVis, registerStatusBarResult2.mImeBackDisposition, registerStatusBarResult2.mShowImeSwitcherButton);
                int i3 = registerStatusBarResult2.mDisabledFlags1;
                int i4 = registerStatusBarResult2.mDisabledFlags2;
                InitController initController = this.initController;
                CommandQueueInitializer$initializeStatusBarForDisplay$1 commandQueueInitializer$initializeStatusBarForDisplay$1 = new CommandQueueInitializer$initializeStatusBarForDisplay$1();
                commandQueueInitializer$initializeStatusBarForDisplay$1.this$0 = this;
                commandQueueInitializer$initializeStatusBarForDisplay$1.$displayId = i2;
                commandQueueInitializer$initializeStatusBarForDisplay$1.$disabledFlags1 = i3;
                commandQueueInitializer$initializeStatusBarForDisplay$1.$disabledFlags2 = i4;
                VarHandle.storeStoreFence();
                initController.addPostInitTask(commandQueueInitializer$initializeStatusBarForDisplay$1);
            }
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }
}
