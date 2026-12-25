package com.oplus.systemui.media.controls.ui;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.widget.AbsSeekBar;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.animation.Interpolators;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.R;
import com.android.systemui.media.MediaCarouselControllerEx;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.MediaControlPanelExt;
import com.android.systemui.media.controls.ui.animation.MetadataAnimationHandler;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel;
import com.android.systemui.media.controls.ui.controller.MediaViewController;
import com.android.systemui.media.controls.ui.drawable.IlluminationDrawable;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.surfaceeffects.view.ripple.MultiRippleController;
import com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseController;
import com.android.systemui.util.animation.TransitionLayout;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.systemui.notification.extend.OplusNotificationEx;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MediaControlPanelExtImp extends MediaControlPanelExt implements OplusNotificationEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaControlPanelExtImp";
    private final ActivityStarter activityStarter;
    private final Context context;
    private Job mIconJob;
    private final MediaCarouselControllerEx mediaCarouselControllerEx;
    private final Lazy mediaOutputDialogManager;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.controls.ui.MediaControlPanelExtImp$bindNoIntentClickListener$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Context $context;
        public /* synthetic */ String $packageName;
        public /* synthetic */ MediaControlPanelExtImp this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.media.controls.ui.MediaControlPanelExtImp$bindNoIntentClickListener$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC07411 implements Runnable {
            public /* synthetic */ Context $context;
            public /* synthetic */ String $packageName;
            public /* synthetic */ MediaControlPanelExtImp this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.media.controls.ui.MediaControlPanelExtImp$bindNoIntentClickListener$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class RunnableC07421 implements Runnable {
                public /* synthetic */ Intent $intent;
                public /* synthetic */ MediaControlPanelExtImp this$0;

                @Override // java.lang.Runnable
                public final void run() {
                    Intent intent = this.$intent;
                    if (intent == null) {
                        OplusNotificationLogger.logMediaPanel(MediaControlPanelExtImp.TAG, "bindNoIntentClickListener, intent is null");
                        return;
                    }
                    OplusNotificationLogger.logMediaPanel(MediaControlPanelExtImp.TAG, "bindNoIntentClickListener, intent is " + intent);
                    this.this$0.activityStarter.postStartActivityDismissingKeyguard(this.$intent, 0);
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                Intent launchIntentForPackage = this.$context.getPackageManager().getLaunchIntentForPackage(this.$packageName);
                OplusNotificationLogger.logMediaPanel(MediaControlPanelExtImp.TAG, "bindNoIntentClickListener, intent is " + launchIntentForPackage);
                Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                MediaControlPanelExtImp mediaControlPanelExtImp = this.this$0;
                RunnableC07421 runnableC07421 = new RunnableC07421();
                runnableC07421.$intent = launchIntentForPackage;
                runnableC07421.this$0 = mediaControlPanelExtImp;
                VarHandle.storeStoreFence();
                mainHandler.post(runnableC07421);
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Handler workHandler = SystemUIThreadUtil.getWorkHandler();
            Context context = this.$context;
            String str = this.$packageName;
            MediaControlPanelExtImp mediaControlPanelExtImp = this.this$0;
            RunnableC07411 runnableC07411 = new RunnableC07411();
            runnableC07411.$context = context;
            runnableC07411.$packageName = str;
            runnableC07411.this$0 = mediaControlPanelExtImp;
            VarHandle.storeStoreFence();
            workHandler.post(runnableC07411);
        }
    }

    public MediaControlPanelExtImp(ActivityStarter activityStarter, Lazy lazy, CoroutineScope coroutineScope, Context context, MediaCarouselControllerEx mediaCarouselControllerEx) {
        this.activityStarter = activityStarter;
        this.mediaOutputDialogManager = lazy;
        this.scope = coroutineScope;
        this.context = context;
        this.mediaCarouselControllerEx = mediaCarouselControllerEx;
    }

    public static final String access$getContentDescriptionByMediaData(MediaControlPanelExtImp mediaControlPanelExtImp, Context context, MediaData mediaData) {
        mediaControlPanelExtImp.getClass();
        if (context == null || mediaData == null) {
            return "";
        }
        CharSequence song = mediaData.getSong();
        if (song == null) {
            song = "";
        }
        CharSequence artist = mediaData.getArtist();
        if (artist == null) {
            artist = "";
        }
        String app = mediaData.getApp();
        return context.getString(R.string.controls_media_playing_item_description, song, artist, app != null ? app : "");
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public boolean bindActionButtons(MediaViewHolder mediaViewHolder, MediaData mediaData, ConstraintSet constraintSet, Function2 function2) {
        Integer numValueOf = Integer.valueOf(R.id.action1);
        Integer numValueOf2 = Integer.valueOf(R.id.action0);
        if (mediaViewHolder == null || mediaData == null || constraintSet == null) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, "bindActionButtons, mediaViewHolder=" + mediaViewHolder + ", data=" + mediaData + ", expandedSet=" + constraintSet, null, 8);
            return false;
        }
        OplusMediaActions oplusMediaActionsCreateOplusMediaActions = MediaActionBinderKt.createOplusMediaActions(this.context, mediaData, OsBinderCacheUtils.getCurrentUserId() == 0, this.activityStarter, (MediaOutputDialogManager) this.mediaOutputDialogManager.get());
        MediaControlPanelExtImp$$ExternalSyntheticLambda0 mediaControlPanelExtImp$$ExternalSyntheticLambda0 = new MediaControlPanelExtImp$$ExternalSyntheticLambda0();
        mediaControlPanelExtImp$$ExternalSyntheticLambda0.f$0 = constraintSet;
        mediaControlPanelExtImp$$ExternalSyntheticLambda0.f$1 = mediaViewHolder;
        mediaControlPanelExtImp$$ExternalSyntheticLambda0.f$2 = function2;
        VarHandle.storeStoreFence();
        if (oplusMediaActionsCreateOplusMediaActions.getNotNullActions().size() > 2) {
            constraintSet.setVisibility(R.id.action2, 8);
            constraintSet.setVisibility(R.id.action3, 8);
            if (ListPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1) {
                mediaControlPanelExtImp$$ExternalSyntheticLambda0.invoke(oplusMediaActionsCreateOplusMediaActions.getAction1(), numValueOf2, 4);
                mediaControlPanelExtImp$$ExternalSyntheticLambda0.invoke(oplusMediaActionsCreateOplusMediaActions.getAction0(), numValueOf, 4);
            } else {
                mediaControlPanelExtImp$$ExternalSyntheticLambda0.invoke(oplusMediaActionsCreateOplusMediaActions.getAction0(), numValueOf2, 4);
                mediaControlPanelExtImp$$ExternalSyntheticLambda0.invoke(oplusMediaActionsCreateOplusMediaActions.getAction1(), numValueOf, 4);
            }
            mediaControlPanelExtImp$$ExternalSyntheticLambda0.invoke(oplusMediaActionsCreateOplusMediaActions.getPreOrCustom(), Integer.valueOf(R.id.actionPrev), 4);
            mediaControlPanelExtImp$$ExternalSyntheticLambda0.invoke(oplusMediaActionsCreateOplusMediaActions.getPlayPauseOrCustom(), Integer.valueOf(R.id.actionPlayPause), 4);
            mediaControlPanelExtImp$$ExternalSyntheticLambda0.invoke(oplusMediaActionsCreateOplusMediaActions.getNextOrCustom(), Integer.valueOf(R.id.actionNext), 4);
        } else {
            constraintSet.setVisibility(R.id.action0, 8);
            constraintSet.setVisibility(R.id.actionPrev, 8);
            constraintSet.setVisibility(R.id.actionPlayPause, 8);
            constraintSet.setVisibility(R.id.actionNext, 8);
            constraintSet.setVisibility(R.id.action1, 8);
            mediaControlPanelExtImp$$ExternalSyntheticLambda0.invoke(CollectionsKt___CollectionsKt.firstOrNull((List) oplusMediaActionsCreateOplusMediaActions.getNotNullActions()), Integer.valueOf(R.id.action2), 8);
            mediaControlPanelExtImp$$ExternalSyntheticLambda0.invoke(CollectionsKt___CollectionsKt.getOrNull(oplusMediaActionsCreateOplusMediaActions.getNotNullActions(), 1), Integer.valueOf(R.id.action3), 8);
        }
        constraintSet.setVisibility(R.id.media_progress_bar, 0);
        constraintSet.setAlpha(R.id.media_progress_bar, 1.0f);
        return true;
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public void bindNoIntentClickListener(Context context, MediaViewHolder mediaViewHolder, String str) {
        TransitionLayout player = mediaViewHolder.getPlayer();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        anonymousClass1.$packageName = str;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        player.setOnClickListener(anonymousClass1);
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public void initButtonColor(ImageButton imageButton, int i) {
        imageButton.setColorFilter(i);
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public boolean isBuffering(MediaController mediaController) {
        if (mediaController == null) {
            return true;
        }
        PlaybackState playbackState = mediaController.getPlaybackState();
        if (playbackState == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "MediaControlPanelExtImp-->PlaybackState is null");
            }
            return false;
        }
        boolean z = playbackState.getState() == 6;
        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "MediaControlPanelExtImp-->Currently buffering media data, please wait for buffering to complete");
        }
        return z;
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public boolean isValidTap(FalsingManager falsingManager, MediaController mediaController) {
        return true;
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public boolean proxyAttachPlayer(MediaViewHolder mediaViewHolder, SeekBarViewModel seekBarViewModel, MediaViewController mediaViewController) {
        MediaControlPanel mediaControlPanel = getMediaControlPanel();
        mediaControlPanel.mMediaViewHolder = mediaViewHolder;
        TransitionLayout player = mediaViewHolder.getPlayer();
        mediaControlPanel.mSeekBarObserver = new OplusMediaNotificationSeekBarObserver(mediaViewHolder);
        seekBarViewModel.getProgress().observeForever(mediaControlPanel.mSeekBarObserver);
        AbsSeekBar seekBar = mediaViewHolder.getSeekBar();
        COUISeekBar cOUISeekBar = seekBar instanceof COUISeekBar ? (COUISeekBar) seekBar : null;
        if (cOUISeekBar != null) {
            seekBarViewModel.attachTouchSeekBarHandlers(cOUISeekBar);
        }
        seekBarViewModel.setScrubbingChangeListener(mediaControlPanel.mScrubbingChangeListener);
        seekBarViewModel.setEnabledChangeListener(mediaControlPanel.mEnabledChangeListener);
        mediaViewController.attach(player);
        mediaControlPanel.mMediaViewHolder.getAlbumView().setLayerType(2, null);
        TextView titleText = mediaControlPanel.mMediaViewHolder.getTitleText();
        TextView artistText = mediaControlPanel.mMediaViewHolder.getArtistText();
        CachingIconView explicitIndicator = mediaControlPanel.mMediaViewHolder.getExplicitIndicator();
        AnimatorSet animatorSetLoadAnimator = mediaControlPanel.loadAnimator(R.anim.media_metadata_enter, Interpolators.EMPHASIZED_DECELERATE, titleText, artistText, explicitIndicator);
        AnimatorSet animatorSetLoadAnimator2 = mediaControlPanel.loadAnimator(R.anim.media_metadata_exit, Interpolators.EMPHASIZED_ACCELERATE, titleText, artistText, explicitIndicator);
        mediaControlPanel.mMultiRippleController = new MultiRippleController(mediaViewHolder.getMultiRippleView());
        mediaControlPanel.mColorSchemeTransition = new OplusColorSchemeTransition(mediaControlPanel.mContext, mediaControlPanel.mMediaViewHolder, mediaControlPanel.mMultiRippleController, new TurbulenceNoiseController(mediaViewHolder.getTurbulenceNoiseView()));
        animatorSetLoadAnimator2.getClass();
        animatorSetLoadAnimator.getClass();
        mediaControlPanel.mMetadataAnimationHandler = new MetadataAnimationHandler(animatorSetLoadAnimator2, animatorSetLoadAnimator);
        if (player.getBackground() instanceof IlluminationDrawable) {
        }
        return true;
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public boolean proxyBindArtworkAndColors(MediaData mediaData, String str, boolean z) {
        MediaControlPanel mediaControlPanel = getMediaControlPanel();
        int iHashCode = mediaData.hashCode();
        String str2 = "MediaControlPanel#bindArtworkAndColors<" + str + ">";
        Trace.beginAsyncSection(str2, iHashCode);
        int i = mediaControlPanel.mArtworkNextBindRequestId;
        mediaControlPanel.mArtworkNextBindRequestId = i + 1;
        int measuredWidth = mediaControlPanel.mMediaViewHolder.getAlbumView().getMeasuredWidth();
        int measuredHeight = mediaControlPanel.mMediaViewHolder.getAlbumView().getMeasuredHeight();
        Job job = this.mIconJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.mIconJob = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), null, new MediaControlPanelExtImp$proxyBindArtworkAndColors$1$1(mediaData, mediaControlPanel, measuredWidth, measuredHeight, i, str2, iHashCode, this, null), 2);
        return true;
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public void recordClickPanelButton(String str, CharSequence charSequence) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "MediaControlPanelExtImp-->".concat("Clicked on the media panel, name is " + str + " contentDescription is " + ((Object) charSequence)));
        }
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public boolean updateScrubbingTimeVisibility(MediaViewHolder mediaViewHolder) {
        TextView scrubbingElapsedTimeView;
        TextView scrubbingTotalTimeView;
        if (mediaViewHolder != null && (scrubbingTotalTimeView = mediaViewHolder.getScrubbingTotalTimeView()) != null) {
            scrubbingTotalTimeView.setVisibility(0);
        }
        if (mediaViewHolder == null || (scrubbingElapsedTimeView = mediaViewHolder.getScrubbingElapsedTimeView()) == null) {
            return true;
        }
        scrubbingElapsedTimeView.setVisibility(0);
        return true;
    }

    @Override // com.android.systemui.media.controls.ui.MediaControlPanelExt
    public boolean updateTextWithoutAnim(TextView textView, TextView textView2, MediaData mediaData, long j) {
        if (textView == null || textView2 == null || mediaData == null) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, "updateArtistTextOnly, titleText=" + textView + ", artistText=" + textView2 + ", data=" + mediaData, null, 8);
            return false;
        }
        if (mediaData.getMediaDataEx().getLyricData().isEnabled(this.mediaCarouselControllerEx.isPanoramicAod() ? 4 : 16)) {
            textView.setText(mediaData.getMediaDataEx().getLyricData().getCurrentLyric(j));
            textView2.setText(mediaData.getMediaDataEx().getLyricData().getSongInfo());
            return true;
        }
        if (Intrinsics.areEqual(textView2.getText(), mediaData.getArtist())) {
            textView.setText(mediaData.getSong());
            return true;
        }
        if (this.mediaCarouselControllerEx.isScreenONOrPanoramicAod()) {
            return false;
        }
        textView.setText(mediaData.getSong());
        textView2.setText(mediaData.getArtist());
        return true;
    }
}
