package com.oplusos.systemui.common.util;

import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CommonLog {
    public static final Companion Companion = new Companion();
    public static final String TAG_MODULE = "OSCommon";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void error(String str, String str2, String str3, Throwable th) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[", str, "] ", str2, "() ");
            sbM.append(str3);
            sbM.append(" , tr: ");
            sbM.append(th.getMessage());
            Log.e(CommonLog.TAG_MODULE, sbM.toString());
        }

        public final void normal(String str, String str2) {
            Log.d(CommonLog.TAG_MODULE, CarZone$$ExternalSyntheticOutline0.m("[", str, "] ", str2, "()"));
        }

        public final void warning(String str, String str2, String str3) {
            ConstraintSet$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("[", str, "] ", str2, "() "), str3, CommonLog.TAG_MODULE);
        }

        public final void normal(String str, String str2, String str3) {
            ExifInterface$$ExternalSyntheticOutline1.m(ExifInterface$$ExternalSyntheticOutline1.m("[", str, "] ", str2, "() "), str3, CommonLog.TAG_MODULE);
        }

        public final void error(String str, String str2, Throwable th) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[", str, "] ", str2, "() , tr: ");
            sbM.append(th.getMessage());
            Log.e(CommonLog.TAG_MODULE, sbM.toString());
        }

        public final void error(String str, String str2, String str3) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[", str, "] ", str2, "() ");
            sbM.append(str3);
            Log.e(CommonLog.TAG_MODULE, sbM.toString());
        }
    }
}
