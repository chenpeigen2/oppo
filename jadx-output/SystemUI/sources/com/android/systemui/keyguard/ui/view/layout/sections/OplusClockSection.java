package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.shade.NotificationPanelView;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.clock.ClockSwitchHelper;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusClockSection extends KeyguardSection {
    private final Context context;
    private final CustomOplusKeyguardStyleClock keyguardStyleClock;
    private final Lazy keyguardStyleClockController;
    private final NotificationPanelView notificationPanelView;

    public OplusClockSection(Context context, NotificationPanelView notificationPanelView, CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock, Lazy lazy) {
        this.context = context;
        this.notificationPanelView = notificationPanelView;
        this.keyguardStyleClock = customOplusKeyguardStyleClock;
        this.keyguardStyleClockController = lazy;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get()).init();
        ClockSwitchHelper.Companion.getInstance(this.context).refreshClockType(true);
        KeyguardUtils.Companion.getKeyguardUtils(this.context).updateClockColonSymbol();
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
    }
}
