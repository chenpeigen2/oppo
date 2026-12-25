package com.oplus.keyguard.security.view;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.view.ViewGroup;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.keyguard.IKeyguardLockDeadMsgService;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdLockdeadMsgViewController$serviceConnection$1 implements ServiceConnection {
    public /* synthetic */ OplusKgdLockdeadMsgViewController this$0;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        KgdLogUtil.i("OplusKgdLockdeadMsgRemoteView", "onServiceConnected");
        this.this$0.bind = IKeyguardLockDeadMsgService.Stub.asInterface(iBinder);
        IKeyguardLockDeadMsgService iKeyguardLockDeadMsgService = this.this$0.bind;
        if (iKeyguardLockDeadMsgService != null) {
            iKeyguardLockDeadMsgService.registerKeyguardLockDeadMsgServiceCallback(this.this$0.keyguardLockDeadMsgServiceCallback);
        }
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).addObserver(this.this$0.screenObserver);
        if (this.this$0.parentView == null) {
            KgdLogUtil.i("OplusKgdLockdeadMsgRemoteView", "onServiceConnected parentView is null");
            return;
        }
        ViewGroup viewGroup = this.this$0.parentView;
        if (viewGroup != null) {
            this.this$0.showLockDeadView(viewGroup);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        KgdLogUtil.i("OplusKgdLockdeadMsgRemoteView", "onServiceDisconnected");
        this.this$0.bind = null;
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).removeObserver(this.this$0.screenObserver);
    }
}
