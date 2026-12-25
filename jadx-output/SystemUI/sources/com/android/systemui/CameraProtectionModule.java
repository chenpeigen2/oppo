package com.android.systemui;

import android.content.Context;
import com.android.systemui.CameraProtectionLoaderImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraProtectionModule {
    public static final CameraProtectionModule INSTANCE = new CameraProtectionModule();

    public final CameraProtectionLoader cameraProtectionLoader(CameraProtectionLoaderImpl.Factory factory, Context context) {
        return factory.create(context);
    }
}
