package com.android.systemui.navigationbar;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.om.IOverlayManager;
import android.content.pm.PackageManager;
import android.content.res.ApkAssets;
import android.content.res.Resources;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.application.impl.OplusSystemUIApplicationUtils;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NavigationModeController implements Dumpable {
    public final Context mContext;
    public Context mCurrentUserContext;
    public final ArrayList mListeners = new ArrayList();
    public NavigationModeControllerEx mNavigationModeControllerEx;
    public final IOverlayManager mOverlayManager;
    public final AnonymousClass2 mReceiver;
    public final Executor mUiBgExecutor;
    public final UserTracker mUserTracker;
    public final UserTracker.Callback mUserTrackerCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.NavigationModeController$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ NavigationModeController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onOverlayChanged() throws Resources.NotFoundException {
            Log.d("NavigationModeController", "onOverlayChanged");
            this.this$0.updateCurrentInteractionMode(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ModeChangedListener {
        void onNavigationModeChanged(int i);
    }

    public NavigationModeController(Context context, ConfigurationController configurationController, UserTracker userTracker, Executor executor, Executor executor2, DumpManager dumpManager) throws Resources.NotFoundException {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserTrackerCallback = anonymousClass1;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.navigationbar.NavigationModeController.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) throws Resources.NotFoundException {
                Log.d("NavigationModeController", "ACTION_OVERLAY_CHANGED");
                Context currentUserContext = NavigationModeController.this.getCurrentUserContext();
                NavigationModeController.this.getNavigationModeControllerEx().updateNavStateFromMode(currentUserContext, NavigationModeController.getCurrentInteractionMode(currentUserContext));
                NavigationModeController.this.updateCurrentInteractionMode(true);
            }
        };
        this.mContext = context;
        this.mCurrentUserContext = context;
        this.mUserTracker = userTracker;
        userTracker.addCallback(anonymousClass1, executor);
        this.mOverlayManager = IOverlayManager.Stub.asInterface(ServiceManager.getService("overlay"));
        this.mUiBgExecutor = executor2;
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.OVERLAY_CHANGED");
        intentFilter.addDataScheme("package");
        intentFilter.addDataSchemeSpecificPart("android", 0);
        context.registerReceiverAsUser(broadcastReceiver, UserHandle.ALL, intentFilter, null, null);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass3);
        updateCurrentInteractionMode(false);
        if (OplusSystemUIApplicationUtils.isMainSystemUiThread()) {
            return;
        }
        LogUtil.e(LogUtil.TAG_NAVBAR, "NavigationModeController", "callers = " + Log.getStackTraceString(new Throwable()));
    }

    public static int getCurrentInteractionMode(Context context) throws Resources.NotFoundException {
        int integer = context.getResources().getInteger(R.integer.config_satellite_modem_image_switching_duration_millis);
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(integer, "getCurrentInteractionMode: mode=", " contextUser=");
        sbM.append(context.getUserId());
        Log.d("NavigationModeController", sbM.toString());
        return integer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NavigationModeControllerEx getNavigationModeControllerEx() {
        if (this.mNavigationModeControllerEx == null) {
            this.mNavigationModeControllerEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNavBarModeControllerEx();
        }
        return this.mNavigationModeControllerEx;
    }

    public final int addListener(ModeChangedListener modeChangedListener) {
        this.mListeners.add(modeChangedListener);
        return getCurrentInteractionMode(this.mCurrentUserContext);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        String strJoin;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("NavigationModeController:", "  mode=", printWriter);
        sbM.append(getCurrentInteractionMode(this.mCurrentUserContext));
        printWriter.println(sbM.toString());
        try {
            strJoin = String.join(", ", this.mOverlayManager.getDefaultOverlayPackages());
        } catch (RemoteException unused) {
            strJoin = "failed_to_fetch";
        }
        ActionReceiver$$ExternalSyntheticOutline1.m("  defaultOverlays=", strJoin, printWriter);
        dumpAssetPaths(this.mCurrentUserContext);
    }

    public final void dumpAssetPaths(Context context) {
        Log.d("NavigationModeController", "  contextUser=" + this.mCurrentUserContext.getUserId());
        Log.d("NavigationModeController", "  assetPaths=");
        for (ApkAssets apkAssets : context.getResources().getAssets().getApkAssets()) {
            Log.d("NavigationModeController", "    " + apkAssets.getDebugName());
        }
    }

    public Context getCurrentUserContext() {
        int userId = this.mUserTracker.getUserId();
        Log.d("NavigationModeController", "getCurrentUserContext: contextUser=" + this.mContext.getUserId() + " currentUser=" + userId);
        int userId2 = this.mContext.getUserId();
        Context context = this.mContext;
        if (userId2 == userId) {
            return context;
        }
        try {
            return context.createPackageContextAsUser(context.getPackageName(), 0, UserHandle.of(userId));
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("NavigationModeController", "Failed to create package context", e);
            return this.mContext;
        }
    }

    public boolean getImeDrawsImeNavBar() {
        return this.mCurrentUserContext.getResources().getBoolean(R.bool.config_preferenceFragmentClipToPadding);
    }

    public final void removeListener(ModeChangedListener modeChangedListener) {
        this.mListeners.remove(modeChangedListener);
    }

    public final void updateCurrentInteractionMode(boolean z) throws Resources.NotFoundException {
        if (!OplusSystemUIApplicationUtils.isMainSystemUiThread()) {
            LogUtil.e(LogUtil.TAG_NAVBAR, "NavigationModeController", "updateCurrentInteractionMode: Skipping due to non-primary user");
            return;
        }
        Trace.beginSection("NMC#updateCurrentInteractionMode");
        Context currentUserContext = getCurrentUserContext();
        this.mCurrentUserContext = currentUserContext;
        int currentInteractionMode = getCurrentInteractionMode(currentUserContext);
        Executor executor = this.mUiBgExecutor;
        NavigationModeController$$ExternalSyntheticLambda0 navigationModeController$$ExternalSyntheticLambda0 = new NavigationModeController$$ExternalSyntheticLambda0();
        navigationModeController$$ExternalSyntheticLambda0.f$0 = this;
        navigationModeController$$ExternalSyntheticLambda0.f$1 = currentInteractionMode;
        VarHandle.storeStoreFence();
        executor.execute(navigationModeController$$ExternalSyntheticLambda0);
        Log.d("NavigationModeController", "updateCurrentInteractionMode: mode=" + currentInteractionMode);
        dumpAssetPaths(this.mCurrentUserContext);
        if (z) {
            for (int i = 0; i < this.mListeners.size(); i++) {
                ((ModeChangedListener) this.mListeners.get(i)).onNavigationModeChanged(currentInteractionMode);
            }
        }
        Trace.endSection();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.NavigationModeController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ NavigationModeController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) throws Resources.NotFoundException {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "onUserChanged: ", "NavigationModeController");
            this.this$0.updateCurrentInteractionMode(true);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    public int getCurrentInteractionMode() {
        Context currentUserContext = getCurrentUserContext();
        this.mCurrentUserContext = currentUserContext;
        if (currentUserContext != null) {
            return getCurrentInteractionMode(currentUserContext);
        }
        return 0;
    }

    public final void updateCurrentInteractionMode(int i) {
        if (!OplusSystemUIApplicationUtils.isMainSystemUiThread()) {
            LogUtil.e(LogUtil.TAG_NAVBAR, "NavigationModeController", "updateCurrentInteractionMode: Skipping due to non-primary user");
            return;
        }
        Log.d("NavigationModeController", "updateCurrentInteractionMode: mode=" + i + " from NavBarController");
        for (int i2 = 0; i2 < this.mListeners.size(); i2++) {
            ((ModeChangedListener) this.mListeners.get(i2)).onNavigationModeChanged(i);
        }
    }
}
