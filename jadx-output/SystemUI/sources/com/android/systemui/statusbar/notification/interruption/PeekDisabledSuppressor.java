package com.android.systemui.statusbar.notification.interruption;

import android.database.ContentObserver;
import android.os.Handler;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.util.settings.GlobalSettings;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PeekDisabledSuppressor extends VisualInterruptionCondition {
    private final GlobalSettings globalSettings;
    private final HeadsUpManager headsUpManager;
    public boolean isEnabled;
    private final VisualInterruptionDecisionLogger logger;
    private final Handler mainHandler;

    public PeekDisabledSuppressor(GlobalSettings globalSettings, HeadsUpManager headsUpManager, VisualInterruptionDecisionLogger visualInterruptionDecisionLogger, Handler handler) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PEEK), "peek disabled by global setting");
        this.globalSettings = globalSettings;
        this.headsUpManager = headsUpManager;
        this.logger = visualInterruptionDecisionLogger;
        this.mainHandler = handler;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        return !this.isEnabled;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public final void start() {
        final Handler handler = this.mainHandler;
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.notification.interruption.PeekDisabledSuppressor$start$observer$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                PeekDisabledSuppressor peekDisabledSuppressor = this.this$0;
                boolean z2 = peekDisabledSuppressor.isEnabled;
                peekDisabledSuppressor.isEnabled = peekDisabledSuppressor.globalSettings.getInt("heads_up_notifications_enabled", 0) != 0;
                this.this$0.logger.logHeadsUpFeatureChanged(this.this$0.isEnabled);
                if (z2) {
                    PeekDisabledSuppressor peekDisabledSuppressor2 = this.this$0;
                    if (peekDisabledSuppressor2.isEnabled) {
                        return;
                    }
                    peekDisabledSuppressor2.logger.logWillDismissAll();
                    this.this$0.headsUpManager.releaseAllImmediately("CommonVisualInterruptionSuppressors");
                }
            }
        };
        GlobalSettings globalSettings = this.globalSettings;
        globalSettings.registerContentObserverAsync(globalSettings.getUriFor("heads_up_notifications_enabled"), true, contentObserver);
        contentObserver.onChange(true);
    }
}
