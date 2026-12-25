package com.oplus.systemui.statusbar.phone;

import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ScrimState;
import com.oplus.systemui.statusbar.notification.util.OpNotificationUtils;
import com.oplus.systemui.statusbar.phone.ScrimControllerExImp;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScrimControllerExImp$handleGaussBlur$runnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ ScrimControllerExImp$handleGaussBlur$runnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ScrimControllerExImp scrimControllerExImp = (ScrimControllerExImp) this.this$0;
                ScrimControllerExImp.Companion companion = ScrimControllerExImp.Companion;
                if (scrimControllerExImp.getScrimController().getState() == ScrimState.BOUNCER_SCRIMMED && !((ScrimControllerExImp) this.this$0).getRunnerUnlock()) {
                    KgdLogUtil.w("ScrimControllerExImp", "clean blur from unlock but now in bouncer_scrim");
                    break;
                } else {
                    if (((ScrimBlurStateUtilsExImpl) ((ScrimControllerExImp) this.this$0).scrimBlurStateUtils.get()).isNeedClearScrimAlphaWhenUnlock) {
                        ((ScrimControllerExImp) this.this$0).clearFrontScrimWhenUnlock("clearFrontScrimWhenUnlock runnable");
                    } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "ScrimControllerExImp-->isNeedClearScrimAlphaWhenUnlock is false");
                    }
                    ((ScrimControllerExImp) this.this$0).setRunnerUnlock(false);
                    break;
                }
                break;
            default:
                boolean zIsNormalScreen = OpNotificationUtils.isNormalScreen();
                ScrimController scrimController = (ScrimController) this.this$0;
                if (!zIsNormalScreen) {
                    ScrimView scrimInFront = scrimController.getScrimInFront();
                    if (scrimInFront != null) {
                        scrimInFront.setBackgroundResource(R.drawable.olock_background_pad);
                        break;
                    }
                } else {
                    ScrimView scrimInFront2 = scrimController.getScrimInFront();
                    if (scrimInFront2 != null) {
                        scrimInFront2.setBackgroundResource(R.drawable.olock_background);
                        break;
                    }
                }
                break;
        }
    }
}
