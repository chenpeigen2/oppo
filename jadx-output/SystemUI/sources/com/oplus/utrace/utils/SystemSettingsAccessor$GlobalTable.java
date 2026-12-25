package com.oplus.utrace.utils;

import android.content.ContentResolver;
import android.net.Uri;
import android.provider.Settings;
import com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SystemSettingsAccessor$GlobalTable implements SystemSettingsAccessor$ITableAccessor {
    public static final SystemSettingsAccessor$GlobalTable INSTANCE = new SystemSettingsAccessor$GlobalTable();

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public float getFloat(ContentResolver contentResolver, String str, float f) {
        return Settings.Global.getFloat(contentResolver, str, f);
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public int getInt(ContentResolver contentResolver, String str, int i) {
        return Settings.Global.getInt(contentResolver, str, i);
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public long getLong(ContentResolver contentResolver, String str, long j) {
        return Settings.Global.getLong(contentResolver, str, j);
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public String getString(final ContentResolver contentResolver, final String str, String str2) {
        return withDefaultString(str2, new Function0() { // from class: com.oplus.utrace.utils.SystemSettingsAccessor$GlobalTable$getString$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return Settings.Global.getString(contentResolver, str);
            }
        });
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public Uri getUriFor(String str) {
        return Settings.Global.getUriFor(str);
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public String withDefaultString(String str, Function0 function0) {
        return SystemSettingsAccessor$ITableAccessor.DefaultImpls.withDefaultString(this, str, function0);
    }
}
