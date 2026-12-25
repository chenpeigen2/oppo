package com.oplus.systemui.qs.media;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import com.android.settingslib.Utils;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.plugins.qs.IHostAbility;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplusos.systemui.common.model.MediaPanelData;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepQsLargeMediaPanelView extends OplusQsBaseMediaPanelView {
    public static final Companion Companion = new Companion();
    private static final SpanSize DEFAULT_SIZE = SpanCache.INSTANCE.spanSize(4, 2);
    private TextView currentTime;
    private LinearLayout llContainer;
    public OplusQsMediaPanelViewSeekBarObserver mediaPanelViewSeekBarObserver;
    private COUISeekBar seekBar;
    private SeekBarViewModel seekBarViewModel;
    private TextView totalTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.media.SepQsLargeMediaPanelView$bindMediaProgress$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaController $mediaController;
        public /* synthetic */ SepQsLargeMediaPanelView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            SeekBarViewModel seekBarViewModel = this.this$0.seekBarViewModel;
            if (seekBarViewModel != null) {
                seekBarViewModel.updateController(this.$mediaController, null);
            }
        }
    }

    public /* synthetic */ SepQsLargeMediaPanelView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    private final void setSeekTimeTextSize(int i) {
        TextView textView = this.currentTime;
        if (textView != null && textView != null) {
            textView.setTextSize(0, i);
        }
        TextView textView2 = this.totalTime;
        if (textView2 == null || textView2 == null) {
            return;
        }
        textView2.setTextSize(0, i);
    }

    private final boolean setTextLayout(int i) {
        AppCompatImageView coverImg = getCoverImg();
        boolean z = false;
        if ((coverImg != null ? Integer.valueOf(coverImg.getId()) : null) != null) {
            TextView title = getTitle();
            if (title != null) {
                ViewGroup.LayoutParams layoutParams = title.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null || layoutParams2.getMarginStart() != i) {
                    getTmpConstrainSet().connect(title.getId(), 6, R.id.oplus_media_cover_image, 7, i);
                    z = true;
                }
            }
            TextView text = getText();
            if (text != null) {
                ViewGroup.LayoutParams layoutParams3 = text.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 == null || layoutParams4.getMarginStart() != i) {
                    getTmpConstrainSet().connect(text.getId(), 6, R.id.oplus_media_cover_image, 7, i);
                    z = true;
                }
            }
            TextView defaultTip = getDefaultTip();
            if (defaultTip != null) {
                ViewGroup.LayoutParams layoutParams5 = defaultTip.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams6 = layoutParams5 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null && layoutParams6.getMarginStart() == i) {
                    return z;
                }
                getTmpConstrainSet().connect(defaultTip.getId(), 6, R.id.oplus_media_cover_image, 7, i);
                return true;
            }
        }
        return z;
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public void bindMediaProgress(MediaController mediaController) {
        PlaybackState playbackState = mediaController.getPlaybackState();
        int position = playbackState != null ? (int) playbackState.getPosition() : 0;
        MediaMetadata metadata = mediaController.getMetadata();
        int i = metadata != null ? (int) metadata.getLong("android.media.metadata.DURATION") : 0;
        String elapsedTime = DateUtils.formatElapsedTime(position / 1000);
        String elapsedTime2 = DateUtils.formatElapsedTime(i / 1000);
        COUISeekBar cOUISeekBar = this.seekBar;
        if (cOUISeekBar != null) {
            cOUISeekBar.setProgress(position);
        }
        TextView textView = this.currentTime;
        if (textView != null) {
            textView.setText(elapsedTime);
        }
        COUISeekBar cOUISeekBar2 = this.seekBar;
        if (cOUISeekBar2 != null) {
            cOUISeekBar2.setMax(i);
        }
        TextView textView2 = this.totalTime;
        if (textView2 != null) {
            textView2.setText(elapsedTime2);
        }
        SeekBarViewModel seekBarViewModel = this.seekBarViewModel;
        if (seekBarViewModel != null) {
            seekBarViewModel.setListening(true);
        }
        COUISeekBar cOUISeekBar3 = this.seekBar;
        if (cOUISeekBar3 != null) {
            cOUISeekBar3.setClickable(!this.isEditMode);
        }
        COUISeekBar cOUISeekBar4 = this.seekBar;
        if (cOUISeekBar4 != null) {
            cOUISeekBar4.setEnabled(!this.isEditMode);
        }
        COUISeekBar cOUISeekBar5 = this.seekBar;
        if (cOUISeekBar5 != null) {
            cOUISeekBar5.setFocusable(true ^ this.isEditMode);
        }
        MediaPanelData mediaPanelData = getMediaPanelData();
        if (mediaPanelData != null) {
            mediaPanelData.setCurrentTime(elapsedTime);
        }
        MediaPanelData mediaPanelData2 = getMediaPanelData();
        if (mediaPanelData2 != null) {
            mediaPanelData2.setTotalTime(elapsedTime2);
        }
        MediaPanelData mediaPanelData3 = getMediaPanelData();
        if (mediaPanelData3 != null) {
            mediaPanelData3.setPosition(Integer.valueOf(position));
        }
        MediaPanelData mediaPanelData4 = getMediaPanelData();
        if (mediaPanelData4 != null) {
            mediaPanelData4.setLen(Integer.valueOf(i));
        }
        Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$mediaController = mediaController;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public final void editModeChange(boolean z) {
        super.editModeChange(z);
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
        COUISeekBar cOUISeekBar = this.seekBar;
        if (cOUISeekBar != null) {
            cOUISeekBar.setClickable(!z);
        }
        COUISeekBar cOUISeekBar2 = this.seekBar;
        if (cOUISeekBar2 != null) {
            cOUISeekBar2.setEnabled(!z);
        }
        COUISeekBar cOUISeekBar3 = this.seekBar;
        if (cOUISeekBar3 != null) {
            cOUISeekBar3.setFocusable(!z);
        }
        SeekBarViewModel seekBarViewModel = this.seekBarViewModel;
        if (seekBarViewModel != null) {
            seekBarViewModel.setIsEnableTouch(z);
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

    public final TextView getCurrentTime() {
        return this.currentTime;
    }

    public final LinearLayout getLlContainer() {
        return this.llContainer;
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

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public IHostAbility.LayoutConstraint getQSCapsuleLayoutConstraint() {
        return ((OplusSeparateQSManager) DependencyEx.sDependency.getDependency(OplusSeparateQSManager.class)).getLayoutConstraint(getContext(), DEFAULT_SIZE, this.isEditMode);
    }

    public final COUISeekBar getSeekBar() {
        return this.seekBar;
    }

    public final TextView getTotalTime() {
        return this.totalTime;
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public void initSeekBarParams(SeekBarViewModel.Factory factory) {
        LiveData progress;
        this.mediaPanelViewSeekBarObserver = new OplusQsMediaPanelViewSeekBarObserver(((ViewGroup) this).mContext, this);
        SeekBarViewModel seekBarViewModelCreate = factory.create();
        this.seekBarViewModel = seekBarViewModelCreate;
        if (seekBarViewModelCreate != null) {
            seekBarViewModelCreate.setInterceptUpdateWhenTrack(true);
        }
        SeekBarViewModel seekBarViewModel = this.seekBarViewModel;
        if (seekBarViewModel != null && (progress = seekBarViewModel.getProgress()) != null) {
            OplusQsMediaPanelViewSeekBarObserver oplusQsMediaPanelViewSeekBarObserver = this.mediaPanelViewSeekBarObserver;
            if (oplusQsMediaPanelViewSeekBarObserver == null) {
                oplusQsMediaPanelViewSeekBarObserver = null;
            }
            progress.observeForever(oplusQsMediaPanelViewSeekBarObserver);
        }
        COUISeekBar cOUISeekBar = this.seekBar;
        if (cOUISeekBar != null) {
            cOUISeekBar.setClickable(!this.isEditMode);
            cOUISeekBar.setEnabled(!this.isEditMode);
            cOUISeekBar.setFocusable(true ^ this.isEditMode);
            SeekBarViewModel seekBarViewModel2 = this.seekBarViewModel;
            if (seekBarViewModel2 != null) {
                seekBarViewModel2.setIsEnableTouch(this.isEditMode);
            }
        }
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public final void initView() {
        COUISeekBar cOUISeekBar = (COUISeekBar) requireViewById(R.id.oplus_media_panel_container_progress);
        this.seekBar = cOUISeekBar;
        if (cOUISeekBar != null) {
            cOUISeekBar.setThumbOffset(0);
        }
        this.currentTime = (TextView) requireViewById(R.id.oplus_media_panel_container_time);
        this.totalTime = (TextView) requireViewById(R.id.oplus_media_panel_container_all_time);
        this.llContainer = (LinearLayout) requireViewById(R.id.ll_container);
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public final void removeObserver$1() {
        LiveData progress;
        SeekBarViewModel seekBarViewModel = this.seekBarViewModel;
        if (seekBarViewModel == null || (progress = seekBarViewModel.getProgress()) == null) {
            return;
        }
        OplusQsMediaPanelViewSeekBarObserver oplusQsMediaPanelViewSeekBarObserver = this.mediaPanelViewSeekBarObserver;
        if (oplusQsMediaPanelViewSeekBarObserver == null) {
            oplusQsMediaPanelViewSeekBarObserver = null;
        }
        progress.removeObserver(oplusQsMediaPanelViewSeekBarObserver);
    }

    public final void setCurrentTime(TextView textView) {
        this.currentTime = textView;
    }

    public final void setLlContainer(LinearLayout linearLayout) {
        this.llContainer = linearLayout;
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public void setMediaData(MediaPanelData mediaPanelData) {
        String string;
        Integer len;
        String string2;
        Integer position;
        super.setMediaData(mediaPanelData);
        COUISeekBar cOUISeekBar = this.seekBar;
        int iIntValue = 0;
        if (cOUISeekBar != null) {
            cOUISeekBar.setProgress((mediaPanelData == null || (position = mediaPanelData.getPosition()) == null) ? 0 : position.intValue());
        }
        TextView textView = this.currentTime;
        if (textView != null) {
            if (mediaPanelData == null || (string2 = mediaPanelData.getCurrentTime()) == null) {
                string2 = getContext().getString(R.string.qs_media_time_string_none);
            }
            textView.setText(string2);
        }
        COUISeekBar cOUISeekBar2 = this.seekBar;
        if (cOUISeekBar2 != null) {
            if (mediaPanelData != null && (len = mediaPanelData.getLen()) != null) {
                iIntValue = len.intValue();
            }
            cOUISeekBar2.setMax(iIntValue);
        }
        TextView textView2 = this.totalTime;
        if (textView2 != null) {
            if (mediaPanelData == null || (string = mediaPanelData.getTotalTime()) == null) {
                string = getContext().getString(R.string.qs_media_time_string_none);
            }
            textView2.setText(string);
        }
    }

    public final void setSeekBar(COUISeekBar cOUISeekBar) {
        this.seekBar = cOUISeekBar;
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    public void setSeekBarColor(ColorStateList colorStateList) {
        int color = QsColorUtil.isNeedDarkThemeColor(getContext(), this.isEditMode) ? getContext().getColor(R.color.qs_sep_media_view_inactive_color_default) : getContext().getColor(R.color.coui_color_primary_neutral);
        int colorAttrDefaultColor = Utils.getColorAttrDefaultColor(R.attr.couiColorLabelQuaternary, 0, getContext());
        COUISeekBar cOUISeekBar = this.seekBar;
        if (cOUISeekBar != null) {
            cOUISeekBar.setProgressColor(colorStateList);
        }
        COUISeekBar cOUISeekBar2 = this.seekBar;
        if (cOUISeekBar2 != null) {
            cOUISeekBar2.setSeekBarBackgroundColor(ColorStateList.valueOf(colorAttrDefaultColor));
        }
        TextView textView = this.totalTime;
        if (textView != null) {
            textView.setTextColor(color);
        }
        TextView textView2 = this.currentTime;
        if (textView2 != null) {
            textView2.setTextColor(color);
        }
    }

    public final void setTotalTime(TextView textView) {
        this.totalTime = textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0242 A[PHI: r3
  0x0242: PHI (r3v3 boolean) = (r3v2 boolean), (r3v8 boolean) binds: [B:87:0x01f1, B:102:0x0240] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00af  */
    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateCapsuleLayout() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.media.SepQsLargeMediaPanelView.updateCapsuleLayout():void");
    }

    @Override // com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView, com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ void updateFinishExpand(String str) {
        super.updateFinishExpand(str);
    }

    public SepQsLargeMediaPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public SepQsLargeMediaPanelView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public SepQsLargeMediaPanelView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public SepQsLargeMediaPanelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
