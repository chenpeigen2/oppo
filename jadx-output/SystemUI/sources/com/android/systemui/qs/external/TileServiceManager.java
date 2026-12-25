package com.android.systemui.qs.external;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.IBinder;
import android.service.quicksettings.IQSTileService;
import android.util.Log;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.qs.external.TileLifecycleManager;
import com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class TileServiceManager {
    static final String PREFS_FILE = "CustomTileModes";
    public boolean mBindAllowed;
    public boolean mBindRequested;
    public boolean mBound;
    public final CustomTileAddedRepository mCustomTileAddedRepository;
    public final Handler mHandler;
    public boolean mJustBound;
    final Runnable mJustBoundOver;
    public long mLastUpdate;
    public int mPriority;
    public final TileServices mServices;
    public boolean mShowingDialog;
    public final TileLifecycleManager mStateManager;
    public final AnonymousClass1 mUnbind;
    public final AnonymousClass3 mUninstallReceiver;
    public final UserTracker mUserTracker;
    public boolean mPendingBind = true;
    public boolean mStarted = false;
    public final AtomicBoolean mListeningFromRequest = new AtomicBoolean(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.external.TileServiceManager$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ TileServiceManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    TileServiceManager tileServiceManager = this.this$0;
                    boolean z = tileServiceManager.mBound;
                    if (z && !tileServiceManager.mBindRequested) {
                        if (!z) {
                            Log.e("TileServiceManager", "Service not bound");
                            break;
                        } else {
                            tileServiceManager.mBound = false;
                            tileServiceManager.mJustBound = false;
                            tileServiceManager.mStateManager.executeSetBindService(false);
                            break;
                        }
                    }
                    break;
                default:
                    TileServiceManager tileServiceManager2 = this.this$0;
                    tileServiceManager2.mJustBound = false;
                    tileServiceManager2.mServices.recalculateBindAllowance();
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.BroadcastReceiver, com.android.systemui.qs.external.TileServiceManager$3] */
    public TileServiceManager(TileServices tileServices, Handler handler, UserTracker userTracker, CustomTileAddedRepository customTileAddedRepository, TileLifecycleManager tileLifecycleManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUnbind = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mJustBoundOver = anonymousClass12;
        ?? r0 = new BroadcastReceiver() { // from class: com.android.systemui.qs.external.TileServiceManager.3
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if ("android.intent.action.PACKAGE_REMOVED".equals(intent.getAction())) {
                    String encodedSchemeSpecificPart = intent.getData().getEncodedSchemeSpecificPart();
                    ComponentName component = TileServiceManager.this.mStateManager.getComponent();
                    if (Objects.equals(encodedSchemeSpecificPart, component.getPackageName())) {
                        if (intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                            for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentServicesAsUser(UtilsKt$$ExternalSyntheticOutline0.m("android.service.quicksettings.action.QS_TILE", encodedSchemeSpecificPart), 0, TileServiceManager.this.mUserTracker.getUserId())) {
                                if (Objects.equals(resolveInfo.serviceInfo.packageName, component.getPackageName()) && Objects.equals(resolveInfo.serviceInfo.name, component.getClassName())) {
                                    TileServiceManager.this.mServices.onPackageReplace(component);
                                    return;
                                }
                            }
                        }
                        TileServiceManager.this.mServices.getHost().removeTile(CustomTile.toSpec(component));
                    }
                }
            }
        };
        this.mUninstallReceiver = r0;
        this.mServices = tileServices;
        this.mHandler = handler;
        this.mStateManager = tileLifecycleManager;
        this.mUserTracker = userTracker;
        this.mCustomTileAddedRepository = customTileAddedRepository;
        TileServiceManager$$ExternalSyntheticLambda0 tileServiceManager$$ExternalSyntheticLambda0 = new TileServiceManager$$ExternalSyntheticLambda0();
        tileServiceManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        tileLifecycleManager.setServiceConnectedListener(tileServiceManager$$ExternalSyntheticLambda0);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        tileServices.getContext();
        ((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class)).registerReceiver(r0, intentFilter, null, userTracker.getUserHandle());
    }

    public final void bindService() {
        if (this.mBound) {
            Log.e("TileServiceManager", "Service already bound");
            return;
        }
        TileLifecycleManager tileLifecycleManager = this.mStateManager;
        if (!tileLifecycleManager.isBound()) {
            this.mPendingBind = true;
        }
        this.mBound = true;
        this.mJustBound = true;
        this.mHandler.postDelayed(this.mJustBoundOver, 5000L);
        tileLifecycleManager.executeSetBindService(true);
    }

    public int getBindPriority() {
        return this.mPriority;
    }

    public IQSTileService getTileService() {
        return this.mStateManager;
    }

    public IBinder getToken() {
        return this.mStateManager.getToken();
    }

    public void setBindAllowed(boolean z) {
        boolean z2;
        if (this.mBindAllowed == z) {
            return;
        }
        this.mBindAllowed = z;
        if (z || !(z2 = this.mBound)) {
            if (z && this.mBindRequested && !this.mBound) {
                bindService();
                return;
            }
            return;
        }
        if (!z2) {
            Log.e("TileServiceManager", "Service not bound");
            return;
        }
        this.mBound = false;
        this.mJustBound = false;
        this.mStateManager.executeSetBindService(false);
    }

    public void setBindRequested(boolean z) {
        if (this.mBindRequested == z) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("setBindRequested return with same value :", "TileServiceManager", z);
            return;
        }
        this.mBindRequested = z;
        boolean z2 = this.mBindAllowed;
        AnonymousClass1 anonymousClass1 = this.mUnbind;
        Handler handler = this.mHandler;
        if (z2 && z && !this.mBound) {
            handler.removeCallbacks(anonymousClass1);
            bindService();
        } else {
            StringBuilder sb = new StringBuilder("setBindRequested:recalculateBindAllowance() ");
            sb.append(this.mBindAllowed);
            sb.append(",");
            sb.append(this.mBindRequested);
            sb.append(",");
            ChildHelper$$ExternalSyntheticOutline0.m("TileServiceManager", sb, this.mBound);
            this.mServices.recalculateBindAllowance();
        }
        if (!this.mBound || this.mBindRequested) {
            return;
        }
        handler.postDelayed(anonymousClass1, 30000L);
    }

    public void setLastUpdate(long j) {
        this.mLastUpdate = j;
        if (this.mBound) {
            TileLifecycleManager tileLifecycleManager = this.mStateManager;
            if (tileLifecycleManager.isActiveTile()) {
                tileLifecycleManager.onStopListening();
                setBindRequested(false);
            }
        }
        this.mServices.recalculateBindAllowance();
    }

    public void setShowingDialog(boolean z) {
        this.mShowingDialog = z;
    }

    public void setTileChangeListener(TileLifecycleManager.TileChangeListener tileChangeListener) {
        this.mStateManager.setTileChangeListener(tileChangeListener);
    }
}
