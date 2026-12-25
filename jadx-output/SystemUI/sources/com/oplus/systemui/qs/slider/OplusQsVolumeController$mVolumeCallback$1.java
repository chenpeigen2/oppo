package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.util.SparseArray;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.plugins.qs.NonNullObservableField;
import com.android.systemui.plugins.qs.QSVolume;
import com.oplus.systemui.qs.slider.OplusQsVolumeController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQsVolumeController$mVolumeCallback$1 implements OplusQsVolumeController.VolumeCallbackAdapter {
    public boolean isFirstUpdate;
    public /* synthetic */ OplusQsVolumeController this$0;

    public final void handleStateChanged(VolumeDialogController.State state, boolean z) {
        boolean z2;
        SparseArray<VolumeDialogController.StreamState> sparseArray;
        VolumeDialogController.StreamState streamState;
        Object objM10817constructorimpl;
        String str;
        OplusQsVolumeController oplusQsVolumeController = this.this$0;
        int i = 1;
        if (this.isFirstUpdate) {
            z2 = z;
        } else {
            this.isFirstUpdate = true;
            boolean zHasMessages = oplusQsVolumeController.bgHandler.hasMessages(1003);
            StringBuilder sb = new StringBuilder("onStateChanged: state=");
            sb.append(state);
            sb.append(" fromKey=");
            z2 = z;
            sb.append(z2);
            sb.append(" hasMsg=");
            sb.append(zHasMessages);
            LogUtil.i$default(LogUtil.TAG_QS, "OplusQsVolumeController", sb.toString(), null, 8);
        }
        oplusQsVolumeController.bgHandler.removeMessages(1003);
        if (state == null || (sparseArray = state.states) == null || (streamState = sparseArray.get(3)) == null) {
            return;
        }
        OplusQsVolumeController.Companion.getClass();
        int i2 = state.zenMode;
        boolean z3 = i2 != 1 ? i2 == 2 : state.disallowMedia;
        NonNullObservableField<QSVolume.VolumeState> musicVolumeState = oplusQsVolumeController.getMusicVolumeState();
        int i3 = streamState.levelMin;
        int i4 = streamState.levelMax;
        int i5 = (streamState.muted || z3) ? 0 : streamState.level;
        if (streamState.routedToWired) {
            i = 0;
        } else if (!streamState.routedToBluetooth) {
            i = 2;
        }
        musicVolumeState.set(new QSVolume.VolumeState(i3, i4, i5, i, 0, false, z2));
        NonNullObservableField<String> musicStreamLabel = oplusQsVolumeController.getMusicStreamLabel();
        Context context = oplusQsVolumeController.context;
        String str2 = streamState.remoteLabel;
        if (str2 != null) {
            LogUtil.i$default(LogUtil.TAG_QS, "OplusQsVolumeController", "getStreamLabel: ss.remoteLabel=".concat(str2), null, 8);
            str = streamState.remoteLabel;
        } else {
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(context.getResources().getString(streamState.name));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
                LogUtil.w$default(LogUtil.TAG_QS, "OplusQsVolumeController", "getStreamLabel: Can't find translation for stream " + streamState, null, 8);
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = "";
            }
            str = (String) objM10817constructorimpl;
        }
        musicStreamLabel.set(str);
        oplusQsVolumeController.getMusicStreamZenMuted().set(Boolean.valueOf(z3));
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsVolumeController.VolumeCallbackAdapter, com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onAccessibilityModeChanged(Boolean bool) {
        this.this$0.getA11yStreamShow().set(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
    }

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onCaptionEnabledStateChanged(Boolean bool, Boolean bool2) {
    }

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onRingModeChanged() {
        this.this$0.getRingModeChanged().set(Boolean.valueOf(!r1.getRingModeChanged().get().booleanValue()));
    }

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onStateChanged(VolumeDialogController.State state, int i, boolean z) {
        if (i == 3) {
            handleStateChanged(state, z);
        }
    }

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onVolumeChangedFromKey() {
    }

    public final void setFirstUpdate(boolean z) {
        this.isFirstUpdate = z;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsVolumeController.VolumeCallbackAdapter, com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onStateChanged(VolumeDialogController.State state) {
        handleStateChanged(state, false);
    }
}
