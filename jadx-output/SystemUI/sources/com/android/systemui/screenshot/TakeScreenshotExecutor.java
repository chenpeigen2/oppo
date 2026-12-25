package com.android.systemui.screenshot;

import android.net.Uri;
import com.android.internal.util.ScreenshotRequest;
import com.android.systemui.screenshot.TakeScreenshotService;
import java.util.function.Consumer;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TakeScreenshotExecutor {
    Object executeScreenshots(ScreenshotRequest screenshotRequest, Function1 function1, TakeScreenshotService.RequestCallback requestCallback, Continuation continuation);

    void executeScreenshotsAsync(ScreenshotRequest screenshotRequest, Consumer<Uri> consumer, TakeScreenshotService.RequestCallback requestCallback);
}
