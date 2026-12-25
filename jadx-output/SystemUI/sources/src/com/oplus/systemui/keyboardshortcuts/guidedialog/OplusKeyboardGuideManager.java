package src.com.oplus.systemui.keyboardshortcuts.guidedialog;

import com.oplus.systemui.keyboardshortcuts.OplusKeyBoardGuideTransparentActivity;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyboardGuideManager {
    public static final OplusKeyboardGuideManager INSTANCE = new OplusKeyboardGuideManager();
    private static WeakReference<OplusKeyBoardGuideTransparentActivity> transparentActivityRef;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: src.com.oplus.systemui.keyboardshortcuts.guidedialog.OplusKeyboardGuideManager$finishTransparentActivity$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusKeyBoardGuideTransparentActivity $activity;

        @Override // java.lang.Runnable
        public final void run() {
            this.$activity.safeFinish();
        }
    }

    public static void clearReference() {
        transparentActivityRef = null;
    }

    public static void finishTransparentActivity() {
        WeakReference<OplusKeyBoardGuideTransparentActivity> weakReference = transparentActivityRef;
        OplusKeyBoardGuideTransparentActivity oplusKeyBoardGuideTransparentActivity = weakReference != null ? weakReference.get() : null;
        if (oplusKeyBoardGuideTransparentActivity != null && !oplusKeyBoardGuideTransparentActivity.isFinishing() && !oplusKeyBoardGuideTransparentActivity.isDestroyed()) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$activity = oplusKeyBoardGuideTransparentActivity;
            VarHandle.storeStoreFence();
            oplusKeyBoardGuideTransparentActivity.runOnUiThread(anonymousClass1);
        }
        transparentActivityRef = null;
    }

    public final void setTransparentActivity(OplusKeyBoardGuideTransparentActivity oplusKeyBoardGuideTransparentActivity) {
        transparentActivityRef = new WeakReference<>(oplusKeyBoardGuideTransparentActivity);
    }
}
