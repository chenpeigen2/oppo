package com.android.settingslib.volume.domain.interactor;

import com.android.settingslib.notification.domain.interactor.NotificationsSoundPolicyInteractor;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.AudioStreamModel;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AudioVolumeInteractor {
    private final AudioRepository audioRepository;
    private final NotificationsSoundPolicyInteractor notificationsSoundPolicyInteractor;

    public AudioVolumeInteractor(AudioRepository audioRepository, NotificationsSoundPolicyInteractor notificationsSoundPolicyInteractor) {
        this.audioRepository = audioRepository;
        this.notificationsSoundPolicyInteractor = notificationsSoundPolicyInteractor;
    }

    /* renamed from: access$processVolume-L0tBgz0, reason: not valid java name */
    public static final Object m5385access$processVolumeL0tBgz0(AudioVolumeInteractor audioVolumeInteractor, AudioStreamModel audioStreamModel, int i, boolean z, Continuation continuation) {
        if (z) {
            return audioVolumeInteractor.audioRepository.mo5379getLastAudibleVolumeVrMivd8(audioStreamModel.m5398getAudioStream2ffMKO0(), continuation);
        }
        audioVolumeInteractor.getClass();
        int iM5398getAudioStream2ffMKO0 = audioStreamModel.m5398getAudioStream2ffMKO0();
        boolean z2 = audioStreamModel.isMuted;
        if ((iM5398getAudioStream2ffMKO0 == 2 || audioStreamModel.m5398getAudioStream2ffMKO0() == 5) && i == 1) {
            if (audioStreamModel.m5398getAudioStream2ffMKO0() == 2 || (audioStreamModel.m5398getAudioStream2ffMKO0() == 5 && z2)) {
                return Boxing.boxInt(audioStreamModel.getMinVolume());
            }
        } else if (z2) {
            return Boxing.boxInt(audioStreamModel.getMinVolume());
        }
        return Boxing.boxInt(audioStreamModel.getVolume());
    }

    /* renamed from: canChangeVolume-tLTdkI8, reason: not valid java name */
    public final Flow m5386canChangeVolumetLTdkI8(int i) {
        NotificationsSoundPolicyInteractor notificationsSoundPolicyInteractor = this.notificationsSoundPolicyInteractor;
        if (i != 5) {
            Flow flowM5375isZenMutedtLTdkI8 = notificationsSoundPolicyInteractor.m5375isZenMutedtLTdkI8(i);
            AudioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1 audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1 = new AudioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1(1);
            audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1.$this_unsafeTransform$inlined = flowM5375isZenMutedtLTdkI8;
            VarHandle.storeStoreFence();
            return audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1;
        }
        Flow flowM5375isZenMutedtLTdkI82 = notificationsSoundPolicyInteractor.m5375isZenMutedtLTdkI8(i);
        AudioStream.m5395constructorimpl(2);
        Flow flowM5387getAudioStreamtLTdkI8 = m5387getAudioStreamtLTdkI8(2);
        AudioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1 audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$12 = new AudioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$1(0);
        audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$12.$this_unsafeTransform$inlined = flowM5387getAudioStreamtLTdkI8;
        VarHandle.storeStoreFence();
        return FlowKt.combine(flowM5375isZenMutedtLTdkI82, audioVolumeInteractor$canChangeVolumetLTdkI8$$inlined$map$12, new AudioVolumeInteractor$canChangeVolume$2(3, null));
    }

    /* renamed from: getAudioStream-tLTdkI8, reason: not valid java name */
    public final Flow m5387getAudioStreamtLTdkI8(int i) {
        return FlowKt.combine(this.audioRepository.mo5378getAudioStreamtLTdkI8(i), this.audioRepository.getRingerMode(), this.notificationsSoundPolicyInteractor.m5375isZenMutedtLTdkI8(i), new AudioVolumeInteractor$getAudioStream$1(this, null));
    }

    public final StateFlow getRingerMode() {
        return this.audioRepository.getRingerMode();
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f8, code lost:
    
        if (r11.m5389setVolumeZdW0WiI(r10, r12, r0) == r1) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: setMuted-ZdW0WiI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5388setMutedZdW0WiI(int r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor.m5388setMutedZdW0WiI(int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a6, code lost:
    
        if (r5.m5388setMutedZdW0WiI(r11, true, r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        if (r5.m5388setMutedZdW0WiI(r11, false, r0) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: setVolume-ZdW0WiI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5389setVolumeZdW0WiI(int r10, int r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor.m5389setVolumeZdW0WiI(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
