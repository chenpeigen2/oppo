package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.content.Context;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSElement;
import com.oplus.systemui.plugins.qs.OplusSeparateQSPluginImpl;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableMediaViewHolder;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EditableMediaViewHolder$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QSElement qSElementBindQSElement;
        Context context = this.f$0;
        EditableMediaViewHolder.Companion companion = EditableMediaViewHolder.Companion;
        OplusSeparateQSPlugin.IStub proxy = OplusSeparateQSPluginImpl.Companion.getProxy();
        if (proxy != null && (qSElementBindQSElement = proxy.bindQSElement("media", context)) != null) {
            return qSElementBindQSElement;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("cannot get QSMedia from host");
        return null;
    }
}
