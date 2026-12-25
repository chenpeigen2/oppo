package com.oplus.systemui.media.controls.pipeline;

import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.models.player.OplusMediaDataEx;
import com.android.systemui.media.controls.models.player.OplusMediaLyricData;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaMetadataUtils;
import kotlin.Triple;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaDataManagerExImpl$onMetaDataChanged$4$2 implements Runnable {
    public /* synthetic */ Ref$ObjectRef $heartAction;
    public /* synthetic */ String $key;
    public /* synthetic */ OplusMediaLyricData $lyric;
    public /* synthetic */ MediaMetadata $metaData;
    public /* synthetic */ Icon $newArtworkIcon;
    public /* synthetic */ Triple $songData;
    public /* synthetic */ OplusMediaDataManagerExImpl this$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        CharSequence artist;
        CharSequence song;
        MediaButton semanticActions;
        MediaData mediaData = this.this$0.getMediaDataManager().getMediaData(this.$key);
        if (mediaData == null) {
            return;
        }
        MediaButton semanticActions2 = mediaData.getSemanticActions();
        MediaAction mediaAction = (MediaAction) this.$heartAction.element;
        if (mediaAction != null && (semanticActions = mediaData.getSemanticActions()) != null) {
            semanticActions2 = semanticActions.copy(semanticActions.playOrPause, semanticActions.nextOrCustom, semanticActions.prevOrCustom, semanticActions.custom0, semanticActions.custom1, semanticActions.reserveNext, semanticActions.reservePrev, semanticActions.getMediaButtonEx().updateHeartAction(mediaAction));
        }
        MediaButton mediaButton = semanticActions2;
        Triple triple = this.$songData;
        if (triple == null || (artist = (String) triple.getFirst()) == null) {
            artist = mediaData.getArtist();
        }
        CharSequence charSequence = artist;
        Triple triple2 = this.$songData;
        if (triple2 == null || (song = (String) triple2.getSecond()) == null) {
            song = mediaData.getSong();
        }
        CharSequence charSequence2 = song;
        Icon artwork = this.$newArtworkIcon;
        if (artwork == null) {
            artwork = mediaData.getArtwork();
        }
        Icon icon = artwork;
        OplusMediaDataEx mediaDataEx = mediaData.getMediaDataEx();
        Triple triple3 = this.$songData;
        MediaData mediaDataCopy$default = MediaData.copy$default(mediaData, 0, charSequence, charSequence2, icon, null, null, mediaButton, null, null, null, null, null, null, null, 0L, 0L, null, 0, OplusMediaDataEx.copy$default(mediaDataEx, MediaMetadataUtils.copyWithoutArtworkBitmaps(this.$metaData), null, 0, triple3 != null ? ((Number) triple3.getThird()).longValue() : mediaData.getMediaDataEx().getDuration(), ((MediaActionPrioritySelectorImpl) this.this$0.getMediaActionPrioritySelector()).resolveLyricSupport(mediaData.getPackageName(), this.$metaData), ((MediaActionPrioritySelectorImpl) this.this$0.getMediaActionPrioritySelector()).getImmersiveFullBg(mediaData.getPackageName()), 891), 1073741199);
        OplusMediaLyricData oplusMediaLyricData = this.$lyric;
        if (oplusMediaLyricData != null) {
            mediaDataCopy$default.getMediaDataEx().setLyricData(oplusMediaLyricData.updateIfNeed(mediaData.getMediaDataEx().getLyricData()));
        }
        MediaDataManager mediaDataManager = this.this$0.getMediaDataManager();
        String str = this.$key;
        mediaDataManager.onMediaDataLoaded(str, str, mediaDataCopy$default, "onMetaDataChanged");
    }
}
