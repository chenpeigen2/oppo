package com.android.systemui.statusbar.events;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConnectedDisplayEvent implements StatusEvent {
    public boolean forceVisible;
    private String contentDescription = "";
    private final Function1 viewCreator = new ConnectedDisplayEvent$$ExternalSyntheticLambda0();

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
        return 60;
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public boolean getShouldAnnounceAccessibilityEvent() {
        return true;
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
        return "ConnectedDisplayEvent";
    }

    @Override // com.android.systemui.statusbar.events.StatusEvent
    public /* bridge */ /* synthetic */ void updateFromEvent(StatusEvent statusEvent) {
        super.updateFromEvent(statusEvent);
    }
}
