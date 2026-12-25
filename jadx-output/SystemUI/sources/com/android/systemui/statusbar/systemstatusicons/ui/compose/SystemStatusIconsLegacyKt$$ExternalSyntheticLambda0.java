package com.android.systemui.statusbar.systemstatusicons.ui.compose;

import androidx.compose.runtime.State;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemStatusIconsLegacyKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ State f$10;
    public /* synthetic */ State f$11;
    public /* synthetic */ State f$12;
    public /* synthetic */ String f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ TintedIconManager f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ State f$6;
    public /* synthetic */ State f$7;
    public /* synthetic */ State f$8;
    public /* synthetic */ State f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        String str3 = this.f$3;
        TintedIconManager tintedIconManager = this.f$4;
        State state = this.f$5;
        State state2 = this.f$6;
        State state3 = this.f$7;
        State state4 = this.f$8;
        State state5 = this.f$9;
        State state6 = this.f$10;
        State state7 = this.f$11;
        State state8 = this.f$12;
        StatusIconContainer statusIconContainer = (StatusIconContainer) obj;
        statusIconContainer.setQsExpansionTransitioning(((Boolean) state.getValue()).booleanValue());
        if (((Boolean) state2.getValue()).booleanValue() || !((Boolean) state3.getValue()).booleanValue()) {
            statusIconContainer.removeIgnoredSlots(list);
        } else {
            statusIconContainer.addIgnoredSlots(list);
        }
        if (((Boolean) state4.getValue()).booleanValue()) {
            if (((Boolean) state5.getValue()).booleanValue()) {
                statusIconContainer.addIgnoredSlot(str);
                statusIconContainer.addIgnoredSlot(str2);
            } else {
                statusIconContainer.removeIgnoredSlot(str);
                statusIconContainer.removeIgnoredSlot(str2);
            }
            if (((Boolean) state6.getValue()).booleanValue()) {
                statusIconContainer.addIgnoredSlot(str3);
            } else {
                statusIconContainer.removeIgnoredSlot(str3);
            }
        } else {
            statusIconContainer.removeIgnoredSlot(str);
            statusIconContainer.removeIgnoredSlot(str2);
            statusIconContainer.removeIgnoredSlot(str3);
        }
        tintedIconManager.setTint(((Number) state7.getValue()).intValue(), ((Number) state8.getValue()).intValue());
        return Unit.INSTANCE;
    }
}
