package com.android.keyguard;

import android.view.View;
import android.widget.ImageView;
import com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController;
import com.android.systemui.keyguard.shared.model.ClockSize;
import java.io.PrintWriter;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1 implements IOplusKeyguardStyleBaseUIController {
    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public /* bridge */ /* synthetic */ void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public /* bridge */ /* synthetic */ View getAffordanceContainer() {
        return super.getAffordanceContainer();
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public /* bridge */ /* synthetic */ Flow getBaseUIStateFlow() {
        return super.getBaseUIStateFlow();
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public /* bridge */ /* synthetic */ int getCapsuleFingerprintInterval() {
        return super.getCapsuleFingerprintInterval();
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public /* bridge */ /* synthetic */ ImageView getEndButton() {
        return super.getEndButton();
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public /* bridge */ /* synthetic */ ImageView getStartButton() {
        return super.getStartButton();
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public /* bridge */ /* synthetic */ Boolean isPluginAvailable() {
        return super.isPluginAvailable();
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public /* bridge */ /* synthetic */ void setClockSize(ClockSize clockSize) {
        super.setClockSize(clockSize);
    }

    @Override // com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController
    public /* bridge */ /* synthetic */ void updateDraggableState(IOplusKeyguardStyleBaseUIController.DraggableState draggableState) {
        super.updateDraggableState(draggableState);
    }
}
