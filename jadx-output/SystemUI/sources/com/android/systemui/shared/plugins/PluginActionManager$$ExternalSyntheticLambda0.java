package com.android.systemui.shared.plugins;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PluginActionManager$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m("queryPkg(", logMessage.getStr1(), ")");
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Ignoring request to disable privileged plugin: ", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Disabling plugin: ", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Plugin cannot be loaded in production: ", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("Plugin is not enabled, aborting load: ", logMessage.getStr1());
            case 5:
                return FileProvider$$ExternalSyntheticOutline0.m("Plugin doesn't have permission: ", logMessage.getStr1());
            case 6:
                return FileProvider$$ExternalSyntheticOutline0.m("createPlugin: ", logMessage.getStr1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Couldn't load plugin: ", logMessage.getStr1());
        }
    }
}
