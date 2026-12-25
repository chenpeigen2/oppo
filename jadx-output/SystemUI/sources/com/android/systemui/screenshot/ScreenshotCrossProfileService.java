package com.android.systemui.screenshot;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.android.systemui.screenshot.ICrossProfileService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotCrossProfileService extends Service {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ScreenshotProxyService";
    private final IBinder mBinder = new ICrossProfileService.Stub() { // from class: com.android.systemui.screenshot.ScreenshotCrossProfileService$mBinder$1
        @Override // com.android.systemui.screenshot.ICrossProfileService
        public void launchIntent(Intent intent, Bundle bundle) {
            this.this$0.startActivity(intent, bundle);
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Log.d("ScreenshotProxyService", "onBind: " + intent);
        return this.mBinder;
    }
}
