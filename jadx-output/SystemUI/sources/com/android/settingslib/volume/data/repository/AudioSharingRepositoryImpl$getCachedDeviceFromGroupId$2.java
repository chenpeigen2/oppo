package com.android.settingslib.volume.data.repository;

import android.bluetooth.BluetoothDevice;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $groupId;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2(AudioSharingRepositoryImpl audioSharingRepositoryImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingRepositoryImpl;
        this.$groupId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2(this.this$0, this.$groupId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingRepositoryImpl$getCachedDeviceFromGroupId$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocalBluetoothLeBroadcastAssistant leAudioBroadcastAssistantProfile;
        List<BluetoothDevice> allConnectedDevices;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LocalBluetoothProfileManager profileManager = this.this$0.btManager.getProfileManager();
        if (profileManager != null && (leAudioBroadcastAssistantProfile = profileManager.getLeAudioBroadcastAssistantProfile()) != null && (allConnectedDevices = leAudioBroadcastAssistantProfile.getAllConnectedDevices()) != null) {
            AudioSharingRepositoryImpl audioSharingRepositoryImpl = this.this$0;
            int i = this.$groupId;
            Iterator<T> it = allConnectedDevices.iterator();
            while (it.hasNext()) {
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = audioSharingRepositoryImpl.btManager.getCachedDeviceManager().findDevice((BluetoothDevice) it.next());
                if (BluetoothUtils.getGroupId(cachedBluetoothDeviceFindDevice) != i) {
                    cachedBluetoothDeviceFindDevice = null;
                }
                if (cachedBluetoothDeviceFindDevice != null) {
                    return cachedBluetoothDeviceFindDevice;
                }
            }
        }
        return null;
    }
}
