package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.view.SurfaceControl;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultLayoutMenuFactory implements LayoutMenuFactory {
    public static final DefaultLayoutMenuFactory INSTANCE = new DefaultLayoutMenuFactory();

    private DefaultLayoutMenuFactory() {
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuFactory
    public LayoutMenu create(SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, WindowDecorationActions windowDecorationActions, ActivityManager.RunningTaskInfo runningTaskInfo, Context context, Function2 function2, Supplier<SurfaceControl.Transaction> supplier, DesktopModeUiEventLogger desktopModeUiEventLogger, SplitScreenController splitScreenController) {
        return new LayoutMenu(syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, windowDecorationActions, runningTaskInfo, context, function2, supplier, desktopModeUiEventLogger, splitScreenController);
    }
}
