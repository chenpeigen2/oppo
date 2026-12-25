package com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import com.heytap.accessory.constant.AFConstants;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TrafficShaperQueueComposablesKt {
    /* renamed from: rememberTrafficShaperQueue-dWUq8MI, reason: not valid java name */
    public static final TrafficShaperQueue m5339rememberTrafficShaperQueuedWUq8MI(TrafficShaperQueueFactory trafficShaperQueueFactory, long j, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1416144350, i, -1, "com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.rememberTrafficShaperQueue (TrafficShaperQueueComposables.kt:27)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        boolean zChanged = composer.changed(coroutineScope) | ((((i & 14) ^ 6) > 4 && composer.changed(trafficShaperQueueFactory)) || (i & 6) == 4) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(j)) || (i & 48) == 32);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = trafficShaperQueueFactory.m5340createTrafficShaperQueueHG0u8IE(coroutineScope, j);
            composer.updateRememberedValue(objRememberedValue2);
        }
        TrafficShaperQueue trafficShaperQueue = (TrafficShaperQueue) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return trafficShaperQueue;
    }
}
