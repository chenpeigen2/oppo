package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.hardware.display.OplusDisplayManager;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.sensor.backlight.OplusAODLightController;
import com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AodScreenBrightnessObserver extends ContentObserver {
    public static final Companion Companion = new Companion();
    public static final String SCREEN_BRIGHTNESS = "screen_brightness";
    private static final String TAG = "AodScreenBrightnessObserver";
    private static AodScreenBrightnessObserver instance;
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AodScreenBrightnessObserver getInstance() {
            return AodScreenBrightnessObserver.instance;
        }

        public final AodScreenBrightnessObserver register(Context context, Handler handler) {
            AodScreenBrightnessObserver aodScreenBrightnessObserver = AodScreenBrightnessObserver.instance;
            if (aodScreenBrightnessObserver == null) {
                aodScreenBrightnessObserver = new AodScreenBrightnessObserver(context, handler);
                context.getContentResolver().registerContentObserver(Settings.System.getUriFor("screen_brightness"), false, aodScreenBrightnessObserver);
                AodScreenBrightnessObserver.instance = aodScreenBrightnessObserver;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "AodScreenBrightnessObserver-->Screen brightness observer registered as singleton");
                }
            }
            return aodScreenBrightnessObserver;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.utils.AodScreenBrightnessObserver$onChange$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;

        @Override // java.lang.Runnable
        public final void run() {
            float systemFloatValue = AbsSettingsValueProxy.Companion.getSystemFloatValue(this.$context, "screen_brightness", -1.0f);
            if (systemFloatValue == -1.0f) {
                return;
            }
            OplusPanoramicAODLightController.Companion companion = OplusPanoramicAODLightController.Companion;
            companion.setSystemLevel(systemFloatValue);
            new OplusAODLightController(this.$context);
            float nitFromBrightness = OplusDisplayManager.getInstance().getNitFromBrightness(0, systemFloatValue);
            companion.setSystemNit(nitFromBrightness);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "AodScreenBrightnessObserver-->".concat(ListPopupWindow$$ExternalSyntheticOutline0.m("system BrightnessLevel= ", systemFloatValue, " ( nit=", nitFromBrightness, " )")));
            }
        }
    }

    public AodScreenBrightnessObserver(Context context, Handler handler) {
        super(handler);
        this.context = context;
    }

    private final Context getContext() {
        return this.context;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        String string;
        Context context = getContext();
        if (context == null) {
            return;
        }
        super.onChange(z, uri);
        if (uri == null || (string = uri.toString()) == null || !StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) "screen_brightness", false)) {
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThreadAtFront(anonymousClass1);
    }
}
