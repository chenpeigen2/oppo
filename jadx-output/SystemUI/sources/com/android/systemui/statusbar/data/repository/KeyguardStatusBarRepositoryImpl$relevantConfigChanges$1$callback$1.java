package com.android.systemui.statusbar.data.repository;

import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardStatusBarRepositoryImpl$relevantConfigChanges$1$callback$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onSmallestScreenWidthChanged() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }
}
