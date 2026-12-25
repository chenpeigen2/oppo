package com.oplus.systemui.capsule;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StateMonitor {
    private static final String KEY_MINI_CAPSULE_STATE = "mini_capsule_state";
    private static final String TAG = "StateMonitor";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile StateMonitor instance;
    public boolean mBatterySwitchEnable;
    public Context mContext;
    public boolean mFlowSwitchEnable;
    public boolean mGrabSwitchEnable;
    public boolean mInitialized;
    public boolean mMiniCapsuleSwitchEnable;
    public boolean mMusicSwitchEnable;
    public boolean mRecordSwitchEnable;
    public boolean mStepSwitchEnable;
    public boolean mTimerSwitchEnable;
    public boolean mWeatherSwitchEnable;
    private SwitchObserver switchObserver;
    public static final Companion Companion = new Companion();
    private static final String KEY_MINI_CAPSULE_SWITCH = "mini_capsule_switch";
    private static final Uri MINI_CAPSULE_SWITCH_URI = Settings.System.getUriFor(KEY_MINI_CAPSULE_SWITCH);
    private static final String KEY_MINI_CAPSULE_BATTERY_SWITCH = "mini_capsule_battery_switch";
    private static final Uri MINI_CAPSULE_BATTERY_SWITCH_URI = Settings.System.getUriFor(KEY_MINI_CAPSULE_BATTERY_SWITCH);
    private static final String KEY_MINI_CAPSULE_FLOW_SWITCH = "mini_capsule_flow_switch";
    private static final Uri MINI_CAPSULE_FLOW_SWITCH_URI = Settings.System.getUriFor(KEY_MINI_CAPSULE_FLOW_SWITCH);
    private static final String KEY_MINI_CAPSULE_STEP_SWITCH = "mini_capsule_step_switch";
    private static final Uri MINI_CAPSULE_STEP_SWITCH_URI = Settings.System.getUriFor(KEY_MINI_CAPSULE_STEP_SWITCH);
    private static final String KEY_MINI_CAPSULE_WEATHER_SWITCH = "mini_capsule_weather_switch";
    private static final Uri MINI_CAPSULE_WEATHER_SWITCH_URI = Settings.System.getUriFor(KEY_MINI_CAPSULE_WEATHER_SWITCH);
    private static final String KEY_MINI_CAPSULE_MUSIC_SWITCH = "mini_capsule_music_switch";
    private static final Uri MINI_CAPSULE_MUSIC_SWITCH_URI = Settings.System.getUriFor(KEY_MINI_CAPSULE_MUSIC_SWITCH);
    private static final String KEY_MINI_CAPSULE_GRAB_SWITCH = "mini_capsule_grab_switch";
    public static final Uri MINI_CAPSULE_GRAB_SWITCH_URI = Settings.System.getUriFor(KEY_MINI_CAPSULE_GRAB_SWITCH);
    private static final String KEY_MINI_CAPSULE_TIMER_SWITCH = "mini_capsule_timer_switch";
    public static final Uri MINI_CAPSULE_TIMER_SWITCH_URI = Settings.System.getUriFor(KEY_MINI_CAPSULE_TIMER_SWITCH);
    private static final String KEY_MINI_CAPSULE_SCREEN_RECORD_SWITCH = "mini_capsule_screen_record_switch";
    public static final Uri MINI_CAPSULE_SCREEN_RECORD_SWITCH_URI = Settings.System.getUriFor(KEY_MINI_CAPSULE_SCREEN_RECORD_SWITCH);
    private final CapsuleStateHandler mMainHandler = new CapsuleStateHandler(Looper.getMainLooper());
    private final ArrayList<SwitchStateListener> stateListeners = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CapsuleStateHandler extends Handler {
        public CapsuleStateHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            StateMonitor stateMonitor = StateMonitor.this;
            ArrayList arrayList = stateMonitor.stateListeners;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((SwitchStateListener) obj).onSwitchStateChanged(message.what, stateMonitor.getStateBundle());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final StateMonitor getInstance() {
            StateMonitor stateMonitor;
            StateMonitor stateMonitor2 = StateMonitor.instance;
            if (stateMonitor2 != null) {
                return stateMonitor2;
            }
            synchronized (this) {
                stateMonitor = StateMonitor.instance;
                if (stateMonitor == null) {
                    stateMonitor = new StateMonitor();
                    StateMonitor.instance = stateMonitor;
                }
            }
            return stateMonitor;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SwitchObserver extends ContentObserver {
        private final ContentResolver resolver;

        public SwitchObserver(Handler handler, Context context) {
            super(handler);
            this.resolver = context.getContentResolver();
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            boolean z2;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_MINI_CAPSULE)) {
                Log.d("SystemUi--MiniCapsule", "StateMonitor-->".concat("onChange: selfChange is " + z + ", uri is " + uri));
            }
            if (z) {
                return;
            }
            if (Intrinsics.areEqual(uri, StateMonitor.MINI_CAPSULE_SWITCH_URI)) {
                Context context = StateMonitor.this.mContext;
                z2 = Settings.System.getInt((context != null ? context : null).getContentResolver(), StateMonitor.KEY_MINI_CAPSULE_SWITCH, 1) == 1;
                StateMonitor stateMonitor = StateMonitor.this;
                if (z2 != stateMonitor.mMiniCapsuleSwitchEnable) {
                    stateMonitor.mMiniCapsuleSwitchEnable = z2;
                    CapsuleStateHandler capsuleStateHandler = stateMonitor.mMainHandler;
                    Message message = new Message();
                    message.what = 1;
                    capsuleStateHandler.sendMessage(message);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(uri, StateMonitor.MINI_CAPSULE_BATTERY_SWITCH_URI)) {
                Context context2 = StateMonitor.this.mContext;
                z2 = Settings.System.getInt((context2 != null ? context2 : null).getContentResolver(), StateMonitor.KEY_MINI_CAPSULE_BATTERY_SWITCH, 1) == 1;
                StateMonitor stateMonitor2 = StateMonitor.this;
                if (z2 != stateMonitor2.mBatterySwitchEnable) {
                    stateMonitor2.mBatterySwitchEnable = z2;
                    CapsuleStateHandler capsuleStateHandler2 = stateMonitor2.mMainHandler;
                    Message message2 = new Message();
                    message2.what = 3;
                    capsuleStateHandler2.sendMessage(message2);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(uri, StateMonitor.MINI_CAPSULE_FLOW_SWITCH_URI)) {
                Context context3 = StateMonitor.this.mContext;
                z2 = Settings.System.getInt((context3 != null ? context3 : null).getContentResolver(), StateMonitor.KEY_MINI_CAPSULE_FLOW_SWITCH, 1) == 1;
                StateMonitor stateMonitor3 = StateMonitor.this;
                if (z2 != stateMonitor3.mFlowSwitchEnable) {
                    stateMonitor3.mFlowSwitchEnable = z2;
                    CapsuleStateHandler capsuleStateHandler3 = stateMonitor3.mMainHandler;
                    Message message3 = new Message();
                    message3.what = 7;
                    capsuleStateHandler3.sendMessage(message3);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(uri, StateMonitor.MINI_CAPSULE_STEP_SWITCH_URI)) {
                Context context4 = StateMonitor.this.mContext;
                z2 = Settings.System.getInt((context4 != null ? context4 : null).getContentResolver(), StateMonitor.KEY_MINI_CAPSULE_STEP_SWITCH, 1) == 1;
                StateMonitor stateMonitor4 = StateMonitor.this;
                if (z2 != stateMonitor4.mStepSwitchEnable) {
                    stateMonitor4.mStepSwitchEnable = z2;
                    CapsuleStateHandler capsuleStateHandler4 = stateMonitor4.mMainHandler;
                    Message message4 = new Message();
                    message4.what = 8;
                    capsuleStateHandler4.sendMessage(message4);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(uri, StateMonitor.MINI_CAPSULE_MUSIC_SWITCH_URI)) {
                Context context5 = StateMonitor.this.mContext;
                z2 = Settings.System.getInt((context5 != null ? context5 : null).getContentResolver(), StateMonitor.KEY_MINI_CAPSULE_MUSIC_SWITCH, 1) == 1;
                StateMonitor stateMonitor5 = StateMonitor.this;
                if (z2 != stateMonitor5.mMusicSwitchEnable) {
                    stateMonitor5.mMusicSwitchEnable = z2;
                    CapsuleStateHandler capsuleStateHandler5 = stateMonitor5.mMainHandler;
                    Message message5 = new Message();
                    message5.what = 4;
                    capsuleStateHandler5.sendMessage(message5);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(uri, StateMonitor.MINI_CAPSULE_WEATHER_SWITCH_URI)) {
                Context context6 = StateMonitor.this.mContext;
                z2 = Settings.System.getInt((context6 != null ? context6 : null).getContentResolver(), StateMonitor.KEY_MINI_CAPSULE_WEATHER_SWITCH, 1) == 1;
                StateMonitor stateMonitor6 = StateMonitor.this;
                if (z2 != stateMonitor6.mWeatherSwitchEnable) {
                    stateMonitor6.mWeatherSwitchEnable = z2;
                    CapsuleStateHandler capsuleStateHandler6 = stateMonitor6.mMainHandler;
                    Message message6 = new Message();
                    message6.what = 6;
                    capsuleStateHandler6.sendMessage(message6);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(uri, StateMonitor.MINI_CAPSULE_GRAB_SWITCH_URI)) {
                Context context7 = StateMonitor.this.mContext;
                z2 = Settings.System.getInt((context7 != null ? context7 : null).getContentResolver(), StateMonitor.KEY_MINI_CAPSULE_GRAB_SWITCH, 1) == 1;
                StateMonitor stateMonitor7 = StateMonitor.this;
                if (z2 != stateMonitor7.mGrabSwitchEnable) {
                    stateMonitor7.mGrabSwitchEnable = z2;
                    CapsuleStateHandler capsuleStateHandler7 = stateMonitor7.mMainHandler;
                    Message message7 = new Message();
                    message7.what = 2;
                    capsuleStateHandler7.sendMessage(message7);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(uri, StateMonitor.MINI_CAPSULE_TIMER_SWITCH_URI)) {
                Context context8 = StateMonitor.this.mContext;
                z2 = Settings.System.getInt((context8 != null ? context8 : null).getContentResolver(), StateMonitor.KEY_MINI_CAPSULE_TIMER_SWITCH, 1) == 1;
                StateMonitor stateMonitor8 = StateMonitor.this;
                if (z2 != stateMonitor8.mTimerSwitchEnable) {
                    stateMonitor8.mTimerSwitchEnable = z2;
                    CapsuleStateHandler capsuleStateHandler8 = stateMonitor8.mMainHandler;
                    Message message8 = new Message();
                    message8.what = 5;
                    capsuleStateHandler8.sendMessage(message8);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(uri, StateMonitor.MINI_CAPSULE_SCREEN_RECORD_SWITCH_URI)) {
                Context context9 = StateMonitor.this.mContext;
                z2 = Settings.System.getInt((context9 != null ? context9 : null).getContentResolver(), StateMonitor.KEY_MINI_CAPSULE_SCREEN_RECORD_SWITCH, 1) == 1;
                StateMonitor stateMonitor9 = StateMonitor.this;
                if (z2 != stateMonitor9.mRecordSwitchEnable) {
                    stateMonitor9.mRecordSwitchEnable = z2;
                    CapsuleStateHandler capsuleStateHandler9 = stateMonitor9.mMainHandler;
                    Message message9 = new Message();
                    message9.what = 9;
                    capsuleStateHandler9.sendMessage(message9);
                }
            }
        }

        public final void registerObserver() {
            this.resolver.registerContentObserver(StateMonitor.MINI_CAPSULE_SWITCH_URI, false, this, -1);
            this.resolver.registerContentObserver(StateMonitor.MINI_CAPSULE_BATTERY_SWITCH_URI, false, this, -1);
            this.resolver.registerContentObserver(StateMonitor.MINI_CAPSULE_FLOW_SWITCH_URI, false, this, -1);
            this.resolver.registerContentObserver(StateMonitor.MINI_CAPSULE_STEP_SWITCH_URI, false, this, -1);
            this.resolver.registerContentObserver(StateMonitor.MINI_CAPSULE_WEATHER_SWITCH_URI, false, this, -1);
            this.resolver.registerContentObserver(StateMonitor.MINI_CAPSULE_MUSIC_SWITCH_URI, false, this, -1);
            this.resolver.registerContentObserver(StateMonitor.MINI_CAPSULE_GRAB_SWITCH_URI, false, this, -1);
            this.resolver.registerContentObserver(StateMonitor.MINI_CAPSULE_TIMER_SWITCH_URI, false, this, -1);
            this.resolver.registerContentObserver(StateMonitor.MINI_CAPSULE_SCREEN_RECORD_SWITCH_URI, false, this, -1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SwitchStateListener {
        void onSwitchStateChanged(int i, Bundle bundle);
    }

    public final void addStateListener(SwitchStateListener switchStateListener) {
        if (this.stateListeners.contains(switchStateListener)) {
            return;
        }
        this.stateListeners.add(switchStateListener);
    }

    public final Bundle getStateBundle() {
        Bundle bundleM = MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m(KEY_MINI_CAPSULE_STATE, true);
        bundleM.putBoolean(KEY_MINI_CAPSULE_SWITCH, this.mMiniCapsuleSwitchEnable);
        bundleM.putBoolean(KEY_MINI_CAPSULE_BATTERY_SWITCH, this.mBatterySwitchEnable);
        bundleM.putBoolean(KEY_MINI_CAPSULE_MUSIC_SWITCH, this.mMusicSwitchEnable);
        bundleM.putBoolean(KEY_MINI_CAPSULE_TIMER_SWITCH, this.mTimerSwitchEnable);
        bundleM.putBoolean(KEY_MINI_CAPSULE_SCREEN_RECORD_SWITCH, this.mRecordSwitchEnable);
        bundleM.putBoolean(KEY_MINI_CAPSULE_WEATHER_SWITCH, this.mWeatherSwitchEnable);
        bundleM.putBoolean(KEY_MINI_CAPSULE_STEP_SWITCH, this.mStepSwitchEnable);
        bundleM.putBoolean(KEY_MINI_CAPSULE_FLOW_SWITCH, this.mFlowSwitchEnable);
        bundleM.putBoolean(KEY_MINI_CAPSULE_GRAB_SWITCH, this.mGrabSwitchEnable);
        return bundleM;
    }

    public final void init(Context context) {
        int i = 0;
        if (this.mInitialized) {
            ArrayList<SwitchStateListener> arrayList = this.stateListeners;
            int size = arrayList.size();
            while (i < size) {
                SwitchStateListener switchStateListener = arrayList.get(i);
                i++;
                switchStateListener.onSwitchStateChanged(1, getStateBundle());
            }
            return;
        }
        this.mInitialized = true;
        this.mContext = context;
        SwitchObserver switchObserver = new SwitchObserver(this.mMainHandler, context);
        this.switchObserver = switchObserver;
        switchObserver.registerObserver();
        Context context2 = this.mContext;
        if (context2 == null) {
            context2 = null;
        }
        ContentResolver contentResolver = context2.getContentResolver();
        this.mMiniCapsuleSwitchEnable = Settings.System.getIntForUser(contentResolver, KEY_MINI_CAPSULE_SWITCH, 1, -2) == 1;
        this.mBatterySwitchEnable = Settings.System.getIntForUser(contentResolver, KEY_MINI_CAPSULE_BATTERY_SWITCH, 1, -2) == 1;
        this.mFlowSwitchEnable = Settings.System.getIntForUser(contentResolver, KEY_MINI_CAPSULE_FLOW_SWITCH, 1, -2) == 1;
        this.mStepSwitchEnable = Settings.System.getIntForUser(contentResolver, KEY_MINI_CAPSULE_STEP_SWITCH, 0, -2) == 1;
        this.mWeatherSwitchEnable = Settings.System.getIntForUser(contentResolver, KEY_MINI_CAPSULE_WEATHER_SWITCH, 0, -2) == 1;
        this.mMusicSwitchEnable = Settings.System.getIntForUser(contentResolver, KEY_MINI_CAPSULE_MUSIC_SWITCH, 1, -2) == 1;
        this.mGrabSwitchEnable = Settings.System.getIntForUser(contentResolver, KEY_MINI_CAPSULE_GRAB_SWITCH, 1, -2) == 1;
        this.mTimerSwitchEnable = Settings.System.getIntForUser(contentResolver, KEY_MINI_CAPSULE_TIMER_SWITCH, 1, -2) == 1;
        this.mRecordSwitchEnable = Settings.System.getIntForUser(contentResolver, KEY_MINI_CAPSULE_SCREEN_RECORD_SWITCH, 1, -2) == 1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_MINI_CAPSULE)) {
            boolean z = this.mMiniCapsuleSwitchEnable;
            boolean z2 = this.mBatterySwitchEnable;
            boolean z3 = this.mFlowSwitchEnable;
            boolean z4 = this.mStepSwitchEnable;
            boolean z5 = this.mWeatherSwitchEnable;
            boolean z6 = this.mMusicSwitchEnable;
            boolean z7 = this.mGrabSwitchEnable;
            boolean z8 = this.mTimerSwitchEnable;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("init: mMiniCapsuleSwitchEnable is ", ", mBatterySwitchEnable is ", ", mFlowSwitchEnable is ", z, z2);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", mStepSwitchEnable is ", ", mWeatherSwitchEnable is ", sbM, z3, z4);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", mMusicSwitchEnable is ", ", mGrabSwitchEnable is ", sbM, z5, z6);
            Log.d("SystemUi--MiniCapsule", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", mTimerSwitchEnable is ", "StateMonitor-->", sbM, z7, z8));
        }
        ArrayList<SwitchStateListener> arrayList2 = this.stateListeners;
        int size2 = arrayList2.size();
        while (i < size2) {
            SwitchStateListener switchStateListener2 = arrayList2.get(i);
            i++;
            switchStateListener2.onSwitchStateChanged(1, getStateBundle());
        }
    }

    public final void removeStateListener(SwitchStateListener switchStateListener) {
        if (this.stateListeners.contains(switchStateListener)) {
            this.stateListeners.remove(switchStateListener);
        }
    }
}
