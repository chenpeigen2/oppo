package com.android.systemui.statusbar.events;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import com.android.systemui.decor.PrivacyDotDecorProviderFactory;
import com.android.systemui.log.MultiDisplayStatusBarLogger;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDotWindowController {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "PrivacyDotWindowController";
    public final int displayId;
    private final PrivacyDotDecorProviderFactory dotFactory;
    private final Map<PrivacyDotCorner, View> dotWindowViewsByCorner = new LinkedHashMap();
    private final LayoutInflater inflater;
    private final MultiDisplayStatusBarLogger logger;
    private final PrivacyDotViewController privacyDotViewController;
    private final Executor uiExecutor;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PrivacyDotWindowController create(int i, PrivacyDotViewController privacyDotViewController, WindowManager windowManager, LayoutInflater layoutInflater);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.PrivacyDotWindowController$stop$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PrivacyDotWindowController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.privacyDotViewController.setShowingListener(null);
            Map map = this.this$0.dotWindowViewsByCorner;
            PrivacyDotWindowController privacyDotWindowController = this.this$0;
            for (Map.Entry entry : map.entrySet()) {
                PrivacyDotWindowController.access$removeViewSafely(privacyDotWindowController, privacyDotWindowController.windowManager, (View) entry.getValue(), (PrivacyDotCorner) entry.getKey());
            }
        }
    }

    public PrivacyDotWindowController(int i, PrivacyDotViewController privacyDotViewController, WindowManager windowManager, LayoutInflater layoutInflater, Executor executor, PrivacyDotDecorProviderFactory privacyDotDecorProviderFactory, MultiDisplayStatusBarLogger multiDisplayStatusBarLogger) {
        this.displayId = i;
        this.privacyDotViewController = privacyDotViewController;
        this.windowManager = windowManager;
        this.inflater = layoutInflater;
        this.uiExecutor = executor;
        this.dotFactory = privacyDotDecorProviderFactory;
        this.logger = multiDisplayStatusBarLogger;
    }

    public static final void access$removeViewSafely(PrivacyDotWindowController privacyDotWindowController, WindowManager windowManager, View view, PrivacyDotCorner privacyDotCorner) {
        int i = privacyDotWindowController.displayId;
        try {
            windowManager.removeView(view);
            privacyDotWindowController.logger.logPrivacyDotWindowRemoved(i, privacyDotCorner);
        } catch (IllegalArgumentException e) {
            privacyDotWindowController.logger.logPrivacyDotWindowRemovalFailure(i, privacyDotCorner);
            Log.e(TAG, "Failed to remove view from window manager.", e);
        }
    }

    public final void stop() {
        Executor executor = this.uiExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
