package com.android.systemui.volume.dialog.settings.ui.viewmodel;

import android.media.session.PlaybackState;
import com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogSettingsButtonViewModel$icon$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogSettingsButtonViewModel$icon$2 volumeDialogSettingsButtonViewModel$icon$2 = new VolumeDialogSettingsButtonViewModel$icon$2(3, (Continuation) obj3);
        volumeDialogSettingsButtonViewModel$icon$2.L$0 = (VolumeDialogSettingsButtonViewModel.PlaybackStates) obj;
        volumeDialogSettingsButtonViewModel$icon$2.L$1 = (PlaybackState) obj2;
        return volumeDialogSettingsButtonViewModel$icon$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VolumeDialogSettingsButtonViewModel.PlaybackStates playbackStatesCopy;
        VolumeDialogSettingsButtonViewModel.PlaybackStates playbackStates = (VolumeDialogSettingsButtonViewModel.PlaybackStates) this.L$0;
        PlaybackState playbackState = (PlaybackState) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean zIsActive = playbackState != null ? playbackState.isActive() : false;
        return (playbackStates == null || playbackState == null || zIsActive != playbackState.isActive()) ? (playbackStates == null || (playbackStatesCopy = playbackStates.copy(Boxing.boxBoolean(playbackStates.isCurrentActive), zIsActive)) == null) ? new VolumeDialogSettingsButtonViewModel.PlaybackStates(null, zIsActive) : playbackStatesCopy : playbackStates;
    }
}
