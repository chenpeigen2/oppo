package com.oplus.systemui.avoidcrash;

import android.content.Context;
import com.android.systemui.DependencyEx;
import com.android.systemui.shutdown.GlobalActionExecutedListener;
import com.android.systemui.shutdown.GlobalActionsDialogEx;
import com.android.systemui.shutdown.ShutDownDependencyEx;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SysUiCrashHandlerExImpl$registerShutdownListener$1 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ SysUiCrashHandlerExImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.avoidcrash.SysUiCrashHandlerExImpl$registerShutdownListener$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements GlobalActionExecutedListener {
        public /* synthetic */ Context $context;
        public /* synthetic */ SysUiCrashHandlerExImpl this$0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GlobalActionsDialogEx globalActionsDialog = ((ShutDownDependencyEx) DependencyEx.sDependency.getDependency(ShutDownDependencyEx.class)).getGlobalActionsDialog();
        Context context = this.$context;
        SysUiCrashHandlerExImpl sysUiCrashHandlerExImpl = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        anonymousClass1.this$0 = sysUiCrashHandlerExImpl;
        VarHandle.storeStoreFence();
        globalActionsDialog.registerActionListener(anonymousClass1);
    }
}
