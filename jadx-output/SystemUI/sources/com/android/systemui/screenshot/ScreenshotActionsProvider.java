package com.android.systemui.screenshot;

import android.app.assist.AssistContent;
import com.android.systemui.screenshot.ScreenshotActionsController;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenshotActionsProvider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ScreenshotActionsProvider create(UUID uuid, ScreenshotData screenshotData, ActionExecutor actionExecutor, ScreenshotActionsController.ActionsCallback actionsCallback);
    }

    default void onAssistContent(AssistContent assistContent) {
    }

    void onScrollChipReady(Function1 function1);

    void setCompletedScreenshot(ScreenshotSavedResult screenshotSavedResult);
}
