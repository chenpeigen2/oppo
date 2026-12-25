package com.oplus.systemui.qs.slider.detail.tile.volume;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Button;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.databinding.ObservableField;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.NonNullObservableField;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSVolume;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.settings.UserContextProvider;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController;
import com.oplus.systemui.qs.base.util.PrefUtil;
import com.oplus.systemui.qs.slider.OplusQsVolumeController;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MediaAudioMuteDetailTile extends QsDetailTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "mediumute";
    public final int detailType;
    private final NonNullObservableField<Unit> musicStreamZenMutedUpdate;
    private final NonNullObservableField<Unit> musicVolumeStateUpdate;
    private final OplusQsVolumeController.Factory qsVolumeControllerFactory;
    private final String tileSpec;
    private final UserContextProvider userContextProvider;
    private final QSVolume volumeController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaAudioMuteDetailTile(Context context, OplusQSActivityStarter oplusQSActivityStarter, OplusQsVolumeController.Factory factory, UserContextProvider userContextProvider) {
        super(context, oplusQSActivityStarter);
        this.qsVolumeControllerFactory = factory;
        this.userContextProvider = userContextProvider;
        QSVolume qSVolumeCreate = factory.create();
        this.volumeController = qSVolumeCreate;
        ObservableField[] observableFieldArr = {qSVolumeCreate.getMusicVolumeState()};
        MediaAudioMuteDetailTile$$ExternalSyntheticLambda0 mediaAudioMuteDetailTile$$ExternalSyntheticLambda0 = new MediaAudioMuteDetailTile$$ExternalSyntheticLambda0(0);
        mediaAudioMuteDetailTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.musicVolumeStateUpdate = new NonNullObservableField<>((ObservableField<?>[]) observableFieldArr, false, (Function1) mediaAudioMuteDetailTile$$ExternalSyntheticLambda0);
        ObservableField[] observableFieldArr2 = {qSVolumeCreate.getMusicStreamZenMuted()};
        MediaAudioMuteDetailTile$$ExternalSyntheticLambda0 mediaAudioMuteDetailTile$$ExternalSyntheticLambda02 = new MediaAudioMuteDetailTile$$ExternalSyntheticLambda0(1);
        mediaAudioMuteDetailTile$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.musicStreamZenMutedUpdate = new NonNullObservableField<>((ObservableField<?>[]) observableFieldArr2, false, (Function1) mediaAudioMuteDetailTile$$ExternalSyntheticLambda02);
        this.detailType = 2;
        this.tileSpec = TILE_SPEC;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public int getClickTipsType() {
        return 0;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public int getDetailType() {
        return this.detailType;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public Intent getLongClickIntent() {
        Intent intent = new Intent("android.settings.SOUND_SETTINGS");
        intent.addFlags(268468224);
        return intent;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileLabel() {
        return getContext().getString(R.string.state_button_silence);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileSpec() {
        return this.tileSpec;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleClick(Expandable expandable) {
        QSVolume.VolumeState volumeState = this.volumeController.getMusicVolumeState().get();
        int level = volumeState.getLevel();
        int minLevel = volumeState.getMinLevel();
        if (level == minLevel) {
            this.volumeController.setMusicVolumeLevel(PrefUtil.getInt(this.userContextProvider.getUserContext(), OplusQsVolumeSliderController.PREF_KEY_LAST_MUSIC_VOLUME_LEVEL, 1));
        } else if (level > minLevel) {
            PrefUtil.putInt(this.userContextProvider.getUserContext(), OplusQsVolumeSliderController.PREF_KEY_LAST_MUSIC_VOLUME_LEVEL, level);
            this.volumeController.setMusicVolumeLevel(minLevel);
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public final void handleSetListening(boolean z) {
        NonNullObservableField<Unit> nonNullObservableField = this.musicVolumeStateUpdate;
        if (z) {
            nonNullObservableField.attach();
            this.musicStreamZenMutedUpdate.attach();
            this.volumeController.registerCallbacks();
        } else {
            nonNullObservableField.detach();
            this.musicStreamZenMutedUpdate.detach();
            this.volumeController.unregisterCallbacks();
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        QSVolume.VolumeState volumeState = this.volumeController.getMusicVolumeState().get();
        boolean zBooleanValue = this.volumeController.getMusicStreamZenMuted().get().booleanValue();
        int minLevel = volumeState.getMinLevel();
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
            sbM16m.append("handleUpdateState: musicVolumeState = " + volumeState + ", musicStreamZenMuted = " + zBooleanValue + ", minVolumeLevel = " + minLevel);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        boolean z = volumeState.getLevel() == minLevel;
        booleanState.label = getTileLabel();
        booleanState.value = z;
        booleanState.state = zBooleanValue ? 0 : z ? 2 : 1;
        booleanState.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_media_mute);
        booleanState.contentDescription = booleanState.label;
        booleanState.expandedAccessibilityClassName = Button.class.getName();
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }
}
