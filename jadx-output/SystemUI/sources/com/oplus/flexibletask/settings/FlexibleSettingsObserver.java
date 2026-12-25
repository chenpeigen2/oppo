package com.oplus.flexibletask.settings;

import android.app.ActivityManager;
import android.app.UserSwitchObserver;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Slog;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FlexibleSettingsObserver {
    public static final String GESTURE_MISTOUCH_PREVENTION_SIDE_TYPE = "gesture_mistouch_prevention_side_type";
    public static final String IN_GAME_STATE = "debug_gamemode_value";
    public static final String IPE_PALM_REJECTION = "ipe_palm_rejection";
    public static final String MINI_GAME_MODE_STATE = "mini_gamemode_value";
    public static final String OPLUS_FOUR_FINGERS_FLOAT_WINDOW_CAPTURE = "oplus_four_finger_slide_float_window";
    private static final int SWIPE_SIDE_GESTURE_MISTOUCH_PREVENTION_TYPE_ALL = 0;
    private static final int SWIPE_SIDE_GESTURE_MISTOUCH_PREVENTION_TYPE_GAME_ONLY = 1;
    public static final String TAG = "FlexibleSettingsObserver";
    public static final String ZOOM_ALPHA_ADJUST = "alpha_adjust";
    public static final String ZOOM_EXCHANGE_APPLICATION = "exchange_application";
    public static final String ZOOM_SIMPLE_MODE = "setting_zoom_simple_mode";
    private static volatile FlexibleSettingsObserver sInstance;
    private Context mContext;
    private Handler mHandler;
    private volatile Boolean mInGame;
    private SettingsObserver mSettingsObserver;
    private final HashMap<Integer, Boolean> mIpePalmSwitch = new HashMap<>();
    private final HashMap<Integer, Boolean> mFourFloatWindowEnable = new HashMap<>();
    private final HashMap<Integer, Integer> mGestureMistouchPreventionSideType = new HashMap<>();
    private final HashMap<Integer, Boolean> mSimpleMode = new HashMap<>();
    private final HashMap<Integer, Boolean> mExchange = new HashMap<>();
    private final HashMap<Integer, Boolean> mAlphaAdjust = new HashMap<>();
    private final Uri mIpePalmSwitchUri = Settings.Secure.getUriFor("ipe_palm_rejection");
    private final Uri mInGameStateUri = Settings.Global.getUriFor(IN_GAME_STATE);
    private final Uri mMiniGameModeStateUri = Settings.Global.getUriFor(MINI_GAME_MODE_STATE);
    private final Uri mFourFloatWindowEnableUri = Settings.System.getUriFor(OPLUS_FOUR_FINGERS_FLOAT_WINDOW_CAPTURE);
    private final Uri mGestureMistouchPreventionSideTypeUri = Settings.Secure.getUriFor("gesture_mistouch_prevention_side_type");
    private final Uri mSimpleModeUri = Settings.System.getUriFor("setting_zoom_simple_mode");
    private final Uri mExchangeUri = Settings.System.getUriFor("exchange_application");
    private final Uri mAlphaAdjustUri = Settings.System.getUriFor("alpha_adjust");
    private final CopyOnWriteArrayList<CallbackListener> mCallbackListeners = new CopyOnWriteArrayList<>();
    private int mCurrentUid = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CallbackListener {
        default void onSettingChanged() {
        }

        default void onUserSwitched() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SettingsObserver extends ContentObserver {
        public SettingsObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri, int i) {
            try {
                super.onChange(z, uri, i);
                if (uri == null) {
                    return;
                }
                Slog.d(FlexibleSettingsObserver.TAG, "SettingsObserver onChange uri=" + uri);
                boolean zEquals = uri.equals(FlexibleSettingsObserver.this.mSimpleModeUri);
                FlexibleSettingsObserver flexibleSettingsObserver = FlexibleSettingsObserver.this;
                if (zEquals) {
                    flexibleSettingsObserver.updateSimpleModeEnable("onChange");
                } else {
                    boolean zEquals2 = uri.equals(flexibleSettingsObserver.mIpePalmSwitchUri);
                    FlexibleSettingsObserver flexibleSettingsObserver2 = FlexibleSettingsObserver.this;
                    if (zEquals2) {
                        flexibleSettingsObserver2.updateIpePalmSwitchEnable("onChange");
                    } else if (uri.equals(flexibleSettingsObserver2.mInGameStateUri) || uri.equals(FlexibleSettingsObserver.this.mMiniGameModeStateUri)) {
                        FlexibleSettingsObserver.this.updateInGameEnable("onChange");
                    } else {
                        boolean zEquals3 = uri.equals(FlexibleSettingsObserver.this.mFourFloatWindowEnableUri);
                        FlexibleSettingsObserver flexibleSettingsObserver3 = FlexibleSettingsObserver.this;
                        if (zEquals3) {
                            flexibleSettingsObserver3.updateFourFloatWindowEnable("onChange");
                        } else {
                            boolean zEquals4 = uri.equals(flexibleSettingsObserver3.mGestureMistouchPreventionSideTypeUri);
                            FlexibleSettingsObserver flexibleSettingsObserver4 = FlexibleSettingsObserver.this;
                            if (zEquals4) {
                                flexibleSettingsObserver4.updateGestureMistouchPreventionSideType("onChange");
                            } else {
                                boolean zEquals5 = uri.equals(flexibleSettingsObserver4.mExchangeUri);
                                FlexibleSettingsObserver flexibleSettingsObserver5 = FlexibleSettingsObserver.this;
                                if (zEquals5) {
                                    flexibleSettingsObserver5.updateExchangeEnable("onChange");
                                } else if (uri.equals(flexibleSettingsObserver5.mAlphaAdjustUri)) {
                                    FlexibleSettingsObserver.this.updateAlphaAdjustEnable("onChange");
                                }
                            }
                        }
                    }
                }
                FlexibleSettingsObserver.this.notifySettingChange();
            } catch (Exception e) {
                Slog.e(FlexibleSettingsObserver.TAG, "SettingsObserver onChange error =" + e.getMessage());
            }
        }
    }

    public static FlexibleSettingsObserver getInstance() {
        if (sInstance == null) {
            synchronized (FlexibleSettingsObserver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new FlexibleSettingsObserver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private void registerSettingsObserver() {
        try {
            Context context = this.mContext;
            if (context == null || context.getContentResolver() == null) {
                return;
            }
            ContentResolver contentResolver = this.mContext.getContentResolver();
            contentResolver.registerContentObserver(this.mSimpleModeUri, false, this.mSettingsObserver, -1);
            contentResolver.registerContentObserver(this.mIpePalmSwitchUri, false, this.mSettingsObserver, -1);
            contentResolver.registerContentObserver(this.mInGameStateUri, false, this.mSettingsObserver);
            contentResolver.registerContentObserver(this.mMiniGameModeStateUri, false, this.mSettingsObserver);
            contentResolver.registerContentObserver(this.mFourFloatWindowEnableUri, false, this.mSettingsObserver, -1);
            contentResolver.registerContentObserver(this.mGestureMistouchPreventionSideTypeUri, false, this.mSettingsObserver, -1);
            contentResolver.registerContentObserver(this.mExchangeUri, false, this.mSettingsObserver, -1);
            contentResolver.registerContentObserver(this.mAlphaAdjustUri, false, this.mSettingsObserver, -1);
        } catch (Exception e) {
            Slog.e(TAG, "registerSettingsObserver fail e:" + e.getMessage());
        }
    }

    private void registerUserSwitchObserver() {
        try {
            ActivityManager.getService().registerUserSwitchObserver(new UserSwitchObserver() { // from class: com.oplus.flexibletask.settings.FlexibleSettingsObserver.1
                public void onUserSwitchComplete(int i) {
                    super.onUserSwitchComplete(i);
                    FlexibleSettingsObserver.this.mCurrentUid = i;
                    Slog.d(FlexibleSettingsObserver.TAG, "registerUserSwitchObserver onUserSwitchComplete newUserId=" + i);
                    FlexibleSettingsObserver.this.notifyOnUserSwitched();
                }
            }, TAG);
        } catch (RemoteException e) {
            Slog.e(TAG, "registerUserSwitchObserver error, e: " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAlphaAdjustEnable(String str) {
        boolean z = Settings.System.getIntForUser(this.mContext.getContentResolver(), "alpha_adjust", 0, -2) == 1;
        this.mAlphaAdjust.put(Integer.valueOf(this.mCurrentUid), Boolean.valueOf(z));
        StringBuilder sb = new StringBuilder("updateAlphaAdjustEnable reason=");
        sb.append(str);
        sb.append(",enable=");
        sb.append(z);
        sb.append(",mCurrentUid=");
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentUid, TAG, sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateExchangeEnable(String str) {
        boolean z = Settings.System.getIntForUser(this.mContext.getContentResolver(), "exchange_application", 1, -2) == 1;
        this.mExchange.put(Integer.valueOf(this.mCurrentUid), Boolean.valueOf(z));
        StringBuilder sb = new StringBuilder("updateExchangeEnable reason=");
        sb.append(str);
        sb.append(",enable=");
        sb.append(z);
        sb.append(",mCurrentUid=");
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentUid, TAG, sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateFourFloatWindowEnable(String str) {
        boolean z = Settings.System.getIntForUser(this.mContext.getContentResolver(), OPLUS_FOUR_FINGERS_FLOAT_WINDOW_CAPTURE, 0, -2) == 0;
        this.mFourFloatWindowEnable.put(Integer.valueOf(this.mCurrentUid), Boolean.valueOf(z));
        StringBuilder sb = new StringBuilder("updateFourFloatWindowEnable Secure reason=");
        sb.append(str);
        sb.append(",enable=");
        sb.append(z);
        sb.append(",mCurrentUid=");
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentUid, TAG, sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGestureMistouchPreventionSideType(String str) {
        int intForUser = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "gesture_mistouch_prevention_side_type", 1, -2);
        this.mGestureMistouchPreventionSideType.put(Integer.valueOf(this.mCurrentUid), Integer.valueOf(intForUser));
        StringBuilder sb = new StringBuilder("updateGestureMistouchPreventionSideType Secure reason=");
        sb.append(str);
        sb.append(",type=");
        sb.append(intForUser);
        sb.append(",mCurrentUid=");
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentUid, TAG, sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateInGameEnable(String str) {
        boolean z = Settings.Global.getInt(this.mContext.getContentResolver(), IN_GAME_STATE, 0) == 1;
        boolean z2 = Settings.Global.getInt(this.mContext.getContentResolver(), MINI_GAME_MODE_STATE, 0) == 1;
        boolean z3 = z || z2;
        this.mInGame = Boolean.valueOf(z3);
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("updateInGameEnable Global reason=", str, ",debugGameMode=", z, ",miniGameMode=");
        sbM.append(z2);
        sbM.append(",enable=");
        sbM.append(z3);
        Slog.d(TAG, sbM.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIpePalmSwitchEnable(String str) {
        boolean z = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "ipe_palm_rejection", 0, -2) == 1;
        this.mIpePalmSwitch.put(Integer.valueOf(this.mCurrentUid), Boolean.valueOf(z));
        StringBuilder sb = new StringBuilder("updateIpePalmSwitchEnable  Secure reason=");
        sb.append(str);
        sb.append(",enable=");
        sb.append(z);
        sb.append(",mCurrentUid=");
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentUid, TAG, sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSimpleModeEnable(String str) {
        boolean z = Settings.System.getIntForUser(this.mContext.getContentResolver(), "setting_zoom_simple_mode", 1, -2) == 1;
        this.mSimpleMode.put(Integer.valueOf(this.mCurrentUid), Boolean.valueOf(z));
        StringBuilder sb = new StringBuilder("updateSimpleModeEnable reason=");
        sb.append(str);
        sb.append(",enable=");
        sb.append(z);
        sb.append(",mCurrentUid=");
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mCurrentUid, TAG, sb);
    }

    public void addCallbackListener(CallbackListener callbackListener) {
        if (callbackListener != null) {
            this.mCallbackListeners.add(callbackListener);
        }
    }

    public boolean getAlphaAdjustEnable() {
        Boolean bool = this.mAlphaAdjust.get(Integer.valueOf(this.mCurrentUid));
        if (bool != null) {
            return bool.booleanValue();
        }
        updateAlphaAdjustEnable("init");
        if (this.mAlphaAdjust.get(Integer.valueOf(this.mCurrentUid)) != null) {
            return this.mAlphaAdjust.get(Integer.valueOf(this.mCurrentUid)).booleanValue();
        }
        return false;
    }

    public boolean getExchangeEnable() {
        Boolean bool = this.mExchange.get(Integer.valueOf(this.mCurrentUid));
        if (bool != null) {
            return bool.booleanValue();
        }
        updateExchangeEnable("init");
        if (this.mExchange.get(Integer.valueOf(this.mCurrentUid)) != null) {
            return this.mExchange.get(Integer.valueOf(this.mCurrentUid)).booleanValue();
        }
        return false;
    }

    public boolean getFourFloatWindowEnable() {
        Boolean bool = this.mFourFloatWindowEnable.get(Integer.valueOf(this.mCurrentUid));
        if (bool != null) {
            return bool.booleanValue();
        }
        updateFourFloatWindowEnable("init");
        if (this.mFourFloatWindowEnable.get(Integer.valueOf(this.mCurrentUid)) != null) {
            return this.mFourFloatWindowEnable.get(Integer.valueOf(this.mCurrentUid)).booleanValue();
        }
        return false;
    }

    public boolean getGamePreventTouchEnable() {
        try {
            if (getInGameEnable()) {
                if (getFourFloatWindowEnable()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            Slog.e(TAG, "getGamePreventTouchEnable error " + e.getMessage());
            return false;
        }
    }

    public boolean getGestureMistouchPreventionSideEnable() {
        try {
            int gestureMistouchPreventionSideType = getGestureMistouchPreventionSideType();
            return getInGameEnable() && (gestureMistouchPreventionSideType == 0 || gestureMistouchPreventionSideType == 1);
        } catch (Exception e) {
            Slog.e(TAG, "getGestureMistouchPreventionSideEnable error " + e.getMessage());
            return false;
        }
    }

    public int getGestureMistouchPreventionSideType() {
        Integer num = this.mGestureMistouchPreventionSideType.get(Integer.valueOf(this.mCurrentUid));
        if (num != null) {
            return num.intValue();
        }
        updateGestureMistouchPreventionSideType("init");
        if (this.mGestureMistouchPreventionSideType.get(Integer.valueOf(this.mCurrentUid)) != null) {
            return this.mGestureMistouchPreventionSideType.get(Integer.valueOf(this.mCurrentUid)).intValue();
        }
        return 1;
    }

    public boolean getInGameEnable() {
        if (this.mInGame != null) {
            return this.mInGame.booleanValue();
        }
        updateInGameEnable("init");
        if (this.mInGame != null) {
            return this.mInGame.booleanValue();
        }
        return false;
    }

    public boolean getIpePalmSwitchEnable() {
        Boolean bool = this.mIpePalmSwitch.get(Integer.valueOf(this.mCurrentUid));
        if (bool != null) {
            return bool.booleanValue();
        }
        updateIpePalmSwitchEnable("init");
        if (this.mIpePalmSwitch.get(Integer.valueOf(this.mCurrentUid)) != null) {
            return this.mIpePalmSwitch.get(Integer.valueOf(this.mCurrentUid)).booleanValue();
        }
        return false;
    }

    public boolean getSimpleModeEnable() {
        Boolean bool = this.mSimpleMode.get(Integer.valueOf(this.mCurrentUid));
        if (bool != null) {
            return bool.booleanValue();
        }
        updateSimpleModeEnable("init");
        if (this.mSimpleMode.get(Integer.valueOf(this.mCurrentUid)) != null) {
            return this.mSimpleMode.get(Integer.valueOf(this.mCurrentUid)).booleanValue();
        }
        return false;
    }

    public void init(Context context, Handler handler) {
        this.mContext = context;
        this.mHandler = handler;
        this.mSettingsObserver = new SettingsObserver(this.mHandler);
        registerSettingsObserver();
        registerUserSwitchObserver();
    }

    public void notifyOnUserSwitched() {
        Iterator<CallbackListener> it = this.mCallbackListeners.iterator();
        while (it.hasNext()) {
            it.next().onUserSwitched();
        }
    }

    public void notifySettingChange() {
        Iterator<CallbackListener> it = this.mCallbackListeners.iterator();
        while (it.hasNext()) {
            it.next().onSettingChanged();
        }
    }

    public void removeCallbackListener(CallbackListener callbackListener) {
        if (callbackListener != null) {
            this.mCallbackListeners.remove(callbackListener);
        }
    }
}
