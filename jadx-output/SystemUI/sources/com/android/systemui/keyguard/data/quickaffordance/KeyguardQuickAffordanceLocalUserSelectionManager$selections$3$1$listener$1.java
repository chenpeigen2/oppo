package com.android.systemui.keyguard.data.quickaffordance;

import android.content.SharedPreferences;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$listener$1 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ KeyguardQuickAffordanceLocalUserSelectionManager this$0;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(this.this$0.getSelections());
    }
}
