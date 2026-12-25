package com.oplus.synergynotificationsdk;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationIntentProvider extends ContentProvider {
    public static final String AUTHORITY = "com.oplus.notificationintentprovider";
    public static final String METHOD_GET_NOTIFICATION_INTENT = "get_notification_intent";
    public static final String QUERY_PATH = "query";
    public static final Companion Companion = new Companion();
    private static final Uri CONTENT_URI = Uri.parse("content://com.oplus.notificationintentprovider/query");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Uri getCONTENT_URI() {
            return NotificationIntentProvider.CONTENT_URI;
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (!Intrinsics.areEqual(str, METHOD_GET_NOTIFICATION_INTENT)) {
            Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Unknown method: ", str));
            return null;
        }
        if (str2 == null) {
            Path$$ExternalSyntheticBUOutline0.m("Input string is required");
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("intent_key", SynergyNotificationManager.Companion.getInstance().getSynergyNotificationIntent(str2));
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
