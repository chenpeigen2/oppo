package com.android.systemui.media.controls.ui.controller;

import android.content.res.Resources;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.util.animation.UniqueObjectHostViewKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaCarouselController$addOrUpdatePlayer$1$1 implements Runnable {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ String $key;
    public /* synthetic */ Runnable $onUiExecutionEnd;
    public /* synthetic */ MediaCarouselController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$addOrUpdatePlayer$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaData $data;
        public /* synthetic */ String $key;
        public /* synthetic */ MediaViewHolder $mediaViewHolder;
        public /* synthetic */ Runnable $onUiExecutionEnd;
        public /* synthetic */ MediaCarouselController this$0;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            MediaCarouselController.access$setupNewPlayer(this.this$0, this.$key, this.$data, this.$mediaViewHolder);
            this.this$0.updatePageIndicator$1();
            this.this$0.getMediaCarouselScrollHandler().onPlayersChanged();
            this.this$0.mediaControlChipInteractor.updateMediaControlChipModelLegacy(MediaPlayerData.INSTANCE.getFirstActiveMediaData());
            UniqueObjectHostViewKt.setRequiresRemeasuring(this.this$0.getMediaFrame(), true);
            this.$onUiExecutionEnd.run();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaViewHolder mediaViewHolderAccess$createMediaViewHolderInBg = MediaCarouselController.access$createMediaViewHolderInBg(this.this$0);
        mediaViewHolderAccess$createMediaViewHolderInBg.getTitleText().setGravity(this.this$0.isRtl ? 5 : 3);
        mediaViewHolderAccess$createMediaViewHolderInBg.getArtistText().setGravity(this.this$0.isRtl ? 5 : 3);
        DelayableExecutor delayableExecutor = this.this$0.uiExecutor;
        MediaCarouselController mediaCarouselController = this.this$0;
        String str = this.$key;
        MediaData mediaData = this.$data;
        Runnable runnable = this.$onUiExecutionEnd;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = mediaCarouselController;
        anonymousClass1.$key = str;
        anonymousClass1.$data = mediaData;
        anonymousClass1.$mediaViewHolder = mediaViewHolderAccess$createMediaViewHolderInBg;
        anonymousClass1.$onUiExecutionEnd = runnable;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }
}
