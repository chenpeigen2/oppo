package com.android.systemui.deviceentry.shared;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class FaceAuthReasonKt {
    private static final Map<String, FaceAuthUiEvent> apiRequestReasonToUiEvent;

    static {
        Pair pair = TuplesKt.to("Face auth due to swipe up on bouncer", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SWIPE_UP_ON_BOUNCER);
        Pair pair2 = TuplesKt.to("Face auth triggered due to finger down on UDFPS", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_UDFPS_POINTER_DOWN);
        Pair pair3 = TuplesKt.to("Face auth due to notification panel click.", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_NOTIFICATION_PANEL_CLICKED);
        Pair pair4 = TuplesKt.to("Face auth due to QS expansion.", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_QS_EXPANDED);
        FaceAuthUiEvent faceAuthUiEvent = FaceAuthUiEvent.FACE_AUTH_TRIGGERED_PICK_UP_GESTURE_TRIGGERED;
        apiRequestReasonToUiEvent = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, TuplesKt.to("Face auth due to pickup gesture triggered when the device is awake and not from AOD.", faceAuthUiEvent), TuplesKt.to("Face auth due to pickup gesture triggered when the device is awake and not from AOD.", faceAuthUiEvent), TuplesKt.to("Face auth due to an accessibility action.", FaceAuthUiEvent.FACE_AUTH_ACCESSIBILITY_ACTION), TuplesKt.to("Face auth start because screen on", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SCREEN_ON), TuplesKt.to("Face auth start because enter into security container", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_ENTER_INTO_SECURITY_CONTAINER), TuplesKt.to("Face auth start because enter into security container", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_CLICK_LOCKICON), TuplesKt.to("Face auth start because occluded change to false", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_OCCLUDED_CHANGE_TO_FALSE), TuplesKt.to("Face auth start because enter into security container", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SLIDE_UP_INTO_BIOMETRIC_BOUNCER), TuplesKt.to("Face auth start because double tap", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_DOUBLE_TAP_SCREEN), TuplesKt.to("Face auth start because lift hand", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_LIFT_HAND), TuplesKt.to("Face auth start because hand up", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_HAND_UP), TuplesKt.to("Face auth start because other way", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_OTHER_WAY), TuplesKt.to("Face auth start because user switched", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_USER_SWITCHED), TuplesKt.to("Face auth start because face retry", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_FACE_RETRY), TuplesKt.to("Face auth start because rpmb checked", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_RPMB_CHECKED), TuplesKt.to("Face auth start because click bouncer icon", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_CLICK_BOUNCER_ICON), TuplesKt.to("Face auth start because foldable mode changed", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_FOLDABLE_MODE_CHANGED), TuplesKt.to("Face auth start because sub display", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SUB_DISPLAY), TuplesKt.to("Face auth start because stop charge anim", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_STOP_CHARGE_ANIM), TuplesKt.to("Face auth start because cover wake up screen", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_COVER_WAKEUP_SCREEN), TuplesKt.to("Face auth start because single tap on panoramic", FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_SINGLE_TAP_ON_PANORAMIC));
    }

    public static final FaceAuthUiEvent apiRequestReasonToUiEvent(String str) {
        FaceAuthUiEvent faceAuthUiEvent = apiRequestReasonToUiEvent.get(str);
        faceAuthUiEvent.getClass();
        return faceAuthUiEvent;
    }
}
