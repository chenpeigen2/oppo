package com.android.systemui.keyevent;

import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.IBinder;
import android.util.Slog;
import com.android.systemui.shared.recents.ILauncherProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1 implements InputManager.KeyGestureEventHandler {
    public /* synthetic */ SysUIKeyGestureEventInitializer this$0;

    public final void handleKeyGestureEvent(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        int keyGestureType = keyGestureEvent.getKeyGestureType();
        if (keyGestureType == 8) {
            if (this.this$0.desktopState.canEnterDesktopMode()) {
                this.this$0.shadeExpansionTargetDisplayInteractor.onNotificationPanelKeyboardShortcut();
            }
            this.this$0.commandQueue.toggleNotificationsPanel();
            return;
        }
        if (keyGestureType == 79) {
            if (this.this$0.desktopState.canEnterDesktopMode()) {
                this.this$0.shadeExpansionTargetDisplayInteractor.onQSPanelKeyboardShortcut();
            }
            this.this$0.commandQueue.toggleQuickSettingsPanel();
            return;
        }
        if (keyGestureType == 83) {
            this.this$0.screenCaptureKeyboardShortcutInteractor.attemptPartialRegionScreenshot();
            return;
        }
        if (keyGestureType == 90 || keyGestureType == 85) {
            ILauncherProxy proxy = this.this$0.launcherProxyService.getProxy();
            if (proxy != null) {
                proxy.invokeContextualSearch(11, null);
                return;
            }
            return;
        }
        if (keyGestureType == 86) {
            this.this$0.screenCaptureKeyboardShortcutInteractor.attemptAppWindowScreenshot();
            return;
        }
        Slog.w(SysUIKeyGestureEventInitializer.TAG, "Unsupported key gesture event handler: " + keyGestureEvent.getKeyGestureType());
    }
}
