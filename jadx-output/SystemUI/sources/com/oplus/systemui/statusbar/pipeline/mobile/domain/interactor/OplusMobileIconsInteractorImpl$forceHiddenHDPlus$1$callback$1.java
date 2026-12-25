package com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.tuner.TunerService;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMobileIconsInteractorImpl$forceHiddenHDPlus$1$callback$1 implements TunerService.Tunable {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Context $context;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "OplusMobileIconsInteractorImpl", FileProvider$$ExternalSyntheticOutline0.m("onTuningChanged:", str2), null, 8);
        String string = this.$context.getString(R.string.status_bar_volte);
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        boolean z = false;
        if (str2 != null && StringsKt__StringsKt.contains((CharSequence) str2, (CharSequence) string, false)) {
            z = true;
        }
        producerScope.mo11133trySendJP2dKIU(Boolean.valueOf(z));
    }
}
