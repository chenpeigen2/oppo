package com.android.wm.shell.scrolltotop;

import android.view.IWindowManager;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.Optional;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScrollToTopController {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ScrollToTopController";
    private final ScrollToTopImpl mImpl = new ScrollToTopImpl();
    private final ShellExecutor mMainExecutor;
    private final Optional<SplitScreenController> mSplitScreenController;
    private final IWindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ScrollToTopImpl implements ScrollToTop {
        public ScrollToTopImpl() {
        }

        @Override // com.android.wm.shell.scrolltotop.ScrollToTop
        public void onScrollToTop(final int i, final int i2) {
            ShellExecutor shellExecutor = ScrollToTopController.this.mMainExecutor;
            final ScrollToTopController scrollToTopController = ScrollToTopController.this;
            shellExecutor.execute(new Runnable() { // from class: com.android.wm.shell.scrolltotop.ScrollToTopController$ScrollToTopImpl$onScrollToTop$1
                @Override // java.lang.Runnable
                public final void run() {
                    scrollToTopController.onScrollToTop(i, i2);
                }
            });
        }
    }

    public ScrollToTopController(ShellExecutor shellExecutor, IWindowManager iWindowManager, Optional<SplitScreenController> optional) {
        this.mMainExecutor = shellExecutor;
        this.mWindowManager = iWindowManager;
        this.mSplitScreenController = optional;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScrollToTop(int r4, int r5) {
        /*
            r3 = this;
            java.util.Optional<com.android.wm.shell.splitscreen.SplitScreenController> r0 = r3.mSplitScreenController
            r1 = 0
            java.lang.Object r0 = r0.orElse(r1)
            com.android.wm.shell.splitscreen.SplitScreenController r0 = (com.android.wm.shell.splitscreen.SplitScreenController) r0
            if (r0 == 0) goto L19
            boolean r2 = r0.isSplitScreenFocused()
            if (r2 == 0) goto L12
            r1 = r0
        L12:
            if (r1 == 0) goto L19
            int r0 = r1.getTaskInSplitAt(r5, r4)
            goto L1a
        L19:
            r0 = -1
        L1a:
            android.view.IWindowManager r3 = r3.mWindowManager     // Catch: android.os.RemoteException -> L20
            r3.dispatchScrollToTop(r4, r5, r0)     // Catch: android.os.RemoteException -> L20
            return
        L20:
            r3 = move-exception
            java.lang.String r4 = "ScrollToTopController"
            java.lang.String r5 = "Failed to dispatch scroll to top"
            android.util.Log.e(r4, r5, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.scrolltotop.ScrollToTopController.onScrollToTop(int, int):void");
    }

    public final ScrollToTop asScrollToTop() {
        return this.mImpl;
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
