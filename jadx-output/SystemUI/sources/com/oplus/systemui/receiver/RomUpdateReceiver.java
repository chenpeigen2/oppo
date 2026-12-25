package com.oplus.systemui.receiver;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialRomUpdateUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.media.seedling.rus.OplusMediaRusUpdateManager;
import com.oplus.systemui.notification.interruption.OplusWakeupInterruptionUtils;
import com.oplus.systemui.preventmode.OplusPreventModeUtils;
import com.oplus.systemui.provider.ProviderUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.receiver.AbstractReceiver;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RomUpdateReceiver extends AbstractReceiver {
    private static final String ACTION_ROM_UPDATE = "oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS";
    public static final Companion Companion = new Companion();
    private static final String EXTRA_CONFIG_SUCCESS = "ROM_UPDATE_CONFIG_LIST";
    private static final String LAUNCHER_BADGE_SUPPORT_LIST = "launcher_badgesupport_list";
    private static final String NOTIFICATION_CONFIG = "sys_notificationmanager_config_list";
    private static final String NOTIFICATION_INTERCEPT_BLACKLISTT_KEY = "sys_nms_intercept_blacklist";
    private static final String ROM_UPDATE_CATEGORY;
    private static final List<String> ROM_UPDATE_FILTER_NAMES;
    private static final String STATUSBAR_TINT_BLACKLIST_KEY = "sys_statusbar_tint_list";
    private static final String STATUSBAR_WIFI_SHOW_KEY = "sys_statusbar_wifi_show";
    private static final String SYS_NOT_AUTO_CLEAR_NOTIFICATION_CONFIG_LIST = "sys_not_auto_clear_notification_config_list";
    private static final String TAG = "RomUpdateReceiver";
    private static final String filterNames;
    private static volatile RomUpdateReceiver sInstance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.receiver.RomUpdateReceiver$1, reason: invalid class name */
    public final class AnonymousClass1 implements IReceiverListener {
        public /* synthetic */ RomUpdateReceiver this$0;

        @Override // com.oplusos.systemui.common.receiver.IReceiverListener
        public final void onReceive(final Context context, Intent intent) {
            this.this$0.getClass();
            String action = intent.getAction();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("receive action: ", action, "RomUpdateReceiver-->", "SystemUi--Common");
            }
            if (TextUtils.isEmpty(action)) {
                return;
            }
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(RomUpdateReceiver.EXTRA_CONFIG_SUCCESS);
            if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "RomUpdateReceiver-->list null or empty");
                    return;
                }
                return;
            }
            final int i = 0;
            if (stringArrayListExtra.contains(ProviderUtil.QUICK_SETTINGS_TILE_KEY)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "RomUpdateReceiver-->changeTableNameList contians sys_systemui_quicksettingstile_blacklist");
                }
                new AsyncTask() { // from class: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Can't wrap try/catch for region: R(19:59|(18:61|(0)|66|224|67|68|222|69|70|(7:236|73|(1:75)(8:76|77|177|183|(1:185)(1:186)|187|(1:189)|190)|234|174|175|71)|239|176|177|183|(0)(0)|187|(0)|190)(1:64)|65|66|224|67|68|222|69|70|(1:71)|239|176|177|183|(0)(0)|187|(0)|190) */
                    /* JADX WARN: Code restructure failed: missing block: B:178:0x0400, code lost:
                    
                        r0 = e;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:179:0x0401, code lost:
                    
                        r9 = r23;
                        r23 = "aod_energy_saving_mode_night_during";
                        r1 = r20;
                        r20 = "aod_energy_saving_mode_night_end_time";
                        r11 = r19;
                        r19 = "aod_energy_saving_mode_night_start_time";
                        r15 = r18;
                        r49 = 0.1f;
                        r43 = 360;
                        r45 = 1800000;
                        r47 = 200;
                        r48 = 0;
                        r37 = 5;
                        r38 = 30;
                        r39 = 4;
                        r40 = 1320;
                        r33 = 720;
                        r34 = 10;
                        r35 = 10;
                        r36 = 8;
                        r31 = 14400000;
                        r29 = 720;
                        r26 = 0.2f;
                        r27 = 14400000;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:180:0x0432, code lost:
                    
                        r0 = e;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:181:0x0433, code lost:
                    
                        r42 = r2;
                     */
                    /* JADX WARN: Failed to find 'out' block for switch in B:77:0x01be. Please report as an issue. */
                    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00c4: MOVE (r7 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:40:0x00c4 */
                    /* JADX WARN: Removed duplicated region for block: B:185:0x0473  */
                    /* JADX WARN: Removed duplicated region for block: B:186:0x04e1  */
                    /* JADX WARN: Removed duplicated region for block: B:189:0x0530  */
                    /* JADX WARN: Removed duplicated region for block: B:194:0x05c3  */
                    /* JADX WARN: Removed duplicated region for block: B:236:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x0120  */
                    @Override // android.os.AsyncTask
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object doInBackground(java.lang.Object[] r64) throws java.lang.Throwable {
                        /*
                            Method dump skipped, instructions count: 1704
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4.doInBackground(java.lang.Object[]):java.lang.Object");
                    }
                }.execute(new Void[0]);
            }
            if (stringArrayListExtra.contains("sys_aod_prevent_burn_settings")) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "RomUpdateReceiver-->changeTableNameList contians sys_aod_prevent_burn_settings");
                }
                final int i2 = 4;
                new AsyncTask() { // from class: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4
                    @Override // android.os.AsyncTask
                    public final Object doInBackground(Object[] v) throws Throwable {
                        /*
                            Method dump skipped, instructions count: 1704
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4.doInBackground(java.lang.Object[]):java.lang.Object");
                    }
                }.execute(new Void[0]);
            }
            if (stringArrayListExtra.contains(ProviderUtil.AIR_VIEW_CONFIGS_KEY)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AV)) {
                    Log.d("SystemUi--AirView", "RomUpdateReceiver-->changeTableNameList contians apps_airview_configs");
                }
                final int i3 = 5;
                new AsyncTask() { // from class: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4
                    @Override // android.os.AsyncTask
                    public final Object doInBackground(Object[] v) throws Throwable {
                        /*
                            Method dump skipped, instructions count: 1704
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4.doInBackground(java.lang.Object[]):java.lang.Object");
                    }
                }.execute(new Void[0]);
            }
            if (stringArrayListExtra.contains(OplusPreventModeUtils.PREVENT_MODE_SETTINGS_TILE_KEY)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "RomUpdateReceiver-->changeTableNameList contians sys_prevent_mode_settings");
                }
                final int i4 = 1;
                new AsyncTask() { // from class: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4
                    @Override // android.os.AsyncTask
                    public final Object doInBackground(Object[] v) throws Throwable {
                        /*
                            Method dump skipped, instructions count: 1704
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4.doInBackground(java.lang.Object[]):java.lang.Object");
                    }
                }.execute(new Void[0]);
            }
            if (stringArrayListExtra.contains(OplusWakeupInterruptionUtils.WAKEUP_INTERRUPTION_SETTINGS_TILE_KEY)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "RomUpdateReceiver-->changeTableNameList contians sys_wakeup_interruption_settings");
                }
                final int i5 = 2;
                new AsyncTask() { // from class: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4
                    @Override // android.os.AsyncTask
                    public final Object doInBackground(Object[] v) throws Throwable {
                        /*
                            Method dump skipped, instructions count: 1704
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4.doInBackground(java.lang.Object[]):java.lang.Object");
                    }
                }.execute(new Void[0]);
            }
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp() && stringArrayListExtra.contains(NoneLocalHbmAodRusManager.DISPLAY_BRIGHTNESS_APP_LIST)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "RomUpdateReceiver-->changeTableNameList contians display_brightness_app_list");
                }
                final int i6 = 3;
                new AsyncTask() { // from class: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4
                    @Override // android.os.AsyncTask
                    public final Object doInBackground(Object[] v) throws Throwable {
                        /*
                            Method dump skipped, instructions count: 1704
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4.doInBackground(java.lang.Object[]):java.lang.Object");
                    }
                }.execute(new Void[0]);
            }
            if (KeyguardFeatureOption.isSupportOtherPictorial && stringArrayListExtra.contains(PictorialRomUpdateUtils.KGD_PICTORIAL_CONFIG_LIST)) {
                String pictorialPackageName = ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getPictorialPackageName();
                StringBuilder sb = PictorialUtils.sStringBuilder;
                if (KeyguardUtils.hasPackage(context, pictorialPackageName)) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "RomUpdateReceiver-->changeTableNameList contians sys_systemui_pictorial_config_list");
                    }
                    final int i7 = 6;
                    new AsyncTask() { // from class: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4
                        @Override // android.os.AsyncTask
                        public final Object doInBackground(Object[] v) throws Throwable {
                            /*
                                Method dump skipped, instructions count: 1704
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4.doInBackground(java.lang.Object[]):java.lang.Object");
                        }
                    }.execute(new Void[0]);
                }
            }
            if (stringArrayListExtra.contains(RomUpdateReceiver.STATUSBAR_WIFI_SHOW_KEY)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "RomUpdateReceiver-->changeTableNameList contians sys_statusbar_wifi_show");
                }
                final int i8 = 7;
                new AsyncTask() { // from class: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4
                    @Override // android.os.AsyncTask
                    public final Object doInBackground(Object[] v) throws Throwable {
                        /*
                            Method dump skipped, instructions count: 1704
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.receiver.RomUpdateReceiver$handleIntent$4.doInBackground(java.lang.Object[]):java.lang.Object");
                    }
                }.execute(new Void[0]);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final RomUpdateReceiver getInstance() {
            if (RomUpdateReceiver.sInstance == null) {
                synchronized (RomUpdateReceiver.class) {
                    if (RomUpdateReceiver.sInstance == null) {
                        RomUpdateReceiver romUpdateReceiver = new RomUpdateReceiver();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                        anonymousClass1.this$0 = romUpdateReceiver;
                        VarHandle.storeStoreFence();
                        romUpdateReceiver.addListener(anonymousClass1);
                        RomUpdateReceiver.sInstance = romUpdateReceiver;
                    }
                }
            }
            return RomUpdateReceiver.sInstance;
        }
    }

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{OplusMediaRusUpdateManager.OPLUS_MEDIA_CONTROLLER_CONFIG, ProviderUtil.QUICK_SETTINGS_TILE_KEY, "sys_aod_prevent_burn_settings", ProviderUtil.AIR_VIEW_CONFIGS_KEY, OplusPreventModeUtils.PREVENT_MODE_SETTINGS_TILE_KEY, PictorialRomUpdateUtils.KGD_PICTORIAL_CONFIG_LIST, NOTIFICATION_CONFIG, NOTIFICATION_INTERCEPT_BLACKLISTT_KEY, STATUSBAR_TINT_BLACKLIST_KEY, LAUNCHER_BADGE_SUPPORT_LIST, STATUSBAR_WIFI_SHOW_KEY, NoneLocalHbmAodRusManager.DISPLAY_BRIGHTNESS_APP_LIST, SYS_NOT_AUTO_CLEAR_NOTIFICATION_CONFIG_LIST});
        ROM_UPDATE_FILTER_NAMES = listListOf;
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listListOf, "|", null, null, new RomUpdateReceiver$$ExternalSyntheticLambda0(), 30);
        filterNames = strJoinToString$default;
        ROM_UPDATE_CATEGORY = FileProvider$$ExternalSyntheticOutline0.m("oplusBrEx@oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS@", strJoinToString$default);
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public void beforeRegister(IntentFilter intentFilter) {
        super.beforeRegister(intentFilter);
        String str = ROM_UPDATE_CATEGORY;
        intentFilter.addCategory(str);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("IntentFilter add Category: ", str, "RomUpdateReceiver-->", "SystemUi--QuickSettings");
        }
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{ACTION_ROM_UPDATE};
    }
}
