package com.android.systemui.keyguard.shared.model;

import android.hardware.face.FaceAuthenticateOptions;
import android.util.Log;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SysUiFaceAuthenticateOptions {
    public final int authenticateReason;
    private final UiEventLogger.UiEventEnum faceAuthUiEvent;
    public final int userId;
    public final int wakeReason;

    public SysUiFaceAuthenticateOptions(int i, UiEventLogger.UiEventEnum uiEventEnum, int i2) {
        this.userId = i;
        this.faceAuthUiEvent = uiEventEnum;
        this.wakeReason = i2;
        this.authenticateReason = setAuthenticateReason(uiEventEnum);
    }

    public final SysUiFaceAuthenticateOptions copy(int i, UiEventLogger.UiEventEnum uiEventEnum, int i2) {
        return new SysUiFaceAuthenticateOptions(i, uiEventEnum, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SysUiFaceAuthenticateOptions)) {
            return false;
        }
        SysUiFaceAuthenticateOptions sysUiFaceAuthenticateOptions = (SysUiFaceAuthenticateOptions) obj;
        return this.userId == sysUiFaceAuthenticateOptions.userId && Intrinsics.areEqual(this.faceAuthUiEvent, sysUiFaceAuthenticateOptions.faceAuthUiEvent) && this.wakeReason == sysUiFaceAuthenticateOptions.wakeReason;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int getWakeReason() {
        return this.wakeReason;
    }

    public final int hashCode() {
        return Integer.hashCode(this.wakeReason) + ((this.faceAuthUiEvent.hashCode() + (Integer.hashCode(this.userId) * 31)) * 31);
    }

    public final int setAuthenticateReason(UiEventLogger.UiEventEnum uiEventEnum) {
        if (uiEventEnum == FaceAuthUiEvent.FACE_AUTH_UPDATED_STARTED_WAKING_UP) {
            return 1;
        }
        if (uiEventEnum == FaceAuthUiEvent.FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN || uiEventEnum == FaceAuthUiEvent.FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN_OR_WILL_BE_SHOWN) {
            return 2;
        }
        if (uiEventEnum == FaceAuthUiEvent.FACE_AUTH_UPDATED_ASSISTANT_VISIBILITY_CHANGED) {
            return 3;
        }
        if (uiEventEnum == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_ALTERNATE_BIOMETRIC_BOUNCER_SHOWN) {
            return 4;
        }
        if (uiEventEnum == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_NOTIFICATION_PANEL_CLICKED) {
            return 5;
        }
        if (uiEventEnum == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_OCCLUDING_APP_REQUESTED) {
            return 6;
        }
        if (uiEventEnum == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_PICK_UP_GESTURE_TRIGGERED) {
            return 7;
        }
        if (uiEventEnum == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SWIPE_UP_ON_BOUNCER) {
            return 9;
        }
        if (uiEventEnum == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_UDFPS_POINTER_DOWN) {
            return 10;
        }
        Log.e("FaceAuthenticateOptions", " unmapped FaceAuthUiEvent " + uiEventEnum);
        return 0;
    }

    public final FaceAuthenticateOptions toFaceAuthenticateOptions() {
        return new FaceAuthenticateOptions.Builder().setUserId(this.userId).setAuthenticateReason(this.authenticateReason).setWakeReason(this.wakeReason).build();
    }

    public String toString() {
        UiEventLogger.UiEventEnum uiEventEnum = this.faceAuthUiEvent;
        StringBuilder sb = new StringBuilder("SysUiFaceAuthenticateOptions(userId=");
        sb.append(this.userId);
        sb.append(", faceAuthUiEvent=");
        sb.append(uiEventEnum);
        sb.append(", wakeReason=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.wakeReason, ")", sb);
    }
}
