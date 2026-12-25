package com.oplus.systemui.qs.media;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Looper;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.media.multilight.OplusQsMediaBackgroundDrawable;
import com.oplusos.systemui.common.model.MediaPanelData;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusQsNormalMediaPanelView extends OplusQsBaseMediaPanelView {
    public static final Companion Companion = new Companion();
    private static final SpanSize DEFAULT_SIZE = SpanCache.INSTANCE.spanSize(2, 2);
    private static final String TAG = "OplusQsNormalMediaPanelView";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.media.OplusQsNormalMediaPanelView$bindMediaProgress$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaController $mediaController;
        public /* synthetic */ OplusQsNormalMediaPanelView this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.media.OplusQsNormalMediaPanelView$bindMediaProgress$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC08471 implements Runnable {
            public /* synthetic */ int $duration;
            public /* synthetic */ int $position;
            public /* synthetic */ OplusQsNormalMediaPanelView this$0;

            @Override // java.lang.Runnable
            public final void run() {
                MediaPanelData mediaPanelData = this.this$0.getMediaPanelData();
                if (mediaPanelData != null) {
                    mediaPanelData.setCurrentTime(DateUtils.formatElapsedTime(this.$position / 1000));
                }
                MediaPanelData mediaPanelData2 = this.this$0.getMediaPanelData();
                if (mediaPanelData2 != null) {
                    mediaPanelData2.setTotalTime(DateUtils.formatElapsedTime(this.$duration / 1000));
                }
                MediaPanelData mediaPanelData3 = this.this$0.getMediaPanelData();
                if (mediaPanelData3 != null) {
                    mediaPanelData3.setPosition(Integer.valueOf(this.$position));
                }
                MediaPanelData mediaPanelData4 = this.this$0.getMediaPanelData();
                if (mediaPanelData4 != null) {
                    mediaPanelData4.setLen(Integer.valueOf(this.$duration));
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlaybackState playbackState = this.$mediaController.getPlaybackState();
            int position = playbackState != null ? (int) playbackState.getPosition() : 0;
            MediaMetadata metadata = this.$mediaController.getMetadata();
            int i = metadata != null ? (int) metadata.getLong("android.media.metadata.DURATION") : 0;
            Handler handler = new Handler(Looper.getMainLooper());
            OplusQsNormalMediaPanelView oplusQsNormalMediaPanelView = this.this$0;
            RunnableC08471 runnableC08471 = new RunnableC08471();
            runnableC08471.this$0 = oplusQsNormalMediaPanelView;
            runnableC08471.$position = position;
            runnableC08471.$duration = i;
            VarHandle.storeStoreFence();
            handler.post(runnableC08471);
        }
    }

    public /* synthetic */ OplusQsNormalMediaPanelView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    private final boolean setTextLayout(int i) {
        TextView title = getTitle();
        boolean z = false;
        if (title != null) {
            ViewGroup.LayoutParams layoutParams = title.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null || layoutParams2.getMarginStart() != i) {
                getTmpConstrainSet().connect(title.getId(), 6, 0, 6, i);
                z = true;
            }
        }
        TextView text = getText();
        if (text != null) {
            ViewGroup.LayoutParams layoutParams3 = text.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 == null || layoutParams4.getMarginStart() != i) {
                getTmpConstrainSet().connect(text.getId(), 6, 0, 6, i);
                z = true;
            }
        }
        TextView defaultTip = getDefaultTip();
        if (defaultTip == null) {
            return z;
        }
        ViewGroup.LayoutParams layoutParams5 = defaultTip.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams6 = layoutParams5 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams5 : null;
        if (layoutParams6 != null && layoutParams6.getMarginStart() == i) {
            return z;
        }
        getTmpConstrainSet().connect(defaultTip.getId(), 6, 0, 6, i);
        return true;
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public void bindMediaProgress(MediaController mediaController) {
        Handler bgHandler = getBgHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$mediaController = mediaController;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        bgHandler.post(anonymousClass1);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        super.dispatchDraw(canvas);
        SharedSpotLightEffect.draw(this, canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (QsColorUtil.getSeparateNotificationAndQSState()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        SharedSpotLightEffect.onTouchEvent(this, motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public final void editModeChange(boolean z) {
        super.editModeChange(z);
        setEditMode(z);
        ImageButton mediaOutputBtn = getMediaOutputBtn();
        if (mediaOutputBtn != null) {
            mediaOutputBtn.setClickable(!z);
        }
        OplusQsPlayPauseButton playOrPauseBtn = getPlayOrPauseBtn();
        if (playOrPauseBtn != null) {
            playOrPauseBtn.setClickable(!z);
        }
        OplusLottieButton preBtn = getPreBtn();
        if (preBtn != null) {
            preBtn.setClickable(!z);
        }
        OplusLottieButton nextBtn = getNextBtn();
        if (nextBtn != null) {
            nextBtn.setClickable(!z);
        }
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView, com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ View getCarouselLayout() {
        return super.getCarouselLayout();
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView, com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ List getChildViews() {
        return super.getChildViews();
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView, com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ View getMediaPageIndicator() {
        return super.getMediaPageIndicator();
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView, com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ int getOffsetPixels() {
        return super.getOffsetPixels();
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView, com.android.systemui.common.ui.view.LaunchableConstraintLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView, com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ View getProgressiveBlurOverlay() {
        return super.getProgressiveBlurOverlay();
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0150 A[PHI: r3
  0x0150: PHI (r3v3 boolean) = (r3v2 boolean), (r3v7 boolean) binds: [B:35:0x00ff, B:50:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateCapsuleLayout() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.media.OplusQsNormalMediaPanelView.updateCapsuleLayout():void");
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView, com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ void updateFinishExpand(String str) {
        super.updateFinishExpand(str);
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public void updateSpotLightPath(Path path, Object obj) {
        CornerOutlineProvider pathProvider = getTransitionDrawable().getPathProvider();
        OplusQsMediaBackgroundDrawable transitionDrawable = getTransitionDrawable();
        CornerOutlineProvider.Companion companion = CornerOutlineProvider.Companion;
        pathProvider.updatePath(transitionDrawable, path, null, obj);
    }

    public OplusQsNormalMediaPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OplusQsNormalMediaPanelView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public OplusQsNormalMediaPanelView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public OplusQsNormalMediaPanelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
