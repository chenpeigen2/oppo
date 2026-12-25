package com.oplus.systemui.subdisplay.security;

import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubLockViewHelper$mSubKeyguardStateCallback$2$1 extends SubKeyguardStateCallback {
    public /* synthetic */ SubLockViewHelper this$0;

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onLockIconStateChanged(int i) {
        SubLockViewHelper subLockViewHelper = this.this$0;
        if (subLockViewHelper.lockLav.getVisibility() != 0) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "state:", "SubLockViewHelper-->", "SystemUi--Keyguard");
        }
        if (i == 10 || i == 11) {
            if (subLockViewHelper.getLastState() == 7) {
                subLockViewHelper.getLockViewAnim().fingerRecognizeFail();
            }
        } else if (i != 17) {
            switch (i) {
                case 0:
                    subLockViewHelper.getLockViewAnim().lock();
                    break;
                case 1:
                    subLockViewHelper.getLockViewAnim().unlock();
                    break;
                case 2:
                    subLockViewHelper.getLockViewAnim().lock();
                    break;
                case 3:
                    subLockViewHelper.getLockViewAnim().startFaceRecognize();
                    break;
                case 4:
                    subLockViewHelper.getLockViewAnim().cancelFaceRecognize();
                    break;
                case 5:
                    subLockViewHelper.getLockViewAnim().faceRecognizeFail();
                    break;
                case 6:
                    subLockViewHelper.getLockViewAnim().faceRecognizeFail();
                    break;
            }
        } else {
            subLockViewHelper.getLockViewAnim().cancelFaceRecognize();
        }
        subLockViewHelper.setLastState(i);
    }
}
