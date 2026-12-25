package com.android.systemui.clipboardoverlay.dagger;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ActionIntentCreator;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView;
import com.android.systemui.clipboardoverlay.IntentCreator;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ClipboardOverlayModule {
    static ClipboardOverlayView provideClipboardOverlayView(Context context, Context context2) {
        return (ClipboardOverlayView) LayoutInflater.from(context).inflate(R.layout.clipboard_overlay, (ViewGroup) null);
    }

    static IntentCreator provideIntentCreator(ActionIntentCreator actionIntentCreator) {
        return actionIntentCreator;
    }

    static Context provideWindowContext(Context context, DisplayManager displayManager, UserTracker userTracker, FocusedDisplayRepository focusedDisplayRepository) {
        Display display = displayManager.getDisplay(((Integer) focusedDisplayRepository.getFocusedDisplayId().getValue()).intValue());
        if (display == null) {
            display = displayManager.getDisplay(0);
        }
        return context.createWindowContext(display, 2036, null);
    }

    static WindowManager provideWindowManager(Context context, WindowManagerProvider windowManagerProvider) {
        return ((WindowManagerProviderImpl) windowManagerProvider).getWindowManager(context);
    }
}
