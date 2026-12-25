package com.oplusos.systemui.common.util;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ServiceManager;
import android.util.Log;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PerformanceUtils {
    public static final PerformanceUtils INSTANCE = new PerformanceUtils();
    private static final String ISURFACE = "android.ui.ISurfaceComposer";
    private static final String TAG = "PerformanceUtils";

    public static final void notifyAnimationNotification() {
        notifySFAnimating(400);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "PerformanceUtils-->notifyAnimationNotification notifySFAnimating done");
        }
    }

    public static final void notifySFAnimating(int i) {
        Object objM10817constructorimpl;
        IBinder service = ServiceManager.getService("SurfaceFlinger");
        if (service == null) {
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(ISURFACE);
            if (i <= 0) {
                parcelObtain.writeInt(400);
            } else {
                parcelObtain.writeInt(i);
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(service.transact(21020, parcelObtain, null, 1)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("notifySFAnimating error: ", thM10818exceptionOrNullimpl), null, 8);
        }
        parcelObtain.recycle();
    }
}
