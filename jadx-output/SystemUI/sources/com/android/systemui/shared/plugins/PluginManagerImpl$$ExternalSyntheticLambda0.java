package com.android.systemui.shared.plugins;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shared.plugins.PluginManagerImpl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PluginManagerImpl$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PluginManagerImpl.Companion companion = PluginManagerImpl.Companion;
        return FileProvider$$ExternalSyntheticOutline0.m("Re-enabling disabled plugin that was updated: ", ((LogMessage) obj).getStr1());
    }
}
