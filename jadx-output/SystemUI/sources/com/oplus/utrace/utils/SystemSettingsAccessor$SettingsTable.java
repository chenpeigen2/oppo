package com.oplus.utrace.utils;

import android.content.ContentResolver;
import android.net.Uri;
import com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum SystemSettingsAccessor$SettingsTable implements SystemSettingsAccessor$ITableAccessor {
    GLOBAL(SystemSettingsAccessor$GlobalTable.INSTANCE),
    SECURE(SystemSettingsAccessor$SecureTable.INSTANCE),
    SYSTEM(SystemSettingsAccessor$SystemTable.INSTANCE);

    private final SystemSettingsAccessor$ITableAccessor tableImpl;

    SystemSettingsAccessor$SettingsTable(SystemSettingsAccessor$ITableAccessor systemSettingsAccessor$ITableAccessor) {
        this.tableImpl = systemSettingsAccessor$ITableAccessor;
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public float getFloat(ContentResolver contentResolver, String str, float f) {
        return this.tableImpl.getFloat(contentResolver, str, f);
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public int getInt(ContentResolver contentResolver, String str, int i) {
        return this.tableImpl.getInt(contentResolver, str, i);
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public long getLong(ContentResolver contentResolver, String str, long j) {
        return this.tableImpl.getLong(contentResolver, str, j);
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public String getString(ContentResolver contentResolver, String str, String str2) {
        return this.tableImpl.getString(contentResolver, str, str2);
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public Uri getUriFor(String str) {
        return this.tableImpl.getUriFor(str);
    }

    @Override // com.oplus.utrace.utils.SystemSettingsAccessor$ITableAccessor
    public String withDefaultString(String str, Function0 function0) {
        return SystemSettingsAccessor$ITableAccessor.DefaultImpls.withDefaultString(this, str, function0);
    }
}
