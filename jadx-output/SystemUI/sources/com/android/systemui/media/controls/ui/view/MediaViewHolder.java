package com.android.systemui.media.controls.ui.view;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.media.controls.models.player.MediaViewHolderExt;
import com.android.systemui.surfaceeffects.view.loadingeffect.LoadingEffectView;
import com.android.systemui.surfaceeffects.view.ripple.MultiRippleView;
import com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseView;
import com.android.systemui.util.animation.TransitionLayout;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaViewHolder {
    public static final Companion Companion = new Companion();
    private static final Set<Integer> backgroundIds;
    private static final Typeface bodyMediumTF;
    private static final Set<Integer> controlsIds;
    private static final Set<Integer> detailIds;
    private static final Set<Integer> expandedBottomActionIds;
    private static final Set<Integer> genericButtonIds;
    private static final Typeface headlineSmallTF;
    private static final Typeface labelMediumTF;
    private static final Typeface titleMediumEmphasizedTF;
    private static final Typeface titleMediumTF;
    private final ImageButton action0;
    private final ImageButton action1;
    private final ImageButton action2;
    private final ImageButton action3;
    private final ImageButton action4;
    private final ImageButton actionNext;
    private final ImageButton actionPlayPause;
    private final ImageButton actionPrev;
    private Barrier actionsTopBarrier;
    private final ImageView albumView;
    private final ImageView appIcon;
    private final TextView artistText;
    public final View deviceSuggestionButton;
    public final ProgressBar deviceSuggestionConnectingIcon;
    public final ViewGroup deviceSuggestionContainer;
    public final ImageView deviceSuggestionIcon;
    public final TextView deviceSuggestionText;
    private final CachingIconView explicitIndicator;
    private final MediaViewHolderExt ext;
    public GutsViewHolder gutsViewHolder;
    private final LoadingEffectView loadingEffectView;
    private final MultiRippleView multiRippleView;
    private final ImageButton pageLeft;
    private final ImageButton pageRight;
    private final TransitionLayout player;
    private final TextView scrubbingElapsedTimeView;
    private final TextView scrubbingTotalTimeView;
    private final ViewGroup seamless;
    private final View seamlessButton;
    private final ImageView seamlessIcon;
    private final TextView seamlessText;
    private final AbsSeekBar seekBar;
    private final TextView titleText;
    private final TurbulenceNoiseView turbulenceNoiseView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MediaViewHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            View viewInflate = layoutInflater.inflate(R.layout.media_session_view_with_suggestion, viewGroup, false);
            viewInflate.setLayerType(2, null);
            viewInflate.setLayoutDirection(3);
            MediaViewHolder mediaViewHolder = new MediaViewHolder(viewInflate);
            mediaViewHolder.getSeekBar().setLayoutDirection(0);
            mediaViewHolder.getScrubbingElapsedTimeView().setLayoutDirection(0);
            mediaViewHolder.getScrubbingTotalTimeView().setLayoutDirection(0);
            return mediaViewHolder;
        }

        public final Set<Integer> getBackgroundIds() {
            return MediaViewHolder.backgroundIds;
        }

        public final Typeface getBodyMediumTF() {
            return MediaViewHolder.bodyMediumTF;
        }

        public final Set<Integer> getControlsIds() {
            return MediaViewHolder.controlsIds;
        }

        public final Set<Integer> getDetailIds() {
            return MediaViewHolder.detailIds;
        }

        public final Set<Integer> getExpandedBottomActionIds() {
            return MediaViewHolder.expandedBottomActionIds;
        }

        public final Set<Integer> getGenericButtonIds() {
            return MediaViewHolder.genericButtonIds;
        }

        public final Typeface getHeadlineSmallTF() {
            return MediaViewHolder.headlineSmallTF;
        }

        public final Typeface getLabelMediumTF() {
            return MediaViewHolder.labelMediumTF;
        }

        public final Typeface getTitleMediumEmphasizedTF() {
            return MediaViewHolder.titleMediumEmphasizedTF;
        }

        public final Typeface getTitleMediumTF() {
            return MediaViewHolder.titleMediumTF;
        }
    }

    static {
        Integer numValueOf = Integer.valueOf(R.id.icon);
        Integer numValueOf2 = Integer.valueOf(R.id.app_name);
        Integer numValueOf3 = Integer.valueOf(R.id.header_title);
        Integer numValueOf4 = Integer.valueOf(R.id.header_artist);
        Integer numValueOf5 = Integer.valueOf(R.id.media_explicit_indicator);
        Integer numValueOf6 = Integer.valueOf(R.id.media_seamless);
        Integer numValueOf7 = Integer.valueOf(R.id.media_progress_bar);
        Integer numValueOf8 = Integer.valueOf(R.id.actionPlayPause);
        Integer numValueOf9 = Integer.valueOf(R.id.actionNext);
        Integer numValueOf10 = Integer.valueOf(R.id.actionPrev);
        Integer numValueOf11 = Integer.valueOf(R.id.action0);
        Integer numValueOf12 = Integer.valueOf(R.id.action1);
        Integer numValueOf13 = Integer.valueOf(R.id.action2);
        Integer numValueOf14 = Integer.valueOf(R.id.action3);
        Integer numValueOf15 = Integer.valueOf(R.id.action4);
        Integer numValueOf16 = Integer.valueOf(R.id.media_scrubbing_elapsed_time);
        Integer numValueOf17 = Integer.valueOf(R.id.media_scrubbing_total_time);
        Set<Integer> setMutableSetOf = SetsKt__SetsKt.mutableSetOf(numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, numValueOf10, numValueOf11, numValueOf12, numValueOf13, numValueOf14, numValueOf15, numValueOf, numValueOf16, numValueOf17, Integer.valueOf(R.id.page_left), Integer.valueOf(R.id.page_right));
        setMutableSetOf.add(Integer.valueOf(R.id.device_suggestion_container));
        controlsIds = setMutableSetOf;
        genericButtonIds = SetsKt__SetsKt.setOf((Object[]) new Integer[]{numValueOf11, numValueOf12, numValueOf13, numValueOf14, numValueOf15});
        expandedBottomActionIds = SetsKt__SetsKt.setOf((Object[]) new Integer[]{numValueOf7, numValueOf10, numValueOf9, numValueOf11, numValueOf12, numValueOf13, numValueOf14, numValueOf15, numValueOf16, numValueOf17});
        detailIds = SetsKt__SetsKt.setOf((Object[]) new Integer[]{numValueOf3, numValueOf4, numValueOf5, numValueOf8, Integer.valueOf(R.id.page_left), Integer.valueOf(R.id.page_right)});
        backgroundIds = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(R.id.album_art), Integer.valueOf(R.id.turbulence_noise_view), Integer.valueOf(R.id.loading_effect_view), Integer.valueOf(R.id.touch_ripple_view)});
        headlineSmallTF = Typeface.create("variable-headline-small", 0);
        titleMediumEmphasizedTF = Typeface.create("variable-title-medium-emphasized", 0);
        titleMediumTF = Typeface.create("variable-title-medium", 0);
        labelMediumTF = Typeface.create("variable-label-medium", 0);
        bodyMediumTF = Typeface.create("variable-body-medium", 0);
    }

    public MediaViewHolder(View view) {
        this.player = (TransitionLayout) view;
        MediaViewHolderExt mediaViewHolderExt = (MediaViewHolderExt) DependencyEx.sDependency.createNewInstance(MediaViewHolderExt.class);
        this.ext = mediaViewHolderExt;
        this.albumView = (ImageView) view.requireViewById(R.id.album_art);
        this.multiRippleView = (MultiRippleView) view.requireViewById(R.id.touch_ripple_view);
        this.turbulenceNoiseView = (TurbulenceNoiseView) view.requireViewById(R.id.turbulence_noise_view);
        this.loadingEffectView = (LoadingEffectView) view.requireViewById(R.id.loading_effect_view);
        this.appIcon = (ImageView) view.requireViewById(R.id.icon);
        this.titleText = (TextView) view.requireViewById(R.id.header_title);
        this.artistText = (TextView) view.requireViewById(R.id.header_artist);
        this.explicitIndicator = view.requireViewById(R.id.media_explicit_indicator);
        this.seamless = (ViewGroup) view.requireViewById(R.id.media_seamless);
        this.seamlessIcon = (ImageView) view.requireViewById(R.id.media_seamless_image);
        this.seamlessText = (TextView) view.requireViewById(R.id.media_seamless_text);
        this.seamlessButton = view.requireViewById(R.id.media_seamless_button);
        this.deviceSuggestionContainer = (ViewGroup) view.findViewById(R.id.device_suggestion_container);
        this.deviceSuggestionText = (TextView) view.findViewById(R.id.device_suggestion_text);
        this.deviceSuggestionIcon = (ImageView) view.findViewById(R.id.device_suggestion_icon);
        this.deviceSuggestionConnectingIcon = (ProgressBar) view.findViewById(R.id.device_suggestion_progressbar);
        this.deviceSuggestionButton = view.findViewById(R.id.device_suggestion_button);
        this.seekBar = (AbsSeekBar) view.requireViewById(R.id.media_progress_bar);
        this.scrubbingElapsedTimeView = (TextView) view.requireViewById(R.id.media_scrubbing_elapsed_time);
        this.scrubbingTotalTimeView = (TextView) view.requireViewById(R.id.media_scrubbing_total_time);
        this.actionPlayPause = (ImageButton) view.requireViewById(R.id.actionPlayPause);
        this.actionNext = (ImageButton) view.requireViewById(R.id.actionNext);
        this.actionPrev = (ImageButton) view.requireViewById(R.id.actionPrev);
        this.action0 = (ImageButton) view.requireViewById(R.id.action0);
        this.action1 = (ImageButton) view.requireViewById(R.id.action1);
        this.action2 = (ImageButton) view.requireViewById(R.id.action2);
        this.action3 = (ImageButton) view.requireViewById(R.id.action3);
        this.action4 = (ImageButton) view.requireViewById(R.id.action4);
        setGutsViewHolder(mediaViewHolderExt.getGutsViewHolder(view));
        this.actionsTopBarrier = mediaViewHolderExt.getActionsTopBarrier(view);
        this.pageLeft = (ImageButton) view.requireViewById(R.id.page_left);
        this.pageRight = (ImageButton) view.requireViewById(R.id.page_right);
    }

    public static final MediaViewHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return Companion.create(layoutInflater, viewGroup);
    }

    public final ImageButton getAction(int i) {
        if (i == R.id.actionPlayPause) {
            return this.actionPlayPause;
        }
        if (i == R.id.actionNext) {
            return this.actionNext;
        }
        if (i == R.id.actionPrev) {
            return this.actionPrev;
        }
        if (i == R.id.action0) {
            return this.action0;
        }
        if (i == R.id.action1) {
            return this.action1;
        }
        if (i == R.id.action2) {
            return this.action2;
        }
        if (i == R.id.action3) {
            return this.action3;
        }
        if (i == R.id.action4) {
            return this.action4;
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    public final ImageButton getAction0() {
        return this.action0;
    }

    public final ImageButton getAction1() {
        return this.action1;
    }

    public final ImageButton getAction2() {
        return this.action2;
    }

    public final ImageButton getAction3() {
        return this.action3;
    }

    public final ImageButton getAction4() {
        return this.action4;
    }

    public final ImageButton getActionNext() {
        return this.actionNext;
    }

    public final ImageButton getActionPlayPause() {
        return this.actionPlayPause;
    }

    public final ImageButton getActionPrev() {
        return this.actionPrev;
    }

    public final Barrier getActionsTopBarrier() {
        return this.actionsTopBarrier;
    }

    public final ImageView getAlbumView() {
        return this.albumView;
    }

    public final ImageView getAppIcon() {
        return this.appIcon;
    }

    public final TextView getArtistText() {
        return this.artistText;
    }

    public final View getDeviceSuggestionButton() {
        return this.deviceSuggestionButton;
    }

    public final ProgressBar getDeviceSuggestionConnectingIcon() {
        return this.deviceSuggestionConnectingIcon;
    }

    public final ViewGroup getDeviceSuggestionContainer() {
        return this.deviceSuggestionContainer;
    }

    public final ImageView getDeviceSuggestionIcon() {
        return this.deviceSuggestionIcon;
    }

    public final TextView getDeviceSuggestionText() {
        return this.deviceSuggestionText;
    }

    public final CachingIconView getExplicitIndicator() {
        return this.explicitIndicator;
    }

    public final MediaViewHolderExt getExt() {
        return this.ext;
    }

    public final GutsViewHolder getGutsViewHolder() {
        GutsViewHolder gutsViewHolder = this.gutsViewHolder;
        if (gutsViewHolder != null) {
            return gutsViewHolder;
        }
        return null;
    }

    public final LoadingEffectView getLoadingEffectView() {
        return this.loadingEffectView;
    }

    public final MultiRippleView getMultiRippleView() {
        return this.multiRippleView;
    }

    public final ImageButton getPageLeft() {
        return this.pageLeft;
    }

    public final ImageButton getPageRight() {
        return this.pageRight;
    }

    public final TransitionLayout getPlayer() {
        return this.player;
    }

    public final TextView getScrubbingElapsedTimeView() {
        return this.scrubbingElapsedTimeView;
    }

    public final TextView getScrubbingTotalTimeView() {
        return this.scrubbingTotalTimeView;
    }

    public final ViewGroup getSeamless() {
        return this.seamless;
    }

    public final View getSeamlessButton() {
        return this.seamlessButton;
    }

    public final ImageView getSeamlessIcon() {
        return this.seamlessIcon;
    }

    public final TextView getSeamlessText() {
        return this.seamlessText;
    }

    public final AbsSeekBar getSeekBar() {
        return this.seekBar;
    }

    public final TextView getTitleText() {
        return this.titleText;
    }

    public final TurbulenceNoiseView getTurbulenceNoiseView() {
        return this.turbulenceNoiseView;
    }

    public final void setActionsTopBarrier(Barrier barrier) {
        this.actionsTopBarrier = barrier;
    }

    public final void setGutsViewHolder(GutsViewHolder gutsViewHolder) {
        this.gutsViewHolder = gutsViewHolder;
    }
}
