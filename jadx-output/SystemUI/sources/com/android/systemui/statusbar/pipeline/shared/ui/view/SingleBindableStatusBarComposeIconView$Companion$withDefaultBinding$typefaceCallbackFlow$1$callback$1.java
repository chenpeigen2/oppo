package com.android.systemui.statusbar.pipeline.shared.ui.view;

import android.graphics.Typeface;
import com.android.systemui.common.coroutine.ChannelExt;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1 implements SystemTypefaceHelper.SystemUIFontCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ SingleBindableStatusBarComposeIconView $view;

    @Override // com.oplusos.systemui.common.typeface.SystemTypefaceHelper.SystemUIFontCallback
    public final void setFontTypeface(Typeface typeface, int i) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new SystemTypefaceHelper.NativeTypefaceInfo(this.$view.getTypefaceHelper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getNetworkIconTextTypeface(typeface, i, 70), i), SingleBindableStatusBarComposeIconView.TAG, "updated state");
    }
}
