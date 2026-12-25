package androidx.window.layout;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.view.WindowManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowInfoControllerImpl extends WindowInfoController {
    private static final Companion Companion = new Companion(0);
    public static final String TAG = "WindowInfoControllerImpl";
    private static Method dispatchMethod;
    public static boolean isMethodLoaded;

    @Override // androidx.window.layout.WindowInfoController
    @SuppressLint({"BanUncheckedReflection"})
    public void requestVisualState(Context context, VisualStateRequest visualStateRequest) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str = TAG;
        if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            Path$$ExternalSyntheticBUOutline0.m$1("requestVisualState must be called from the main thread");
            return;
        }
        try {
            boolean z = visualStateRequest.sustainedVisualsEnabled;
            WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            if (windowManager == null) {
                Log.w(str, "WindowManager is null. Cannot request visual state.");
                return;
            }
            Method dispatchMethod2 = Companion.getDispatchMethod(windowManager);
            if (dispatchMethod2 != null) {
                dispatchMethod2.invoke(windowManager, Integer.valueOf(z ? 1 : 0));
            }
        } catch (Exception e) {
            Log.e(str, "Exception while requesting visual state", e);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @SuppressLint({"BanUncheckedReflection"})
        public final Method getDispatchMethod(WindowManager windowManager) {
            if (!WindowInfoControllerImpl.isMethodLoaded) {
                try {
                    WindowInfoControllerImpl.dispatchMethod = windowManager.getClass().getMethod("requestEngagementControlState", Integer.TYPE);
                } catch (Exception e) {
                    Log.e(getTAG(), "Failed to find requestEngagementControlState method", e);
                }
                WindowInfoControllerImpl.isMethodLoaded = true;
            }
            return WindowInfoControllerImpl.dispatchMethod;
        }

        public final String getTAG() {
            return WindowInfoControllerImpl.TAG;
        }

        private Companion() {
        }
    }
}
