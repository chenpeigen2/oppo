package com.android.systemui.screenshot.appclips;

import android.app.Service;
import android.content.Intent;
import android.graphics.ParcelableColorSpace;
import android.os.IBinder;
import android.window.ScreenCaptureInternal;
import com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService;
import com.android.wm.shell.bubbles.Bubbles;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class AppClipsScreenshotHelperService extends Service {
    public final Optional mOptionalBubbles;

    public AppClipsScreenshotHelperService(Optional<Bubbles> optional) {
        this.mOptionalBubbles = optional;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return new IAppClipsScreenshotHelperService.Stub() { // from class: com.android.systemui.screenshot.appclips.AppClipsScreenshotHelperService.1
            @Override // com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService
            public ScreenshotHardwareBufferInternal takeScreenshot(int i) {
                ScreenCaptureInternal.ScreenshotHardwareBuffer buffer;
                if (AppClipsScreenshotHelperService.this.mOptionalBubbles.isEmpty() || (buffer = ((Bubbles) AppClipsScreenshotHelperService.this.mOptionalBubbles.get()).getScreenshotExcludingBubble(i).getBuffer()) == null) {
                    return null;
                }
                ScreenshotHardwareBufferInternal screenshotHardwareBufferInternal = new ScreenshotHardwareBufferInternal();
                screenshotHardwareBufferInternal.mHardwareBuffer = buffer.getHardwareBuffer();
                screenshotHardwareBufferInternal.mParcelableColorSpace = new ParcelableColorSpace(buffer.getColorSpace());
                VarHandle.storeStoreFence();
                return screenshotHardwareBufferInternal;
            }
        };
    }
}
