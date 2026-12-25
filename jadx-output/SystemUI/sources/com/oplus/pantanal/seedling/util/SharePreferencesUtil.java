package com.oplus.pantanal.seedling.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SharePreferencesUtil {
    public static final SharePreferencesUtil INSTANCE = new SharePreferencesUtil();
    private static final String TAG = "SharePreferencesUtil";
    private static SharedPreferences.Editor editor;
    private static SharedPreferences sharePreferences;

    public static final Map<String, ?> getAll() {
        SharedPreferences sharedPreferences = sharePreferences;
        if (sharedPreferences != null) {
            return sharedPreferences.getAll();
        }
        return null;
    }

    public static final synchronized void initSP(Context context) {
        Object objM10817constructorimpl;
        try {
            if (sharePreferences == null) {
                Logger.INSTANCE.i(TAG, "initSP");
                try {
                    SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("seedlingSupportSdk", 0);
                    sharePreferences = sharedPreferences;
                    editor = sharedPreferences != null ? sharedPreferences.edit() : null;
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    Logger.INSTANCE.e(TAG, "getPrefs error: " + thM10818exceptionOrNullimpl);
                }
            } else {
                Logger.INSTANCE.i(TAG, "initSP already init");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static final void putInt(String str, int i) {
        SharedPreferences.Editor editor2 = editor;
        if (editor2 != null) {
            editor2.putInt(str, i);
        }
        SharedPreferences.Editor editor3 = editor;
        if (editor3 != null) {
            editor3.commit();
        }
    }

    public static final void remove(String str) {
        SharedPreferences.Editor editor2 = editor;
        if (editor2 != null) {
            editor2.remove(str);
        }
        SharedPreferences.Editor editor3 = editor;
        if (editor3 != null) {
            editor3.commit();
        }
    }
}
