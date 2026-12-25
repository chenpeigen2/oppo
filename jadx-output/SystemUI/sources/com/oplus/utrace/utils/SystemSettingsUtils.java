package com.oplus.utrace.utils;

import android.content.ContentResolver;
import android.net.Uri;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum SystemSettingsUtils {
    LOG_DEBUG_LEVEL;

    private final SystemSettingsAccessor$SettingsTable mTable;
    private final String mKeyName = "log_switch_type";
    private final Uri mAppointUri = null;

    SystemSettingsUtils(SystemSettingsAccessor$SettingsTable systemSettingsAccessor$SettingsTable) {
        this.mTable = systemSettingsAccessor$SettingsTable;
    }

    private final Uri getAppointUri() {
        return this.mAppointUri;
    }

    public static /* synthetic */ float getFloat$default(SystemSettingsUtils systemSettingsUtils, ContentResolver contentResolver, float f, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: getFloat");
            return 0.0f;
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return systemSettingsUtils.getFloat(contentResolver, f);
    }

    public static /* synthetic */ int getInt$default(SystemSettingsUtils systemSettingsUtils, ContentResolver contentResolver, int i, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: getInt");
            return 0;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return systemSettingsUtils.getInt(contentResolver, i);
    }

    public static /* synthetic */ long getLong$default(SystemSettingsUtils systemSettingsUtils, ContentResolver contentResolver, long j, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: getLong");
            return 0L;
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        return systemSettingsUtils.getLong(contentResolver, j);
    }

    public static /* synthetic */ String getString$default(SystemSettingsUtils systemSettingsUtils, ContentResolver contentResolver, String str, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: getString");
            return null;
        }
        if ((i & 2) != 0) {
            str = "";
        }
        return systemSettingsUtils.getString(contentResolver, str);
    }

    private final SystemSettingsAccessor$ITableAccessor getTable() {
        return this.mTable;
    }

    public final float getFloat(ContentResolver contentResolver, float f) {
        return getTable().getFloat(contentResolver, getKeyName(), f);
    }

    public final int getInt(ContentResolver contentResolver, int i) {
        return getTable().getInt(contentResolver, getKeyName(), i);
    }

    public final String getKeyName() {
        return this.mKeyName;
    }

    public final long getLong(ContentResolver contentResolver, long j) {
        return getTable().getLong(contentResolver, getKeyName(), j);
    }

    public final String getString(ContentResolver contentResolver, String str) {
        return getTable().getString(contentResolver, getKeyName(), str);
    }

    public final Uri getUri() {
        Uri appointUri = getAppointUri();
        return appointUri == null ? getTable().getUriFor(getKeyName()) : appointUri;
    }

    public final float getFloat(ContentResolver contentResolver) {
        return getFloat$default(this, contentResolver, 0.0f, 2, null);
    }

    public final int getInt(ContentResolver contentResolver) {
        return getInt$default(this, contentResolver, 0, 2, null);
    }

    public final long getLong(ContentResolver contentResolver) {
        return getLong$default(this, contentResolver, 0L, 2, null);
    }

    public final String getString(ContentResolver contentResolver) {
        return getString$default(this, contentResolver, null, 2, null);
    }
}
