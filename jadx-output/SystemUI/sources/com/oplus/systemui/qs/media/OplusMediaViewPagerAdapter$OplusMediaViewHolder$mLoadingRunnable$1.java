package com.oplus.systemui.qs.media;

import android.widget.ImageButton;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaViewPagerAdapter$OplusMediaViewHolder$mLoadingRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusMediaViewPagerAdapter.OplusMediaViewHolder this$0;

    public /* synthetic */ OplusMediaViewPagerAdapter$OplusMediaViewHolder$mLoadingRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusNotificationLogger.logMediaPanel("OplusMediaViewPagerAdapter", "loading animation start");
                OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder = this.this$0;
                if (!oplusMediaViewHolder.isNewLayout) {
                    ImageButton mPlayOrPauseBtn = oplusMediaViewHolder.getMPlayOrPauseBtn();
                    if (mPlayOrPauseBtn != null) {
                        mPlayOrPauseBtn.setVisibility(4);
                    }
                    OplusDotProgressBar mDotLoading = this.this$0.getMDotLoading();
                    if (mDotLoading != null) {
                        mDotLoading.setVisibility(0);
                    }
                    OplusDotProgressBar mDotLoading2 = this.this$0.getMDotLoading();
                    if (mDotLoading2 != null) {
                        mDotLoading2.startAnimation();
                        break;
                    }
                } else {
                    ImageButton mBtnAction1 = oplusMediaViewHolder.getMBtnAction1();
                    if (mBtnAction1 != null) {
                        mBtnAction1.setVisibility(4);
                    }
                    OplusDotProgressBar mOplusDotActionAnimation = this.this$0.getMOplusDotActionAnimation();
                    if (mOplusDotActionAnimation != null) {
                        mOplusDotActionAnimation.setVisibility(0);
                    }
                    OplusDotProgressBar mOplusDotActionAnimation2 = this.this$0.getMOplusDotActionAnimation();
                    if (mOplusDotActionAnimation2 != null) {
                        mOplusDotActionAnimation2.startAnimation();
                        break;
                    }
                }
                break;
            case 1:
                SeekBarViewModel mSeekBarViewModel = this.this$0.getMSeekBarViewModel();
                if (mSeekBarViewModel != null) {
                    mSeekBarViewModel.updateController(this.this$0.getMController(), null);
                    break;
                }
                break;
            case 2:
                OplusNotificationLogger.logMediaPanel("OplusMediaViewPagerAdapter", "loading animation stop");
                OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder2 = this.this$0;
                if (!oplusMediaViewHolder2.isNewLayout) {
                    ImageButton mPlayOrPauseBtn2 = oplusMediaViewHolder2.getMPlayOrPauseBtn();
                    if (mPlayOrPauseBtn2 != null) {
                        mPlayOrPauseBtn2.setVisibility(0);
                    }
                    OplusDotProgressBar mDotLoading3 = this.this$0.getMDotLoading();
                    if (mDotLoading3 != null) {
                        mDotLoading3.stopAnimation();
                    }
                    OplusDotProgressBar mDotLoading4 = this.this$0.getMDotLoading();
                    if (mDotLoading4 != null) {
                        mDotLoading4.setVisibility(4);
                        break;
                    }
                } else {
                    ImageButton mBtnAction12 = oplusMediaViewHolder2.getMBtnAction1();
                    if (mBtnAction12 != null) {
                        mBtnAction12.setVisibility(0);
                    }
                    OplusDotProgressBar mOplusDotActionAnimation3 = this.this$0.getMOplusDotActionAnimation();
                    if (mOplusDotActionAnimation3 != null) {
                        mOplusDotActionAnimation3.stopAnimation();
                    }
                    OplusDotProgressBar mOplusDotActionAnimation4 = this.this$0.getMOplusDotActionAnimation();
                    if (mOplusDotActionAnimation4 != null) {
                        mOplusDotActionAnimation4.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder3 = this.this$0;
                int i = OplusMediaViewPagerAdapter.OplusMediaViewHolder.$r8$clinit;
                oplusMediaViewHolder3.updateSeekBarColor();
                OplusMediaViewPagerAdapter.OplusMediaViewHolder.access$applyItemBackgroundLightParams(this.this$0);
                break;
            default:
                OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder4 = this.this$0;
                int i2 = OplusMediaViewPagerAdapter.OplusMediaViewHolder.$r8$clinit;
                oplusMediaViewHolder4.setDefaultPhotoCover();
                this.this$0.setDefaultCoverIcon();
                break;
        }
    }
}
