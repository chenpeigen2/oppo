package com.android.systemui.topwindoweffects.data.repository;

import android.content.SharedPreferences;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class InvocationEffectPreferencesImpl$isInvocationEffectEnabledByAssistant$1$listener$1 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ InvocationEffectPreferencesImpl this$0;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null && str.hashCode() == -1222380723 && str.equals(InvocationEffectPreferencesImpl.IS_INVOCATION_EFFECT_ENABLED_BY_ASSISTANT)) {
            ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.valueOf(this.this$0.m6883isInvocationEffectEnabledByAssistant()), "InvocationEffectPreferences", "updated isInvocationEffectEnabledByAssistantFlow due to enabled status change");
        }
    }
}
