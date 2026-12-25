package com.oplus.deviceplugin.sdk.ui.view;

import android.graphics.Bitmap;
import com.oplus.deviceplugin.sdk.entity.ImageState;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class a implements com.oplus.deviceplugin.sdk.port.d {
    public /* synthetic */ d a;

    public final void a(String str, ImageState imageState) {
        d dVar = this.a;
        PluginLog.INSTANCE.i("DeviceCardView", "setDefaultImage: deviceId=" + str + ", imageState=" + imageState);
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new c(dVar, str, imageState, null), 3);
    }

    public final void a(Bitmap bitmap, String str) {
        d dVar = this.a;
        PluginLog.INSTANCE.i("DeviceCardView", "setBitmapImage: deviceId=" + str);
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new b(dVar, str, bitmap, null), 3);
    }
}
