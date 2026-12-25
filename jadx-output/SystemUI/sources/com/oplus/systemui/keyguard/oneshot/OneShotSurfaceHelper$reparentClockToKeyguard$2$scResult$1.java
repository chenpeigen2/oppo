package com.oplus.systemui.keyguard.oneshot;

import android.view.View;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.oneshot.OneShotSurfaceHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1 implements Runnable {
    public /* synthetic */ Object $clockViewToRestore;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OneShotSurfaceHelper this$0;

    public /* synthetic */ OneShotSurfaceHelper$reparentClockToKeyguard$2$scResult$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OneShotSurfaceHelper oneShotSurfaceHelper = this.this$0;
                View view = (View) this.$clockViewToRestore;
                OneShotSurfaceHelper.Companion companion = OneShotSurfaceHelper.Companion;
                oneShotSurfaceHelper.removeClockViewFromScIfNeeded(view, "reparentClockToKeyguard.sc");
                this.this$0.clearSliderLayoutTranslationX("reparentClockToKeyguard");
                OneShotSurfaceHelper.translateKeyguardSurfaceContainer$default(this.this$0, 0.0f);
                break;
            case 1:
                KgdLogUtil.i("OneShotSurfaceHelper", "syncShowKeyguardClockAndHideLauncherVhsc: sync complete");
                this.this$0.lockEndShowKgdClockSyncGroup = null;
                ((Function0) this.$clockViewToRestore).invoke();
                break;
            default:
                ((KeyguardStyleClockControllerImpl) this.this$0.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, (String) this.$clockViewToRestore);
                break;
        }
    }
}
