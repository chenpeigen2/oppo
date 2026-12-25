package com.oplus.systemui.keyguard.gesture;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.OplusBlackScreenGestureCallback;
import com.android.systemui.keyguard.OplusBlackScreenGestureEvent;
import com.oplus.osense.OsenseResClient;
import com.oplus.osense.info.OsenseSaRequest;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.subdisplay.OplusPuttUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBlackScreenGestureDoubleTapController extends OplusBlackScreenGestureCallback {
    private static final String BLACK_GESTURE_WAKE = "blackGestureWake";
    public static final Companion Companion = new Companion();
    private static final String DOUBLE_TOUCH = "double_touch";
    private static final String FACE_UNLOCK_SWITCH_SETTINGS = "oplus_customize_face_unlock_switch";
    private static final String FEATURE_FACE = "android.hardware.biometrics.face";
    private static final String GESTURE_DOUBLE_TOUCH = "oplus_customize_gesture_double_touch";
    private static final String GESTURE_DOUBLE_TOUCH_ON = "oplus_customize_gesture_double_touch_on";
    private static final String GESTURE_OPEN = "oplus_customize_gesture_open_type";
    private static final String OPEN_TYPE = "open_type";
    private static final String TAG = "OplusBlackScreenGestureDoubleTapController";
    private static final String WAKE_UP_DUE_TO_DOUBLE_TAP_SCREEN = "oplus.wakeup.gesture:DOUBLE_TAP_SCREEN";
    private final Context context;
    public boolean hasFeatureFace;
    public volatile boolean isSupportDoubleClick;
    private final ContentObserver mDoubleTapGestureSettingsObserver;
    private final IMultiUserListener mMultiUserListener;
    private OsenseResClient osenseResClient;
    private final Rect rect = new Rect(0, 0, 60000, 60000);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusBlackScreenGestureDoubleTapController(Context context) {
        this.context = context;
        OplusBlackScreenGestureDoubleTapController$mMultiUserListener$1 oplusBlackScreenGestureDoubleTapController$mMultiUserListener$1 = new OplusBlackScreenGestureDoubleTapController$mMultiUserListener$1();
        oplusBlackScreenGestureDoubleTapController$mMultiUserListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMultiUserListener = oplusBlackScreenGestureDoubleTapController$mMultiUserListener$1;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.mDoubleTapGestureSettingsObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureDoubleTapController$mDoubleTapGestureSettingsObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                super.onChange(z, uri);
                KgdLogUtil.i("OplusBlackScreenGestureDoubleTapController", "onChange: mDoubleTapGestureSettingsObserver");
                OplusBlackScreenGestureDoubleTapController.access$adjustDoubleClickEnabled(this.this$0, -2);
            }
        };
    }

    public static final void access$adjustDoubleClickEnabled(OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController, int i) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusBlackScreenGestureDoubleTapController$adjustDoubleClickEnabled$1 oplusBlackScreenGestureDoubleTapController$adjustDoubleClickEnabled$1 = new OplusBlackScreenGestureDoubleTapController$adjustDoubleClickEnabled$1();
        oplusBlackScreenGestureDoubleTapController$adjustDoubleClickEnabled$1.this$0 = oplusBlackScreenGestureDoubleTapController;
        oplusBlackScreenGestureDoubleTapController$adjustDoubleClickEnabled$1.$userId = i;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(oplusBlackScreenGestureDoubleTapController$adjustDoubleClickEnabled$1);
    }

    public static final boolean access$isDoubleClickNewSwitchOn(OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController) {
        int intForUser;
        try {
            intForUser = Settings.Secure.getIntForUser(oplusBlackScreenGestureDoubleTapController.context.getContentResolver(), GESTURE_DOUBLE_TOUCH_ON, -2);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.e(TAG, "isDoubleClickNewSwitchOn SettingNotFoundException ");
            intForUser = 0;
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "isDoubleClickNewSwitchOn: ", TAG);
        return intForUser == 1;
    }

    public static final boolean access$isDoubleClickSwitchOn(OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController) {
        int intForUser;
        try {
            intForUser = Settings.Secure.getIntForUser(oplusBlackScreenGestureDoubleTapController.context.getContentResolver(), GESTURE_DOUBLE_TOUCH, -2);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.e(TAG, "isDoubleClickSwitchOn SettingNotFoundException GESTURE_DOUBLE_TOUCH not Found, try get DOUBLE_TOUCH");
            try {
                intForUser = Settings.System.getIntForUser(oplusBlackScreenGestureDoubleTapController.context.getContentResolver(), DOUBLE_TOUCH, -2);
            } catch (Settings.SettingNotFoundException unused2) {
                KgdLogUtil.e(TAG, "isDoubleClickSwitchOn SettingNotFoundException DOUBLE_TOUCH");
                intForUser = 0;
            }
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "isDoubleClickSwitchOn: ", TAG);
        return intForUser == 1;
    }

    public static final boolean access$isGestureSwitchOn(OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController) {
        int intForUser;
        try {
            intForUser = Settings.Secure.getIntForUser(oplusBlackScreenGestureDoubleTapController.context.getContentResolver(), GESTURE_OPEN, -2);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.e(TAG, "isGestureSwitchOn SettingNotFoundException GESTURE_OPEN not Found,and try get OPEN_TYPE");
            try {
                intForUser = Settings.System.getIntForUser(oplusBlackScreenGestureDoubleTapController.context.getContentResolver(), OPEN_TYPE, -2);
            } catch (Settings.SettingNotFoundException unused2) {
                KgdLogUtil.e(TAG, "isGestureSwitchOn SettingNotFoundException return OPEN_TYPE = 0");
                intForUser = 0;
            }
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "isGestureSwitchOn = ", TAG);
        return intForUser == 1;
    }

    public static final void access$registerSettingsObserver(OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController) {
        ContentResolver contentResolver = oplusBlackScreenGestureDoubleTapController.context.getContentResolver();
        contentResolver.registerContentObserver(Settings.Secure.getUriFor(GESTURE_OPEN), false, oplusBlackScreenGestureDoubleTapController.mDoubleTapGestureSettingsObserver, -1);
        contentResolver.registerContentObserver(Settings.System.getUriFor(OPEN_TYPE), false, oplusBlackScreenGestureDoubleTapController.mDoubleTapGestureSettingsObserver, -1);
        contentResolver.registerContentObserver(Settings.Secure.getUriFor(GESTURE_DOUBLE_TOUCH), false, oplusBlackScreenGestureDoubleTapController.mDoubleTapGestureSettingsObserver, -1);
        contentResolver.registerContentObserver(Settings.System.getUriFor(DOUBLE_TOUCH), false, oplusBlackScreenGestureDoubleTapController.mDoubleTapGestureSettingsObserver, -1);
        contentResolver.registerContentObserver(Settings.Global.getUriFor(BlackScreenGestureUtil.GESTURE_NEWDOUBLETAP_SUPPORT), false, oplusBlackScreenGestureDoubleTapController.mDoubleTapGestureSettingsObserver, -1);
        contentResolver.registerContentObserver(Settings.Secure.getUriFor(GESTURE_DOUBLE_TOUCH_ON), false, oplusBlackScreenGestureDoubleTapController.mDoubleTapGestureSettingsObserver, -1);
    }

    @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
    public Rect getCallbackRect() {
        return this.rect;
    }

    @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
    public final boolean isEnable() {
        return this.isSupportDoubleClick || OplusPuttUtils.enableBlackGesture();
    }

    @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
    public boolean isInCallbackRegion(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        return true;
    }

    @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
    public final boolean isSupportGesture(int i) {
        return i == 1;
    }

    @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
    public void onClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
    }

    @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
    public void onDoubleClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) throws Settings.SettingNotFoundException {
        int i;
        int gesture = oplusBlackScreenGestureEvent.getGesture();
        boolean z = this.isSupportDoubleClick;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onDoubleClick: ", gesture, ", isSupportDoubleClick = ", ", time = ", z);
        sbM.append(jCurrentTimeMillis);
        KgdLogUtil.i(TAG, sbM.toString());
        if (this.isSupportDoubleClick || OplusPuttUtils.supportBlackGestureInPutt()) {
            Context context = this.context;
            if (OplusPuttUtils.supportBlackGestureInPutt()) {
                OplusPuttUtils.wakeUpSubDisplay(context);
                KgdLogUtil.w(TAG, "wakeUpSubDisplay in putt");
                return;
            }
            if (this.osenseResClient != null) {
                KgdLogUtil.i(TAG, "osenseResClient osenseSetSceneAction");
                OsenseSaRequest osenseSaRequest = new OsenseSaRequest("", "OSENSE_ACTION_SCREEN_ON_BOOST", 500);
                OsenseResClient osenseResClient = this.osenseResClient;
                KgdLogUtil.i(TAG, "osensRequest: " + (osenseResClient != null ? Long.valueOf(osenseResClient.osenseSetSceneAction(osenseSaRequest)) : null));
            }
            try {
                i = Settings.Secure.getInt(context.getContentResolver(), FACE_UNLOCK_SWITCH_SETTINGS);
            } catch (Settings.SettingNotFoundException unused) {
                KgdLogUtil.e(TAG, "os_face_unlock_switch was not found in settings provider");
                i = -1;
            }
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (i == 1 && this.hasFeatureFace) {
                KgdLogUtil.i(TAG, "support face wake up");
                powerManager.wakeUp(SystemClock.uptimeMillis(), 2, "oplus.wakeup.gesture:DOUBLE_TAP_SCREEN");
            } else {
                KgdLogUtil.w(TAG, "no support face wake up");
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(805306394, OplusKeyguardViewMediatorExImpl.REQUEST_COMMAND_SPECIAL_ACTION_BLACK_GESTURE_WAKE);
                wakeLockNewWakeLock.acquire(5000L);
                wakeLockNewWakeLock.release();
            }
        }
    }

    @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
    public void onSwipeUp(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
    }
}
