package com.android.systemui.media.controls.domain.pipeline;

import androidx.media3.session.MediaController;
import com.android.systemui.media.controls.shared.MediaLogger;
import java.util.concurrent.ExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class Media3ActionFactoryKt {
    private static final String TAG = "Media3ActionFactory";

    public static final void access$tryRelease(MediaController mediaController, String str, MediaLogger mediaLogger) {
        try {
            mediaController.release();
        } catch (ExecutionException e) {
            mediaLogger.logReleaseFailed(str, String.valueOf(e.getCause()));
        }
    }
}
