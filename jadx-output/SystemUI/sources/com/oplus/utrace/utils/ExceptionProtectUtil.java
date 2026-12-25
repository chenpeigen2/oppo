package com.oplus.utrace.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExceptionProtectUtil {
    public static final ExceptionProtectUtil INSTANCE = new ExceptionProtectUtil();
    public static boolean isTesting;
    private static Context mContext;
    public static volatile long queryTime;
    public static volatile boolean userExperienceProgram;

    public static final boolean checkUserSwitch() {
        Object objM10817constructorimpl;
        ContentResolver contentResolver;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - queryTime > 60000) {
            try {
                Context context = mContext;
                objM10817constructorimpl = Result.m10817constructorimpl((context == null || (contentResolver = context.getContentResolver()) == null) ? null : Integer.valueOf(Settings.System.getInt(contentResolver, "oplus_customize_cta_user_experience")));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Logs.INSTANCE.w("UTrace.Lib.ProtectUtil", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "isUserExperienceToggleOn Exception: "), thM10818exceptionOrNullimpl);
            }
            Integer num = (Integer) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
            Logs logs = Logs.INSTANCE;
            logs.d("UTrace.Lib.ProtectUtil", Intrinsics.stringPlus(num, "isUserExperienceToggleOn result="));
            userExperienceProgram = num != null && num.intValue() == 1;
            logs.i("UTrace.Lib.ProtectUtil", Intrinsics.stringPlus(Boolean.valueOf(userExperienceProgram), "userExperienceProgram: "));
            queryTime = jCurrentTimeMillis;
        }
        return userExperienceProgram || isTesting;
    }

    public static final void setContext(Context context) {
        mContext = context;
    }

    public final void setTesting(boolean z) {
        isTesting = z;
    }
}
