package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SpeechAssistAccessProvider extends ContentProvider {
    public static final String APIPROXY_BIZ_CODE = "apiproxy_biz_code";
    public static final String APIPROXY_BIZ_MESSAGE = "apiproxy_biz_message";
    public static final String APIPROXY_BIZ_TEXT = "apiproxy_biz_text";
    public static final String APIPROXY_BIZ_TTS = "apiproxy_biz_tts";
    public static final int CODE_FAILED_UN_KNOW = 1;
    public static final int CODE_NOT_SUPPORT = 2;
    public static final int CODE_SUCCESS = 0;
    public static final Companion Companion = new Companion();
    private static final String MESSAGE_FAILED = "failed";
    public static final String MESSAGE_OK = "ok";
    public static final String METHOD_JUMP_FP_QUICK_LAUNCH = "jump_fp_quick_launch";
    public static final String TAG = "SystemUI_SpeechAssistAccessProvider";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    private final void buildResultBundle(Bundle bundle, int i, String str, String str2) {
        Fragment$5$$ExternalSyntheticOutline0.m("buildResultBundle tts=", str2, TAG);
        bundle.putInt(APIPROXY_BIZ_CODE, i);
        bundle.putString(APIPROXY_BIZ_MESSAGE, str);
        bundle.putString(APIPROXY_BIZ_TEXT, str2);
        bundle.putString(APIPROXY_BIZ_TTS, str2);
    }

    private final void gotoFpQuickLaunchPage(Bundle bundle) {
        Context context = getContext();
        if (context != null) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isSupportUdfps()) {
                Log.d(TAG, "gotoFpQuickLaunchPage return, the device is non-under-screen fingerprint");
                buildResultBundle(bundle, 2, MESSAGE_FAILED, context.getResources().getString(R.string.tts_open_fingerprint_quick_start_failed));
                return;
            }
            Log.d(TAG, "gotoFpQuickLaunchPage start FpQLSettingsActivity");
            Intent intent = new Intent(context, (Class<?>) FpQLSettingsActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(67108864);
            context.startActivity(intent);
            buildResultBundle(bundle, 0, MESSAGE_OK, context.getResources().getString(R.string.tts_open_fingerprint_quick_start_succeed));
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("call method=", str, ", arg=", str2, ", extras=");
        sbM.append(bundle);
        Log.d(TAG, sbM.toString());
        Bundle bundle2 = new Bundle();
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (!Intrinsics.areEqual(str, METHOD_JUMP_FP_QUICK_LAUNCH)) {
                return super.call(str, str2, bundle);
            }
            gotoFpQuickLaunchPage(bundle2);
            return bundle2;
        } catch (Exception e) {
            Log.e(TAG, "call failed ex=" + e);
            return bundle2;
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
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
        Log.d(TAG, "onCreate");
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
