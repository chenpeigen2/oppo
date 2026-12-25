package com.coui.appcompat.scroll;

import android.os.Bundle;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.dynamicframerate.DynamicFrameRateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class COUlFrameRateScrollSceneHelper {
    public boolean mFrameRateIsOpening = false;
    public boolean mSupportRateVSdk;

    public COUlFrameRateScrollSceneHelper(boolean z) {
        enableFrameRate(z);
    }

    public final void enableFrameRate(boolean z) {
        if (!z || !COUIVersionUtil.checkOPlusViewSubSDK(34, 10)) {
            this.mSupportRateVSdk = false;
            return;
        }
        int dynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
        if (dynamicFrameRateType == 1 || dynamicFrameRateType == 2) {
            this.mSupportRateVSdk = true;
        }
    }

    public void setFrameRate(boolean z) {
        if (!this.mSupportRateVSdk) {
            COUILog.d("COUlFrameRateHelper", "SetFrameRate not success, mSupportRateVSdk is false");
            return;
        }
        if (this.mFrameRateIsOpening != z) {
            DynamicFrameRateManager.setFrameRate(this, 10102, z ? -1 : -2, (Bundle) null);
            COUILog.d("COUlFrameRateHelper", "setFrameRate isStart:" + z);
            this.mFrameRateIsOpening = z;
        }
    }
}
