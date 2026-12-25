package com.android.systemui.screencapture;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiSource;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureUiReceiver extends BroadcastReceiver {
    public static final Companion Companion = new Companion();
    private final ScreenCaptureUiInteractor interactor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final IntentFilter intentFilter() {
            return new IntentFilter("com.android.systemui.screencapture.show_screen_capture");
        }

        public final Intent showScreenCapture(ScreenCaptureUiParameters screenCaptureUiParameters, ScreenCaptureUiSource screenCaptureUiSource) {
            return new Intent("com.android.systemui.screencapture.show_screen_capture").putExtra("com.android.systemui.screencapture.params", screenCaptureUiParameters).putExtra("com.android.systemui.screencapture.source", screenCaptureUiSource);
        }
    }

    public ScreenCaptureUiReceiver(ScreenCaptureUiInteractor screenCaptureUiInteractor) {
        this.interactor = screenCaptureUiInteractor;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.android.systemui.screencapture.show_screen_capture")) {
            ScreenCaptureUiInteractor screenCaptureUiInteractor = this.interactor;
            ScreenCaptureUiParameters screenCaptureUiParameters = (ScreenCaptureUiParameters) intent.getParcelableExtra("com.android.systemui.screencapture.params", ScreenCaptureUiParameters.class);
            if (screenCaptureUiParameters == null) {
                Log.e("ScreenCaptureUiReceiver", "Failed to extract params from the intent");
            } else {
                screenCaptureUiInteractor.show(screenCaptureUiParameters, (ScreenCaptureUiSource) intent.getParcelableExtra("com.android.systemui.screencapture.source", ScreenCaptureUiSource.class));
            }
        }
    }
}
