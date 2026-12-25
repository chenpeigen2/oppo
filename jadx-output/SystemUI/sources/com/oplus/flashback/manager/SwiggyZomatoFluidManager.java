package com.oplus.flashback.manager;

import android.app.ActivityManager;
import android.app.UserSwitchObserver;
import android.content.Context;
import android.content.pm.UserInfo;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplus.flashback.FlashBackDisplay;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashback.seedling.SeedlingDataController;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashbackmsgsdk.MessageStub;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import com.oplus.pantanal.seedling.bean.SeedlingIntentFlagEnum;
import com.oplus.pantanal.seedling.intent.IIntentResultCallBack;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SwiggyZomatoFluidManager {
    public static final String[] TARGET_ACTION = {"pantanal.intent.business.app.export.TAKE_OUT_AOD", "pantanal.intent.business.app.export.TAKE_OUT"};
    public static final SwiggyZomatoFluidManager mInstance;
    public boolean hasInit;
    public boolean isSupportFluid;
    public int mActionId;
    public SeedlingCardOptions mCardOptions;
    public int mCardStateSwiggy;
    public int mCardStateZomato;
    public MessageStub mLatestMessage;
    public MessageStub mLatestMessageSwiggy;
    public MessageStub mLatestMessageZomato;
    public SeedlingResultCallBack mResultCallBak;
    public int mTempActionId;
    public SeedlingCard mTempCacheCard;
    public MessageStub mTempMessageStub;
    public FluidUserSwitchObserver mUserSwitchObserver;
    public ZenModeObserver mZenModeObserver;
    public int retryCountSwiggy;
    public int retryCountZomato;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class FluidUserSwitchObserver extends UserSwitchObserver {
        private FluidUserSwitchObserver() {
        }

        public void onBeforeUserSwitching(int i) {
            super.onBeforeUserSwitching(i);
            SwiggyZomatoFluidManager swiggyZomatoFluidManager = SwiggyZomatoFluidManager.this;
            MessageStub messageStub = swiggyZomatoFluidManager.mLatestMessage;
            swiggyZomatoFluidManager.mTempMessageStub = messageStub;
            swiggyZomatoFluidManager.mTempActionId = swiggyZomatoFluidManager.mActionId;
            if (messageStub != null) {
                swiggyZomatoFluidManager.mTempCacheCard = SwiggyZomatoFluidManager.getSeedlingCard(messageStub.getMessage().getPackageName());
                SwiggyZomatoFluidManager.this.launchOrDestroyCard(FlashBackDisplay.getInstance().getContext(), true, SwiggyZomatoFluidManager.this.mTempMessageStub, false);
            }
            LogUtils.d("SwiggyZomatoFluidManager", "onBeforeUserSwitching mTempActionId : " + SwiggyZomatoFluidManager.this.mTempActionId + " mTempMessageStub : " + SwiggyZomatoFluidManager.this.mTempMessageStub + " mActionId : " + SwiggyZomatoFluidManager.this.mActionId + " mTempCacheCard : " + SwiggyZomatoFluidManager.this.mTempCacheCard);
        }

        public void onUserSwitchComplete(int i) {
            super.onUserSwitchComplete(i);
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onUserSwitchComplete userId : ", " mTempMessageStub : ");
            sbM.append(SwiggyZomatoFluidManager.this.mTempMessageStub);
            LogUtils.d("SwiggyZomatoFluidManager", sbM.toString());
            if (SwiggyZomatoFluidManager.this.mTempMessageStub != null) {
                boolean zIsGuestUser = SwiggyZomatoFluidManager.isGuestUser(FlashBackDisplay.getInstance().getContext());
                ConfigurationManager$$ExternalSyntheticOutline0.m("onUserSwitchComplete isGuestUser : ", "SwiggyZomatoFluidManager", zIsGuestUser);
                if (!zIsGuestUser) {
                    LogUtils.d("SwiggyZomatoFluidManager", "onUserSwitchComplete mTempCacheCard : " + SwiggyZomatoFluidManager.this.mTempCacheCard + " mTempActionId : " + SwiggyZomatoFluidManager.this.mTempActionId);
                    SwiggyZomatoFluidManager swiggyZomatoFluidManager = SwiggyZomatoFluidManager.this;
                    if (swiggyZomatoFluidManager.mTempCacheCard != null && swiggyZomatoFluidManager.mTempActionId != -1) {
                        LogUtils.d("SwiggyZomatoFluidManager", "onUserSwitchComplete to updateCardData for system user Again !");
                        SwiggyZomatoFluidManager swiggyZomatoFluidManager2 = SwiggyZomatoFluidManager.this;
                        FlashBackDisplay.getInstance().getContext();
                        SwiggyZomatoFluidManager swiggyZomatoFluidManager3 = SwiggyZomatoFluidManager.this;
                        swiggyZomatoFluidManager2.updateCardData(swiggyZomatoFluidManager3.mTempMessageStub, swiggyZomatoFluidManager3.mTempActionId, swiggyZomatoFluidManager3.mTempCacheCard);
                    }
                }
            }
            SwiggyZomatoFluidManager swiggyZomatoFluidManager4 = SwiggyZomatoFluidManager.this;
            swiggyZomatoFluidManager4.mTempMessageStub = null;
            swiggyZomatoFluidManager4.mTempActionId = -1;
            swiggyZomatoFluidManager4.mTempCacheCard = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SeedlingResultCallBack implements IIntentResultCallBack {
        public WeakReference taskReference;
        public /* synthetic */ SwiggyZomatoFluidManager this$0;

        @Override // com.oplus.pantanal.seedling.intent.IIntentResultCallBack
        public final void onIntentResult(String str, int i, boolean z) {
            SwiggyZomatoFluidManager swiggyZomatoFluidManager = this.this$0;
            if (this.taskReference.get() == null) {
                LogUtils.d("SwiggyZomatoFluidManager", "onIntentResult no resources !");
                return;
            }
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "onIntentResult launchOrDestroyCard action : ", str, " flag : ", " isSuccess : ");
            sbM4621m.append(z);
            LogUtils.d("SwiggyZomatoFluidManager", sbM4621m.toString());
            if (z) {
                if ("pantanal.intent.business.app.export.TAKE_OUT".equals(str)) {
                    LogUtils.d("SwiggyZomatoFluidManager", "onIntentResult success ACTION_ZOMATO flag : " + i);
                    swiggyZomatoFluidManager.retryCountZomato = 0;
                    if (i == SeedlingIntentFlagEnum.END.getFlag()) {
                        LogUtils.d("SwiggyZomatoFluidManager", "onIntentResult success to release resource !");
                        swiggyZomatoFluidManager.resetStatus(false);
                    }
                    if (i == SeedlingIntentFlagEnum.START.getFlag()) {
                        swiggyZomatoFluidManager.mCardStateZomato = 2;
                        return;
                    }
                    return;
                }
                if ("pantanal.intent.business.app.export.TAKE_OUT_AOD".equals(str)) {
                    LogUtils.d("SwiggyZomatoFluidManager", "onIntentResult success ACTION_SWIGGY flag : " + i);
                    swiggyZomatoFluidManager.retryCountSwiggy = 0;
                    if (i == SeedlingIntentFlagEnum.END.getFlag()) {
                        LogUtils.d("SwiggyZomatoFluidManager", "onIntentResult success to release resource !");
                        swiggyZomatoFluidManager.resetStatus(true);
                    }
                    if (i == SeedlingIntentFlagEnum.START.getFlag()) {
                        swiggyZomatoFluidManager.mCardStateSwiggy = 2;
                        return;
                    }
                    return;
                }
                return;
            }
            if ("pantanal.intent.business.app.export.TAKE_OUT".equals(str)) {
                if (swiggyZomatoFluidManager.retryCountZomato >= 3) {
                    LogUtils.d("SwiggyZomatoFluidManager", "onIntentResult ACTION_ZOMATO failed times reset card state mLatestMessage : " + swiggyZomatoFluidManager.mLatestMessageZomato);
                    swiggyZomatoFluidManager.mCardStateZomato = 0;
                    MonitorManager.getInstance().sendMessageToFlashbackMonitor(swiggyZomatoFluidManager.mLatestMessageZomato);
                    return;
                }
                LogUtils.d("SwiggyZomatoFluidManager", "onIntentResult ACTION_ZOMATO failed re-call launchOrDestroyCard flag : " + i);
                if (i == SeedlingIntentFlagEnum.START.getFlag()) {
                    swiggyZomatoFluidManager.mCardStateZomato = 3;
                }
                SeedlingIntentFlagEnum seedlingIntentFlagEnum = SeedlingIntentFlagEnum.END;
                if (i == seedlingIntentFlagEnum.getFlag()) {
                    swiggyZomatoFluidManager.mCardStateZomato = 5;
                }
                swiggyZomatoFluidManager.launchOrDestroyCard(FlashBackDisplay.getInstance().getContext(), i == seedlingIntentFlagEnum.getFlag(), swiggyZomatoFluidManager.mLatestMessageZomato, true);
                swiggyZomatoFluidManager.retryCountZomato++;
                return;
            }
            if ("pantanal.intent.business.app.export.TAKE_OUT_AOD".equals(str)) {
                if (swiggyZomatoFluidManager.retryCountSwiggy >= 3) {
                    LogUtils.d("SwiggyZomatoFluidManager", "onIntentResult ACTION_SWIGGY failed times reset card state mLatestMessage : " + swiggyZomatoFluidManager.mLatestMessageSwiggy);
                    swiggyZomatoFluidManager.mCardStateSwiggy = 0;
                    MonitorManager.getInstance().sendMessageToFlashbackMonitor(swiggyZomatoFluidManager.mLatestMessageSwiggy);
                    return;
                }
                LogUtils.d("SwiggyZomatoFluidManager", "onIntentResult ACTION_SWIGGY failed re-call launchOrDestroyCard flag : " + i);
                if (i == SeedlingIntentFlagEnum.START.getFlag()) {
                    swiggyZomatoFluidManager.mCardStateSwiggy = 3;
                }
                SeedlingIntentFlagEnum seedlingIntentFlagEnum2 = SeedlingIntentFlagEnum.END;
                if (i == seedlingIntentFlagEnum2.getFlag()) {
                    swiggyZomatoFluidManager.mCardStateSwiggy = 5;
                }
                swiggyZomatoFluidManager.launchOrDestroyCard(FlashBackDisplay.getInstance().getContext(), i == seedlingIntentFlagEnum2.getFlag(), swiggyZomatoFluidManager.mLatestMessageSwiggy, true);
                swiggyZomatoFluidManager.retryCountSwiggy++;
            }
        }

        @Override // com.oplus.pantanal.seedling.intent.IIntentResultCallBack
        public final void onIntentResultCodeCallBack(String str, int i, int i2) {
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "onIntentResultCodeCallBack action : ", str, " flag: ", " resultCode: ");
            sbM4621m.append(i2);
            LogUtils.d("SwiggyZomatoFluidManager", sbM4621m.toString());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ZenModeObserver extends ContentObserver {
        public ZenModeObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            LogUtils.d("SwiggyZomatoFluidManager", "ZenModeObserver onChange mLatestMessage : " + SwiggyZomatoFluidManager.this.mLatestMessage);
            if (SwiggyZomatoFluidManager.this.mLatestMessage != null) {
                boolean z2 = Settings.Secure.getInt(FlashBackDisplay.getInstance().getContext().getContentResolver(), "op_breath_mode_status", 0) == 1;
                ConfigurationManager$$ExternalSyntheticOutline0.m("ZenModeObserver onChange isZenModeEnabled : ", "SwiggyZomatoFluidManager", z2);
                if (z2) {
                    LogUtils.d("SwiggyZomatoFluidManager", "ZenModeObserver onChange zenModeEnabled to destroy card !");
                    SwiggyZomatoFluidManager.this.launchOrDestroyCard(FlashBackDisplay.getInstance().getContext(), true, SwiggyZomatoFluidManager.this.mLatestMessage, false);
                    return;
                }
                LogUtils.d("SwiggyZomatoFluidManager", "ZenModeObserver onChange zenModeDisabled to updateCardData !");
                SwiggyZomatoFluidManager swiggyZomatoFluidManager = SwiggyZomatoFluidManager.this;
                FlashBackDisplay.getInstance().getContext();
                SwiggyZomatoFluidManager swiggyZomatoFluidManager2 = SwiggyZomatoFluidManager.this;
                MessageStub messageStub = swiggyZomatoFluidManager2.mLatestMessage;
                swiggyZomatoFluidManager.updateCardData(messageStub, swiggyZomatoFluidManager2.mActionId, SwiggyZomatoFluidManager.getSeedlingCard(messageStub.getMessage().getPackageName()));
            }
        }
    }

    static {
        SwiggyZomatoFluidManager swiggyZomatoFluidManager = new SwiggyZomatoFluidManager();
        swiggyZomatoFluidManager.mCardStateSwiggy = 0;
        swiggyZomatoFluidManager.mCardStateZomato = 0;
        swiggyZomatoFluidManager.init();
        mInstance = swiggyZomatoFluidManager;
    }

    public static SwiggyZomatoFluidManager getInstance() {
        return mInstance;
    }

    public static SeedlingCard getSeedlingCard(String str) {
        List<SeedlingCard> list;
        LogUtils.d("SwiggyZomatoFluidManager", "getSeedlingCard targetPkg : " + str);
        if (!TextUtils.isEmpty(str)) {
            try {
                HashMap<String, List<SeedlingCard>> seedlingCardMap = SeedlingTool.INSTANCE.getSeedlingCardMap();
                String str2 = ConfigurationManager.PACKAGENAME_ZOMATO.equals(str) ? "268452868" : "268452869";
                if (seedlingCardMap.containsKey(str2) && (list = seedlingCardMap.get(str2)) != null && !list.isEmpty()) {
                    return list.get(0);
                }
            } catch (Exception e) {
                ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("getSeedlingCard get an exception : "), "SwiggyZomatoFluidManager");
                return null;
            }
        }
        return null;
    }

    public static boolean isDeviceSupportFluid() {
        boolean zHasOplusFeature;
        boolean zIsSupportFluidCloud;
        try {
            zHasOplusFeature = SettingsUtils.hasOplusFeature("oplus.software.support_fluid_entry");
        } catch (Exception e) {
            e = e;
            zHasOplusFeature = false;
        }
        try {
            zIsSupportFluidCloud = SeedlingTool.isSupportFluidCloud(FlashBackDisplay.getInstance().getContext());
        } catch (Exception e2) {
            e = e2;
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("isDeviceSupportFluid get an exception : "), "SwiggyZomatoFluidManager");
            zIsSupportFluidCloud = false;
            LogUtils.d("SwiggyZomatoFluidManager", "isDeviceSupportFluid hasFluidFeature : " + zHasOplusFeature + " supportFluidCloud : " + zIsSupportFluidCloud);
            return !zHasOplusFeature ? false : false;
        }
        LogUtils.d("SwiggyZomatoFluidManager", "isDeviceSupportFluid hasFluidFeature : " + zHasOplusFeature + " supportFluidCloud : " + zIsSupportFluidCloud);
        if (!zHasOplusFeature && zIsSupportFluidCloud) {
            return true;
        }
    }

    public static boolean isGuestUser(Context context) {
        try {
            List<UserInfo> aliveUsers = UserManager.get(context).getAliveUsers();
            if (!aliveUsers.isEmpty()) {
                for (UserInfo userInfo : aliveUsers) {
                    if (userInfo.isGuest() && userInfo.id == UserHandle.myUserId()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("isGuestUser get an exception : "), "SwiggyZomatoFluidManager");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0087 A[Catch: JSONException -> 0x0030, TryCatch #0 {JSONException -> 0x0030, blocks: (B:7:0x000c, B:9:0x001d, B:11:0x0029, B:46:0x00f1, B:48:0x0122, B:50:0x0139, B:52:0x0143, B:14:0x0033, B:15:0x003d, B:17:0x0045, B:19:0x0051, B:21:0x005f, B:32:0x0087, B:33:0x008b, B:35:0x009a, B:39:0x00a4, B:43:0x00e9, B:25:0x0071, B:27:0x0077, B:30:0x0082, B:20:0x0057), top: B:58:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void saveCardData(com.oplus.flashbackmsgsdk.MessageStub r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.manager.SwiggyZomatoFluidManager.saveCardData(com.oplus.flashbackmsgsdk.MessageStub):void");
    }

    public final void init() {
        boolean zIsDeviceSupportFluid = isDeviceSupportFluid();
        this.isSupportFluid = zIsDeviceSupportFluid;
        if (zIsDeviceSupportFluid) {
            new ConcurrentHashMap();
            SeedlingResultCallBack seedlingResultCallBack = new SeedlingResultCallBack();
            seedlingResultCallBack.this$0 = this;
            seedlingResultCallBack.taskReference = new WeakReference(this);
            VarHandle.storeStoreFence();
            this.mResultCallBak = seedlingResultCallBack;
            this.mUserSwitchObserver = new FluidUserSwitchObserver();
            this.mZenModeObserver = new ZenModeObserver(MonitorManager.getInstance().getMonitorHandler());
            FlashBackDisplay.getInstance().getContext().getContentResolver().registerContentObserver(Settings.Secure.getUriFor("op_breath_mode_status"), false, this.mZenModeObserver);
            try {
                ActivityManager.getService().registerUserSwitchObserver(this.mUserSwitchObserver, "SwiggyZomatoFluidManager");
            } catch (RemoteException e) {
                LogUtils.e("SwiggyZomatoFluidManager", "registerUserSwitchObserver get an exception : " + e.getMessage());
            }
        }
        this.hasInit = true;
        LogUtils.d("SwiggyZomatoFluidManager", "init isSupportFluid: " + this.isSupportFluid);
    }

    public final void launchOrDestroyCard(Context context, boolean z, MessageStub messageStub, boolean z2) {
        String str;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("launchOrDestroyCard destroyCard : ", " fromRetry : ", " MessageStub : ", z, z2);
        sbM.append(messageStub);
        LogUtils.d("SwiggyZomatoFluidManager", sbM.toString());
        boolean zEquals = false;
        boolean z3 = messageStub == null || messageStub.getMessage() == null || TextUtils.isEmpty(messageStub.getMessage().getPackageName());
        SeedlingIntent seedlingIntent = null;
        if (z3) {
            str = null;
        } else {
            String packageName = messageStub.getMessage().getPackageName();
            str = packageName;
            zEquals = ConfigurationManager.PACKAGENAME_ZOMATO.equals(packageName);
        }
        LogUtils.d("SwiggyZomatoFluidManager", "launchOrDestroyCard invalidStub : " + z3 + " isZomatoPkg : " + zEquals);
        try {
            if (z) {
                if (z3) {
                    LogUtils.d("SwiggyZomatoFluidManager", "launchOrDestroyCard invalidStub to destroy all card!");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SeedlingIntentFlagEnum seedlingIntentFlagEnum = SeedlingIntentFlagEnum.END;
                    SeedlingIntent seedlingIntent2 = new SeedlingIntent(jCurrentTimeMillis, "pantanal.intent.business.app.export.TAKE_OUT", seedlingIntentFlagEnum, null, null, null);
                    SeedlingTool seedlingTool = SeedlingTool.INSTANCE;
                    seedlingTool.sendSeedling(context, seedlingIntent2, this.mResultCallBak);
                    seedlingTool.sendSeedling(context, new SeedlingIntent(System.currentTimeMillis(), "pantanal.intent.business.app.export.TAKE_OUT_AOD", seedlingIntentFlagEnum, null, null, null), this.mResultCallBak);
                    SeedlingDataController.Companion companion = SeedlingDataController.Companion;
                    companion.getINSTANCE().setLatestMsgZomato(null);
                    companion.getINSTANCE().setLatestMsgSwiggy(null);
                    return;
                }
                SeedlingIntent seedlingIntent3 = new SeedlingIntent(System.currentTimeMillis(), zEquals ? "pantanal.intent.business.app.export.TAKE_OUT" : "pantanal.intent.business.app.export.TAKE_OUT_AOD", SeedlingIntentFlagEnum.END, null, null, null);
                if (str.equals(ConfigurationManager.PACKAGENAME_ZOMATO)) {
                    SeedlingDataController.Companion.getINSTANCE().setLatestMsgZomato(null);
                } else if (str.equals(ConfigurationManager.PACKAGENAME_SWIGGY)) {
                    SeedlingDataController.Companion.getINSTANCE().setLatestMsgSwiggy(null);
                }
                seedlingIntent = seedlingIntent3;
            } else {
                if (z3) {
                    LogUtils.d("SwiggyZomatoFluidManager", "launchOrDestroyCard MessageStub is invalid no need to launch card !");
                    return;
                }
                if ((zEquals ? this.mCardStateZomato : this.mCardStateSwiggy) != 1) {
                    if (zEquals) {
                        this.mCardStateZomato = 1;
                    } else {
                        this.mCardStateSwiggy = 1;
                    }
                    if (!z2) {
                        SeedlingTool.INSTANCE.registerResultCallBack(FlashBackDisplay.getInstance().getContext(), TARGET_ACTION);
                    }
                    saveCardData(messageStub);
                    JSONObject latestMsgZomato = zEquals ? SeedlingDataController.Companion.getINSTANCE().getLatestMsgZomato() : SeedlingDataController.Companion.getINSTANCE().getLatestMsgSwiggy();
                    LogUtils.d("SwiggyZomatoFluidManager", "launchOrDestroyCard data : " + latestMsgZomato);
                    if (this.mCardOptions == null) {
                        this.mCardOptions = new SeedlingCardOptions();
                    }
                    this.mCardOptions.setGrade(4);
                    this.mCardOptions.setMilestone(true);
                    String string = latestMsgZomato != null ? latestMsgZomato.getString("dataSourcePackage") : messageStub.getMessage().getPackageName();
                    this.mCardOptions.setDataSourcePkgName(string);
                    LogUtils.d("SwiggyZomatoFluidManager", "launchOrDestroyCard dataSourcePkg : " + string);
                    seedlingIntent = new SeedlingIntent(System.currentTimeMillis(), zEquals ? "pantanal.intent.business.app.export.TAKE_OUT" : "pantanal.intent.business.app.export.TAKE_OUT_AOD", SeedlingIntentFlagEnum.START, latestMsgZomato, null, this.mCardOptions);
                }
            }
            LogUtils.d("SwiggyZomatoFluidManager", "launchOrDestroyCard targetIntent : " + seedlingIntent);
            if (seedlingIntent != null) {
                LogUtils.d("SwiggyZomatoFluidManager", "launchOrDestroyCard sendSeedling !");
                SeedlingTool.INSTANCE.sendSeedling(context, seedlingIntent, this.mResultCallBak);
            }
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("launchOrDestroyCard get an exception : "), "SwiggyZomatoFluidManager");
        }
    }

    public final void launchOrUpdateCardData(Context context, int i, MessageStub messageStub, int i2) {
        this.mLatestMessage = messageStub;
        this.mActionId = i2;
        String packageName = messageStub.getMessage().getPackageName();
        String title = messageStub.getMessage().getTitle();
        String textContent = messageStub.getMessage().getTextContent();
        byte[] icon = messageStub.getMessage().getIcon();
        boolean zEquals = ConfigurationManager.PACKAGENAME_ZOMATO.equals(packageName);
        boolean z = (TextUtils.isEmpty(title) || TextUtils.isEmpty(textContent)) ? false : true;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("launchOrUpdateCardData title : ", title, " content : ", textContent, " hasIcon : ");
        sbM.append(icon != null);
        sbM.append(" isValidFullPkg : ");
        sbM.append(z);
        LogUtils.d("SwiggyZomatoFluidManager", sbM.toString());
        if (zEquals) {
            this.mLatestMessageZomato = messageStub;
        } else {
            this.mLatestMessageSwiggy = messageStub;
        }
        if (i == 4) {
            LogUtils.d("SwiggyZomatoFluidManager", "launchOrUpdateCardData to destroy card !");
            launchOrDestroyCard(context, true, messageStub, false);
            return;
        }
        if (z) {
            SeedlingCard seedlingCard = getSeedlingCard(packageName);
            boolean statusZomato = zEquals ? SeedlingDataController.Companion.getINSTANCE().getStatusZomato() : SeedlingDataController.Companion.getINSTANCE().getStatusSwiggy();
            int i3 = zEquals ? this.mCardStateZomato : this.mCardStateSwiggy;
            LogUtils.d("SwiggyZomatoFluidManager", "launchOrUpdateCardData cacheCard : " + seedlingCard + " currentStatus : " + statusZomato + " cardState : " + i3);
            if (!statusZomato || seedlingCard == null || i3 == 0) {
                LogUtils.d("SwiggyZomatoFluidManager", "launchOrUpdateCardData status is false to call launchOrDestroyCard cardState : " + i3);
                launchOrDestroyCard(context, false, messageStub, false);
                return;
            }
            LogUtils.d("SwiggyZomatoFluidManager", "launchOrUpdateCardData status is true to call updateCardData cacheCard : " + seedlingCard);
            updateCardData(messageStub, i2, seedlingCard);
        }
    }

    public final void resetStatus(boolean z) {
        if (z) {
            this.mLatestMessageSwiggy = null;
            this.mCardStateSwiggy = 0;
        } else {
            this.mLatestMessageZomato = null;
            this.mCardStateZomato = 0;
        }
        if (this.mCardStateSwiggy == 0 && this.mCardStateZomato == 0) {
            this.mLatestMessage = null;
            SeedlingTool.INSTANCE.unRegisterResultCallBack(FlashBackDisplay.getInstance().getContext());
        }
    }

    public final void updateCardData(MessageStub messageStub, int i, SeedlingCard seedlingCard) {
        try {
            saveCardData(messageStub);
            JSONObject latestMsgZomato = messageStub.getMessage().getPackageName().equals(ConfigurationManager.PACKAGENAME_ZOMATO) ? SeedlingDataController.Companion.getINSTANCE().getLatestMsgZomato() : SeedlingDataController.Companion.getINSTANCE().getLatestMsgSwiggy();
            LogUtils.d("SwiggyZomatoFluidManager", "updateCardData data : " + latestMsgZomato + " cacheCard : " + seedlingCard);
            if (latestMsgZomato == null || seedlingCard == null) {
                return;
            }
            if (seedlingCard.getServiceId().equals("268452868") || seedlingCard.getServiceId().equals("268452869")) {
                if (this.mCardOptions == null) {
                    this.mCardOptions = new SeedlingCardOptions();
                }
                this.mCardOptions.setGrade(4);
                this.mCardOptions.setDataSourcePkgName(messageStub.getMessage().getPackageName());
                if (i == 5) {
                    LogUtils.d("SwiggyZomatoFluidManager", "updateCardData status is true to setMilestone!");
                    this.mCardOptions.setMilestone(true);
                }
                LogUtils.d("SwiggyZomatoFluidManager", "updateCardData to call SeedlingTool.updateAllCardData !");
                SeedlingTool.INSTANCE.updateAllCardData(seedlingCard, latestMsgZomato, this.mCardOptions);
            }
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("updateCardData get an exception : "), "SwiggyZomatoFluidManager");
        }
    }
}
