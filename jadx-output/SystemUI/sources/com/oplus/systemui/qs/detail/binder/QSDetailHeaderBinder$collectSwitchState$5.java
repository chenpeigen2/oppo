package com.oplus.systemui.qs.detail.binder;

import android.view.View;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.oplus.systemui.qs.detail.viewmodel.QSDetailHeaderViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSDetailHeaderBinder$collectSwitchState$5 implements FlowCollector {
    public /* synthetic */ View $detailHeader;
    public /* synthetic */ COUISwitch $switch;
    public /* synthetic */ QSDetailHeaderViewModel $viewModel;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        COUISwitch cOUISwitch = this.$switch;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("collectSwitchState: state=", "QSDetailHeaderBinder-->", "SystemUi--QuickSettings", zBooleanValue);
        }
        QSDetailHeaderBinder qSDetailHeaderBinder = QSDetailHeaderBinder.INSTANCE;
        if (qSDetailHeaderBinder.isFirstShow(this.$detailHeader)) {
            qSDetailHeaderBinder.setFirstShow(this.$detailHeader, false);
            cOUISwitch.setChecked(zBooleanValue, false);
            if (!zBooleanValue && this.$viewModel.turnOnSwitchWhenAttach()) {
                cOUISwitch.startLoading();
            }
        } else {
            cOUISwitch.stopLoading$1();
            cOUISwitch.setChecked(zBooleanValue);
        }
        return Unit.INSTANCE;
    }
}
