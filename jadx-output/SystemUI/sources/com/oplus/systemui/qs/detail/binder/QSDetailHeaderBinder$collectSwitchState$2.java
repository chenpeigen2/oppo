package com.oplus.systemui.qs.detail.binder;

import android.util.Log;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.oplus.systemui.qs.detail.viewmodel.QSDetailHeaderViewModel;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSDetailHeaderBinder$collectSwitchState$2 implements COUISwitch.OnLoadingStateChangedListener {
    public /* synthetic */ COUISwitch $switch;
    public /* synthetic */ QSDetailHeaderViewModel $viewModel;

    @Override // com.coui.appcompat.couiswitch.COUISwitch.OnLoadingStateChangedListener
    public final void onStartLoading() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QSDetailHeaderBinder-->COUISwitch - onStartLoading");
        }
        this.$viewModel.setToggleState(!this.$switch.isChecked());
    }

    @Override // com.coui.appcompat.couiswitch.COUISwitch.OnLoadingStateChangedListener
    public final void onStopLoading() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QSDetailHeaderBinder-->COUISwitch - onStopLoading");
        }
    }
}
