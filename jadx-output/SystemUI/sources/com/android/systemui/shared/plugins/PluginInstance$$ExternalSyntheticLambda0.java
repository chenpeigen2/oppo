package com.android.systemui.shared.plugins;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shared.plugins.PluginInstance;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PluginInstance$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                PluginInstance.Companion companion = PluginInstance.Companion;
                return Bundler$$ExternalSyntheticOutline0.m("Failure from '", ((LogMessage) obj).getStr1(), "'. Disabling Plugin.");
            case 1:
                PluginInstance.Companion companion2 = PluginInstance.Companion;
                return Bundler$$ExternalSyntheticOutline0.m("Version check failed for '", ((LogMessage) obj).getStr1(), "'");
            case 2:
                LogMessage logMessage = (LogMessage) obj;
                PluginInstance.Companion companion3 = PluginInstance.Companion;
                return CarZone$$ExternalSyntheticOutline0.m("Disabling Plugin '", logMessage.getStr1(), "' due to persisted failure '", logMessage.getStr2(), "'");
            case 3:
                return ((Class) obj).newInstance();
            case 4:
                LogMessage logMessage2 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("Cannot build non-privileged plugin. Src: ", logMessage2.getStr1(), ", pkg: ", logMessage2.getStr2());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Created plugin: ", ((LogMessage) obj).getStr1());
        }
    }
}
