package com.oplus.systemui.keyguard.clockstyle;

import android.util.Log;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $reason;
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    public /* synthetic */ KeyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Float f = this.this$0.suppressedClockAlpha;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    if (this.this$0.isInUnlockScreenOffTransition()) {
                        return;
                    }
                    String str = (String) this.$reason;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat("replaySuppressedClockAlpha reason=" + str + ", target=" + fFloatValue));
                    }
                    this.this$0.setKeyguardStyleClockAlpha("replaySuppressed:".concat((String) this.$reason), fFloatValue);
                    return;
                }
                return;
            default:
                this.this$0.keyguardPlugin.blockRender();
                try {
                    this.this$0.setAodUiDeBurninRunnable.run();
                    ((KeyguardStyleClockControllerImpl.UiStateRunnableEntry) this.$reason).run();
                    return;
                } finally {
                    this.this$0.keyguardPlugin.unblockRender();
                }
        }
    }
}
