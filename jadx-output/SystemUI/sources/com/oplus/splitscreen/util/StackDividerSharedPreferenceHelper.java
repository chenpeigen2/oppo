package com.oplus.splitscreen.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StackDividerSharedPreferenceHelper {
    public static StackDividerSharedPreferenceHelper sInstance;
    public SharedPreferences mSharedPreference;

    public static StackDividerSharedPreferenceHelper getInstance(Context context) {
        if (sInstance == null) {
            StackDividerSharedPreferenceHelper stackDividerSharedPreferenceHelper = new StackDividerSharedPreferenceHelper();
            stackDividerSharedPreferenceHelper.mSharedPreference = context.getSharedPreferences("com.oplusos.systemui.stackdivider", 0);
            VarHandle.storeStoreFence();
            sInstance = stackDividerSharedPreferenceHelper;
        }
        return sInstance;
    }
}
