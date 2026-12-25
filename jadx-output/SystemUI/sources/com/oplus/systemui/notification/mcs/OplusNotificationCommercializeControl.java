package com.oplus.systemui.notification.mcs;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.util.Pair;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.util.MCSUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNotificationCommercializeControl {
    public static final String DISABLE_DELETE_ONGOING_NOTIFICATION = "disable_delete_ongoing_notification";
    public static final String EXTRA_OPLUS_BG = "oplus_background";
    public static final String EXTRA_OPLUS_FORCE_EXPAND = "oplus_force_expand";
    public static final String EXTRA_OPLUS_FORCE_TOP = "oplus_force_top";
    public static final String EXTRA_OPLUS_LABEL = "oplus_label";
    public static final String EXTRA_OPLUS_MULTI_ICON_MAIN = "oplus_multi_icon_main";
    public static final String EXTRA_OPLUS_SECOND_BG = "oplus_second_background";
    public static final String KEY_BROADCAST_SEND_TIME = "broadcast_send_time";
    public static final String KEY_KEYGUARD_SHOWING = "keyguardShowing";
    public static final String KEY_PANEL_EXPANDED = "panelExpanded";
    public static final String KEY_PANEL_EXPAND_TIME = "panel_expand_time";
    public static final String KEY_QS_EXPANDED = "qsExpanded";
    public static final String KEY_QS_FULLY_EXPANDED = "qsFullyExpanded";
    public static final String KEY_STATUS_BAR_STATE = "statusBarState";
    public static final String PANEL_STATE_ACTION = "com.oplus.systemui.state.panel";
    public static final String PANEL_STATE_PERMISSION = "com.oplus.systemui.permission.PANEL_STATE";
    private static final String TAG = "NotificationForceStyleControl";
    private static SettingsObserver mObserver;
    private static String onlineOngoingDismissWhiteList;
    public static final OplusNotificationCommercializeControl INSTANCE = new OplusNotificationCommercializeControl();
    private static final List<Pair<String, String>> channelForceEnableList = new ArrayList();
    private static final List<String> localOngoingDismissWhiteList = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SettingsObserver extends ContentObserver {
        private final WeakReference<Context> weakContext;

        public SettingsObserver(Handler handler, Context context) {
            super(handler);
            this.weakContext = new WeakReference<>(context);
        }

        public final WeakReference<Context> getWeakContext() {
            return this.weakContext;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            Context context = this.weakContext.get();
            if (context != null) {
                OplusNotificationCommercializeControl oplusNotificationCommercializeControl = OplusNotificationCommercializeControl.INSTANCE;
                OplusNotificationCommercializeControl.onlineOngoingDismissWhiteList = Settings.Global.getString(context.getContentResolver(), OplusNotificationCommercializeControl.DISABLE_DELETE_ONGOING_NOTIFICATION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void handleEntryDataForCommercialization(com.android.systemui.statusbar.notification.collection.NotificationEntry r12, android.service.notification.StatusBarNotification r13) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl.handleEntryDataForCommercialization(com.android.systemui.statusbar.notification.collection.NotificationEntry, android.service.notification.StatusBarNotification):void");
    }

    public static boolean isBitmapSuitableForSize(Bitmap bitmap) {
        boolean z = false;
        if (bitmap == null || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationForceStyleControl-->[isBitmapSuitableForSize]: bitmap is null");
            }
            return false;
        }
        if (bitmap.getWidth() <= 96 && bitmap.getHeight() <= 96) {
            z = true;
        }
        if (!z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationForceStyleControl-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("[isBitmapSuitableForSize]: bitmap size is not suitable, bitmap size: ", bitmap.getWidth(), bitmap.getHeight(), SurfaceAnimValueHolder.PROPERTY_X, ", size: 96")));
        }
        return z;
    }

    public static final boolean isChannelInWhiteList(Context context, NotificationEntry notificationEntry) throws Resources.NotFoundException {
        INSTANCE.getClass();
        if (channelForceEnableList.size() <= 0) {
            for (String str : context.getResources().getStringArray(R.array.white_channel_list)) {
                String[] strArr = (String[]) StringsKt__StringsKt.split$default(str, new String[]{UserA11yQsShortcutsRepository.SETTING_SEPARATOR}, 0, 6).toArray(new String[0]);
                if (strArr.length == 2) {
                    channelForceEnableList.add(new Pair<>(strArr[0], strArr[1]));
                }
            }
        }
        Iterator<T> it = channelForceEnableList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (Intrinsics.areEqual(pair.first, notificationEntry.getSbn().getPackageName()) && Intrinsics.areEqual(notificationEntry.getChannel().getId(), pair.second)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isCommercializeDismissAble(Context context, NotificationEntry notificationEntry) throws Resources.NotFoundException {
        if (notificationEntry.isClearable()) {
            return true;
        }
        INSTANCE.getClass();
        if (localOngoingDismissWhiteList.size() <= 0) {
            for (String str : context.getResources().getStringArray(R.array.ongoing_dismiss_list)) {
                localOngoingDismissWhiteList.add(str);
            }
        }
        List<String> list = localOngoingDismissWhiteList;
        boolean zContains = list.contains(notificationEntry.getSbn().getPackageName());
        String str2 = onlineOngoingDismissWhiteList;
        boolean zContains2 = str2 != null ? StringsKt__StringsKt.contains((CharSequence) str2, (CharSequence) notificationEntry.getSbn().getPackageName(), false) : false;
        boolean zIsMediaNotification = notificationEntry.getSbn().getNotification().isMediaNotification();
        boolean z = (zContains || zContains2 || zIsMediaNotification) ? false : true;
        if (!z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String str3 = onlineOngoingDismissWhiteList;
            StringBuilder sb = new StringBuilder("localOngoingDismissWhiteList:");
            sb.append(list);
            sb.append(" isInLocalWhiteList:");
            sb.append(zContains);
            sb.append(" onlineOngoingDismissWhiteList:");
            DeviceSettingItem$$ExternalSyntheticOutline0.m(str3, " isInOnlineWhiteList:", " isMediaStyle:", sb, zContains2);
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("NotificationForceStyleControl-->", "SystemUi--Notification", sb, zIsMediaNotification);
        }
        return z;
    }

    public static final void registerOnlineOngoingDismissWhiteList(Context context) {
        if (context != null) {
            onlineOngoingDismissWhiteList = Settings.Global.getString(context.getContentResolver(), DISABLE_DELETE_ONGOING_NOTIFICATION);
            if (mObserver == null) {
                mObserver = new SettingsObserver(new Handler(), context);
            }
            SettingsObserver settingsObserver = mObserver;
            if (settingsObserver != null) {
                context.getContentResolver().registerContentObserver(Settings.Global.getUriFor(DISABLE_DELETE_ONGOING_NOTIFICATION), true, settingsObserver);
            }
        }
    }

    public final void handleMcsIconResource(NotificationEntry notificationEntry, StatusBarNotification statusBarNotification) {
        Object objM10817constructorimpl;
        Bundle bundle;
        if (MCSUtil.isMCSPkg(statusBarNotification)) {
            OplusNotificationEntryEx ex = notificationEntry.getEx();
            if (ex instanceof OplusNotificationEntryExImpl) {
                try {
                    Notification notification = statusBarNotification.getNotification();
                    Bitmap bitmap = (notification == null || (bundle = notification.extras) == null) ? null : (Bitmap) bundle.getParcelable(EXTRA_OPLUS_MULTI_ICON_MAIN, Bitmap.class);
                    if (isBitmapSuitableForSize(bitmap)) {
                        ((OplusNotificationEntryExImpl) ex).setOplusMcsIconRes(new BitmapDrawable(bitmap));
                    }
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("[handleMcsIconResource]: exception: ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
                }
            }
        }
    }
}
