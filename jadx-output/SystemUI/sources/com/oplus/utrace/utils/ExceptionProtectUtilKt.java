package com.oplus.utrace.utils;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ExceptionProtectUtilKt {
    private static final String OPLUS_CUSTOMIZE_CTA_USER_EXPERIENCE = "oplus_customize_cta_user_experience";
    private static final String TAG = "UTrace.Lib.ProtectUtil";

    public static final <T extends Parcelable> T readParcelableSafe(Parcel parcel, ClassLoader classLoader) {
        Object objM10817constructorimpl;
        try {
            Parcelable parcelable = parcel.readParcelable(classLoader);
            if (parcelable == null) {
                parcelable = null;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(parcelable);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Logs.INSTANCE.w(TAG, Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "readParcelableSafe: "), thM10818exceptionOrNullimpl);
        }
        return (T) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }
}
