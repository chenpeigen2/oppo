package com.oplus.deviceplugin.sdk.ui.adapter;

import android.os.Build;
import com.oplus.deviceplugin.sdk.entity.PanelStyle;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class m extends Lambda implements Function0 {
    public final /* synthetic */ n a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.a = nVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.getClass();
        PluginLog.INSTANCE.i("UiAdapter", "getPanelStyleInfo");
        PluginUtils.INSTANCE.getClass();
        return (PluginUtils.isMediumFold() || PluginUtils.m9947getIvyModels().contains(Build.MODEL)) ? PanelStyle.FLAT : PanelStyle.GENERIC;
    }
}
