package com.android.systemui.keyguard.ui.composable.elements;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenElements$$ExternalSyntheticLambda3 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        String str3 = logMessage.getStr3();
        String str1 = logMessage.getStr1();
        int int1 = logMessage.getInt1();
        String str2 = logMessage.getStr2();
        int int2 = logMessage.getInt2();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("'", str3, "' has conflicting priority: ", str1, " (");
        BluetoothUtils$$ExternalSyntheticOutline0.m(int1, ") vs ", str2, " (", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(int2, ")", sbM);
    }
}
