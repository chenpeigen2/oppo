package com.oplus.systemui.media.seedling.utils;

import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.wrapper.app.ActivityThread;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class FeatureOption$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String string = AppFeatureProviderUtils.getString(ActivityThread.currentApplication().getContentResolver(), "com.oplus.mediacontroller.fluidConfig", "");
        if (string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                boolean zOptBoolean = jSONObject.optBoolean("disable_anim", false);
                int iOptInt = jSONObject.optInt("temperature_threshold", 47);
                OplusNotificationLogger.logMediaSeedling("FeatureOption", "mediaController fluidConfig feature: ".concat(string));
                return new Pair(Boolean.valueOf(zOptBoolean), Integer.valueOf(iOptInt));
            } catch (JSONException e) {
                OplusNotificationLogger.logMediaSeedling("FeatureOption", "json exception: " + e.getMessage() + "; fluidConfig: " + string);
            }
        }
        return new Pair(Boolean.FALSE, 47);
    }
}
