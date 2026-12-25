package com.oplus.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import android.graphics.Typeface;
import com.android.systemui.common.coroutine.ChannelExt;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import kotlin.Pair;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStatusBarMobileViewBinder$typefaceCallback$1$callback$1 implements SystemTypefaceHelper.SystemUIFontCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Context $context;

    @Override // com.oplusos.systemui.common.typeface.SystemTypefaceHelper.SystemUIFontCallback
    public final void setFontTypeface(Typeface typeface, int i) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new Pair(SystemTypefaceHelper.Companion.getInstance(this.$context).getNetworkIconTextTypeface(typeface, i, 70), Integer.valueOf(i)), "OplusStatusBarMobileViewBinder", "updated state");
    }
}
