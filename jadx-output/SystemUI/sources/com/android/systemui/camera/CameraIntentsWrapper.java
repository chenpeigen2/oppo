package com.android.systemui.camera;

import android.content.Context;
import android.content.Intent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CameraIntentsWrapper {
    private final Context context;

    public CameraIntentsWrapper(Context context) {
        this.context = context;
    }

    public final Intent getInsecureCameraIntent(int i) {
        return CameraIntents.Companion.getInsecureCameraIntent(this.context, i);
    }

    public final Intent getSecureCameraIntent(int i) {
        return CameraIntents.Companion.getSecureCameraIntent(this.context, i);
    }

    public final Intent getVideoCameraIntent(int i) {
        return CameraIntents.Companion.getVideoCameraIntent(i);
    }
}
