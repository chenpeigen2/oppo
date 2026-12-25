package com.android.systemui.media.remedia.ui.viewmodel;

import android.text.format.DateUtils;
import com.android.internal.logging.InstanceId;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.model.MediaActionModel;
import com.android.systemui.media.remedia.domain.model.MediaOutputDeviceModel;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import com.android.systemui.media.remedia.shared.model.MediaCardActionButtonLayout;
import com.android.systemui.media.remedia.shared.model.MediaColorScheme;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaViewModel$cards$2$1$1 implements MediaCardViewModel {
    public /* synthetic */ boolean $isCurrentSession;
    public /* synthetic */ boolean $isCurrentSessionAndScrubbing;
    public /* synthetic */ MediaSessionModel $session;
    public /* synthetic */ int $sessionIndex;
    public MediaCardActionButtonLayout actionButtonLayout;
    public String contentDescription;
    public Icon icon;
    public boolean isExplicit;
    public InstanceId key;
    public MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0 onClick;
    public MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1 onLongClick;
    public MediaPlayPauseActionViewModel playPauseAction;
    public String subtitle;
    public /* synthetic */ MediaViewModel this$0;
    public String title;

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public MediaCardActionButtonLayout getActionButtonLayout() {
        return this.actionButtonLayout;
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public List<MediaSecondaryActionViewModel> getAdditionalActions() {
        MediaSessionModel mediaSessionModel = this.$session;
        List<MediaActionModel.Action> additionalActions = ((MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel).getAdditionalActions();
        MediaViewModel mediaViewModel = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(additionalActions, 10));
        Iterator<T> it = additionalActions.iterator();
        while (it.hasNext()) {
            arrayList.add(MediaViewModel.access$toSecondaryActionViewModel(mediaViewModel, (MediaActionModel.Action) it.next(), mediaSessionModel));
        }
        return arrayList;
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public Icon getBackground() {
        return ((MediaInteractorImpl$toMediaSessionModel$1) this.$session).getBackground();
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public MediaColorScheme getColorScheme() {
        return ((MediaInteractorImpl$toMediaSessionModel$1) this.$session).getColorScheme();
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public MediaDeviceChipViewModel getDeviceSuggestionChip() {
        MediaOutputDeviceModel suggestedOutputDevice = ((MediaInteractorImpl$toMediaSessionModel$1) this.$session).getSuggestedOutputDevice();
        if (suggestedOutputDevice == null) {
            return null;
        }
        MediaViewModel mediaViewModel = this.this$0;
        Icon icon = suggestedOutputDevice.getIcon();
        String string = mediaViewModel.context.getString(R.string.media_suggestion_disconnected_text, suggestedOutputDevice.getName());
        boolean z = suggestedOutputDevice.isInProgress;
        MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7(1);
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7.f$0 = mediaViewModel;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7.f$1 = suggestedOutputDevice;
        VarHandle.storeStoreFence();
        return new MediaDeviceChipViewModel(icon, string, z, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7, mediaViewModel.context.getString(R.string.controls_media_output_chip));
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public MediaCardGutsViewModel getGuts() {
        MediaGutsButtonViewModel mediaGutsButtonViewModel;
        MediaSessionModel mediaSessionModel = this.$session;
        MediaViewModel mediaViewModel = this.this$0;
        int i = 0;
        boolean z = ((MediaInteractorImpl) mediaViewModel.interactor).isGutsVisible() && this.$isCurrentSession;
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel;
        String string = mediaInteractorImpl$toMediaSessionModel$1.getCanBeHidden() ? mediaViewModel.context.getString(R.string.controls_media_close_session, mediaInteractorImpl$toMediaSessionModel$1.getAppName()) : mediaViewModel.context.getString(R.string.controls_media_active_session);
        string.getClass();
        if (mediaInteractorImpl$toMediaSessionModel$1.getCanBeHidden()) {
            String string2 = mediaViewModel.context.getString(R.string.controls_media_dismiss_button);
            MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2(i);
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2.f$0 = mediaViewModel;
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2.f$1 = mediaSessionModel;
            VarHandle.storeStoreFence();
            mediaGutsButtonViewModel = new MediaGutsButtonViewModel(string2, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2);
        } else {
            String string3 = mediaViewModel.context.getString(R.string.cancel);
            MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda0 = new MediaViewModel$$ExternalSyntheticLambda0(7);
            mediaViewModel$$ExternalSyntheticLambda0.f$0 = mediaViewModel;
            VarHandle.storeStoreFence();
            mediaGutsButtonViewModel = new MediaGutsButtonViewModel(string3, mediaViewModel$$ExternalSyntheticLambda0);
        }
        MediaGutsButtonViewModel mediaGutsButtonViewModel2 = mediaGutsButtonViewModel;
        String string4 = mediaViewModel.context.getString(R.string.cancel);
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda02 = new MediaViewModel$$ExternalSyntheticLambda0(8);
        mediaViewModel$$ExternalSyntheticLambda02.f$0 = mediaViewModel;
        VarHandle.storeStoreFence();
        MediaGutsButtonViewModel mediaGutsButtonViewModel3 = new MediaGutsButtonViewModel(string4, mediaViewModel$$ExternalSyntheticLambda02);
        if (!mediaInteractorImpl$toMediaSessionModel$1.getCanBeHidden()) {
            mediaGutsButtonViewModel3 = null;
        }
        MediaGutsButtonViewModel mediaGutsButtonViewModel4 = mediaGutsButtonViewModel3;
        Icon.Resource resource = new Icon.Resource(R.drawable.ic_settings, new ContentDescription.Resource(R.string.controls_media_settings_button));
        MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda22 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2(3);
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda22.f$0 = mediaViewModel;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda22.f$1 = mediaSessionModel;
        VarHandle.storeStoreFence();
        MediaGutsSettingsButtonViewModel mediaGutsSettingsButtonViewModel = new MediaGutsSettingsButtonViewModel(resource, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda22);
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda03 = new MediaViewModel$$ExternalSyntheticLambda0(9);
        mediaViewModel$$ExternalSyntheticLambda03.f$0 = mediaViewModel;
        VarHandle.storeStoreFence();
        return new MediaCardGutsViewModel(z, string, mediaGutsButtonViewModel2, mediaGutsButtonViewModel4, mediaGutsSettingsButtonViewModel, mediaViewModel$$ExternalSyntheticLambda03);
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public Icon getIcon() {
        return this.icon;
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public MediaNavigationViewModel getNavigation() {
        boolean z = this.$isCurrentSessionAndScrubbing;
        MediaViewModel mediaViewModel = this.this$0;
        int i = this.$sessionIndex;
        MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda10 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda10 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda10();
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda10.f$0 = mediaViewModel;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda10.f$1 = i;
        VarHandle.storeStoreFence();
        MediaSessionModel mediaSessionModel = this.$session;
        MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda11 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda11 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda11();
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda11.f$0 = mediaViewModel;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda11.f$1 = mediaSessionModel;
        VarHandle.storeStoreFence();
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel;
        if (!mediaInteractorImpl$toMediaSessionModel$1.getCanShowSeekbar()) {
            return new MediaNavigationViewModel.Hidden(MediaViewModel.access$toSecondaryActionViewModel(mediaViewModel, mediaInteractorImpl$toMediaSessionModel$1.getLeftAction(), mediaSessionModel), MediaViewModel.access$toSecondaryActionViewModel(mediaViewModel, mediaInteractorImpl$toMediaSessionModel$1.getRightAction(), mediaSessionModel));
        }
        return new MediaNavigationViewModel.Showing(!z ? mediaInteractorImpl$toMediaSessionModel$1.getPositionMs() / mediaInteractorImpl$toMediaSessionModel$1.getDurationMs() : mediaViewModel.getSeekProgress(), MediaViewModel.access$toSecondaryActionViewModel(mediaViewModel, mediaInteractorImpl$toMediaSessionModel$1.getLeftAction(), mediaSessionModel), MediaViewModel.access$toSecondaryActionViewModel(mediaViewModel, mediaInteractorImpl$toMediaSessionModel$1.getRightAction(), mediaSessionModel), (Intrinsics.areEqual(mediaInteractorImpl$toMediaSessionModel$1.getState(), MediaSessionState.Paused.INSTANCE) || z) ? false : true, this.$isCurrentSessionAndScrubbing, mediaInteractorImpl$toMediaSessionModel$1.getCanBeScrubbed() ? mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda10 : null, mediaInteractorImpl$toMediaSessionModel$1.getCanBeScrubbed() ? mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda11 : null, mediaViewModel.context.getString(R.string.controls_media_seekbar_description, MediaViewModel.access$formatTimeContentDescription(mediaViewModel, mediaInteractorImpl$toMediaSessionModel$1.getPositionMs()), MediaViewModel.access$formatTimeContentDescription(mediaViewModel, mediaInteractorImpl$toMediaSessionModel$1.getDurationMs())), DateUtils.formatElapsedTime(mediaInteractorImpl$toMediaSessionModel$1.getDurationMs() / 1000), z ? DateUtils.formatElapsedTime(((long) (mediaViewModel.getSeekProgress() * mediaInteractorImpl$toMediaSessionModel$1.getDurationMs())) / 1000) : DateUtils.formatElapsedTime(mediaInteractorImpl$toMediaSessionModel$1.getPositionMs() / 1000));
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public Function1 getOnClick() {
        return this.onClick;
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public Function0 getOnLongClick() {
        return this.onLongClick;
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public MediaDeviceChipViewModel getOutputSwitcherChip() {
        MediaSessionModel mediaSessionModel = this.$session;
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel;
        Icon icon = mediaInteractorImpl$toMediaSessionModel$1.getOutputDevice().getIcon();
        CharSequence name = mediaInteractorImpl$toMediaSessionModel$1.getSuggestedOutputDevice() == null ? mediaInteractorImpl$toMediaSessionModel$1.getOutputDevice().getName() : null;
        MediaViewModel mediaViewModel = this.this$0;
        MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7(0);
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7.f$0 = mediaViewModel;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7.f$1 = mediaSessionModel;
        VarHandle.storeStoreFence();
        return new MediaDeviceChipViewModel(icon, name, false, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7, mediaViewModel.context.getString(R.string.controls_media_output_chip));
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public MediaSecondaryActionViewModel.Action getOutputSwitcherChipButton() {
        MediaSessionModel mediaSessionModel = this.$session;
        Icon icon = ((MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel).getOutputDevice().getIcon();
        MediaViewModel mediaViewModel = this.this$0;
        MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2(4);
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2.f$0 = mediaViewModel;
        mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2.f$1 = mediaSessionModel;
        VarHandle.storeStoreFence();
        return new MediaSecondaryActionViewModel.Action(icon, mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public MediaPlayPauseActionViewModel getPlayPauseAction() {
        return this.playPauseAction;
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public String getSubtitle() {
        return this.subtitle;
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public String getTitle() {
        return this.title;
    }

    @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel
    public InstanceId getKey() {
        return this.key;
    }
}
