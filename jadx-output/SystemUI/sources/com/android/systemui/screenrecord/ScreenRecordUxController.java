package com.android.systemui.screenrecord;

import android.app.Dialog;
import android.media.projection.StopReason;
import com.android.systemui.statusbar.policy.CallbackController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenRecordUxController extends CallbackController {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String EXTRA_STATE = "extra_state";
    public static final String INTENT_UPDATE_STATE = "com.android.systemui.screenrecord.UPDATE_STATE";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String EXTRA_STATE = "extra_state";
        public static final String INTENT_UPDATE_STATE = "com.android.systemui.screenrecord.UPDATE_STATE";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface StateChangeCallback {
        default void onCountdown(long j) {
        }

        default void onCountdownEnd() {
        }

        default void onRecordingEnd() {
        }

        default void onRecordingStart() {
        }
    }

    Dialog createScreenRecordDialog(Runnable runnable);

    ScreenRecordPermissionContentManager createScreenRecordPermissionContentManager(Runnable runnable);

    @StopReason
    int getStopReason();

    void startCountdown(long j, long j2, Runnable runnable, Runnable runnable2);
}
