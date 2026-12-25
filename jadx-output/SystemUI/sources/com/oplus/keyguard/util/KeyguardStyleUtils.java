package com.oplus.keyguard.util;

import com.google.gson.GsonBuilder;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.config.ConfigKt;
import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.keyguard.config.KeyguardStyleConfigTypeAdapter;
import com.oplus.keyguard.config.WidgetsDataConfig;
import com.oplus.keyguard.config.WidgetsDataConfigTypeAdapter;
import com.oplus.keyguard.config.WidgetsStyleConfig;
import com.oplus.keyguard.config.WidgetsStyleConfigTypeAdapter;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleUtils {
    public static final KeyguardStyleUtils INSTANCE = new KeyguardStyleUtils();
    private static final String TAG = "KeyguardStyleUtils";

    public static final boolean is17NewClock(String str) {
        return Intrinsics.areEqual(str, "com.oplus.keyguard.clock.digital") || Intrinsics.areEqual(str, SmoothTransitionController.KEYGUARD_TEXT_CLOCK);
    }

    public static final boolean isBaseClock(String str) {
        return Intrinsics.areEqual(str, "com.oplus.keyguard.clock.base");
    }

    public static final boolean isStyleClockPlugin(String str) {
        return str != null && StringsKt__StringsJVMKt.startsWith(str, CommonConstants.KEYGUARD_STYLE_CLOCK_PKG_NAME_PREFIX, false);
    }

    public static final boolean isStyleWidgetExists(String str) {
        String widgetStyleConfig;
        String gridDataString;
        KeyguardStyleConfig keyguardStyleConfig = (KeyguardStyleConfig) ConfigKt.fromJsonString(KeyguardStyleConfig.class, str, new Function1() { // from class: com.oplus.keyguard.util.KeyguardStyleUtils$isStyleWidgetExists$keyguardStyleConfig$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(GsonBuilder gsonBuilder) {
                gsonBuilder.registerTypeAdapter(new KeyguardStyleConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), KeyguardStyleConfig.class);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GsonBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        if (keyguardStyleConfig != null && (widgetStyleConfig = keyguardStyleConfig.getWidgetStyleConfig()) != null) {
            WidgetsStyleConfig widgetsStyleConfig = (WidgetsStyleConfig) ConfigKt.fromJsonString(WidgetsStyleConfig.class, widgetStyleConfig, new Function1() { // from class: com.oplus.keyguard.util.KeyguardStyleUtils$isStyleWidgetExists$1$widgetStyleConfig$1
                /* JADX WARN: Multi-variable type inference failed */
                public final void invoke(GsonBuilder gsonBuilder) {
                    gsonBuilder.registerTypeAdapter(new WidgetsStyleConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), WidgetsStyleConfig.class);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GsonBuilder) obj);
                    return Unit.INSTANCE;
                }
            });
            WidgetsDataConfig widgetsDataConfig = (WidgetsDataConfig) ConfigKt.fromJsonString(WidgetsDataConfig.class, widgetsStyleConfig != null ? widgetsStyleConfig.getStyleWidgetsConfig() : null, new Function1() { // from class: com.oplus.keyguard.util.KeyguardStyleUtils$isStyleWidgetExists$1$widgetsDataConfig$1
                /* JADX WARN: Multi-variable type inference failed */
                public final void invoke(GsonBuilder gsonBuilder) {
                    gsonBuilder.registerTypeAdapter(new WidgetsDataConfigTypeAdapter(null, 1, 0 == true ? 1 : 0), WidgetsDataConfig.class);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GsonBuilder) obj);
                    return Unit.INSTANCE;
                }
            });
            if (widgetsDataConfig != null && (gridDataString = widgetsDataConfig.getGridDataString()) != null && gridDataString.length() > 0) {
                return true;
            }
        }
        return false;
    }
}
