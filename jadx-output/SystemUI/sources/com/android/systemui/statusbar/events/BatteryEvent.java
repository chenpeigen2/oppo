package com.android.systemui.statusbar.events;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BatteryEvent implements StatusEvent {
    public final int batteryLevel;
    private String contentDescription = "";
    public boolean forceVisible;
    private final Function1 viewCreator;

    public BatteryEvent(int i) {
        this.batteryLevel = i;
        BatteryEvent$$ExternalSyntheticLambda0 batteryEvent$$ExternalSyntheticLambda0 = new BatteryEvent$$ExternalSyntheticLambda0();
        batteryEvent$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.viewCreator = batteryEvent$$ExternalSyntheticLambda0;
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public boolean getForceVisible() {
        return this.forceVisible;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public int getPriority() {
        return 50;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public boolean getShouldAnnounceAccessibilityEvent() {
        return false;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public boolean getShowAnimation() {
        return true;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public Function1 getViewCreator() {
        return this.viewCreator;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public void setContentDescription(String str) {
        this.contentDescription = str;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public void setForceVisible(boolean z) {
        this.forceVisible = z;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public /* bridge */ /* synthetic */ boolean shouldUpdateFromEvent(StatusEvent statusEvent) {
        return super.shouldUpdateFromEvent(statusEvent);
    }

    public String toString() {
        return "BatteryEvent";
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public /* bridge */ /* synthetic */ void updateFromEvent(StatusEvent statusEvent) {
        super.updateFromEvent(statusEvent);
    }
}
