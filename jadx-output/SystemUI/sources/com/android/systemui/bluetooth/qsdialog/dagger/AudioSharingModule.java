package com.android.systemui.bluetooth.qsdialog.dagger;

import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.bluetooth.qsdialog.ActiveMediaDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor;
import com.android.systemui.bluetooth.qsdialog.AudioSharingMediaDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.AudioSharingRepository;
import com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryEmptyImpl;
import com.android.systemui.bluetooth.qsdialog.AudioSharingRepositoryImpl;
import com.android.systemui.bluetooth.qsdialog.AvailableAudioSharingMediaDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.AvailableMediaDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger;
import com.android.systemui.bluetooth.qsdialog.ConnectedDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor;
import com.android.systemui.bluetooth.qsdialog.DeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.DeviceItemType;
import com.android.systemui.bluetooth.qsdialog.SavedDeviceItemFactory;
import dagger.Lazy;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AudioSharingModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final AudioSharingInteractor provideAudioSharingInteractor(LocalBluetoothManager localBluetoothManager, Lazy lazy, Lazy lazy2) {
            if (localBluetoothManager != null) {
                Object obj = lazy.get();
                obj.getClass();
                return (AudioSharingInteractor) obj;
            }
            Object obj2 = lazy2.get();
            obj2.getClass();
            return (AudioSharingInteractor) obj2;
        }

        public final AudioSharingRepository provideAudioSharingRepository(LocalBluetoothManager localBluetoothManager, com.android.settingslib.volume.data.repository.AudioSharingRepository audioSharingRepository, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
            return localBluetoothManager != null ? new AudioSharingRepositoryImpl(localBluetoothManager, audioSharingRepository, bluetoothTileDialogLogger, coroutineDispatcher, coroutineScope) : new AudioSharingRepositoryEmptyImpl();
        }

        public final DeviceItemActionInteractor provideDeviceItemActionInteractor(LocalBluetoothManager localBluetoothManager, Lazy lazy, Lazy lazy2) {
            if (localBluetoothManager != null) {
                Object obj = lazy.get();
                obj.getClass();
                return (DeviceItemActionInteractor) obj;
            }
            Object obj2 = lazy2.get();
            obj2.getClass();
            return (DeviceItemActionInteractor) obj2;
        }

        public final List<DeviceItemType> provideDeviceItemDisplayPriority(LocalBluetoothManager localBluetoothManager) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            listCreateListBuilder.add(DeviceItemType.ACTIVE_MEDIA_BLUETOOTH_DEVICE);
            if (localBluetoothManager != null) {
                listCreateListBuilder.add(DeviceItemType.AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE);
                listCreateListBuilder.add(DeviceItemType.AVAILABLE_AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE);
            }
            listCreateListBuilder.add(DeviceItemType.AVAILABLE_MEDIA_BLUETOOTH_DEVICE);
            listCreateListBuilder.add(DeviceItemType.CONNECTED_BLUETOOTH_DEVICE);
            listCreateListBuilder.add(DeviceItemType.SAVED_BLUETOOTH_DEVICE);
            return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        }

        public final List<DeviceItemFactory> provideDeviceItemFactoryList(LocalBluetoothManager localBluetoothManager) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            listCreateListBuilder.add(new ActiveMediaDeviceItemFactory());
            if (localBluetoothManager != null) {
                listCreateListBuilder.add(new AudioSharingMediaDeviceItemFactory(localBluetoothManager));
                listCreateListBuilder.add(new AvailableAudioSharingMediaDeviceItemFactory(localBluetoothManager));
            }
            listCreateListBuilder.add(new AvailableMediaDeviceItemFactory());
            listCreateListBuilder.add(new ConnectedDeviceItemFactory());
            listCreateListBuilder.add(new SavedDeviceItemFactory());
            return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        }
    }
}
