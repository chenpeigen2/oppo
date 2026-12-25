package com.oplus.keyguard.settings;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppData;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardSettingProvider extends ContentProvider {
    public static final Companion Companion = new Companion();
    private static final String METHOD_GET_DISABLE_PICTORIAL = "getNeedDisablePictorial";
    private static final String METHOD_GET_OPLUS_GL_PICTORIAL_MESSAGE = "getOplusGLPictorialMessage";
    private static final String METHOD_GET_OPLUS_KEYGUARD_INFO = "getOplusKeyguardInfo";
    private static final String METHOD_GET_PICTORIAL_MESSAGE = "getPictorialMessage";
    private static final String METHOD_GET_SHOULD_HIDE_SENSITIVE = "getShouldHideSensitive";
    private static final String PARAM_SBN_KEY = "key";
    private static final String PARAM_SBN_PACKAGE_NAME = "packageName";
    private static final String PARAM_SBN_UID = "uid";
    private static final String RESULT_DEF_PICTORIAL_ENABLE = "defPictorialEnable";
    private static final String RESULT_DEF_PICTORIAL_PACKAGE = "defPictorialPackage";
    private static final String RESULT_DEF_PICTORIAL_SETTING_ACTIVITY = "defPictorialSettingsActivity";
    private static final String RESULT_DEF_PICTORIAL_STATUS = "defPictorialStatus";
    private static final String RESULT_DEF_PICTORIAL_TITLE = "defPictorialTitle";
    private static final String RESULT_DISABLE_PICTORIAL = "needDisablePictorial";
    private static final String RESULT_OPLUSGL_PICTORIAL_ENABLE = "oplusGLPictorialEnable";
    private static final String RESULT_OPLUSGL_PICTORIAL_PACKAGE = "oplusGLPictorialPackage";
    private static final String RESULT_OPLUSGL_PICTORIAL_SETTING_ACTIVITY = "oplusGLPictorialSettingsActivity";
    private static final String RESULT_OPLUSGL_PICTORIAL_STATUS = "oplusGLPictorialStatus";
    private static final String RESULT_OPLUSGL_PICTORIAL_TITLE = "oplusGLPictorialTitle";
    private static final String RESULT_PICTORIAL_PACKAGE = "pictorialPackage";
    private static final String RESULT_PICTORIAL_SETTING_ACTIVITY = "pictorialSettingsActivity";
    private static final String RESULT_PICTORIAL_TITLE = "pictorialTitle";
    private static final String RESULT_SHOULD_HIDE_SENSITIVE = "shouldHideSensitive";
    private static final String TAG = "KeyguardSettingProvider";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    private final PictorialAppData gePictorialAppData() {
        return ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getPictorialAppData();
    }

    private final PictorialMediator getPictorialMediator() {
        return (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0228  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle call(java.lang.String r17, java.lang.String r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.settings.KeyguardSettingProvider.call(java.lang.String, java.lang.String, android.os.Bundle):android.os.Bundle");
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
        KgdLogUtil.i(TAG, "KeyguardSettingProvider oncreate");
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
