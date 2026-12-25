package com.android.systemui;

import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.StrictMode;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewRootImpl;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Stack;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class DejankUtils {
    public static final boolean STRICT_MODE_ENABLED;
    public static final DejankUtils$$ExternalSyntheticLambda0 sAnimationCallbackRunnable;
    public static final Stack sBlockingIpcs;
    public static Choreographer sChoreographer;
    public static Handler sHandler;
    public static boolean sImmediate;
    public static final Object sLock;
    public static final ArrayList sPendingRunnables;
    public static final AnonymousClass1 sProxy = null;
    public static final Random sRandom;
    public static boolean sTemporarilyIgnoreStrictMode;
    public static final HashSet sWhitelistedFrameworkClasses;

    static {
        boolean z = Build.IS_ENG || SystemProperties.getBoolean("persist.sysui.strictmode", false);
        STRICT_MODE_ENABLED = z;
        sChoreographer = null;
        sHandler = null;
        sPendingRunnables = new ArrayList();
        sRandom = new Random();
        sBlockingIpcs = new Stack();
        sTemporarilyIgnoreStrictMode = false;
        HashSet hashSet = new HashSet();
        sWhitelistedFrameworkClasses = hashSet;
        sLock = new Object();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        if (z) {
            hashSet.add("android.view.IWindowSession");
            hashSet.add("com.android.internal.policy.IKeyguardStateCallback");
            hashSet.add("android.os.IPowerManager");
            hashSet.add("com.android.internal.statusbar.IStatusBarService");
            Binder.setProxyTransactListener(anonymousClass1);
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectCustomSlowCalls().penaltyFlashScreen().penaltyLog().build());
        }
        sAnimationCallbackRunnable = new DejankUtils$$ExternalSyntheticLambda0();
    }

    public static void notifyRendererOfExpensiveFrame(View view, String str) {
        ViewRootImpl viewRootImpl;
        if (view == null || (viewRootImpl = view.getViewRootImpl()) == null) {
            return;
        }
        if (Trace.isTagEnabled(4096L)) {
            int iNextInt = sRandom.nextInt();
            Trace.asyncTraceForTrackBegin(4096L, "DejankUtils", Bundler$$ExternalSyntheticOutline0.m("notifyRendererOfExpensiveFrame (", str, ")"), iNextInt);
            DejankUtils$$ExternalSyntheticLambda1 dejankUtils$$ExternalSyntheticLambda1 = new DejankUtils$$ExternalSyntheticLambda1();
            dejankUtils$$ExternalSyntheticLambda1.f$0 = iNextInt;
            VarHandle.storeStoreFence();
            postAfterTraversal(dejankUtils$$ExternalSyntheticLambda1);
        }
        viewRootImpl.notifyRendererOfExpensiveFrame();
    }

    public static void postAfterTraversal(Runnable runnable) {
        if (sImmediate) {
            runnable.run();
            return;
        }
        Assert.isMainThread();
        sPendingRunnables.add(runnable);
        Assert.isMainThread();
        if (sChoreographer == null) {
            sChoreographer = Choreographer.getInstance();
        }
        if (sHandler == null) {
            sHandler = new Handler(Looper.getMainLooper());
        }
        sChoreographer.postCallback(1, sAnimationCallbackRunnable, null);
    }

    @VisibleForTesting
    public static void setImmediate(boolean z) {
        sImmediate = z;
    }

    public static void startDetectingBlockingIpcs(String str) {
        if (STRICT_MODE_ENABLED) {
            synchronized (sLock) {
                sBlockingIpcs.push(str);
            }
        }
    }

    public static void stopDetectingBlockingIpcs(String str) {
        if (STRICT_MODE_ENABLED) {
            synchronized (sLock) {
                sBlockingIpcs.remove(str);
            }
        }
    }

    public static Object whitelistIpcs(Supplier supplier) {
        if (!STRICT_MODE_ENABLED || sTemporarilyIgnoreStrictMode) {
            return supplier.get();
        }
        Object obj = sLock;
        synchronized (obj) {
            sTemporarilyIgnoreStrictMode = true;
        }
        try {
            Object obj2 = supplier.get();
            synchronized (obj) {
                sTemporarilyIgnoreStrictMode = false;
            }
            return obj2;
        } catch (Throwable th) {
            synchronized (sLock) {
                sTemporarilyIgnoreStrictMode = false;
                throw th;
            }
        }
    }

    public static void whitelistIpcs(Runnable runnable) {
        if (STRICT_MODE_ENABLED && !sTemporarilyIgnoreStrictMode) {
            Object obj = sLock;
            synchronized (obj) {
                sTemporarilyIgnoreStrictMode = true;
            }
            try {
                runnable.run();
                synchronized (obj) {
                    sTemporarilyIgnoreStrictMode = false;
                }
                return;
            } catch (Throwable th) {
                synchronized (sLock) {
                    sTemporarilyIgnoreStrictMode = false;
                    throw th;
                }
            }
        }
        runnable.run();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.DejankUtils$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Binder.ProxyTransactListener {
        public final void onTransactEnded(Object obj) {
        }

        public final Object onTransactStarted(IBinder iBinder, int i, int i2) throws RemoteException {
            String interfaceDescriptor;
            Object obj = DejankUtils.sLock;
            synchronized (obj) {
                if ((i2 & 1) != 1) {
                    if (!DejankUtils.sBlockingIpcs.empty() && ThreadUtils.isMainThread() && !DejankUtils.sTemporarilyIgnoreStrictMode) {
                        try {
                            interfaceDescriptor = iBinder.getInterfaceDescriptor();
                        } catch (RemoteException e) {
                            Log.e("DejankUtils", "Failed to retrieve interface descriptor.", e);
                        }
                        synchronized (obj) {
                            try {
                                if (DejankUtils.sWhitelistedFrameworkClasses.contains(interfaceDescriptor)) {
                                    return null;
                                }
                                StrictMode.noteSlowCall("IPC detected on critical path: " + ((String) DejankUtils.sBlockingIpcs.peek()));
                                return null;
                            } finally {
                            }
                        }
                    }
                }
                return null;
            }
        }

        public final Object onTransactStarted(IBinder iBinder, int i) {
            return null;
        }
    }
}
