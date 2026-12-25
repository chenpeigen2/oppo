package com.android.systemui.navigationbar.views.buttons;

import android.view.KeyEvent;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyButtonView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyButtonView f$0;
    public /* synthetic */ KeyEvent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyButtonView keyButtonView = this.f$0;
        KeyEvent keyEvent = this.f$1;
        keyButtonView.mInputManagerGlobal.injectInputEvent(keyEvent, 0);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, KeyButtonView.TAG, "injectInputEventInBG: " + keyEvent);
        }
    }
}
