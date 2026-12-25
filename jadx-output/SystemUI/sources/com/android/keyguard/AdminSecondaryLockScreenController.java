package com.android.keyguard;

import android.annotation.Nullable;
import android.app.admin.IKeyguardCallback;
import android.app.admin.IKeyguardClient;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.util.NoSuchElementException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AdminSecondaryLockScreenController {
    public final IKeyguardCallback mCallback;
    public IKeyguardClient mClient;
    public final AnonymousClass1 mConnection;
    public final Context mContext;
    public final Handler mHandler;
    public final KeyguardSecurityContainerController.AnonymousClass3 mKeyguardCallback;
    public final AdminSecondaryLockScreenController$$ExternalSyntheticLambda0 mKeyguardClientDeathRecipient;
    public final KeyguardSecurityContainer mParent;
    public final SelectedUserInteractor mSelectedUserInteractor;

    @VisibleForTesting
    protected SurfaceHolder.Callback mSurfaceHolderCallback;
    public final KeyguardUpdateMonitorCallback mUpdateCallback;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public final AdminSecurityView mView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.AdminSecondaryLockScreenController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ServiceConnection {
        public /* synthetic */ AdminSecondaryLockScreenController this$0;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            this.this$0.mClient = IKeyguardClient.Stub.asInterface(iBinder);
            if (this.this$0.mView.isAttachedToWindow()) {
                AdminSecondaryLockScreenController adminSecondaryLockScreenController = this.this$0;
                if (adminSecondaryLockScreenController.mClient != null) {
                    AdminSecondaryLockScreenController.m5120$$Nest$monSurfaceReady(adminSecondaryLockScreenController);
                    try {
                        iBinder.linkToDeath(this.this$0.mKeyguardClientDeathRecipient, 0);
                    } catch (RemoteException e) {
                        Log.e("AdminSecondaryLockScreenController", "Lost connection to secondary lockscreen service", e);
                        AdminSecondaryLockScreenController adminSecondaryLockScreenController2 = this.this$0;
                        adminSecondaryLockScreenController2.dismiss(adminSecondaryLockScreenController2.mSelectedUserInteractor.getSelectedUserId());
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.this$0.mClient = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.AdminSecondaryLockScreenController$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass2 extends IKeyguardCallback.Stub {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDismiss$0() {
            AdminSecondaryLockScreenController.this.dismiss(UserHandle.getCallingUserId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRemoteContentReady$1() {
            AdminSecondaryLockScreenController adminSecondaryLockScreenController = AdminSecondaryLockScreenController.this;
            adminSecondaryLockScreenController.dismiss(adminSecondaryLockScreenController.mSelectedUserInteractor.getSelectedUserId());
        }

        public void onDismiss() {
            Handler handler = AdminSecondaryLockScreenController.this.mHandler;
            if (handler != null) {
                AdminSecondaryLockScreenController$2$$ExternalSyntheticLambda0 adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0 = new AdminSecondaryLockScreenController$2$$ExternalSyntheticLambda0(0);
                adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0);
            }
        }

        public void onRemoteContentReady(@Nullable SurfaceControlViewHost.SurfacePackage surfacePackage) {
            Handler handler = AdminSecondaryLockScreenController.this.mHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            AdminSecondaryLockScreenController adminSecondaryLockScreenController = AdminSecondaryLockScreenController.this;
            if (surfacePackage != null) {
                adminSecondaryLockScreenController.mView.setChildSurfacePackage(surfacePackage);
                return;
            }
            Handler handler2 = adminSecondaryLockScreenController.mHandler;
            if (handler2 != null) {
                AdminSecondaryLockScreenController$2$$ExternalSyntheticLambda0 adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0 = new AdminSecondaryLockScreenController$2$$ExternalSyntheticLambda0(1);
                adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                handler2.post(adminSecondaryLockScreenController$2$$ExternalSyntheticLambda0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.AdminSecondaryLockScreenController$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ AdminSecondaryLockScreenController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSecondaryLockscreenRequirementChanged(int i) {
            AdminSecondaryLockScreenController adminSecondaryLockScreenController = this.this$0;
            if (((Intent) adminSecondaryLockScreenController.mUpdateMonitor.mSecondaryLockscreenRequirement.get(Integer.valueOf(i))) == null) {
                adminSecondaryLockScreenController.dismiss(i);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.AdminSecondaryLockScreenController$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass4 implements SurfaceHolder.Callback {
        public /* synthetic */ AdminSecondaryLockScreenController this$0;

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            int selectedUserId = this.this$0.mSelectedUserInteractor.getSelectedUserId();
            AdminSecondaryLockScreenController adminSecondaryLockScreenController = this.this$0;
            adminSecondaryLockScreenController.mUpdateMonitor.registerCallback(adminSecondaryLockScreenController.mUpdateCallback);
            AdminSecondaryLockScreenController adminSecondaryLockScreenController2 = this.this$0;
            if (adminSecondaryLockScreenController2.mClient != null) {
                AdminSecondaryLockScreenController.m5120$$Nest$monSurfaceReady(adminSecondaryLockScreenController2);
            }
            Handler handler = this.this$0.mHandler;
            if (handler == null) {
                return;
            }
            AdminSecondaryLockScreenController$4$$ExternalSyntheticLambda0 adminSecondaryLockScreenController$4$$ExternalSyntheticLambda0 = new AdminSecondaryLockScreenController$4$$ExternalSyntheticLambda0();
            adminSecondaryLockScreenController$4$$ExternalSyntheticLambda0.f$0 = this;
            adminSecondaryLockScreenController$4$$ExternalSyntheticLambda0.f$1 = selectedUserId;
            VarHandle.storeStoreFence();
            handler.postDelayed(adminSecondaryLockScreenController$4$$ExternalSyntheticLambda0, 500L);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            AdminSecondaryLockScreenController adminSecondaryLockScreenController = this.this$0;
            adminSecondaryLockScreenController.mUpdateMonitor.removeCallback(adminSecondaryLockScreenController.mUpdateCallback);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class AdminSecurityView extends SurfaceView {
        public SurfaceHolder.Callback mSurfaceHolderCallback;

        @Override // android.view.SurfaceView, android.view.View
        public final void onAttachedToWindow() {
            super.onAttachedToWindow();
            getHolder().addCallback(this.mSurfaceHolderCallback);
        }

        @Override // android.view.SurfaceView, android.view.View
        public final void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            getHolder().removeCallback(this.mSurfaceHolderCallback);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public class Factory {
        public final Context mContext;
        public final Handler mHandler;
        public final KeyguardSecurityContainer mParent;
        public final SelectedUserInteractor mSelectedUserInteractor;
        public final KeyguardUpdateMonitor mUpdateMonitor;

        public Factory(Context context, KeyguardSecurityContainer keyguardSecurityContainer, KeyguardUpdateMonitor keyguardUpdateMonitor, Handler handler, SelectedUserInteractor selectedUserInteractor) {
            this.mContext = context;
            this.mParent = keyguardSecurityContainer;
            this.mUpdateMonitor = keyguardUpdateMonitor;
            this.mHandler = handler;
            this.mSelectedUserInteractor = selectedUserInteractor;
        }
    }

    /* renamed from: -$$Nest$monSurfaceReady, reason: not valid java name */
    public static void m5120$$Nest$monSurfaceReady(AdminSecondaryLockScreenController adminSecondaryLockScreenController) {
        try {
            IBinder hostToken = adminSecondaryLockScreenController.mView.getHostToken();
            if (hostToken != null) {
                adminSecondaryLockScreenController.mClient.onCreateKeyguardSurface(hostToken, adminSecondaryLockScreenController.mCallback);
            } else {
                adminSecondaryLockScreenController.hide();
            }
        } catch (RemoteException e) {
            Log.e("AdminSecondaryLockScreenController", "Error in onCreateKeyguardSurface", e);
            adminSecondaryLockScreenController.dismiss(adminSecondaryLockScreenController.mSelectedUserInteractor.getSelectedUserId());
        }
    }

    public AdminSecondaryLockScreenController(Context context, KeyguardSecurityContainer keyguardSecurityContainer, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardSecurityContainerController.AnonymousClass3 anonymousClass3, Handler handler, SelectedUserInteractor selectedUserInteractor) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConnection = anonymousClass1;
        AdminSecondaryLockScreenController$$ExternalSyntheticLambda0 adminSecondaryLockScreenController$$ExternalSyntheticLambda0 = new AdminSecondaryLockScreenController$$ExternalSyntheticLambda0();
        adminSecondaryLockScreenController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardClientDeathRecipient = adminSecondaryLockScreenController$$ExternalSyntheticLambda0;
        this.mCallback = new AnonymousClass2();
        AnonymousClass3 anonymousClass32 = new AnonymousClass3();
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateCallback = anonymousClass32;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSurfaceHolderCallback = anonymousClass4;
        this.mContext = context;
        this.mHandler = handler;
        this.mParent = keyguardSecurityContainer;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardCallback = anonymousClass3;
        SurfaceHolder.Callback callback = this.mSurfaceHolderCallback;
        AdminSecurityView adminSecurityView = new AdminSecurityView(context);
        adminSecurityView.mSurfaceHolderCallback = callback;
        adminSecurityView.setZOrderOnTop(true);
        this.mView = adminSecurityView;
        adminSecurityView.setId(View.generateViewId());
        this.mSelectedUserInteractor = selectedUserInteractor;
    }

    public final void dismiss(int i) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (this.mView.isAttachedToWindow() && i == this.mSelectedUserInteractor.getSelectedUserId()) {
            hide();
            KeyguardSecurityContainerController.AnonymousClass3 anonymousClass3 = this.mKeyguardCallback;
            if (anonymousClass3 != null) {
                anonymousClass3.dismiss(true, i, true, KeyguardSecurityModel.SecurityMode.Invalid);
            }
        }
    }

    public final void hide() {
        AdminSecurityView adminSecurityView = this.mView;
        if (adminSecurityView.isAttachedToWindow()) {
            this.mParent.removeView(adminSecurityView);
        }
        IKeyguardClient iKeyguardClient = this.mClient;
        if (iKeyguardClient != null) {
            try {
                iKeyguardClient.asBinder().unlinkToDeath(this.mKeyguardClientDeathRecipient, 0);
            } catch (NoSuchElementException unused) {
                Log.w("AdminSecondaryLockScreenController", "IKeyguardClient death recipient already released");
            }
            this.mContext.unbindService(this.mConnection);
            this.mClient = null;
        }
    }
}
