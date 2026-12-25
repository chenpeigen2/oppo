package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.android.systemui.statusbar.phone.OplusStatusBarInfoControllerEx;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.dynamicevent.DynamicEventRepository;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.statusbar.StatusBarWindowStateControllerForSubDisplay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStatusBarInfoControllerExImpl extends OplusStatusBarInfoControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusStatusBarInfoControllerExImpl";
    private final DynamicEventRepository dynamicEventRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusStatusBarInfoControllerExImpl(DynamicEventRepository dynamicEventRepository) {
        this.dynamicEventRepository = dynamicEventRepository;
    }

    @Override // com.android.systemui.statusbar.phone.OplusStatusBarInfoControllerEx
    public void getInstanceWindowState(Context context) {
        StatusBarWindowStateControllerForSubDisplay.Companion.getInstance(context);
    }

    @Override // com.android.systemui.statusbar.phone.OplusStatusBarInfoControllerEx
    public void sendDynamicEvent(String str, int i, Bundle bundle) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusStatusBarInfoControllerExImpl-->".concat("sendDynamicEvent extras: " + bundle));
        }
        this.dynamicEventRepository.updateDynamicEvent(str, i, bundle);
    }
}
