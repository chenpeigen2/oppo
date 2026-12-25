package com.android.systemui.volume.dagger;

import android.content.Context;
import android.media.session.MediaSessionManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.volume.data.repository.MediaControllerRepository;
import com.android.settingslib.volume.data.repository.MediaControllerRepositoryImpl;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiver;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MediaDevicesModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final InfoMediaManager provideInfoMediaManager(Context context, LocalBluetoothManager localBluetoothManager) {
            return InfoMediaManager.createInstance(context, context.getPackageName(), context.getUser(), localBluetoothManager, null);
        }

        public final MediaControllerRepository provideMediaDeviceSessionRepository(AudioManagerEventsReceiver audioManagerEventsReceiver, MediaSessionManager mediaSessionManager, LocalBluetoothManager localBluetoothManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
            return new MediaControllerRepositoryImpl(audioManagerEventsReceiver, mediaSessionManager, localBluetoothManager, coroutineScope, coroutineContext);
        }
    }
}
