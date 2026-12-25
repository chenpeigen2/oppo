package com.android.systemui.window.data.repository;

import android.app.ActivityManager;
import android.os.SystemProperties;
import com.android.systemui.common.coroutine.ChannelExt;
import java.util.function.Consumer;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1 implements Consumer {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ WindowRootViewBlurRepositoryImpl this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ChannelExt channelExt = ChannelExt.INSTANCE;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        this.this$0.getClass();
        boolean z = false;
        if (ActivityManager.isHighEndGfx()) {
            WindowRootViewBlurRepository.Companion.getClass();
            if (!SystemProperties.getBoolean("persist.sysui.disableBlur", false) && zBooleanValue) {
                z = true;
            }
        }
        channelExt.trySendWithFailureLogging(producerScope, Boolean.valueOf(z), WindowRootViewBlurRepositoryImpl.TAG, "unable to send blur enabled/disable state change");
    }
}
