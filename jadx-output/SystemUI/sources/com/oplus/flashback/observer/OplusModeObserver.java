package com.oplus.flashback.observer;

import android.app.ActivityManager;
import android.app.UserSwitchObserver;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.RemoteException;
import android.provider.Settings;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager$$ExternalSyntheticLambda9;
import com.oplus.flashback.observer.OplusModeObserver;
import com.oplus.flashback.utils.LogUtils;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusModeObserver extends ContentObserver {
    public static final Companion Companion = new Companion();
    private static final String SETTINGS_CHILDREN_MODE = "children_mode_on";
    private static final String SETTINGS_FOCUS_MODE_SWITCH = "focusmode_switch";
    private static final String SETTINGS_GAMES_NOT_DISTURB = "disturb_for_game_space_mode";
    private static final String SETTINGS_GAME_STATE = "debug_gamemode_value";
    private static final String SETTINGS_RESOLUTION_ADJUST = "oplus_customize_screen_resolution_adjust";
    private static final String SETTINGS_ZEN_MODE = "op_breath_mode_status";
    public static final String TAG = "OplusModeObserver";
    public boolean childrenModeOn;
    public int currentResolution;
    public boolean focusModeEnable;
    public boolean gameModeEnable;
    public boolean gamesNotDisturb;
    private final IModeStateListener listener;
    private ContentResolver mContentResolver;
    private final UserSwitchObserver mUserSwitchObserver;
    public boolean zenModeEnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IModeStateListener {
    }

    public OplusModeObserver(Context context, IModeStateListener iModeStateListener) {
        super(new Handler());
        this.listener = iModeStateListener;
        this.gamesNotDisturb = true;
        UserSwitchObserver userSwitchObserver = new UserSwitchObserver() { // from class: com.oplus.flashback.observer.OplusModeObserver$mUserSwitchObserver$1
            public void onUserSwitchComplete(int i) {
                LogUtils.i(OplusModeObserver.TAG, "onUserSwitchComplete to " + i);
                OplusModeObserver oplusModeObserver = this.this$0;
                OplusModeObserver.Companion companion = OplusModeObserver.Companion;
                oplusModeObserver.getClass();
                BgHandlerThread.getInstance().getHandler().postAtFrontOfQueue(new OplusModeObserver$$ExternalSyntheticLambda0());
            }
        };
        this.mUserSwitchObserver = userSwitchObserver;
        ContentResolver contentResolver = context.getContentResolver();
        this.mContentResolver = contentResolver;
        this.focusModeEnable = Settings.Secure.getInt(contentResolver, "focusmode_switch", 0) == 1;
        Uri uriFor = Settings.Secure.getUriFor("focusmode_switch");
        ContentResolver contentResolver2 = this.mContentResolver;
        if (contentResolver2 != null) {
            contentResolver2.registerContentObserver(uriFor, false, this);
        }
        this.gamesNotDisturb = Settings.Global.getInt(this.mContentResolver, SETTINGS_GAMES_NOT_DISTURB, 0) != 1;
        Uri uriFor2 = Settings.Global.getUriFor(SETTINGS_GAMES_NOT_DISTURB);
        ContentResolver contentResolver3 = this.mContentResolver;
        if (contentResolver3 != null) {
            contentResolver3.registerContentObserver(uriFor2, false, this);
        }
        this.gameModeEnable = Settings.Global.getInt(this.mContentResolver, "debug_gamemode_value", 0) == 1;
        Uri uriFor3 = Settings.Global.getUriFor("debug_gamemode_value");
        ContentResolver contentResolver4 = this.mContentResolver;
        if (contentResolver4 != null) {
            contentResolver4.registerContentObserver(uriFor3, false, this);
        }
        this.childrenModeOn = Settings.Global.getInt(this.mContentResolver, "children_mode_on", 0) == 1;
        Uri uriFor4 = Settings.Global.getUriFor("children_mode_on");
        ContentResolver contentResolver5 = this.mContentResolver;
        if (contentResolver5 != null) {
            contentResolver5.registerContentObserver(uriFor4, false, this);
        }
        this.currentResolution = Settings.Secure.getInt(this.mContentResolver, SETTINGS_RESOLUTION_ADJUST, 0);
        Uri uriFor5 = Settings.Secure.getUriFor(SETTINGS_RESOLUTION_ADJUST);
        ContentResolver contentResolver6 = this.mContentResolver;
        if (contentResolver6 != null) {
            contentResolver6.registerContentObserver(uriFor5, false, this);
        }
        this.zenModeEnable = Settings.Secure.getInt(this.mContentResolver, "op_breath_mode_status", 0) == 1;
        Uri uriFor6 = Settings.Secure.getUriFor("op_breath_mode_status");
        ContentResolver contentResolver7 = this.mContentResolver;
        if (contentResolver7 != null) {
            contentResolver7.registerContentObserver(uriFor6, false, this);
        }
        try {
            ActivityManager.getService().registerUserSwitchObserver(userSwitchObserver, TAG);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public final boolean checkIfCanAddPanelView() {
        return (this.focusModeEnable || this.gameModeEnable || this.childrenModeOn || this.zenModeEnable) ? false : true;
    }

    public final boolean checkIfNeedHideFlashViews() {
        if (this.focusModeEnable || this.childrenModeOn) {
            return true;
        }
        return (this.gameModeEnable && this.gamesNotDisturb) || this.zenModeEnable;
    }

    public final void dispatchStateChanged() {
        FlashViewsWindowManager flashViewsWindowManager = ((FlashViewsWindowManager$$ExternalSyntheticLambda9) this.listener).f$0;
        if (!flashViewsWindowManager.mOplusModeObserver.checkIfNeedHideFlashViews()) {
            flashViewsWindowManager.mHandler.sendEmptyMessage(10007);
        } else {
            flashViewsWindowManager.recordPanelViewPosition();
            flashViewsWindowManager.mHandler.sendEmptyMessage(10002);
        }
    }

    public final boolean getChildrenModeOn() {
        return this.childrenModeOn;
    }

    public final int getCurrentResolution() {
        return this.currentResolution;
    }

    public final boolean getFocusModeEnable() {
        return this.focusModeEnable;
    }

    public final boolean getGameModeEnable() {
        return this.gameModeEnable;
    }

    public final boolean getGamesNotDisturb() {
        return this.gamesNotDisturb;
    }

    public final boolean getZenModeEnable() {
        return this.zenModeEnable;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        String string;
        boolean z2;
        if (uri == null || (string = uri.toString()) == null) {
            string = "";
        }
        if (StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) "focusmode_switch", false)) {
            z2 = Settings.Secure.getInt(this.mContentResolver, "focusmode_switch", 0) == 1;
            if (z2 != this.focusModeEnable) {
                if (LogUtils.DEBUG_ALL) {
                    LogUtils.i(TAG, "handleFocusModeChanged -> " + z2);
                }
                this.focusModeEnable = z2;
                dispatchStateChanged();
                return;
            }
            return;
        }
        if (StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) SETTINGS_GAMES_NOT_DISTURB, false)) {
            z2 = Settings.Global.getInt(this.mContentResolver, SETTINGS_GAMES_NOT_DISTURB, 0) != 1;
            if (z2 != this.gamesNotDisturb) {
                if (LogUtils.DEBUG_ALL) {
                    LogUtils.i(TAG, "handleGamesNotDisturbSwitchChanged -> " + z2);
                }
                this.gamesNotDisturb = z2;
                dispatchStateChanged();
                return;
            }
            return;
        }
        if (StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) "debug_gamemode_value", false)) {
            z2 = Settings.Global.getInt(this.mContentResolver, "debug_gamemode_value", 0) == 1;
            if (z2 != this.gameModeEnable) {
                if (LogUtils.DEBUG_ALL) {
                    LogUtils.i(TAG, "handleGameModeChanged -> " + z2);
                }
                this.gameModeEnable = z2;
                dispatchStateChanged();
                return;
            }
            return;
        }
        if (StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) "children_mode_on", false)) {
            z2 = Settings.Global.getInt(this.mContentResolver, "children_mode_on", 0) == 1;
            if (z2 != this.childrenModeOn) {
                if (LogUtils.DEBUG_ALL) {
                    LogUtils.i(TAG, "handleChildrenModeChanged -> " + z2);
                }
                this.childrenModeOn = z2;
                dispatchStateChanged();
                return;
            }
            return;
        }
        if (StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) SETTINGS_RESOLUTION_ADJUST, false)) {
            int i = Settings.Secure.getInt(this.mContentResolver, SETTINGS_RESOLUTION_ADJUST, 0);
            if (i != this.currentResolution) {
                if (LogUtils.DEBUG_ALL) {
                    LogUtils.i(TAG, "handleResolutionAdjusted -> " + i);
                }
                this.currentResolution = i;
                BgHandlerThread.getInstance().getHandler().postAtFrontOfQueue(new OplusModeObserver$$ExternalSyntheticLambda0());
                return;
            }
            return;
        }
        if (StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) "op_breath_mode_status", false)) {
            z2 = Settings.Secure.getInt(this.mContentResolver, "op_breath_mode_status", 0) == 1;
            if (z2 != this.zenModeEnable) {
                if (LogUtils.DEBUG_ALL) {
                    LogUtils.i(TAG, "handleZenModeChanged -> " + z2);
                }
                this.zenModeEnable = z2;
                dispatchStateChanged();
            }
        }
    }

    public final void setChildrenModeOn(boolean z) {
        this.childrenModeOn = z;
    }

    public final void setCurrentResolution(int i) {
        this.currentResolution = i;
    }
}
