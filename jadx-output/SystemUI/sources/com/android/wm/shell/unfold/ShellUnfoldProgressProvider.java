package com.android.wm.shell.unfold;

import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ShellUnfoldProgressProvider {
    public static final ShellUnfoldProgressProvider NO_PROVIDER = new ShellUnfoldProgressProvider() { // from class: com.android.wm.shell.unfold.ShellUnfoldProgressProvider.1
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface UnfoldListener {
        default void onFoldStateChanged(boolean z) {
        }

        default void onStateChangeFinished() {
        }

        default void onStateChangeProgress(float f) {
        }

        default void onStateChangeStarted() {
        }
    }

    default void addListener(Executor executor, UnfoldListener unfoldListener) {
    }
}
