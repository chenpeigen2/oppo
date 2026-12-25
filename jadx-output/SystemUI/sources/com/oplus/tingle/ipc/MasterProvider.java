package com.oplus.tingle.ipc;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.oplus.shield.PermissionCheck;
import com.oplus.shield.utils.DebugUtils;
import com.oplus.tingle.Constants;
import com.oplus.tingle.ipc.cursor.ProviderCursor;
import com.oplus.tingle.ipc.utils.Logger;
import com.oplus.tingle.ipc.utils.VersionUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class MasterProvider extends ContentProvider {
    private static final String SECURITY_PERMISSION = "com.oplus.permission.safe.SECURITY";
    private static final String TAG = "MasterProvider";

    private IBinder getMasterBinder() {
        return VersionUtils.isOsVersion11_3() ? Master.getInstance() : (IBinder) getMasterBinderCompat();
    }

    private static Object getMasterBinderCompat() {
        return null;
    }

    private String getSecurityPermission() {
        return VersionUtils.isOsVersion11_3() ? SECURITY_PERMISSION : (String) getSecurityPermissionCompat();
    }

    private static Object getSecurityPermissionCompat() {
        return null;
    }

    private boolean hasPermission() {
        DebugUtils.getInstance().getClass();
        return (!DebugUtils.mIsReleaseVersion && DebugUtils.isDebugMode) || getContext().checkCallingPermission(getSecurityPermission()) == 0;
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (hasPermission()) {
            if ("sendBinder".equals(str)) {
                bundle2.putBinder(Constants.getExtraBinder(), getMasterBinder());
            }
            return bundle2;
        }
        Logger.e(TAG, "<CALL> Calling package : [" + getCallingPackage() + "] have no permission : " + getSecurityPermission(), new Object[0]);
        bundle2.putBinder(Constants.getExtraBinder(), null);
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
        if (Logger.sDEBUG) {
            Log.d("Tingle->".concat(TAG), "Provider onCreate");
        }
        PermissionCheck.getInstance().init(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!hasPermission()) {
            Logger.e(TAG, "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : " + getSecurityPermission(), new Object[0]);
            return null;
        }
        IBinder masterBinder = getMasterBinder();
        if (ProviderCursor.mCursor == null) {
            synchronized (ProviderCursor.class) {
                try {
                    if (ProviderCursor.mCursor == null) {
                        ProviderCursor providerCursor = new ProviderCursor(ProviderCursor.DEFAULT_COLUMNS);
                        Bundle bundle = new Bundle();
                        providerCursor.binderExtras = bundle;
                        bundle.putBinder("IBinder", masterBinder);
                        ProviderCursor.mCursor = providerCursor;
                    }
                } finally {
                }
            }
        }
        return ProviderCursor.mCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
