package com.oplus.systemui.shutdown;

import android.content.Context;
import com.android.systemui.shutdown.GlobalActionExecutedListener;
import com.oplus.systemui.avoidcrash.StyleWidgetRemoveCrashAvoid;
import com.oplus.systemui.avoidcrash.SysUiCrashHandlerExImpl;
import com.oplus.systemui.avoidcrash.SysUiCrashHandlerExImpl$registerShutdownListener$1;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusGlobalActionsDialog$8$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusGlobalActionsDialog$8$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        SysUiCrashHandlerExImpl$registerShutdownListener$1.AnonymousClass1 anonymousClass1 = (SysUiCrashHandlerExImpl$registerShutdownListener$1.AnonymousClass1) ((GlobalActionExecutedListener) obj);
        switch (this.$r8$classId) {
            case 0:
                Context context = anonymousClass1.$context;
                SysUiCrashHandlerExImpl sysUiCrashHandlerExImpl = anonymousClass1.this$0;
                StyleWidgetRemoveCrashAvoid.Companion companion = StyleWidgetRemoveCrashAvoid.Companion;
                if (companion.isStyleWidgetDisable(context)) {
                    companion.setStyleWidgetDisableState(context, false);
                }
                sysUiCrashHandlerExImpl.clear(context, System.currentTimeMillis() - 60001);
                LogUtil.i$default(LogUtil.TAG_COMMON, "SysUiCrashHandler", "user request shutdown by pressing button", null, 8);
                break;
            default:
                Context context2 = anonymousClass1.$context;
                SysUiCrashHandlerExImpl sysUiCrashHandlerExImpl2 = anonymousClass1.this$0;
                StyleWidgetRemoveCrashAvoid.Companion companion2 = StyleWidgetRemoveCrashAvoid.Companion;
                if (companion2.isStyleWidgetDisable(context2)) {
                    companion2.setStyleWidgetDisableState(context2, false);
                }
                sysUiCrashHandlerExImpl2.clear(context2, System.currentTimeMillis() - 60001);
                LogUtil.i$default(LogUtil.TAG_COMMON, "SysUiCrashHandler", "user request reboot by pressing button", null, 8);
                break;
        }
    }
}
