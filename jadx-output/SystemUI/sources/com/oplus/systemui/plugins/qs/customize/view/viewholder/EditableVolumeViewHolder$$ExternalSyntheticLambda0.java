package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSVolume;
import com.oplus.systemui.plugins.qs.OplusSeparateQSPluginImpl;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EditableVolumeViewHolder$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QSVolume qSVolumeBindQSVolume;
        OplusSeparateQSPlugin.IStub proxy = OplusSeparateQSPluginImpl.Companion.getProxy();
        if (proxy != null && (qSVolumeBindQSVolume = proxy.bindQSVolume()) != null) {
            return qSVolumeBindQSVolume;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("cannot get QSVolume from host");
        return null;
    }
}
