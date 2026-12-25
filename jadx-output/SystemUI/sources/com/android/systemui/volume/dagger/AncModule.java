package com.android.systemui.volume.dagger;

import android.content.Context;
import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepository;
import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingRepositoryImpl;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface AncModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final DeviceSettingRepository provideDeviceSettingsRepository(Context context, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
            return new DeviceSettingRepositoryImpl(context, coroutineScope, coroutineContext);
        }
    }
}
