package com.oplus.systemui.qs.media;

import android.graphics.Bitmap;
import android.os.Handler;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.systemui.media.seedling.utils.BitmapUtils;
import com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView;
import com.oplus.systemui.qs.utils.OplusQsMediaCacheUtil;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQsBaseMediaPanelView$handleDefaultClickListener$2$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaData $selectMediaData;
    public /* synthetic */ OplusQsBaseMediaPanelView this$0;

    public /* synthetic */ OplusQsBaseMediaPanelView$handleDefaultClickListener$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView = this.this$0;
                MediaData mediaData = this.$selectMediaData;
                OplusQsBaseMediaPanelView.Companion companion = OplusQsBaseMediaPanelView.Companion;
                OplusQsMediaUtil.handleResumeApp(mediaData, oplusQsBaseMediaPanelView.getContext());
                break;
            default:
                Bitmap bitmapSafely = BitmapUtils.toBitmapSafely(this.$selectMediaData.getArtwork(), ((ViewGroup) this.this$0).mContext);
                OplusQsMediaCacheUtil oplusQsMediaCacheUtil = OplusQsMediaCacheUtil.INSTANCE;
                boolean zIsSameArtWork = oplusQsMediaCacheUtil.isSameArtWork(bitmapSafely);
                OplusNotificationLogger.logMediaPanel("OplusQsBaseMediaPanelView", "updateMultiLightForCurrentTrack, isSameArtWork=" + zIsSameArtWork);
                if (!zIsSameArtWork || this.this$0.primaryColor80 == 0) {
                    MediaData mediaData2 = this.$selectMediaData;
                    String str = ((Object) mediaData2.getSong()) + "|" + ((Object) mediaData2.getArtist());
                    boolean zEquals = str.equals(this.this$0.lastMultiLightTrackKey);
                    boolean z = this.this$0.lastMultiLightTrackKey == null;
                    this.this$0.lastMultiLightTrackKey = str;
                    oplusQsMediaCacheUtil.updateCache(bitmapSafely);
                    Bitmap bitmapOverlayColorAtBottom = BitmapUtils.overlayColorAtBottom(bitmapSafely, ((ViewGroup) this.this$0).mContext.getColor(R.color.oplus_qs_media_overlap_color));
                    List<Integer> primaryColor = QsUtil.getPrimaryColor(((ViewGroup) this.this$0).mContext, bitmapOverlayColorAtBottom, OplusQsBaseMediaPanelView.TINE_LIST);
                    if (primaryColor.size() == OplusQsBaseMediaPanelView.TINE_LIST.size()) {
                        this.this$0.primaryColor80 = primaryColor.get(0).intValue();
                    }
                    if (bitmapOverlayColorAtBottom != null) {
                        bitmapOverlayColorAtBottom.recycle();
                    }
                    Handler handler = this.this$0.handler;
                    OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView2 = this.this$0;
                    OplusQsBaseMediaPanelView$updateMultiLightForCurrentTrack$1$1 oplusQsBaseMediaPanelView$updateMultiLightForCurrentTrack$1$1 = new OplusQsBaseMediaPanelView$updateMultiLightForCurrentTrack$1$1();
                    oplusQsBaseMediaPanelView$updateMultiLightForCurrentTrack$1$1.this$0 = oplusQsBaseMediaPanelView2;
                    oplusQsBaseMediaPanelView$updateMultiLightForCurrentTrack$1$1.$isSameSong = zEquals;
                    oplusQsBaseMediaPanelView$updateMultiLightForCurrentTrack$1$1.$isFirstSong = z;
                    VarHandle.storeStoreFence();
                    handler.post(oplusQsBaseMediaPanelView$updateMultiLightForCurrentTrack$1$1);
                    break;
                }
                break;
        }
    }
}
