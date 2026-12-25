package com.android.systemui.navigationbar.gestural;

import android.app.WindowConfiguration;
import android.content.res.Configuration;
import android.graphics.Rect;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayBackGestureHandlerImpl$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ DisplayBackGestureHandlerImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        WindowConfiguration windowConfiguration;
        Rect maxBounds;
        if (configuration == null || (windowConfiguration = configuration.windowConfiguration) == null || (maxBounds = windowConfiguration.getMaxBounds()) == null) {
            return;
        }
        DisplayBackGestureHandlerImpl displayBackGestureHandlerImpl = this.this$0;
        displayBackGestureHandlerImpl.displaySize.set(maxBounds.width(), maxBounds.height());
        displayBackGestureHandlerImpl.edgeBackPlugin.setDisplaySize(displayBackGestureHandlerImpl.displaySize);
    }
}
