package com.oplus.keyguard.security.view;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import android.widget.ScrollView;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.keyguard.IKeyguardLockDeadMsgService;
import com.oplus.keyguard.IKeyguardLockDeadMsgServiceCallback;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKgdLockdeadMsgViewController {
    private static final String CATEGORY = "OplusKgdLockdeadMsgRemoteView";
    public static final Companion Companion = new Companion();
    public static final String FIND_PHONE_PACKAGE = "com.coloros.findmyphone";
    private static final ComponentName REMOTE_VIEW_SERVICE = new ComponentName(FIND_PHONE_PACKAGE, "com.coloros.findmyphone.FindLockdeadMsgRemoteViewService");
    public static final String SERVICE_ACTION = "com.oplus.findmyphone.ACTION_LOCKDEAD_MSG_REMOTE_VIEW_SERVICE";
    private static final String TAG = "OplusKgdLockdeadMsgRemoteView";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile OplusKgdLockdeadMsgViewController instance;
    private IKeyguardLockDeadMsgService bind;
    private final Context context;
    private View customizedLockDeadMsgView;
    private View defaultLockDeadMsgView;
    private final IKeyguardLockDeadMsgServiceCallback.Stub keyguardLockDeadMsgServiceCallback;
    private ViewGroup parentView;
    private final ScreenLifecycle.Observer screenObserver;
    private final ServiceConnection serviceConnection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final synchronized OplusKgdLockdeadMsgViewController getInstance(Context context) {
            OplusKgdLockdeadMsgViewController oplusKgdLockdeadMsgViewController;
            try {
                if (OplusKgdLockdeadMsgViewController.instance == null) {
                    OplusKgdLockdeadMsgViewController.instance = new OplusKgdLockdeadMsgViewController(context);
                }
                oplusKgdLockdeadMsgViewController = OplusKgdLockdeadMsgViewController.instance;
                oplusKgdLockdeadMsgViewController.getClass();
            } catch (Throwable th) {
                throw th;
            }
            return oplusKgdLockdeadMsgViewController;
        }

        public final boolean isFindPhoneSupportCustomLockDeadMsg(Context context) {
            return !context.getPackageManager().queryIntentServices(new Intent(OplusKgdLockdeadMsgViewController.SERVICE_ACTION).setPackage(OplusKgdLockdeadMsgViewController.FIND_PHONE_PACKAGE), 0).isEmpty();
        }

        public final boolean shouldShowLockDeadMsgView(KeyguardSecurityModel.SecurityMode securityMode, Context context) {
            boolean z = securityMode == KeyguardSecurityModel.SecurityMode.LOCK_DEAD;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("showLockDeadView = ", "OplusKgdLockdeadMsgRemoteView-->", "SystemUi--Keyguard", z);
            }
            return z;
        }
    }

    public OplusKgdLockdeadMsgViewController(Context context) {
        this.context = context;
        OplusKgdLockdeadMsgViewController$screenObserver$1 oplusKgdLockdeadMsgViewController$screenObserver$1 = new OplusKgdLockdeadMsgViewController$screenObserver$1();
        oplusKgdLockdeadMsgViewController$screenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenObserver = oplusKgdLockdeadMsgViewController$screenObserver$1;
        this.keyguardLockDeadMsgServiceCallback = new IKeyguardLockDeadMsgServiceCallback.Stub() { // from class: com.oplus.keyguard.security.view.OplusKgdLockdeadMsgViewController$keyguardLockDeadMsgServiceCallback$1
            @Override // com.oplus.keyguard.IKeyguardLockDeadMsgServiceCallback.Stub, android.os.IInterface
            public IBinder asBinder() {
                return this;
            }

            @Override // com.oplus.keyguard.IKeyguardLockDeadMsgServiceCallback
            public void updateLockDeadRemoteView(Bundle bundle) {
                KgdLogUtil.i("OplusKgdLockdeadMsgRemoteView", "updateLockDeadRemoteView");
                if (this.this$0.parentView == null) {
                    KgdLogUtil.e("OplusKgdLockdeadMsgRemoteView", "update lock dead remote view fail, parentView is null");
                }
                OplusKgdLockdeadMsgViewController oplusKgdLockdeadMsgViewController = this.this$0;
                OplusKgdLockdeadMsgViewController$keyguardLockDeadMsgServiceCallback$1$updateLockDeadRemoteView$1 oplusKgdLockdeadMsgViewController$keyguardLockDeadMsgServiceCallback$1$updateLockDeadRemoteView$1 = new OplusKgdLockdeadMsgViewController$keyguardLockDeadMsgServiceCallback$1$updateLockDeadRemoteView$1();
                oplusKgdLockdeadMsgViewController$keyguardLockDeadMsgServiceCallback$1$updateLockDeadRemoteView$1.this$0 = oplusKgdLockdeadMsgViewController;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(oplusKgdLockdeadMsgViewController$keyguardLockDeadMsgServiceCallback$1$updateLockDeadRemoteView$1);
            }
        };
        OplusKgdLockdeadMsgViewController$serviceConnection$1 oplusKgdLockdeadMsgViewController$serviceConnection$1 = new OplusKgdLockdeadMsgViewController$serviceConnection$1();
        oplusKgdLockdeadMsgViewController$serviceConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.serviceConnection = oplusKgdLockdeadMsgViewController$serviceConnection$1;
    }

    public final void attachLockDeadView(ViewGroup viewGroup) {
        this.parentView = viewGroup;
        this.defaultLockDeadMsgView = viewGroup.findViewById(R.id.kgd_lockdead_msg);
        if (this.bind == null && Companion.isFindPhoneSupportCustomLockDeadMsg(this.context)) {
            bindCustomizedLockDeadViewService();
        } else {
            showLockDeadView(viewGroup);
        }
    }

    public final void bindCustomizedLockDeadViewService() {
        try {
            this.context.bindService(UtilsKt$$ExternalSyntheticOutline0.m(SERVICE_ACTION, FIND_PHONE_PACKAGE), this.serviceConnection, 705691841);
        } catch (RemoteException e) {
            KgdLogUtil.e("OplusKgdLockdeadMsgRemoteView", "bindCustomizedLockDeadViewService failed", e);
        }
    }

    public final void showLockDeadView(ViewGroup viewGroup) {
        Object objM10817constructorimpl;
        RemoteViews remoteViewsApplyRemoteView;
        ScrollView scrollView = (ScrollView) viewGroup.findViewById(R.id.kgd_lockdead_msg_container);
        View viewApply = null;
        if (scrollView != null) {
            scrollView.removeAllViews();
        } else {
            scrollView = null;
        }
        try {
            IKeyguardLockDeadMsgService iKeyguardLockDeadMsgService = this.bind;
            if (iKeyguardLockDeadMsgService != null && (remoteViewsApplyRemoteView = iKeyguardLockDeadMsgService.applyRemoteView("OplusKgdLockdeadMsgRemoteView", new Bundle())) != null) {
                viewApply = remoteViewsApplyRemoteView.apply(this.context, null);
            }
            this.customizedLockDeadMsgView = viewApply;
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("getRemoteViews error: ", thM10818exceptionOrNullimpl.getMessage(), "OplusKgdLockdeadMsgRemoteView");
        } else if (this.customizedLockDeadMsgView != null) {
            View view = this.defaultLockDeadMsgView;
            if (view != null) {
                view.setVisibility(8);
            }
            if (scrollView != null) {
                scrollView.addView(this.customizedLockDeadMsgView);
                return;
            }
            return;
        }
        View view2 = this.defaultLockDeadMsgView;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    public final void unbindCustomizedLockDeadViewService() {
        KgdLogUtil.i("OplusKgdLockdeadMsgRemoteView", "unbindCustomizedLockDeadViewService");
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).removeObserver(this.screenObserver);
        IKeyguardLockDeadMsgService iKeyguardLockDeadMsgService = this.bind;
        if (iKeyguardLockDeadMsgService != null) {
            iKeyguardLockDeadMsgService.unregisterKeyguardLockDeadMsgServiceCallback(this.keyguardLockDeadMsgServiceCallback);
        }
        try {
            this.context.unbindService(this.serviceConnection);
        } catch (RemoteException e) {
            KgdLogUtil.e("OplusKgdLockdeadMsgRemoteView", "unbindCustomizedLockDeadViewService failed", e);
        }
        this.bind = null;
    }
}
