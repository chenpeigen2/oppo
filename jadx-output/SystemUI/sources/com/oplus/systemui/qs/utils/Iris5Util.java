package com.oplus.systemui.qs.utils;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Iris5Util {
    private static final String KEEP_ALIVE_APP_NAME = "com.oplus.multimedia.pixelworks";
    public static final String KEY_CUSTOMIZE_MULTIMEDIA_VIDEO_SUPER_RESOLUTION = "customize_multimedia_video_super_resolution";
    public static final String KEY_OSIE_IRIS5_SWITCH = "osie_iris5_switch";
    public static final String KEY_OSIE_MOTION_FLUENCY_SWITCH;
    public static final String KEY_VIDEO_SWITCH = "osie_video_display_switch";
    private static final String TAG = "Iris5Util";
    public static final Iris5Util INSTANCE = new Iris5Util();
    public static final Uri KEEP_ALIVE_PROVIDER_URI = Uri.parse("content://com.oplus.appmanager.provider.db/settings_table");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.utils.Iris5Util$setIris5Switch$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ int $switchState;

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.$switchState;
            Context context = this.$context;
            synchronized (Iris5Util.class) {
                ContentValues contentValues = new ContentValues(2);
                contentValues.put("packageName", Iris5Util.KEEP_ALIVE_APP_NAME);
                contentValues.put("startState", Integer.valueOf(i));
                try {
                    context.getContentResolver().insert(Iris5Util.KEEP_ALIVE_PROVIDER_URI, contentValues);
                } catch (Exception e) {
                    LogUtil.e$default(LogUtil.TAG_QS, Iris5Util.TAG, "Error occur while insert keep alive info" + e, null, 8);
                }
            }
        }
    }

    static {
        QSFeatureOption.INSTANCE.getClass();
        KEY_OSIE_MOTION_FLUENCY_SWITCH = QSFeatureOption.isSupportIris5Rlm() ? "osie_motion_fluency_switch_rlm" : "osie_motion_fluency_switch";
    }

    public static final boolean isIris5MotionFluencySwitch(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), KEY_OSIE_MOTION_FLUENCY_SWITCH, 0) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isIris5Switch(android.content.Context r3) {
        /*
            boolean r0 = isIris5VideoSuperResolutionSwitchSupport()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L19
            boolean r0 = isOsieVideoDisplaySwitchSupport()
            if (r0 != 0) goto L19
            com.oplusos.systemui.common.feature.QSFeatureOption r0 = com.oplusos.systemui.common.feature.QSFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.QSFeatureOption.isSupportIris5()
            if (r0 == 0) goto L51
        L19:
            boolean r0 = isIris5VideoSuperResolutionSwitchSupport()
            if (r0 == 0) goto L29
            boolean r0 = isIris5VideoSuperResolutionSwitch(r3)
            if (r0 == 0) goto L29
            setIris5Switch(r3, r2)
            goto L51
        L29:
            boolean r0 = isOsieVideoDisplaySwitchSupport()
            if (r0 == 0) goto L39
            boolean r0 = isIris5VideoDisplaySwitch(r3)
            if (r0 == 0) goto L39
            setIris5Switch(r3, r2)
            goto L51
        L39:
            com.oplusos.systemui.common.feature.QSFeatureOption r0 = com.oplusos.systemui.common.feature.QSFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.QSFeatureOption.isSupportIris5()
            if (r0 == 0) goto L4e
            boolean r0 = isIris5MotionFluencySwitch(r3)
            if (r0 == 0) goto L4e
            setIris5Switch(r3, r2)
            goto L51
        L4e:
            setIris5Switch(r3, r1)
        L51:
            android.content.ContentResolver r3 = r3.getContentResolver()
            java.lang.String r0 = "osie_iris5_switch"
            int r3 = android.provider.Settings.Secure.getInt(r3, r0, r1)
            if (r3 != r2) goto L5f
            return r2
        L5f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.utils.Iris5Util.isIris5Switch(android.content.Context):boolean");
    }

    public static final boolean isIris5VideoDisplaySwitch(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), KEY_VIDEO_SWITCH, 0) == 1;
    }

    public static final boolean isIris5VideoSuperResolutionSwitch(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), KEY_CUSTOMIZE_MULTIMEDIA_VIDEO_SUPER_RESOLUTION, 0) == 1;
    }

    public static final boolean isIris5VideoSuperResolutionSwitchSupport() {
        if (OsBinderCacheUtils.getCurrentUserId() != 0) {
            return false;
        }
        QSFeatureOption.INSTANCE.getClass();
        return QSFeatureOption.isSupportVideoSuperResolution();
    }

    public static final boolean isOsieVideoDisplaySwitchSupport() {
        if (OsBinderCacheUtils.getCurrentUserId() != 0) {
            return false;
        }
        QSFeatureOption.INSTANCE.getClass();
        return QSFeatureOption.isSupportIris5() || QSFeatureOption.isSupportVideoOsie() || QSFeatureOption.isOsieAipqSupport();
    }

    public static final void setIris5Switch(Context context, boolean z) {
        Settings.Secure.putInt(context.getContentResolver(), KEY_OSIE_IRIS5_SWITCH, z ? 1 : 0);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$switchState = z ? 1 : 0;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(anonymousClass1);
    }
}
