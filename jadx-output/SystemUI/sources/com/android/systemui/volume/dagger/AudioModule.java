package com.android.systemui.volume.dagger;

import android.content.ContentResolver;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Process;
import android.os.UserHandle;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.notification.domain.interactor.NotificationsSoundPolicyInteractor;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.settingslib.volume.data.repository.AudioRepositoryImpl;
import com.android.settingslib.volume.data.repository.AudioSharingRepository;
import com.android.settingslib.volume.data.repository.AudioSharingRepositoryEmptyImpl;
import com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl;
import com.android.settingslib.volume.data.repository.AudioSystemRepository;
import com.android.settingslib.volume.data.repository.AudioSystemRepositoryImpl;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiver;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl;
import com.android.systemui.DependencyEx;
import com.android.systemui.application.impl.OplusSystemUIApplicationUtils;
import com.android.systemui.volume.OplusVolumeUIEx;
import com.android.systemui.volume.shared.VolumeLogger;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AudioModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "AudioModule";

        public final AudioManagerEventsReceiver provideAudioManagerIntentsReceiver(Context context, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Handler handler) {
            return new AudioManagerEventsReceiverImpl(context, coroutineScope, coroutineContext, null);
        }

        public final AudioModeInteractor provideAudioModeInteractor(AudioRepository audioRepository) {
            return new AudioModeInteractor(audioRepository);
        }

        public final AudioRepository provideAudioRepository(AudioManagerEventsReceiver audioManagerEventsReceiver, AudioManager audioManager, ContentResolver contentResolver, CoroutineContext coroutineContext, CoroutineScope coroutineScope, VolumeLogger volumeLogger) {
            if (OplusSystemUIApplicationUtils.isMainSystemUiThread()) {
                return new AudioRepositoryImpl(audioManagerEventsReceiver, audioManager, contentResolver, coroutineContext, coroutineScope, volumeLogger);
            }
            int iMyPid = Process.myPid();
            int iMyUid = Process.myUid();
            UserHandle userHandleMyUserHandle = Process.myUserHandle();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("provideAudioRepository pid=", iMyPid, iMyUid, " uid=", " user=");
            sbM.append(userHandleMyUserHandle);
            Log.w(TAG, sbM.toString(), new Throwable("AudioRepository create stack"));
            return ((OplusVolumeUIEx) DependencyEx.sDependency.getDependency(OplusVolumeUIEx.class)).getAudioRepositoryExptyImpl();
        }

        public final AudioSharingRepository provideAudioSharingRepository(ContentResolver contentResolver, LocalBluetoothManager localBluetoothManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext, VolumeLogger volumeLogger) {
            return localBluetoothManager != null ? new AudioSharingRepositoryImpl(contentResolver, localBluetoothManager, coroutineScope, coroutineContext, volumeLogger) : new AudioSharingRepositoryEmptyImpl();
        }

        public final AudioSystemRepository provideAudioSystemRepository(Context context) {
            return new AudioSystemRepositoryImpl(context);
        }

        public final AudioVolumeInteractor provideAudioVolumeInteractor(AudioRepository audioRepository, NotificationsSoundPolicyInteractor notificationsSoundPolicyInteractor) {
            return new AudioVolumeInteractor(audioRepository, notificationsSoundPolicyInteractor);
        }
    }
}
