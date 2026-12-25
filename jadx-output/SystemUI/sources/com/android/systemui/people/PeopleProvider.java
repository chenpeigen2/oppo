package com.android.systemui.people;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.widget.RemoteViews;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.application.ContentProviderContextAvailableCallback;
import com.android.systemui.application.ContentProviderContextInitializer;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import dagger.Lazy;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class PeopleProvider extends ContentProvider implements ContentProviderContextInitializer {
    private static final boolean DEBUG = false;
    private static final String EMPTY_STRING = "";
    private static final String TAG = "PeopleProvider";
    private ContentProviderContextAvailableCallback mCallback;
    Lazy mPeopleSpaceWidgetManager;

    private boolean doesCallerHavePermission() {
        return getContext().checkPermission("android.permission.GET_PEOPLE_TILE_PREVIEW", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        ((SystemUIAppComponentFactoryBase.C11771) this.mCallback).onContextAvailable(context);
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (!doesCallerHavePermission()) {
            String callingPackage = getCallingPackage();
            Log.w(TAG, "API not accessible to calling package: " + callingPackage);
            throw new SecurityException(FileProvider$$ExternalSyntheticOutline0.m("API not accessible to calling package: ", callingPackage));
        }
        if (!"get_people_tile_preview".equals(str)) {
            Log.w(TAG, "Invalid method");
            Path$$ExternalSyntheticBUOutline0.m("Invalid method");
            return null;
        }
        if (bundle == null) {
            Log.w(TAG, "Extras can't be null");
            Path$$ExternalSyntheticBUOutline0.m("Extras can't be null");
            return null;
        }
        String string = bundle.getString("shortcut_id", "");
        String string2 = bundle.getString("package_name", "");
        UserHandle userHandle = (UserHandle) bundle.getParcelable("user_handle");
        if (string.isEmpty()) {
            Log.w(TAG, "Invalid shortcut id");
            Path$$ExternalSyntheticBUOutline0.m("Invalid shortcut id");
            return null;
        }
        if (string2.isEmpty()) {
            Log.w(TAG, "Invalid package name");
            Path$$ExternalSyntheticBUOutline0.m("Invalid package name");
            return null;
        }
        if (userHandle == null) {
            Log.w(TAG, "Null user handle");
            Path$$ExternalSyntheticBUOutline0.m("Null user handle");
            return null;
        }
        Lazy lazy = this.mPeopleSpaceWidgetManager;
        if (lazy == null || lazy.get() == null) {
            Log.e(TAG, "Could not initialize people widget manager");
            return null;
        }
        RemoteViews preview = ((PeopleSpaceWidgetManager) this.mPeopleSpaceWidgetManager.get()).getPreview(string, userHandle, string2, bundle);
        if (preview == null) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("remote_views", preview);
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new IllegalArgumentException("Invalid method");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new IllegalArgumentException("Invalid method");
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new IllegalArgumentException("Invalid method");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new IllegalArgumentException("Invalid method");
    }

    @Override // com.android.systemui.application.ContentProviderContextInitializer
    public void setContextAvailableCallback(ContentProviderContextAvailableCallback contentProviderContextAvailableCallback) {
        this.mCallback = contentProviderContextAvailableCallback;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new IllegalArgumentException("Invalid method");
    }
}
