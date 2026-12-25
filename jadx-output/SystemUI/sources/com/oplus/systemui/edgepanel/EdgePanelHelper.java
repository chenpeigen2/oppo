package com.oplus.systemui.edgepanel;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.oplus.dispatch.OCDHandler;
import com.oplus.dispatch.QueueAttr;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.NoSuchElementException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class EdgePanelHelper implements Dumpable {
    public final EdgePanelHelper$$ExternalSyntheticLambda0 mBindService;
    public int mConnectionBackoffAttempts;
    public final Context mContext;
    public final AnonymousClass2 mDeviceProvisionedCallback;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final String mEdgePanelAction;
    public IBinder mEdgePanelBinder;
    public final AnonymousClass1 mEdgePanelConnection;
    public final EdgePanelHelper$$ExternalSyntheticLambda1 mEdgePanelDeathRcpt;
    public final OCDHandler mHandler;
    public final Intent mIntent;
    public final AnonymousClass3 mMultiUserListener;
    public int mRebindCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.edgepanel.EdgePanelHelper$1, reason: invalid class name */
    public final class AnonymousClass1 implements ServiceConnection {
        public /* synthetic */ EdgePanelHelper this$0;

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "onBindingDied() componentName = " + componentName);
            }
            this.this$0.rebindService();
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "onNullBinding() componentName = " + componentName);
            }
            this.this$0.rebindService();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "onServiceConnected()");
            }
            EdgePanelHelper edgePanelHelper = this.this$0;
            edgePanelHelper.mEdgePanelBinder = iBinder;
            edgePanelHelper.mRebindCount = 0;
            try {
                iBinder.linkToDeath(edgePanelHelper.mEdgePanelDeathRcpt, 0);
            } catch (RemoteException e) {
                LogUtil.e(LogUtil.TAG_EP, "EdgePanelHelper", "Lost connection to launcher service " + e.getMessage(), e);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "onServiceDisconnected() componentName = " + componentName);
            }
            this.this$0.rebindService();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.edgepanel.EdgePanelHelper$2, reason: invalid class name */
    public final class AnonymousClass2 implements DeviceProvisionedController.DeviceProvisionedListener {
        public /* synthetic */ EdgePanelHelper this$0;

        @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
        public final void onUserSetupChanged() {
            EdgePanelHelper edgePanelHelper = this.this$0;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "onUserSetupChanged() current userId = " + KeyguardUpdateMonitor.getCurrentUser());
            }
            if (((DeviceProvisionedControllerImpl) edgePanelHelper.mDeviceProvisionedController).isCurrentUserSetup()) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "onUserSetupChanged() user has setup and execute bind service");
                }
                edgePanelHelper.mHandler.postDelayed(edgePanelHelper.mBindService, 1000L);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.edgepanel.EdgePanelHelper$3, reason: invalid class name */
    public final class AnonymousClass3 implements IMultiUserListener {
        public /* synthetic */ EdgePanelHelper this$0;

        @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
        public final void onSwitched(int i) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "onUserSwitched()");
            }
        }

        @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
        public final void onUnlocked() {
            EdgePanelHelper edgePanelHelper = this.this$0;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "onUnlocked() user switch complete");
            }
            if (edgePanelHelper.mConnectionBackoffAttempts != 0) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "onUnlocked() clear delay and bind service now");
                }
                edgePanelHelper.mConnectionBackoffAttempts = 0;
                edgePanelHelper.mHandler.removeCallbacksAndMessages((Object) null);
                edgePanelHelper.mHandler.post(edgePanelHelper.mBindService);
            }
        }
    }

    public EdgePanelHelper(Context context) {
        EdgePanelHelper$$ExternalSyntheticLambda0 edgePanelHelper$$ExternalSyntheticLambda0 = new EdgePanelHelper$$ExternalSyntheticLambda0();
        edgePanelHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBindService = edgePanelHelper$$ExternalSyntheticLambda0;
        this.mDeviceProvisionedController = (DeviceProvisionedController) Dependency.sDependency.getDependencyInner(DeviceProvisionedController.class);
        EdgePanelHelper$$ExternalSyntheticLambda1 edgePanelHelper$$ExternalSyntheticLambda1 = new EdgePanelHelper$$ExternalSyntheticLambda1();
        edgePanelHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEdgePanelDeathRcpt = edgePanelHelper$$ExternalSyntheticLambda1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEdgePanelConnection = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceProvisionedCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMultiUserListener = anonymousClass3;
        this.mContext = context;
        String string = context.getString(R.string.edge_panel_action);
        this.mEdgePanelAction = string;
        if (string.isEmpty()) {
            this.mIntent = null;
        } else {
            Intent intent = new Intent(string);
            this.mIntent = intent;
            intent.setPackage(context.getString(R.string.edge_panel_smartsidebar_package));
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "Check if FloatAssist need to enabled");
            }
        }
        this.mHandler = new OCDHandler(OplusThreadFactoryImpl.INSTANCE.buildOCDMessageQueue("EdgePanelHelper", QueueAttr.QUEUE_BG_TIME));
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("EdgePanelHelper state:");
        printWriter.print("  mConnectionBackoffAttempts=");
        printWriter.println(this.mConnectionBackoffAttempts);
        printWriter.print("  isCurrentUserSetup=");
        printWriter.println(((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isCurrentUserSetup());
        printWriter.print("  isConnected=");
        printWriter.println(this.mEdgePanelBinder != null);
        printWriter.print("  mEdgePanelIntent=");
        printWriter.println(this.mIntent);
    }

    public final void rebindService() {
        if (this.mEdgePanelAction.isEmpty()) {
            return;
        }
        this.mRebindCount++;
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mRebindCount, LogUtil.TAG_EP, "EdgePanelHelper", new StringBuilder("rebindService: mRebindCount = "));
        }
        if (this.mRebindCount >= 30) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "rebindService: mRebindCount beyond upper limit 30");
                return;
            }
            return;
        }
        OCDHandler oCDHandler = this.mHandler;
        EdgePanelHelper$$ExternalSyntheticLambda0 edgePanelHelper$$ExternalSyntheticLambda0 = this.mBindService;
        if (oCDHandler.hasCallbacks(edgePanelHelper$$ExternalSyntheticLambda0)) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "rebindService: post connection runnable after 2000ms");
        }
        this.mHandler.postDelayed(edgePanelHelper$$ExternalSyntheticLambda0, 2000L);
    }

    public final void unbindService() {
        if (this.mEdgePanelAction.isEmpty()) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "unbindService");
        }
        MultiUserManager.getInstance().removeListener(this.mMultiUserListener);
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) this.mDeviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.removeCallback((DeviceProvisionedController.DeviceProvisionedListener) this.mDeviceProvisionedCallback);
        IBinder iBinder = this.mEdgePanelBinder;
        if (iBinder != null) {
            try {
                iBinder.unlinkToDeath(this.mEdgePanelDeathRcpt, 0);
            } catch (NoSuchElementException e) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "unbindService: e = " + e.getMessage());
                }
            }
            Context context = this.mContext;
            if (context != null) {
                try {
                    context.unbindService(this.mEdgePanelConnection);
                } catch (Exception unused) {
                    Log.w("EdgePanelHelper", "Service is killed or unbind.");
                }
            }
            this.mEdgePanelBinder = null;
        }
    }
}
