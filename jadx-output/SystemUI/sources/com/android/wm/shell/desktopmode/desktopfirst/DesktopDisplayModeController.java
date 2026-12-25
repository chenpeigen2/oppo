package com.android.wm.shell.desktopmode.desktopfirst;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.Context;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.IndentingPrintWriter;
import android.view.IWindowManager;
import android.view.InputDevice;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import com.android.wm.shell.transition.Transitions;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopDisplayModeController {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopDisplayModeController";
    private final boolean FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY = SystemProperties.getBoolean("persist.wm.debug.force_desktop_first_on_default_display_for_testing", false);
    private final Context context;
    private final DesktopState desktopState;
    private final DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    private final DesktopDisplayModeController$deviceStateCallback$1 deviceStateCallback;
    private final DeviceStateManager deviceStateManager;
    private final DisplayController displayController;
    private final DesktopDisplayModeController$inputDeviceListener$1 inputDeviceListener;
    private final InputManager inputManager;
    private boolean isDesktopFirstDeviceState;
    private final ShellExecutor mainExecutor;
    private final Handler mainHandler;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ShellCommandHandler shellCommandHandler;
    private final ShellController shellController;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final Transitions transitions;
    private final IWindowManager windowManager;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.hardware.input.InputManager$InputDeviceListener, com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController$inputDeviceListener$1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.hardware.devicestate.DeviceStateManager$DeviceStateCallback, com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController$deviceStateCallback$1] */
    public DesktopDisplayModeController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, InputManager inputManager, DisplayController displayController, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, DesktopState desktopState, DeviceStateManager deviceStateManager) {
        this.context = context;
        this.shellCommandHandler = shellCommandHandler;
        this.shellController = shellController;
        this.transitions = transitions;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.windowManager = iWindowManager;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
        this.inputManager = inputManager;
        this.displayController = displayController;
        this.mainHandler = handler;
        this.mainExecutor = shellExecutor;
        this.desktopState = desktopState;
        this.deviceStateManager = deviceStateManager;
        ?? r4 = new InputManager.InputDeviceListener() { // from class: com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController$inputDeviceListener$1
            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceAdded(int i) {
                this.this$0.updateDefaultDisplayWindowingMode();
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceChanged(int i) {
                this.this$0.updateDefaultDisplayWindowingMode();
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceRemoved(int i) {
                this.this$0.updateDefaultDisplayWindowingMode();
            }
        };
        this.inputDeviceListener = r4;
        ?? r6 = new DeviceStateManager.DeviceStateCallback() { // from class: com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController$deviceStateCallback$1
            public void onDeviceStateChanged(DeviceState deviceState) {
                boolean z = deviceState.hasProperty(101) || deviceState.hasProperty(104) || deviceState.hasProperty(102);
                if (z == this.this$0.isDesktopFirstDeviceState) {
                    return;
                }
                this.this$0.isDesktopFirstDeviceState = z;
                this.this$0.updateDefaultDisplayWindowingMode();
            }
        };
        this.deviceStateCallback = r6;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopDisplayModeController.this.onInit();
            }
        }, this);
        inputManager.registerInputDeviceListener(r4, handler);
        deviceStateManager.registerCallback(shellExecutor, (DeviceStateManager.DeviceStateCallback) r6);
    }

    private final boolean canDesktopFirstModeBeEnabledOnDefaultDisplay() {
        if (this.FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY) {
            logW("FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY is enabled. Forcing desktop-first for  testing purposes.", new Object[0]);
            return true;
        }
        boolean zIsDefaultDisplayDesktopEligible = isDefaultDisplayDesktopEligible();
        logV("canDesktopFirstModeBeEnabledOnDefaultDisplay: isDefaultDisplayDesktopEligible=%b", Boolean.valueOf(zIsDefaultDisplayDesktopEligible));
        if (zIsDefaultDisplayDesktopEligible) {
            boolean zIsExtendedDisplayEnabled = isExtendedDisplayEnabled();
            boolean zHasExternalDisplay = hasExternalDisplay();
            logV("canDesktopFirstModeBeEnabledOnDefaultDisplay: isExtendedDisplayEnabled=%b hasExternalDisplay=%b", Boolean.valueOf(zIsExtendedDisplayEnabled), Boolean.valueOf(zHasExternalDisplay));
            if (zIsExtendedDisplayEnabled && zHasExternalDisplay) {
                return true;
            }
            boolean zHasAnyTouchpadDevice = hasAnyTouchpadDevice();
            boolean zHasAnyPhysicalKeyboardDevice = hasAnyPhysicalKeyboardDevice();
            logV("canDesktopFirstModeBeEnabledOnDefaultDisplay: hasAnyTouchpadDevice=%b hasAnyPhysicalKeyboardDevice=%b", Boolean.valueOf(zHasAnyTouchpadDevice), Boolean.valueOf(zHasAnyPhysicalKeyboardDevice));
            if (zHasAnyTouchpadDevice && zHasAnyPhysicalKeyboardDevice) {
                return true;
            }
            logV("canDesktopFirstModeBeEnabledOnDefaultDisplay: isDesktopFirstDeviceState=%b", Boolean.valueOf(this.isDesktopFirstDeviceState));
            if (this.isDesktopFirstDeviceState) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dump(PrintWriter printWriter, String str) {
        if (DesktopExperienceFlags.ENABLE_DISPLAY_WINDOWING_MODE_SWITCHING.isTrue()) {
            IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ", str);
            indentingPrintWriter.println(TAG);
            indentingPrintWriter.increaseIndent();
            indentingPrintWriter.println("targetWindowingModeForDefaultDisplay=" + getTargetWindowingModeForDefaultDisplay());
            ExpandHelper$$ExternalSyntheticOutline0.m("canDesktopFirstModeBeEnabledOnDefaultDisplay=", canDesktopFirstModeBeEnabledOnDefaultDisplay(), indentingPrintWriter);
            ExpandHelper$$ExternalSyntheticOutline0.m("isDefaultDisplayDesktopEligible=", isDefaultDisplayDesktopEligible(), indentingPrintWriter);
            ExpandHelper$$ExternalSyntheticOutline0.m("isExtendedDisplayEnabled=", isExtendedDisplayEnabled(), indentingPrintWriter);
            ExpandHelper$$ExternalSyntheticOutline0.m("hasExternalDisplay=", hasExternalDisplay(), indentingPrintWriter);
            ExpandHelper$$ExternalSyntheticOutline0.m("FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY=", this.FORCE_DESKTOP_FIRST_ON_DEFAULT_DISPLAY, indentingPrintWriter);
            ExpandHelper$$ExternalSyntheticOutline0.m("hasAnyTouchpadDevice=", hasAnyTouchpadDevice(), indentingPrintWriter);
            ExpandHelper$$ExternalSyntheticOutline0.m("hasAnyPhysicalKeyboardDevice=", hasAnyPhysicalKeyboardDevice(), indentingPrintWriter);
            indentingPrintWriter.println("isDesktopFirstDeviceState=" + this.isDesktopFirstDeviceState);
            indentingPrintWriter.println("Current Desktop Display Modes:");
            indentingPrintWriter.increaseIndent();
            for (int i : this.rootTaskDisplayAreaOrganizer.getDisplayIds()) {
                indentingPrintWriter.println("Display#" + i + " isDesktopFirst=" + DesktopFirstUtilsKt.isDisplayDesktopFirst(this.rootTaskDisplayAreaOrganizer, i));
            }
        }
    }

    private final boolean hasAnyPhysicalKeyboardDevice() {
        for (int i : this.inputManager.getInputDeviceIds()) {
            InputDevice inputDevice = this.inputManager.getInputDevice(i);
            if (inputDevice != null && !inputDevice.isVirtual() && inputDevice.isFullKeyboard() && inputDevice.isEnabled()) {
                return true;
            }
        }
        return false;
    }

    private final boolean hasAnyTouchpadDevice() {
        for (int i : this.inputManager.getInputDeviceIds()) {
            InputDevice inputDevice = this.inputManager.getInputDevice(i);
            if (inputDevice != null && inputDevice.supportsSource(1048584) && inputDevice.isEnabled()) {
                return true;
            }
        }
        return false;
    }

    private final boolean hasExternalDisplay() {
        for (int i : this.rootTaskDisplayAreaOrganizer.getDisplayIds()) {
            if (i != 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean isDefaultDisplayDesktopEligible() {
        return this.desktopState.isDesktopModeSupportedOnDisplay(0);
    }

    private final boolean isExtendedDisplayEnabled() {
        if (!DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue()) {
            return Settings.Global.getInt(this.context.getContentResolver(), "force_desktop_mode_on_external_displays", 0) != 0;
        }
        int[] displayIds = this.rootTaskDisplayAreaOrganizer.getDisplayIds();
        ArrayList arrayList = new ArrayList();
        for (int i : displayIds) {
            if (i != 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (this.desktopState.isDesktopModeSupportedOnDisplay(((Number) obj).intValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.shellCommandHandler.addDumpCallback(new BiConsumer() { // from class: com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController.onInit.1
            @Override // java.util.function.BiConsumer
            public final void accept(PrintWriter printWriter, String str) {
                DesktopDisplayModeController.this.dump(printWriter, str);
            }
        }, this);
        this.shellController.addUserChangeListener(new UserChangeListener() { // from class: com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController.onInit.2
            @Override // com.android.wm.shell.sysui.UserChangeListener
            public void onUserChanged(int i, Context context) {
                Set<Integer> set = ArraysKt___ArraysKt.toSet(DesktopDisplayModeController.this.rootTaskDisplayAreaOrganizer.getDisplayIds());
                DesktopDisplayModeController.this.logV("onUserChanged newUserId=%d displays=%s", Integer.valueOf(i), set);
                DesktopDisplayModeController desktopDisplayModeController = DesktopDisplayModeController.this;
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue == 0) {
                        desktopDisplayModeController.updateDefaultDisplayWindowingMode();
                    } else {
                        desktopDisplayModeController.updateExternalDisplayWindowingMode(iIntValue);
                    }
                }
            }
        });
    }

    private final void updateDisplayWindowingMode(int i, int i2) {
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        if (displayAreaInfo == null) {
            logW("updateDisplayWindowingMode cannot find DisplayAreaInfo for displayId=%d. This  could happen when the display is a non-trusted virtual display.", Integer.valueOf(i));
            return;
        }
        boolean z = i2 == 5;
        int windowingMode = displayAreaInfo.configuration.windowConfiguration.getWindowingMode();
        if (windowingMode == i2) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.setIsTaskMoveAllowed(displayAreaInfo.token, z);
            this.transitions.startTransition(6, windowContainerTransaction, null);
            return;
        }
        logV("Changing display#%d's windowing mode from %s to %s", Integer.valueOf(i), WindowConfiguration.windowingModeToString(windowingMode), WindowConfiguration.windowingModeToString(i2));
        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        windowContainerTransaction2.setWindowingMode(displayAreaInfo.token, i2);
        windowContainerTransaction2.setIsTaskMoveAllowed(displayAreaInfo.token, z);
        ArrayList<ActivityManager.RunningTaskInfo> runningTasks = this.shellTaskOrganizer.getRunningTasks(i);
        ArrayList arrayList = new ArrayList();
        int size = runningTasks.size();
        int i3 = 0;
        while (i3 < size) {
            ActivityManager.RunningTaskInfo runningTaskInfo = runningTasks.get(i3);
            i3++;
            if (runningTaskInfo.getActivityType() == 1) {
                arrayList.add(runningTaskInfo);
            }
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList.get(i4);
            i4++;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) obj;
            if (runningTaskInfo2.getWindowingMode() == 1) {
                WindowContainerToken windowContainerToken = runningTaskInfo2.token;
                if (i2 == 5) {
                    windowContainerTransaction2.setWindowingMode(windowContainerToken, 1);
                } else {
                    windowContainerTransaction2.setWindowingMode(windowContainerToken, 0);
                }
            }
        }
        WindowContainerToken token = this.desktopWallpaperActivityTokenProvider.getToken(i);
        if (token != null) {
            windowContainerTransaction2.setWindowingMode(token, 1);
        }
        this.transitions.startTransition(6, windowContainerTransaction2, null);
    }

    @VisibleForTesting
    public final int getTargetWindowingModeForDefaultDisplay() {
        return canDesktopFirstModeBeEnabledOnDefaultDisplay() ? 5 : 1;
    }

    public final void updateDefaultDisplayWindowingMode() {
        if (DesktopExperienceFlags.ENABLE_DISPLAY_WINDOWING_MODE_SWITCHING.isTrue()) {
            updateDisplayWindowingMode(0, getTargetWindowingModeForDefaultDisplay());
        }
    }

    public final void updateExternalDisplayWindowingMode(int i) {
        if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue() && this.desktopState.isDesktopModeSupportedOnDisplay(i)) {
            updateDisplayWindowingMode(i, 5);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
