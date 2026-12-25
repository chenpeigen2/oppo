package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FpQLSettingVisibilityProvider extends ContentProvider {
    private static final String KEY_ITEM_VISIBLE = "com.oplus.settings.item_visible";
    private static final String METHOD_VISIBILITY_ATTR = "getVisibilityAttr";
    private static final String TAG = "FpQLSettingVisibilityProvider";
    private static final int VALUE_VISIBILITY_GONE = 1;
    private static final int VALUE_VISIBILITY_VISIBLE = 0;

    private int getVisibilityState() {
        KeyguardFeatureOption.INSTANCE.getClass();
        int i = !KeyguardFeatureOption.isSupportFingerprintQuickLaunch() ? 1 : 0;
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "getVisibilityState, visibility=", TAG);
        return i;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d(TAG, "call, method=" + str + ", uri=" + str2);
        }
        Bundle bundle2 = new Bundle();
        str.hashCode();
        if (!str.equals(METHOD_VISIBILITY_ATTR)) {
            return bundle2;
        }
        bundle2.putInt("com.oplus.settings.item_visible", getVisibilityState());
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
