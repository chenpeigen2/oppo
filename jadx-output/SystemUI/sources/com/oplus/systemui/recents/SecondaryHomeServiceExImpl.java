package com.oplus.systemui.recents;

import android.app.ActivityThread;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.Dumpable;
import com.android.systemui.SecondaryHomeServiceEx;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.CallbackController;
import com.oplus.systemui.ISecondaryOverviewProxy;
import com.oplus.systemui.ISecondarySystemUiProxy;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplusos.systemui.common.util.LogUtil;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SecondaryHomeServiceExImpl extends SecondaryHomeServiceEx implements CallbackController, Dumpable {
    private static final String ACTION_SECONDARY_HOME_SERVICE = "oplus.intent.action.SECONDARY_HOME_SERVICE";
    public static final Companion Companion = new Companion();
    private static final String KEY_EXTRA_SECOND_SYSUI_PROXY = "extra_secondary_sysui_proxy";
    private static final String PKG_SECONDARY_HOME = "com.oplus.secondaryhome";
    private static final String TAG = "SecondaryHomeService";
    public boolean bound;
    private Bundle bundle;
    public int connectionBackoffAttempts;
    private final Runnable connectionRunnable;
    private final Context context;
    private final Runnable deferredConnectionCallback;
    private final DumpManager dumpManager;
    public boolean isEnabled;
    private Runnable latchForOnUserChanging;
    private final Executor mainExecutor;
    private final IBinder.DeathRecipient overviewServiceDeathRcpt;
    private final BroadcastReceiver secondaryHomeStateChangedReceiver;
    private ISecondaryOverviewProxy secondaryOverviewProxy;
    private final ServiceConnection secondaryOverviewServiceConnection;
    private final UserTracker.Callback userChangedCallback;
    private final UserTracker userTracker;
    private final Handler handler = new Handler();
    private final Intent secondaryHomeServiceIntent = new Intent(ACTION_SECONDARY_HOME_SERVICE).setPackage("com.oplus.secondaryhome");
    private final List<OverviewProxyListener> connectionCallbacks = new ArrayList();
    public int currentBoundedUserId = -1;
    private ISecondarySystemUiProxy secondarySysUiProxy = new ISecondarySystemUiProxy.Stub() { // from class: com.oplus.systemui.recents.SecondaryHomeServiceExImpl$secondarySysUiProxy$1
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OverviewProxyListener {
        void onConnectionChanged();
    }

    public SecondaryHomeServiceExImpl(Context context, Executor executor, UserTracker userTracker, DumpManager dumpManager) {
        this.context = context;
        this.mainExecutor = executor;
        this.userTracker = userTracker;
        this.dumpManager = dumpManager;
        SecondaryHomeServiceExImpl$connectionRunnable$1 secondaryHomeServiceExImpl$connectionRunnable$1 = new SecondaryHomeServiceExImpl$connectionRunnable$1(0);
        secondaryHomeServiceExImpl$connectionRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.connectionRunnable = secondaryHomeServiceExImpl$connectionRunnable$1;
        SecondaryHomeServiceExImpl$connectionRunnable$1 secondaryHomeServiceExImpl$connectionRunnable$12 = new SecondaryHomeServiceExImpl$connectionRunnable$1(1);
        secondaryHomeServiceExImpl$connectionRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.deferredConnectionCallback = secondaryHomeServiceExImpl$connectionRunnable$12;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.recents.SecondaryHomeServiceExImpl$secondaryHomeStateChangedReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.PACKAGE_ADDED")) {
                    this.this$0.updateEnabledAndBinding$1();
                    return;
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_component_name_list");
                if (stringArrayExtra == null) {
                    return;
                }
                ResolveInfo resolveInfoResolveService = context2.getPackageManager().resolveService(new Intent("oplus.intent.action.SECONDARY_HOME_SERVICE"), 0);
                if ((resolveInfoResolveService != null ? resolveInfoResolveService.serviceInfo : null) == null) {
                    return;
                }
                String str = resolveInfoResolveService.serviceInfo.name;
                for (String str2 : stringArrayExtra) {
                    if (Intrinsics.areEqual(str, str2)) {
                        Log.i("SecondaryHomeService", "Rebinding for component [" + str2 + "] change");
                        this.this$0.updateEnabledAndBinding$1();
                        return;
                    }
                }
            }
        };
        this.secondaryHomeStateChangedReceiver = broadcastReceiver;
        SecondaryHomeServiceExImpl$secondaryOverviewServiceConnection$1 secondaryHomeServiceExImpl$secondaryOverviewServiceConnection$1 = new SecondaryHomeServiceExImpl$secondaryOverviewServiceConnection$1();
        secondaryHomeServiceExImpl$secondaryOverviewServiceConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.secondaryOverviewServiceConnection = secondaryHomeServiceExImpl$secondaryOverviewServiceConnection$1;
        SecondaryHomeServiceExImpl$overviewServiceDeathRcpt$1 secondaryHomeServiceExImpl$overviewServiceDeathRcpt$1 = new SecondaryHomeServiceExImpl$overviewServiceDeathRcpt$1();
        secondaryHomeServiceExImpl$overviewServiceDeathRcpt$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.overviewServiceDeathRcpt = secondaryHomeServiceExImpl$overviewServiceDeathRcpt$1;
        SecondaryHomeServiceExImpl$userChangedCallback$1 secondaryHomeServiceExImpl$userChangedCallback$1 = new SecondaryHomeServiceExImpl$userChangedCallback$1();
        secondaryHomeServiceExImpl$userChangedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userChangedCallback = secondaryHomeServiceExImpl$userChangedCallback$1;
        if (!Intrinsics.areEqual(Process.myUserHandle(), UserHandle.SYSTEM)) {
            Log.e(TAG, "Unexpected initialization for non-primary user");
        }
        dumpManager.registerDumpable(TAG, this);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        intentFilter.addDataSchemeSpecificPart("com.oplus.secondaryhome", 0);
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        context.registerReceiver(broadcastReceiver, intentFilter);
        userTracker.addCallback(secondaryHomeServiceExImpl$userChangedCallback$1, executor);
        updateEnabledAndBinding$1();
    }

    public void addCallback(OverviewProxyListener overviewProxyListener) {
        if (!this.connectionCallbacks.contains(overviewProxyListener)) {
            this.connectionCallbacks.add(overviewProxyListener);
        }
        overviewProxyListener.onConnectionChanged();
    }

    public final void disconnectFromSecondaryHomeService(String str) {
        Object objM10817constructorimpl;
        boolean z = this.bound;
        ISecondaryOverviewProxy iSecondaryOverviewProxy = this.secondaryOverviewProxy;
        StringBuilder sb = new StringBuilder("disconnectFromSecondaryHomeService bound?: ");
        sb.append(z);
        sb.append(" currentProxy: ");
        sb.append(iSecondaryOverviewProxy);
        sb.append(" disconnectReason: ");
        ExifInterface$$ExternalSyntheticOutline1.m(sb, str, TAG);
        if (this.bound) {
            try {
                this.context.unbindService(this.secondaryOverviewServiceConnection);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Log.w(TAG, "unbind gesture service failure, e = " + thM10818exceptionOrNullimpl);
            }
            this.bound = false;
        }
        ISecondaryOverviewProxy iSecondaryOverviewProxy2 = this.secondaryOverviewProxy;
        if (iSecondaryOverviewProxy2 != null) {
            iSecondaryOverviewProxy2.asBinder().unlinkToDeath(this.overviewServiceDeathRcpt, 0);
            this.secondaryOverviewProxy = null;
            notifyConnectionChanged$1();
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("SecondaryHomeService state:");
        printWriter.print("  isConnected=");
        printWriter.println(this.secondaryOverviewProxy != null);
        printWriter.print("  mIsEnabled=");
        printWriter.println(this.isEnabled);
        printWriter.print("  mQuickStepIntent=");
        printWriter.println(this.secondaryHomeServiceIntent);
        printWriter.print("  mBound=");
        printWriter.println(this.bound);
        printWriter.print("  mCurrentBoundedUserId=");
        printWriter.println(this.currentBoundedUserId);
        printWriter.print("  mConnectionBackoffAttempts=");
        printWriter.println(this.connectionBackoffAttempts);
    }

    public final ISecondaryOverviewProxy getProxy() {
        return this.secondaryOverviewProxy;
    }

    public final void internalConnectToCurrentUser$1(String str) {
        disconnectFromSecondaryHomeService(str);
        if (this.isEnabled) {
            if (!Process.myUserHandle().isSystem()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "SecondaryHomeService-->Cannot attempt connection, is not System user ");
                    return;
                }
                return;
            }
            String strCurrentProcessName = ActivityThread.currentProcessName();
            String strCurrentPackageName = ActivityThread.currentPackageName();
            if (strCurrentPackageName == null || !strCurrentPackageName.equals(strCurrentProcessName)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("Cannot attempt connection process:", strCurrentProcessName, " pkg:", strCurrentPackageName, "SecondaryHomeService-->"));
                    return;
                }
                return;
            }
            this.handler.removeCallbacks(this.connectionRunnable);
            try {
                this.bound = this.context.bindServiceAsUser(this.secondaryHomeServiceIntent, this.secondaryOverviewServiceConnection, 33554433, UserHandle.of(this.userTracker.getUserId()));
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "SecondaryHomeService-->".concat("internalConnectSecondaryHomeToCurrentUser currentUserId: " + this.userTracker.getUserId()));
                }
            } catch (SecurityException e) {
                Log.e(TAG, "Unable to bind because of security error", e);
            }
            if (this.bound) {
                this.handler.postDelayed(this.deferredConnectionCallback, 5000L);
            } else {
                retryConnectionWithBackoff$1();
            }
        }
    }

    public final void notifyConnectionChanged$1() {
        int size = this.connectionCallbacks.size() - 1;
        if (size < 0) {
            return;
        }
        this.connectionCallbacks.get(size).getClass();
        Status$$ExternalSyntheticBUOutline0.m();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final /* synthetic */ void removeCallback(Object obj) {
        if (obj == null) {
            removeCallback((OverviewProxyListener) null);
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }

    public final void retryConnectionWithBackoff$1() {
        if (this.handler.hasCallbacks(this.connectionRunnable)) {
            return;
        }
        float fScalb = Math.scalb(1000.0f, this.connectionBackoffAttempts);
        if (fScalb > 600000.0f) {
            fScalb = 600000.0f;
        }
        long j = (long) fScalb;
        this.handler.postDelayed(this.connectionRunnable, j);
        int i = this.connectionBackoffAttempts + 1;
        this.connectionBackoffAttempts = i;
        StringBuilder sb = new StringBuilder("Failed to connect on attempt ");
        sb.append(i);
        sb.append(" will try again in ");
        sb.append(j);
        ConstraintSet$$ExternalSyntheticOutline0.m(sb, "ms", TAG);
    }

    @Override // com.android.systemui.SecondaryHomeServiceEx
    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
        if (bundle != null) {
            bundle.putBinder(KEY_EXTRA_SECOND_SYSUI_PROXY, this.secondarySysUiProxy.asBinder());
        }
        ISecondaryOverviewProxy iSecondaryOverviewProxy = this.secondaryOverviewProxy;
        if (iSecondaryOverviewProxy == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "SecondaryHomeService-->setBundle fail for secondaryOverviewProxy is null");
                return;
            }
            return;
        }
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "SecondaryHomeService-->setBundle: call onInitialize");
            }
            iSecondaryOverviewProxy.onInitialize(this.bundle);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to call onInitialize() in setBundle=", e);
        }
    }

    public final void startConnectionToCurrentUser$1() {
        if (Intrinsics.areEqual(this.handler.getLooper(), Looper.myLooper())) {
            internalConnectToCurrentUser$1("startConnectionToCurrentUser");
        } else {
            this.handler.post(this.connectionRunnable);
        }
    }

    public final void updateEnabledAndBinding$1() {
        boolean z = this.context.getPackageManager().resolveServiceAsUser(this.secondaryHomeServiceIntent, ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE, this.userTracker.getUserId()) != null;
        this.isEnabled = z;
        Log.d(TAG, "updateEnabledState: mIsEnabled = " + z);
        startConnectionToCurrentUser$1();
    }

    public void removeCallback(OverviewProxyListener overviewProxyListener) {
        this.connectionCallbacks.remove(overviewProxyListener);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final /* synthetic */ void addCallback(Object obj) {
        if (obj == null) {
            addCallback((OverviewProxyListener) null);
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }
}
