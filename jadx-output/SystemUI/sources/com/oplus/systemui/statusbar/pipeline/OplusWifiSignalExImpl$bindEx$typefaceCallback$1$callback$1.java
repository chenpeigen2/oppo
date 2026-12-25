package com.oplus.systemui.statusbar.pipeline;

import android.graphics.Typeface;
import com.android.systemui.common.coroutine.ChannelExt;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import kotlin.Pair;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusWifiSignalExImpl$bindEx$typefaceCallback$1$callback$1 implements SystemTypefaceHelper.SystemUIFontCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusWifiSignalExImpl this$0;

    @Override // com.oplusos.systemui.common.typeface.SystemTypefaceHelper.SystemUIFontCallback
    public final void setFontTypeface(Typeface typeface, int i) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new Pair(SystemTypefaceHelper.Companion.getInstance(this.this$0.context).getNetworkIconTextTypeface(typeface, i, 70), Integer.valueOf(i)), "OplusWifiSignalExImpl", "updated state");
    }
}
