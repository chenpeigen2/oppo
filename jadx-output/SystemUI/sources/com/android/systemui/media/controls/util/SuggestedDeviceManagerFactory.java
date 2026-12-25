package com.android.systemui.media.controls.util;

import android.os.Handler;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.SuggestedDeviceConnectionManager;
import com.android.settingslib.media.SuggestedDeviceManager;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SuggestedDeviceManagerFactory {
    private final CoroutineScope applicationScope;
    private final Handler handler;

    public SuggestedDeviceManagerFactory(Handler handler, CoroutineScope coroutineScope) {
        this.handler = handler;
        this.applicationScope = coroutineScope;
    }

    public final SuggestedDeviceManager create(LocalMediaManager localMediaManager) {
        return new SuggestedDeviceManager(localMediaManager, this.handler, new SuggestedDeviceConnectionManager(localMediaManager, this.applicationScope));
    }
}
