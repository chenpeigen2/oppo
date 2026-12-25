package com.oplus.systemui.keyguard.oneshot;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.ui.view.section.OplusKgdMaskSection;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OneShotSurfaceHelper$reparentClockToLauncher$3$scResult$1 implements Runnable {
    public /* synthetic */ Function0 $action;
    public /* synthetic */ ViewGroup $nsParent;
    public /* synthetic */ View $view;
    public /* synthetic */ OneShotSurfaceHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OneShotSurfaceHelper.access$removeClockViewFromNsIfNeeded(this.this$0, this.$view, this.$nsParent, "reparentClockToLauncher.sc");
        if (!OneShotSurfaceHelper.access$addClockViewToSurfaceContainerIfNeeded(this.this$0, this.$view)) {
            KgdLogUtil.e("OneShotSurfaceHelper", "reparentClockToLauncher: addClockViewToSurfaceContainerIfNeeded failed");
            return;
        }
        this.$view.setAlpha(1.0f);
        ((KeyguardStyleClockControllerImpl) this.this$0.keyguardStyleClockControllerImpl.get()).setKeyguardStyleClockAlpha("reparentClockToLauncher", 1.0f);
        ((OplusKgdMaskSection) this.this$0.kgdMaskSection.get()).setMaskViewAlpha(0.0f);
        this.this$0.debugBgColorForClock("reparentClockToLauncher", "#400000FF");
        this.this$0.setClockTimeViewInSc(true);
        KgdLogUtil.i("OneShotSurfaceHelper", "reparentClockToLauncher: success, sc=" + this.this$0.getClockSurfaceControl());
        this.this$0.logClockMigrationState(this.$view, "reparentClockToLauncher.after");
        this.$action.invoke();
    }
}
