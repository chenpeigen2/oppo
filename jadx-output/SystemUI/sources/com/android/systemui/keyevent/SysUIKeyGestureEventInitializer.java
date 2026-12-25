package com.android.systemui.keyevent;

import android.content.res.Resources;
import android.hardware.input.InputManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.R;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureKeyboardShortcutInteractor;
import com.android.systemui.shade.display.domain.interactor.ShadeExpansionTargetDisplayInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysUIKeyGestureEventInitializer implements CoreStartable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "KeyGestureEventInitializer";
    private final CommandQueue commandQueue;
    private final DesktopState desktopState;
    private final InputManager inputManager;
    private final LauncherProxyService launcherProxyService;
    private final Executor mainExecutor;
    private final Resources resources;
    private final ScreenCaptureKeyboardShortcutInteractor screenCaptureKeyboardShortcutInteractor;
    private final ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SysUIKeyGestureEventInitializer(Executor executor, Resources resources, InputManager inputManager, CommandQueue commandQueue, DesktopState desktopState, ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor, ScreenCaptureKeyboardShortcutInteractor screenCaptureKeyboardShortcutInteractor, LauncherProxyService launcherProxyService) {
        this.mainExecutor = executor;
        this.resources = resources;
        this.inputManager = inputManager;
        this.commandQueue = commandQueue;
        this.desktopState = desktopState;
        this.shadeExpansionTargetDisplayInteractor = shadeExpansionTargetDisplayInteractor;
        this.screenCaptureKeyboardShortcutInteractor = screenCaptureKeyboardShortcutInteractor;
        this.launcherProxyService = launcherProxyService;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(8);
        arrayList.add(79);
        arrayList.add(83);
        arrayList.add(86);
        arrayList.add(85);
        if (!arrayList.isEmpty()) {
            InputManager inputManager = this.inputManager;
            SysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1 sysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1 = new SysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1();
            sysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1.this$0 = this;
            VarHandle.storeStoreFence();
            inputManager.registerKeyGestureEventHandler(arrayList, sysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1);
        }
        this.resources.getBoolean(R.bool.config_enableHideNotificationsShadeOnAllAppsKey);
    }
}
