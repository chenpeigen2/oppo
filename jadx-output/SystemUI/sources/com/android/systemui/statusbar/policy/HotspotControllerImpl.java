package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.res.Resources;
import android.net.TetheringManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.UserManager;
import android.util.Log;
import com.android.internal.util.ConcurrentUtils;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.HotspotController;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class HotspotControllerImpl implements HotspotController, WifiManager.SoftApCallback {
    public static final boolean DEBUG = Log.isLoggable("HotspotController", 3);
    public final Context mContext;
    public int mHotspotState;
    public final boolean mIsTetheringSupportedConfig;
    public final Handler mMainHandler;
    public volatile int mNumConnectedDevices;
    public final AnonymousClass1 mTetheringCallback;
    public final TetheringManager mTetheringManager;
    public final UserTracker mUserTracker;
    public boolean mWaitingForTerminalState;
    public final WifiManager mWifiManager;
    public final ArrayList mCallbacks = new ArrayList();
    public volatile boolean mIsTetheringSupported = true;
    public volatile boolean mHasTetherableWifiRegexs = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.HotspotControllerImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements TetheringManager.TetheringEventCallback {
        public /* synthetic */ HotspotControllerImpl this$0;

        public final void onTetherableInterfaceRegexpsChanged(TetheringManager.TetheringInterfaceRegexps tetheringInterfaceRegexps) {
            boolean z = tetheringInterfaceRegexps.getTetherableWifiRegexs().size() != 0;
            if (this.this$0.mHasTetherableWifiRegexs != z) {
                this.this$0.mHasTetherableWifiRegexs = z;
                HotspotControllerImpl.m6851$$Nest$mfireHotspotAvailabilityChanged(this.this$0);
            }
        }

        public final void onTetheringSupported(boolean z) {
            if (this.this$0.mIsTetheringSupported != z) {
                this.this$0.mIsTetheringSupported = z;
                HotspotControllerImpl.m6851$$Nest$mfireHotspotAvailabilityChanged(this.this$0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.HotspotControllerImpl$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 implements TetheringManager.StartTetheringCallback {
        public /* synthetic */ HotspotControllerImpl this$0;

        public final void onTetheringFailed(int i) {
            if (HotspotControllerImpl.DEBUG) {
                Log.d("HotspotController", "onTetheringFailed");
            }
            this.this$0.maybeResetSoftApState();
            this.this$0.fireHotspotChangedCallback();
        }
    }

    /* renamed from: -$$Nest$mfireHotspotAvailabilityChanged, reason: not valid java name */
    public static void m6851$$Nest$mfireHotspotAvailabilityChanged(HotspotControllerImpl hotspotControllerImpl) {
        ArrayList arrayList;
        synchronized (hotspotControllerImpl.mCallbacks) {
            arrayList = new ArrayList(hotspotControllerImpl.mCallbacks);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((HotspotController.Callback) obj).onHotspotAvailabilityChanged(hotspotControllerImpl.isHotspotSupported());
        }
    }

    public HotspotControllerImpl(Context context, UserTracker userTracker, Handler handler, Handler handler2, DumpManager dumpManager) throws Resources.NotFoundException {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTetheringCallback = anonymousClass1;
        this.mContext = context;
        this.mUserTracker = userTracker;
        TetheringManager tetheringManager = (TetheringManager) context.getSystemService(TetheringManager.class);
        this.mTetheringManager = tetheringManager;
        this.mWifiManager = (WifiManager) context.getSystemService("wifi");
        this.mMainHandler = handler;
        boolean z = context.getResources().getBoolean(R.bool.config_show_wifi_tethering);
        this.mIsTetheringSupportedConfig = z;
        if (z) {
            tetheringManager.registerTetheringEventCallback(new HandlerExecutor(handler2), anonymousClass1);
        }
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        HotspotController.Callback callback = (HotspotController.Callback) obj;
        synchronized (this.mCallbacks) {
            if (callback != null) {
                try {
                    if (!this.mCallbacks.contains(callback)) {
                        if (DEBUG) {
                            Log.d("HotspotController", "addCallback " + callback);
                        }
                        this.mCallbacks.add(callback);
                        if (this.mWifiManager != null) {
                            if (this.mCallbacks.size() == 1) {
                                this.mWifiManager.registerSoftApCallback(new HandlerExecutor(this.mMainHandler), this);
                            } else {
                                Handler handler = this.mMainHandler;
                                HotspotControllerImpl$$ExternalSyntheticLambda0 hotspotControllerImpl$$ExternalSyntheticLambda0 = new HotspotControllerImpl$$ExternalSyntheticLambda0();
                                hotspotControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
                                hotspotControllerImpl$$ExternalSyntheticLambda0.f$1 = callback;
                                VarHandle.storeStoreFence();
                                handler.post(hotspotControllerImpl$$ExternalSyntheticLambda0);
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        String str;
        printWriter.println("HotspotController state:");
        printWriter.print("  available=");
        printWriter.println(isHotspotSupported());
        printWriter.print("  mHotspotState=");
        switch (this.mHotspotState) {
            case 10:
                str = "DISABLING";
                break;
            case 11:
                str = "DISABLED";
                break;
            case 12:
                str = "ENABLING";
                break;
            case 13:
                str = "ENABLED";
                break;
            case 14:
                str = "FAILED";
                break;
            default:
                str = null;
                break;
        }
        printWriter.println(str);
        printWriter.print("  mNumConnectedDevices=");
        printWriter.println(this.mNumConnectedDevices);
        printWriter.print("  mWaitingForTerminalState=");
        printWriter.println(this.mWaitingForTerminalState);
        printWriter.print("  mIsTetheringSupported=");
        printWriter.println(this.mIsTetheringSupported);
        printWriter.print("  mHasTetherableWifiRegexs=");
        printWriter.println(this.mHasTetherableWifiRegexs);
    }

    public final void fireHotspotChangedCallback() {
        ArrayList arrayList;
        synchronized (this.mCallbacks) {
            arrayList = new ArrayList(this.mCallbacks);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((HotspotController.Callback) obj).onHotspotChanged(this.mNumConnectedDevices, isHotspotEnabled());
        }
    }

    @Override // com.android.systemui.statusbar.policy.HotspotController
    public int getNumConnectedDevices() {
        return this.mNumConnectedDevices;
    }

    public final boolean isHotspotEnabled() {
        return this.mHotspotState == 13;
    }

    public final boolean isHotspotSupported() {
        int userId = this.mUserTracker.getUserId();
        PagedTileLayout$2$$ExternalSyntheticOutline0.m(userId, "current userId is ", LogUtil.TAG_QS, "HotspotController");
        return this.mIsTetheringSupportedConfig && this.mIsTetheringSupported && this.mHasTetherableWifiRegexs && UserManager.get(this.mContext).isUserAdmin(userId);
    }

    public final void maybeResetSoftApState() {
        if (this.mWaitingForTerminalState) {
            int i = this.mHotspotState;
            if (i != 11 && i != 13) {
                if (i != 14) {
                    return;
                } else {
                    this.mTetheringManager.stopTethering(0);
                }
            }
            this.mWaitingForTerminalState = false;
        }
    }

    public final void onConnectedClientsChanged(List list) {
        this.mNumConnectedDevices = list.size();
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mNumConnectedDevices, LogUtil.TAG_QS, "HotspotController", new StringBuilder("onConnectedClientsChanged：mNumConnectedDevices"));
        }
        fireHotspotChangedCallback();
    }

    public final void onStateChanged(int i, int i2) {
        this.mHotspotState = i;
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mHotspotState, LogUtil.TAG_QS, "HotspotController", new StringBuilder("onStateChanged:mHotspotState"));
        }
        maybeResetSoftApState();
        if (!isHotspotEnabled()) {
            this.mNumConnectedDevices = 0;
        }
        fireHotspotChangedCallback();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        WifiManager wifiManager;
        HotspotController.Callback callback = (HotspotController.Callback) obj;
        if (callback == null) {
            return;
        }
        if (DEBUG) {
            Log.d("HotspotController", "removeCallback " + callback);
        }
        synchronized (this.mCallbacks) {
            try {
                this.mCallbacks.remove(callback);
                if (this.mCallbacks.isEmpty() && (wifiManager = this.mWifiManager) != null) {
                    wifiManager.unregisterSoftApCallback(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.HotspotController
    public void setHotspotEnabled(boolean z) {
        if (this.mWaitingForTerminalState) {
            if (DEBUG) {
                Log.d("HotspotController", "Ignoring setHotspotEnabled; waiting for terminal state.");
            }
        } else {
            if (!z) {
                this.mTetheringManager.stopTethering(0);
                return;
            }
            this.mWaitingForTerminalState = true;
            if (DEBUG) {
                Log.d("HotspotController", "Starting tethering");
            }
            TetheringManager tetheringManager = this.mTetheringManager;
            TetheringManager.TetheringRequest tetheringRequestBuild = new TetheringManager.TetheringRequest.Builder(0).setShouldShowEntitlementUi(false).build();
            Executor executor = ConcurrentUtils.DIRECT_EXECUTOR;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            tetheringManager.startTethering(tetheringRequestBuild, executor, anonymousClass2);
        }
    }
}
