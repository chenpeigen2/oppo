package com.oplus.systemui.statusbar.phone;

import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.phone.ScrimController;
import com.oplus.systemui.statusbar.phone.ScrimControllerExImp;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScrimControllerExImp$olockStateCallback$1 implements OlockStateUtil.IOlockStateChangedCallback {
    public /* synthetic */ ScrimControllerExImp this$0;

    @Override // com.android.systemui.statusbar.OlockStateUtil.IOlockStateChangedCallback
    public final void onOlockStateChanged(boolean z) {
        ScrimControllerExImp scrimControllerExImp = this.this$0;
        ScrimControllerExImp.Companion companion = ScrimControllerExImp.Companion;
        ScrimController scrimController = scrimControllerExImp.getScrimController();
        if (scrimController != null) {
            ScrimControllerExImp$handleGaussBlur$runnable$1 scrimControllerExImp$handleGaussBlur$runnable$1 = new ScrimControllerExImp$handleGaussBlur$runnable$1(1);
            scrimControllerExImp$handleGaussBlur$runnable$1.this$0 = scrimController;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(scrimControllerExImp$handleGaussBlur$runnable$1);
        }
    }
}
