package com.oplus.keyguard.config;

import android.util.Log;
import com.google.gson.GsonBuilder;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ConfigKt {
    public static final int HASH_EFFECTIVE_CODE = 31;

    public static final <T extends Config> T fromJsonString(Class<T> cls, String str, Function1 function1) {
        Object objM10817constructorimpl;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            GsonBuilder gsonBuilder = new GsonBuilder();
            if (function1 != null) {
                function1.invoke(gsonBuilder);
            }
            objM10817constructorimpl = Result.m10817constructorimpl((Config) gsonBuilder.create().fromJson(cls, str));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(cls.getSimpleName(), "fromJsonString: From json fail!", thM10818exceptionOrNullimpl);
        }
        return (T) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    public static /* synthetic */ Config fromJsonString$default(Class cls, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return fromJsonString(cls, str, function1);
    }

    public static final String toJsonString(Config config, Function1 function1) {
        Object objM10817constructorimpl;
        try {
            GsonBuilder gsonBuilder = new GsonBuilder();
            if (function1 != null) {
                function1.invoke(gsonBuilder);
            }
            objM10817constructorimpl = Result.m10817constructorimpl(gsonBuilder.create().toJson(config));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            String simpleName = config != null ? config.getClass().getSimpleName() : null;
            if (simpleName == null) {
                simpleName = "Config";
            }
            Log.e(simpleName, "toJsonString: To json fail!", thM10818exceptionOrNullimpl);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        return (String) objM10817constructorimpl;
    }

    public static /* synthetic */ String toJsonString$default(Config config, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        return toJsonString(config, function1);
    }
}
