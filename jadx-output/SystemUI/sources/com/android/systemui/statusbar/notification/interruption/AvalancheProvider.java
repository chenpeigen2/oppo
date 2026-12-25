package com.android.systemui.statusbar.notification.interruption;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.broadcast.BroadcastDispatcher;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AvalancheProvider {
    private final BroadcastDispatcher broadcastDispatcher;
    public long startTime;
    private final UiEventLogger uiEventLogger;
    private final String TAG = "AvalancheProvider";
    private final Set<String> avalancheTriggerIntents = SetsKt__SetsKt.mutableSetOf("android.intent.action.AIRPLANE_MODE", "android.intent.action.BOOT_COMPLETED", "android.intent.action.MANAGED_PROFILE_AVAILABLE", "android.intent.action.USER_SWITCHED");
    private final BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.notification.interruption.AvalancheProvider$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (CollectionsKt___CollectionsKt.contains(this.this$0.avalancheTriggerIntents, intent.getAction())) {
                if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.AIRPLANE_MODE") && intent.getBooleanExtra("state", false)) {
                    Log.d(this.this$0.getTAG(), "broadcastReceiver: ignore airplane mode on");
                    return;
                }
                Fragment$5$$ExternalSyntheticOutline0.m("broadcastReceiver received intent.action=", intent.getAction(), this.this$0.getTAG());
                this.this$0.uiEventLogger.log(AvalancheSuppressor$AvalancheEvent.AVALANCHE_SUPPRESSOR_RECEIVED_TRIGGERING_EVENT);
                this.this$0.setStartTime(System.currentTimeMillis());
            }
        }
    };

    public AvalancheProvider(BroadcastDispatcher broadcastDispatcher, UiEventLogger uiEventLogger) {
        this.broadcastDispatcher = broadcastDispatcher;
        this.uiEventLogger = uiEventLogger;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final int getTimeoutMs() {
        return 120000;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }
}
