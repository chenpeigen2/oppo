package com.oplus.systemui.qs;

import androidx.databinding.Observable;
import com.oplus.systemui.qs.OplusNoDisturbListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNoDisturbListener$zenModeUpdater$1 extends Observable.OnPropertyChangedCallback {
    public /* synthetic */ OplusNoDisturbListener this$0;

    @Override // androidx.databinding.Observable.OnPropertyChangedCallback
    public final void onPropertyChanged(Observable observable, int i) {
        OplusNoDisturbListener oplusNoDisturbListener = this.this$0;
        OplusNoDisturbListener.InternalHandler internalHandler = oplusNoDisturbListener.handler;
        int iIntValue = ((Number) oplusNoDisturbListener.zenMode.get()).intValue();
        internalHandler.removeMessages(100);
        internalHandler.sendMessage(internalHandler.obtainMessage(100, Integer.valueOf(iIntValue)));
    }
}
