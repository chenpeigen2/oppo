package com.oplus.utrace.utils;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface SystemSettingsAccessor$ITableAccessor {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DefaultImpls {
        public static String withDefaultString(SystemSettingsAccessor$ITableAccessor systemSettingsAccessor$ITableAccessor, String str, Function0 function0) {
            String str2 = (String) function0.invoke();
            if (str2 != null) {
                if (TextUtils.isEmpty(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    return str2;
                }
            }
            return str;
        }
    }

    float getFloat(ContentResolver contentResolver, String str, float f);

    int getInt(ContentResolver contentResolver, String str, int i);

    long getLong(ContentResolver contentResolver, String str, long j);

    String getString(ContentResolver contentResolver, String str, String str2);

    Uri getUriFor(String str);

    String withDefaultString(String str, Function0 function0);
}
