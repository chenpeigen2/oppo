package com.android.systemui.deviceentry.shared;

import android.os.PowerManager;
import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class FaceAuthUiEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FaceAuthUiEvent[] $VALUES;
    public static final FaceAuthUiEvent FACE_AUTH_ACCESSIBILITY_ACTION;
    public static final FaceAuthUiEvent FACE_AUTH_CAMERA_AVAILABLE_CHANGED;
    public static final FaceAuthUiEvent FACE_AUTH_SIM_PIN_SUCCESS;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_ALTERNATE_BIOMETRIC_BOUNCER_SHOWN;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_CLICK_BOUNCER_ICON;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_CLICK_LOCKICON;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_COVER_WAKEUP_SCREEN;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_ENTER_INTO_SECURITY_CONTAINER;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_FACE_RETRY;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_FOLDABLE_MODE_CHANGED;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_GESTURE_DOUBLE_TAP_SCREEN;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_GESTURE_HAND_UP;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_GESTURE_LIFT_HAND;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_GESTURE_SINGLE_TAP_ON_PANORAMIC;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_NOTIFICATION_PANEL_CLICKED;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_OCCLUDED_CHANGE_TO_FALSE;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_OCCLUDING_APP_REQUESTED;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_OTHER_WAY;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_PICK_UP_GESTURE_TRIGGERED;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_QS_EXPANDED;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_RETRY_AFTER_HW_UNAVAILABLE;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_RPMB_CHECKED;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_SCREEN_ON;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_SLIDE_UP_INTO_BIOMETRIC_BOUNCER;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_STOP_CHARGE_ANIM;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_SUB_DISPLAY;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_SWIPE_UP_ON_BOUNCER;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_TRUST_DISABLED;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_UDFPS_POINTER_DOWN;
    public static final FaceAuthUiEvent FACE_AUTH_TRIGGERED_USER_SWITCHED;
    public static final FaceAuthUiEvent FACE_AUTH_UPDATED_ASSISTANT_VISIBILITY_CHANGED;
    public static final FaceAuthUiEvent FACE_AUTH_UPDATED_BIOMETRIC_ENABLED_ON_KEYGUARD;
    public static final FaceAuthUiEvent FACE_AUTH_UPDATED_KEYGUARD_VISIBILITY_CHANGED;
    public static final FaceAuthUiEvent FACE_AUTH_UPDATED_ON_FACE_AUTHENTICATED;
    public static final FaceAuthUiEvent FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN;
    public static final FaceAuthUiEvent FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN_OR_WILL_BE_SHOWN;
    public static final FaceAuthUiEvent FACE_AUTH_UPDATED_STARTED_WAKING_UP;
    private int extraInfo = 0;
    private final int id;
    private final String reason;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    final class FACE_AUTH_UPDATED_STARTED_WAKING_UP extends FaceAuthUiEvent {
        @Override // com.android.systemui.deviceentry.shared.FaceAuthUiEvent
        public String extraInfoToString() {
            return PowerManager.wakeReasonToString(getExtraInfo());
        }
    }

    static {
        FaceAuthUiEvent faceAuthUiEvent = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_OCCLUDING_APP_REQUESTED", 0, 1146, "Face auth due to request from occluding app.");
        FACE_AUTH_TRIGGERED_OCCLUDING_APP_REQUESTED = faceAuthUiEvent;
        FaceAuthUiEvent faceAuthUiEvent2 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_UDFPS_POINTER_DOWN", 1, 1147, "Face auth triggered due to finger down on UDFPS");
        FACE_AUTH_TRIGGERED_UDFPS_POINTER_DOWN = faceAuthUiEvent2;
        FaceAuthUiEvent faceAuthUiEvent3 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_SWIPE_UP_ON_BOUNCER", 2, 1148, "Face auth due to swipe up on bouncer");
        FACE_AUTH_TRIGGERED_SWIPE_UP_ON_BOUNCER = faceAuthUiEvent3;
        FaceAuthUiEvent faceAuthUiEvent4 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_ON_REACH_GESTURE_ON_AOD", 3, 1149, "Face auth requested when user reaches for the device on AoD.");
        FaceAuthUiEvent faceAuthUiEvent5 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_FACE_LOCKOUT_RESET", 4, 1150, "Face auth due to face lockout reset.");
        FaceAuthUiEvent faceAuthUiEvent6 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_QS_EXPANDED", 5, 1151, "Face auth due to QS expansion.");
        FACE_AUTH_TRIGGERED_QS_EXPANDED = faceAuthUiEvent6;
        FaceAuthUiEvent faceAuthUiEvent7 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_NOTIFICATION_PANEL_CLICKED", 6, 1152, "Face auth due to notification panel click.");
        FACE_AUTH_TRIGGERED_NOTIFICATION_PANEL_CLICKED = faceAuthUiEvent7;
        FaceAuthUiEvent faceAuthUiEvent8 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_PICK_UP_GESTURE_TRIGGERED", 7, 1153, "Face auth due to pickup gesture triggered when the device is awake and not from AOD.");
        FACE_AUTH_TRIGGERED_PICK_UP_GESTURE_TRIGGERED = faceAuthUiEvent8;
        FaceAuthUiEvent faceAuthUiEvent9 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_ALTERNATE_BIOMETRIC_BOUNCER_SHOWN", 8, 1154, "Face auth due to alternate bouncer shown.");
        FACE_AUTH_TRIGGERED_ALTERNATE_BIOMETRIC_BOUNCER_SHOWN = faceAuthUiEvent9;
        FaceAuthUiEvent faceAuthUiEvent10 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN", 9, 1155, "Face auth started/stopped due to primary bouncer shown.");
        FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN = faceAuthUiEvent10;
        FaceAuthUiEvent faceAuthUiEvent11 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN_OR_WILL_BE_SHOWN", 10, 1197, "Face auth started/stopped due to bouncer being shown or will be shown. For example,the bouncer contents may show with an intentional delay.");
        FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN_OR_WILL_BE_SHOWN = faceAuthUiEvent11;
        FaceAuthUiEvent faceAuthUiEvent12 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_RETRY_AFTER_HW_UNAVAILABLE", 11, 1156, "Face auth due to retry after hardware unavailable.");
        FACE_AUTH_TRIGGERED_RETRY_AFTER_HW_UNAVAILABLE = faceAuthUiEvent12;
        FaceAuthUiEvent faceAuthUiEvent13 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_TRUST_DISABLED", 12, 1158, "Face auth started due to trust disabled.");
        FACE_AUTH_TRIGGERED_TRUST_DISABLED = faceAuthUiEvent13;
        FaceAuthUiEvent faceAuthUiEvent14 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_TRUST_ENABLED", 13, 1173, "Face auth stopped due to trust enabled.");
        FaceAuthUiEvent faceAuthUiEvent15 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_KEYGUARD_OCCLUSION_CHANGED", 14, 1159, "Face auth started/stopped due to keyguard occlusion change.");
        FaceAuthUiEvent faceAuthUiEvent16 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_ASSISTANT_VISIBILITY_CHANGED", 15, 1160, "Face auth started/stopped due to assistant visibility change.");
        FACE_AUTH_UPDATED_ASSISTANT_VISIBILITY_CHANGED = faceAuthUiEvent16;
        FACE_AUTH_UPDATED_STARTED_WAKING_UP face_auth_updated_started_waking_up = new FACE_AUTH_UPDATED_STARTED_WAKING_UP("FACE_AUTH_UPDATED_STARTED_WAKING_UP", 16, 1161, "Face auth started/stopped due to device starting to wake up.");
        FACE_AUTH_UPDATED_STARTED_WAKING_UP = face_auth_updated_started_waking_up;
        FaceAuthUiEvent faceAuthUiEvent17 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_POSTURE_CHANGED", 17, 1265, "Face auth started/stopped due to device posture changed.");
        FaceAuthUiEvent faceAuthUiEvent18 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_DREAM_STOPPED", 18, 1162, "Face auth due to dream stopped.");
        FaceAuthUiEvent faceAuthUiEvent19 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_ALL_AUTHENTICATORS_REGISTERED", 19, 1163, "Face auth due to all authenticators registered.");
        FaceAuthUiEvent faceAuthUiEvent20 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_ENROLLMENTS_CHANGED", 20, 1164, "Face auth due to enrolments changed.");
        FaceAuthUiEvent faceAuthUiEvent21 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_KEYGUARD_VISIBILITY_CHANGED", 21, 1165, "Face auth stopped or started due to keyguard visibility changed.");
        FACE_AUTH_UPDATED_KEYGUARD_VISIBILITY_CHANGED = faceAuthUiEvent21;
        FaceAuthUiEvent faceAuthUiEvent22 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_FACE_CANCEL_NOT_RECEIVED", 22, 1174, "Face auth stopped due to face cancel signal not received.");
        FaceAuthUiEvent faceAuthUiEvent23 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_DURING_CANCELLATION", 23, 1175, "Another request to start face auth received while cancelling face auth");
        FaceAuthUiEvent faceAuthUiEvent24 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_DREAM_STARTED", 24, 1176, "Face auth stopped because dreaming started");
        FaceAuthUiEvent faceAuthUiEvent25 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_FP_LOCKED_OUT", 25, 1177, "Face auth stopped because fp locked out");
        FaceAuthUiEvent faceAuthUiEvent26 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_USER_INPUT_ON_BOUNCER", 26, 1178, "Face auth stopped because user started typing password/pin");
        FaceAuthUiEvent faceAuthUiEvent27 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_KEYGUARD_GOING_AWAY", 27, 1179, "Face auth stopped because keyguard going away");
        FaceAuthUiEvent faceAuthUiEvent28 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_CAMERA_LAUNCHED", 28, 1180, "Face auth started/stopped because camera launched");
        FaceAuthUiEvent faceAuthUiEvent29 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_FP_AUTHENTICATED", 29, 1181, "Face auth started/stopped because fingerprint launched");
        FaceAuthUiEvent faceAuthUiEvent30 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_GOING_TO_SLEEP", 30, 1182, "Face auth started/stopped because going to sleep");
        FaceAuthUiEvent faceAuthUiEvent31 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_FINISHED_GOING_TO_SLEEP", 31, 1183, "Face auth stopped because finished going to sleep");
        FaceAuthUiEvent faceAuthUiEvent32 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_ON_KEYGUARD_INIT", 32, 1189, "Face auth started/stopped because Keyguard is initialized");
        FaceAuthUiEvent faceAuthUiEvent33 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_KEYGUARD_RESET", 33, 1185, "Face auth started/stopped because Keyguard is reset");
        FaceAuthUiEvent faceAuthUiEvent34 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_USER_SWITCHING", 34, 1186, "Face auth started/stopped because user is switching");
        FaceAuthUiEvent faceAuthUiEvent35 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_ON_FACE_AUTHENTICATED", 35, 1187, "Face auth started/stopped because face is authenticated");
        FACE_AUTH_UPDATED_ON_FACE_AUTHENTICATED = faceAuthUiEvent35;
        FaceAuthUiEvent faceAuthUiEvent36 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_BIOMETRIC_ENABLED_ON_KEYGUARD", 36, 1188, "Face auth started/stopped because biometric is enabled on keyguard");
        FACE_AUTH_UPDATED_BIOMETRIC_ENABLED_ON_KEYGUARD = faceAuthUiEvent36;
        FaceAuthUiEvent faceAuthUiEvent37 = new FaceAuthUiEvent("FACE_AUTH_UPDATED_STRONG_AUTH_CHANGED", 37, 1255, "Face auth stopped because strong auth allowed changed");
        FaceAuthUiEvent faceAuthUiEvent38 = new FaceAuthUiEvent("FACE_AUTH_NON_STRONG_BIOMETRIC_ALLOWED_CHANGED", 38, 1256, "Face auth stopped because non strong biometric allowed changed");
        FaceAuthUiEvent faceAuthUiEvent39 = new FaceAuthUiEvent("FACE_AUTH_ACCESSIBILITY_ACTION", 39, 1454, "Face auth due to an accessibility action.");
        FACE_AUTH_ACCESSIBILITY_ACTION = faceAuthUiEvent39;
        FaceAuthUiEvent faceAuthUiEvent40 = new FaceAuthUiEvent("FACE_AUTH_DISPLAY_OFF", 40, 1461, "Face auth stopped due to display state OFF.");
        FaceAuthUiEvent faceAuthUiEvent41 = new FaceAuthUiEvent("FACE_AUTH_CAMERA_AVAILABLE_CHANGED", 41, 1623, "Face auth started due to the available camera changed");
        FACE_AUTH_CAMERA_AVAILABLE_CHANGED = faceAuthUiEvent41;
        FaceAuthUiEvent faceAuthUiEvent42 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_SCREEN_ON", 42, 1257, "Face auth start because screen on");
        FACE_AUTH_TRIGGERED_SCREEN_ON = faceAuthUiEvent42;
        FaceAuthUiEvent faceAuthUiEvent43 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_ENTER_INTO_SECURITY_CONTAINER", 43, 1258, "Face auth start because enter into security container");
        FACE_AUTH_TRIGGERED_ENTER_INTO_SECURITY_CONTAINER = faceAuthUiEvent43;
        FaceAuthUiEvent faceAuthUiEvent44 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_CLICK_LOCKICON", 44, 1259, "Face auth start because enter into security container");
        FACE_AUTH_TRIGGERED_CLICK_LOCKICON = faceAuthUiEvent44;
        FaceAuthUiEvent faceAuthUiEvent45 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_OCCLUDED_CHANGE_TO_FALSE", 45, 1260, "Face auth start because occluded change to false");
        FACE_AUTH_TRIGGERED_OCCLUDED_CHANGE_TO_FALSE = faceAuthUiEvent45;
        FaceAuthUiEvent faceAuthUiEvent46 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_SLIDE_UP_INTO_BIOMETRIC_BOUNCER", 46, 1261, "Face auth start because enter into security container");
        FACE_AUTH_TRIGGERED_SLIDE_UP_INTO_BIOMETRIC_BOUNCER = faceAuthUiEvent46;
        FaceAuthUiEvent faceAuthUiEvent47 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_GESTURE_DOUBLE_TAP_SCREEN", 47, 1262, "Face auth start because double tap");
        FACE_AUTH_TRIGGERED_GESTURE_DOUBLE_TAP_SCREEN = faceAuthUiEvent47;
        FaceAuthUiEvent faceAuthUiEvent48 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_GESTURE_LIFT_HAND", 48, 1263, "Face auth start because lift hand");
        FACE_AUTH_TRIGGERED_GESTURE_LIFT_HAND = faceAuthUiEvent48;
        FaceAuthUiEvent faceAuthUiEvent49 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_OTHER_WAY", 49, 1264, "Face auth start because other way");
        FACE_AUTH_TRIGGERED_OTHER_WAY = faceAuthUiEvent49;
        FaceAuthUiEvent faceAuthUiEvent50 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_USER_SWITCHED", 50, 1265, "Face auth start because user switched");
        FACE_AUTH_TRIGGERED_USER_SWITCHED = faceAuthUiEvent50;
        FaceAuthUiEvent faceAuthUiEvent51 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_FACE_RETRY", 51, 1266, "Face auth start because face retry");
        FACE_AUTH_TRIGGERED_FACE_RETRY = faceAuthUiEvent51;
        FaceAuthUiEvent faceAuthUiEvent52 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_RPMB_CHECKED", 52, 1267, "Face auth start because rpmb checked");
        FACE_AUTH_TRIGGERED_RPMB_CHECKED = faceAuthUiEvent52;
        FaceAuthUiEvent faceAuthUiEvent53 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_CLICK_BOUNCER_ICON", 53, 1266, "Face auth start because click bouncer icon");
        FACE_AUTH_TRIGGERED_CLICK_BOUNCER_ICON = faceAuthUiEvent53;
        FaceAuthUiEvent faceAuthUiEvent54 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_FOLDABLE_MODE_CHANGED", 54, 1267, "Face auth start because foldable mode changed");
        FACE_AUTH_TRIGGERED_FOLDABLE_MODE_CHANGED = faceAuthUiEvent54;
        FaceAuthUiEvent faceAuthUiEvent55 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_SUB_DISPLAY", 55, 1268, "Face auth start because sub display");
        FACE_AUTH_TRIGGERED_SUB_DISPLAY = faceAuthUiEvent55;
        FaceAuthUiEvent faceAuthUiEvent56 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_STOP_CHARGE_ANIM", 56, 1269, "Face auth start because stop charge anim");
        FACE_AUTH_TRIGGERED_STOP_CHARGE_ANIM = faceAuthUiEvent56;
        FaceAuthUiEvent faceAuthUiEvent57 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_COVER_WAKEUP_SCREEN", 57, 1270, "Face auth start because cover wake up screen");
        FACE_AUTH_TRIGGERED_COVER_WAKEUP_SCREEN = faceAuthUiEvent57;
        FaceAuthUiEvent faceAuthUiEvent58 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_FACE_MOTOR_DOWN", 58, 1271, "Face auth stopped because motor down");
        FaceAuthUiEvent faceAuthUiEvent59 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_WHILE_SCREEN_OFF", 59, 1272, "Face auth stopped because screen off");
        FaceAuthUiEvent faceAuthUiEvent60 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_MAGAZINE_SHOWING", 60, 1273, "Face auth stopped because magazine showing");
        FaceAuthUiEvent faceAuthUiEvent61 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_DETECT_TIME_OUT", 61, 1274, "Face auth stopped because detect time out");
        FaceAuthUiEvent faceAuthUiEvent62 = new FaceAuthUiEvent("FACE_AUTH_STOPPED_KEYGUARD_NOT_SHOW", 62, 1275, "Face auth stopped because keyguard not show");
        FaceAuthUiEvent faceAuthUiEvent63 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_GESTURE_HAND_UP", 63, 1276, "Face auth start because hand up");
        FACE_AUTH_TRIGGERED_GESTURE_HAND_UP = faceAuthUiEvent63;
        FaceAuthUiEvent faceAuthUiEvent64 = new FaceAuthUiEvent("FACE_AUTH_TRIGGERED_GESTURE_SINGLE_TAP_ON_PANORAMIC", 64, 1277, "Face auth start because single tap on panoramic");
        FACE_AUTH_TRIGGERED_GESTURE_SINGLE_TAP_ON_PANORAMIC = faceAuthUiEvent64;
        FaceAuthUiEvent faceAuthUiEvent65 = new FaceAuthUiEvent("FACE_AUTH_SIM_PIN_SUCCESS", 65, 2403, "Face auth started due to SIM pin success");
        FACE_AUTH_SIM_PIN_SUCCESS = faceAuthUiEvent65;
        FaceAuthUiEvent[] faceAuthUiEventArr = {faceAuthUiEvent, faceAuthUiEvent2, faceAuthUiEvent3, faceAuthUiEvent4, faceAuthUiEvent5, faceAuthUiEvent6, faceAuthUiEvent7, faceAuthUiEvent8, faceAuthUiEvent9, faceAuthUiEvent10, faceAuthUiEvent11, faceAuthUiEvent12, faceAuthUiEvent13, faceAuthUiEvent14, faceAuthUiEvent15, faceAuthUiEvent16, face_auth_updated_started_waking_up, faceAuthUiEvent17, faceAuthUiEvent18, faceAuthUiEvent19, faceAuthUiEvent20, faceAuthUiEvent21, faceAuthUiEvent22, faceAuthUiEvent23, faceAuthUiEvent24, faceAuthUiEvent25, faceAuthUiEvent26, faceAuthUiEvent27, faceAuthUiEvent28, faceAuthUiEvent29, faceAuthUiEvent30, faceAuthUiEvent31, faceAuthUiEvent32, faceAuthUiEvent33, faceAuthUiEvent34, faceAuthUiEvent35, faceAuthUiEvent36, faceAuthUiEvent37, faceAuthUiEvent38, faceAuthUiEvent39, faceAuthUiEvent40, faceAuthUiEvent41, faceAuthUiEvent42, faceAuthUiEvent43, faceAuthUiEvent44, faceAuthUiEvent45, faceAuthUiEvent46, faceAuthUiEvent47, faceAuthUiEvent48, faceAuthUiEvent49, faceAuthUiEvent50, faceAuthUiEvent51, faceAuthUiEvent52, faceAuthUiEvent53, faceAuthUiEvent54, faceAuthUiEvent55, faceAuthUiEvent56, faceAuthUiEvent57, faceAuthUiEvent58, faceAuthUiEvent59, faceAuthUiEvent60, faceAuthUiEvent61, faceAuthUiEvent62, faceAuthUiEvent63, faceAuthUiEvent64, faceAuthUiEvent65};
        $VALUES = faceAuthUiEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(faceAuthUiEventArr);
    }

    public FaceAuthUiEvent(String str, int i, int i2, String str2) {
        this.id = i2;
        this.reason = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FaceAuthUiEvent valueOf(String str) {
        return (FaceAuthUiEvent) Enum.valueOf(FaceAuthUiEvent.class, str);
    }

    public static FaceAuthUiEvent[] values() {
        return (FaceAuthUiEvent[]) $VALUES.clone();
    }

    public String extraInfoToString() {
        return "";
    }

    public final int getExtraInfo() {
        return this.extraInfo;
    }

    public int getId() {
        return this.id;
    }

    public final String getReason() {
        return this.reason;
    }

    public final void setExtraInfo(int i) {
        this.extraInfo = i;
    }
}
