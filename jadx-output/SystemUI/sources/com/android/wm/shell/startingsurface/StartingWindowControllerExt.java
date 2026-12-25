package com.android.wm.shell.startingsurface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class StartingWindowControllerExt {
    private static IOplusShellStartingWindowManager sManager = IOplusShellStartingWindowManager.DEFAULT;

    public StartingWindowControllerExt(StartingWindowController startingWindowController) {
        sManager = OplusShellStartingWindowManager.getInstance(startingWindowController);
    }

    public static IOplusShellStartingWindowManager getManager() {
        return sManager;
    }
}
