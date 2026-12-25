package com.oplus.systemui.media.seedling.ums;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.UserHandle;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UmsSettingsMode {
    public static final UmsSettingsMode INSTANCE = new UmsSettingsMode();
    private static final String NM_PROVIDER = "content://com.oplus.notificationmanager.livealert.provider";
    private static final String NM_PROVIDER_METHOD = "queryLiveAlertSettings";
    private static final String NM_PROVIDER_QUERY_KEY_SERVICE_IDS = "serviceIds";
    private static final String NM_PROVIDER_RESULT_KEY_CLOSED = "closedEntry";
    private static final String NM_PROVIDER_RESULT_KEY_ENABLE = "enable";
    private static final String NM_PROVIDER_RESULT_KEY_RESULT = "result";
    private static final String NM_SETTINGS_OBSERVER = "content://com.oplus.notificationmanager.livealert.provider/change_livealert_settings";
    private static final String TAG = "UmsSettingsMode";
    private static final String UMS_BUNDLE_KEY_FLUID_CLOUD_RESULT = "fluidCloudResult";
    private static final String UMS_CLOSE_ENTRY_KEY = "closeEntry";
    private static final String UMS_MEDIA_CONTROLLER_SWITCH = "serviceSwitch";
    private static final String UMS_QUERY_TYPE_KEY = "queryType";
    private static final String UMS_SERVICE_ID_KEY = "serviceId";
    private static final String UMS_SERVICE_ID_VALUE = "268452006";
    private static final String URI_UMS_QUERY_METHOD = "queryFluidCloud";
    private static final String URI_UMS_STATICTIS = "content://com.oplus.pantanal.ums.statictis";
    public static final String URI_UMS_STATICTIS_SETTINGS = "content://com.oplus.pantanal.ums.statictis/change_advice_settings";
    private static final Lazy observerUri$delegate;
    private static final Lazy providerUri$delegate;

    static {
        final int i = 0;
        providerUri$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.media.seedling.ums.UmsSettingsMode$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return Uri.parse(FeatureOption.isLiteLiveAlertDevice() ? "content://com.oplus.notificationmanager.livealert.provider" : "content://com.oplus.pantanal.ums.statictis");
                    default:
                        return Uri.parse(FeatureOption.isLiteLiveAlertDevice() ? "content://com.oplus.notificationmanager.livealert.provider/change_livealert_settings" : UmsSettingsMode.URI_UMS_STATICTIS_SETTINGS);
                }
            }
        });
        final int i2 = 1;
        observerUri$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.media.seedling.ums.UmsSettingsMode$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return Uri.parse(FeatureOption.isLiteLiveAlertDevice() ? "content://com.oplus.notificationmanager.livealert.provider" : "content://com.oplus.pantanal.ums.statictis");
                    default:
                        return Uri.parse(FeatureOption.isLiteLiveAlertDevice() ? "content://com.oplus.notificationmanager.livealert.provider/change_livealert_settings" : UmsSettingsMode.URI_UMS_STATICTIS_SETTINGS);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.systemui.util.kotlin.Quad getSettingsValue(android.content.Context r17) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.ums.UmsSettingsMode.getSettingsValue(android.content.Context):com.android.systemui.util.kotlin.Quad");
    }

    public static final boolean registerSettingObserver(Context context, ContentObserver contentObserver) {
        Object objM10817constructorimpl;
        UmsSettingsMode umsSettingsMode = INSTANCE;
        try {
            context.getContentResolver().registerContentObserverAsUser(umsSettingsMode.getObserverUri(), false, contentObserver, UserHandle.ALL);
            OplusNotificationLogger.logMediaSeedling(TAG, "registered settings observer for " + umsSettingsMode.getObserverUri().getAuthority());
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusNotificationLogger.logMediaSeedling(TAG, "register settings observer failed: " + thM10818exceptionOrNullimpl.getClass() + " " + thM10818exceptionOrNullimpl.getMessage());
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    public final Uri getObserverUri() {
        return (Uri) observerUri$delegate.getValue();
    }

    public final Uri getProviderUri() {
        return (Uri) providerUri$delegate.getValue();
    }
}
