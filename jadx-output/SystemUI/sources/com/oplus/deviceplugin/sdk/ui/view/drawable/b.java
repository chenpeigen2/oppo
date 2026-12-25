package com.oplus.deviceplugin.sdk.ui.view.drawable;

import android.content.Context;
import android.view.View;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.systemui.plugins.drawable.PluginDrawable;
import com.oplus.systemui.plugins.util.PluginDrawableUtils;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class b {
    public static final PluginDrawable a(Context context, View view, h hVar) {
        PluginDrawable.Builder sepQSInactiveBlurDrawableBuilder;
        int iOrdinal = hVar.ordinal();
        boolean zIsBlurStrokeEnable = true;
        if (iOrdinal == 0) {
            sepQSInactiveBlurDrawableBuilder = PluginDrawableUtils.getSepQSInactiveBlurDrawableBuilder(context, PluginDrawableUtils.INSTANCE.isNightMode(context));
        } else if (iOrdinal == 1) {
            sepQSInactiveBlurDrawableBuilder = PluginDrawableUtils.getSepQSActiveBlurDrawableBuilder(context, PluginDrawableUtils.INSTANCE.isNightMode(context));
        } else {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            sepQSInactiveBlurDrawableBuilder = PluginDrawableUtils.getStdQSInactiveBlurDrawableBuilder(context, PluginDrawableUtils.INSTANCE.isNightMode(context));
        }
        PluginDrawable pluginDrawableBuild = sepQSInactiveBlurDrawableBuilder.build(view, true);
        if (a.a[hVar.ordinal()] == 3) {
            int iSafeGetSettingsSystemIntForUser = PluginUtils.safeGetSettingsSystemIntForUser(context, CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE, 2);
            PluginLog.INSTANCE.d("BlurDrawableFactory", "qs_personality_shape_type value " + iSafeGetSettingsSystemIntForUser);
            if (iSafeGetSettingsSystemIntForUser != 2 || !PlatformUtils.isBlurStrokeEnable(context)) {
                zIsBlurStrokeEnable = false;
            }
        } else {
            zIsBlurStrokeEnable = PlatformUtils.isBlurStrokeEnable(context);
        }
        boolean zIsEffectiveMaterialBlurEnable = PlatformUtils.isEffectiveMaterialBlurEnable(context);
        PluginLog.INSTANCE.d("BlurDrawableFactory", "buildBlurDrawable ViewType " + hVar + " supportStroke=" + zIsBlurStrokeEnable + " materialBlur=" + zIsEffectiveMaterialBlurEnable);
        pluginDrawableBuild.setMaterialBlurEnable(zIsEffectiveMaterialBlurEnable);
        pluginDrawableBuild.setSupportStroke(zIsBlurStrokeEnable);
        return pluginDrawableBuild;
    }
}
