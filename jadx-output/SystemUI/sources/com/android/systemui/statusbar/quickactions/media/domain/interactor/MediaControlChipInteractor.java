package com.android.systemui.statusbar.quickactions.media.domain.interactor;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl;
import com.android.systemui.statusbar.quickactions.media.shared.model.MediaControlChipModel;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MediaControlChipInteractor {
    private final Flow _mediaControlChipModel;
    private final CoroutineScope backgroundScope;
    private final MutableStateFlow isEnabled;
    private final StateFlow mediaControlChipModel;
    private final Flow mediaControlChipModelForScene;
    private final MutableStateFlow mediaControlChipModelLegacy;
    private final MediaRepositoryImpl mediaRepository;

    /* renamed from: $r8$lambda$-5xdO7IxSuDdI6RfqBOQrE3g63M, reason: not valid java name */
    public static MediaControlChipModel.Compose m6869$r8$lambda$5xdO7IxSuDdI6RfqBOQrE3g63M(MediaControlChipInteractor mediaControlChipInteractor) {
        Object next;
        Iterator<E> it = mediaControlChipInteractor.mediaRepository.getCurrentMedia().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((MediaDataModel) next).isActive) {
                break;
            }
        }
        MediaDataModel mediaDataModel = (MediaDataModel) next;
        if (mediaDataModel == null) {
            return null;
        }
        Icon appIcon = mediaDataModel.getAppIcon();
        String appName = mediaDataModel.getAppName();
        String title = mediaDataModel.getTitle();
        MediaButton playbackStateActions = mediaDataModel.getPlaybackStateActions();
        return new MediaControlChipModel.Compose(appIcon, appName, title, playbackStateActions != null ? playbackStateActions.getActionById(R.id.actionPlayPause) : null);
    }

    public MediaControlChipInteractor(CoroutineScope coroutineScope, MediaRepositoryImpl mediaRepositoryImpl) {
        this.backgroundScope = coroutineScope;
        this.mediaRepository = mediaRepositoryImpl;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isEnabled = MutableStateFlow;
        MediaControlChipInteractor$$ExternalSyntheticLambda0 mediaControlChipInteractor$$ExternalSyntheticLambda0 = new MediaControlChipInteractor$$ExternalSyntheticLambda0();
        mediaControlChipInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mediaControlChipModelForScene = SnapshotStateKt.snapshotFlow(mediaControlChipInteractor$$ExternalSyntheticLambda0);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.mediaControlChipModelLegacy = MutableStateFlow2;
        this._mediaControlChipModel = MutableStateFlow2;
        this.mediaControlChipModel = FlowKt.stateIn(FlowKt.combine(MutableStateFlow2, MutableStateFlow, new MediaControlChipInteractor$mediaControlChipModel$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    public final StateFlow getMediaControlChipModel() {
        return this.mediaControlChipModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.systemui.statusbar.quickactions.media.shared.model.MediaControlChipModel$Legacy] */
    public final void updateMediaControlChipModelLegacy(MediaData mediaData) {
        MutableStateFlow mutableStateFlow = this.mediaControlChipModelLegacy;
        if (mediaData != null) {
            android.graphics.drawable.Icon appIcon = mediaData.getAppIcon();
            String app = mediaData.getApp();
            CharSequence song = mediaData.getSong();
            MediaButton semanticActions = mediaData.getSemanticActions();
            legacy = new MediaControlChipModel.Legacy(appIcon, app, song, semanticActions != null ? semanticActions.getActionById(R.id.actionPlayPause) : null);
        }
        mutableStateFlow.setValue(legacy);
    }
}
