package com.android.systemui.shared.clocks;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ClockRegistry$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Rendering clock ", logMessage.getStr1());
            case 1:
                return Bundler$$ExternalSyntheticOutline0.m("Clock ", logMessage.getStr1(), " not loaded; using default");
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("Clock ", logMessage.getStr1(), " not found; using default");
            case 3:
                return CarZone$$ExternalSyntheticOutline0.m("Disconnected ", logMessage.getStr1(), " @", logMessage.getStr2(), logMessage.getBool1() ? " (Current Clock)" : "");
            case 4:
                return CarZone$$ExternalSyntheticOutline0.m("Unloaded ", logMessage.getStr1(), " @", logMessage.getStr2(), logMessage.getBool1() ? " (Current Clock)" : "");
            case 5:
                return CarZone$$ExternalSyntheticOutline0.m("Connected ", logMessage.getStr1(), " @", logMessage.getStr2(), logMessage.getBool1() ? " (Current Clock)" : "");
            case 6:
                return CarZone$$ExternalSyntheticOutline0.m("Loaded ", logMessage.getStr1(), " @", logMessage.getStr2(), logMessage.getBool1() ? " (Current Clock)" : "");
            case 7:
                return Bundler$$ExternalSyntheticOutline0.m("Failed to create preview clock: '", logMessage.getStr1(), "'; using default");
            case 8:
                return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Clock Id conflict on unload: ", logMessage.getStr1(), " is double registered by ", logMessage.getStr2(), " and "), logMessage.getStr3(), ". Using ", logMessage.getStr2(), " since it was attached first.");
            case 9:
                return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Clock Id conflict on load: ", logMessage.getStr1(), " is double registered by ", logMessage.getStr2(), " and "), logMessage.getStr3(), ". Using ", logMessage.getStr2(), " since it was attached first.");
            case 10:
                return FileProvider$$ExternalSyntheticOutline0.m("Loading clock package: ", logMessage.getStr1());
            case 11:
                return FileProvider$$ExternalSyntheticOutline0.m("Loading unrecognized clock package: ", logMessage.getStr1());
            case 12:
                return FileProvider$$ExternalSyntheticOutline0.m("Skipping initial load of known clock package: ", logMessage.getStr1());
            default:
                return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Clock Id conflict on attach: ", logMessage.getStr1(), " is double registered by ", logMessage.getStr2(), " and "), logMessage.getStr3(), ". Using ", logMessage.getStr2(), " since it was attached first.");
        }
    }
}
