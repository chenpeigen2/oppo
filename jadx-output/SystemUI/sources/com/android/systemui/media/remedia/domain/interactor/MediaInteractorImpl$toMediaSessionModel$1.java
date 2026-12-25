package com.android.systemui.media.remedia.domain.interactor;

import android.graphics.drawable.Drawable;
import com.android.internal.logging.InstanceId;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.IconKt;
import com.android.systemui.media.controls.domain.pipeline.MediaActionsKt;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.domain.model.MediaActionModel;
import com.android.systemui.media.remedia.domain.model.MediaOutputDeviceModel;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import com.android.systemui.media.remedia.shared.model.MediaCardActionButtonLayout;
import com.android.systemui.media.remedia.shared.model.MediaColorScheme;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaInteractorImpl$toMediaSessionModel$1 implements MediaSessionModel {
    public /* synthetic */ MediaDataModel $dataModel;
    public /* synthetic */ MediaInteractorImpl this$0;

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public MediaCardActionButtonLayout getActionButtonLayout() {
        MediaCardActionButtonLayout.WithPlayPause withPlayPause;
        MediaDataModel mediaDataModel = this.$dataModel;
        return (mediaDataModel.getPlaybackStateActions() == null || (withPlayPause = MediaCardActionButtonLayout.WithPlayPause.INSTANCE) == null) ? new MediaCardActionButtonLayout.SecondaryActionsOnly(mediaDataModel.getNotificationActionsCompressed()) : withPlayPause;
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public List<MediaActionModel.Action> getAdditionalActions() {
        MediaInteractorImpl mediaInteractorImpl = this.this$0;
        MediaDataModel mediaDataModel = this.$dataModel;
        MediaButton playbackStateActions = mediaDataModel.getPlaybackStateActions();
        if (playbackStateActions != null) {
            MediaAction custom0 = playbackStateActions.getCustom0();
            MediaActionModel mediaActionModel = custom0 != null ? MediaInteractorImpl.getMediaActionModel(custom0, Integer.valueOf(R.id.action0)) : null;
            MediaActionModel.Action action = mediaActionModel instanceof MediaActionModel.Action ? (MediaActionModel.Action) mediaActionModel : null;
            MediaAction custom1 = playbackStateActions.getCustom1();
            MediaActionModel mediaActionModel2 = custom1 != null ? MediaInteractorImpl.getMediaActionModel(custom1, Integer.valueOf(R.id.action1)) : null;
            List<MediaActionModel.Action> listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new MediaActionModel.Action[]{action, mediaActionModel2 instanceof MediaActionModel.Action ? (MediaActionModel.Action) mediaActionModel2 : null});
            if (listListOfNotNull != null) {
                return listListOfNotNull;
            }
        }
        List<MediaAction> notificationActions = MediaActionsKt.getNotificationActions(mediaDataModel.getNotificationActions(), mediaInteractorImpl.activityStarter);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = notificationActions.iterator();
        while (it.hasNext()) {
            MediaActionModel mediaActionModel3 = MediaInteractorImpl.getMediaActionModel((MediaAction) it.next(), null);
            MediaActionModel.Action action2 = mediaActionModel3 instanceof MediaActionModel.Action ? (MediaActionModel.Action) mediaActionModel3 : null;
            if (action2 != null) {
                arrayList.add(action2);
            }
        }
        return arrayList;
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public Icon getAppIcon() {
        return this.$dataModel.getAppIcon();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public String getAppName() {
        return this.$dataModel.getAppName();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public Icon getBackground() {
        return this.$dataModel.getBackground();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public boolean getCanBeHidden() {
        return this.$dataModel.getCanBeDismissed();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public boolean getCanBeScrubbed() {
        return this.$dataModel.getCanBeScrubbed();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public boolean getCanShowSeekbar() {
        return this.$dataModel.getCanShowSeekbar();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public MediaColorScheme getColorScheme() {
        return this.$dataModel.getColorScheme();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public long getDurationMs() {
        return this.$dataModel.getDurationMs();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public InstanceId getKey() {
        return this.$dataModel.getInstanceId();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public MediaActionModel getLeftAction() {
        MediaActionModel mediaActionModel;
        MediaButton playbackStateActions = this.$dataModel.getPlaybackStateActions();
        if (playbackStateActions != null) {
            MediaAction prevOrCustom = playbackStateActions.getPrevOrCustom();
            if (prevOrCustom == null || (mediaActionModel = MediaInteractorImpl.getMediaActionModel(prevOrCustom, Integer.valueOf(R.id.actionPrev))) == null) {
                mediaActionModel = playbackStateActions.getReservePrev() ? MediaActionModel.ReserveSpace.INSTANCE : MediaActionModel.None.INSTANCE;
            }
            if (mediaActionModel != null) {
                return mediaActionModel;
            }
        }
        return MediaActionModel.None.INSTANCE;
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public Function1 getOnClick() {
        MediaDataModel mediaDataModel = this.$dataModel;
        MediaInteractorImpl mediaInteractorImpl = this.this$0;
        MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 = new MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0(1);
        mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0.f$1 = mediaDataModel;
        mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0.f$0 = mediaInteractorImpl;
        VarHandle.storeStoreFence();
        return mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0;
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public Function1 getOnSessionVisible() {
        MediaDataModel mediaDataModel = this.$dataModel;
        MediaInteractorImpl$$ExternalSyntheticLambda1 mediaInteractorImpl$$ExternalSyntheticLambda1 = new MediaInteractorImpl$$ExternalSyntheticLambda1(1);
        mediaInteractorImpl$$ExternalSyntheticLambda1.f$0 = mediaDataModel;
        VarHandle.storeStoreFence();
        return mediaInteractorImpl$$ExternalSyntheticLambda1;
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public MediaOutputDeviceModel getOutputDevice() {
        Drawable icon;
        MediaDataModel mediaDataModel = this.$dataModel;
        MediaDeviceData outputDevice = mediaDataModel.getOutputDevice();
        MediaInteractorImpl mediaInteractorImpl = this.this$0;
        CharSequence name = outputDevice != null ? outputDevice.getName() : null;
        Icon resource = (outputDevice == null || (icon = outputDevice.getIcon()) == null) ? new Icon.Resource(R.drawable.ic_media_home_devices, null) : new Icon.Loaded(icon, (ContentDescription) null, (Integer) null, 12);
        MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 = new MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0(0);
        mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0.f$0 = mediaInteractorImpl;
        mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0.f$1 = mediaDataModel;
        VarHandle.storeStoreFence();
        return new MediaOutputDeviceModel(name, resource, false, mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public String getPackageName() {
        return this.$dataModel.getPackageName();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public MediaActionModel getPlayPauseAction() {
        MediaAction playOrPause;
        MediaActionModel mediaActionModel;
        MediaButton playbackStateActions = this.$dataModel.getPlaybackStateActions();
        return (playbackStateActions == null || (playOrPause = playbackStateActions.getPlayOrPause()) == null || (mediaActionModel = MediaInteractorImpl.getMediaActionModel(playOrPause, Integer.valueOf(R.id.actionPlayPause))) == null) ? MediaActionModel.None.INSTANCE : mediaActionModel;
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public long getPositionMs() {
        return this.$dataModel.getPositionMs();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public MediaActionModel getRightAction() {
        MediaActionModel mediaActionModel;
        MediaButton playbackStateActions = this.$dataModel.getPlaybackStateActions();
        if (playbackStateActions != null) {
            MediaAction nextOrCustom = playbackStateActions.getNextOrCustom();
            if (nextOrCustom == null || (mediaActionModel = MediaInteractorImpl.getMediaActionModel(nextOrCustom, Integer.valueOf(R.id.actionNext))) == null) {
                mediaActionModel = playbackStateActions.getReserveNext() ? MediaActionModel.ReserveSpace.INSTANCE : MediaActionModel.None.INSTANCE;
            }
            if (mediaActionModel != null) {
                return mediaActionModel;
            }
        }
        return MediaActionModel.None.INSTANCE;
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public MediaSessionState getState() {
        return this.$dataModel.getState();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public String getSubtitle() {
        return this.$dataModel.getSubtitle();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public MediaOutputDeviceModel getSuggestedOutputDevice() {
        SuggestionData suggestionData = this.$dataModel.getSuggestionData();
        if (suggestionData != null) {
            MediaInteractorImpl.Companion companion = MediaInteractorImpl.Companion;
            if (suggestionData.getSuggestedMediaDeviceData() != null) {
                String name = suggestionData.getSuggestedMediaDeviceData().getName();
                Icon.Loaded loadedAsIcon$default = IconKt.asIcon$default(suggestionData.getSuggestedMediaDeviceData().getIcon(), null, null, null, 7);
                int i = 0;
                boolean z = suggestionData.getSuggestedMediaDeviceData().getConnectionState() == 1;
                MediaInteractorImpl$$ExternalSyntheticLambda1 mediaInteractorImpl$$ExternalSyntheticLambda1 = new MediaInteractorImpl$$ExternalSyntheticLambda1(i);
                mediaInteractorImpl$$ExternalSyntheticLambda1.f$0 = suggestionData;
                VarHandle.storeStoreFence();
                return new MediaOutputDeviceModel(name, loadedAsIcon$default, z, mediaInteractorImpl$$ExternalSyntheticLambda1);
            }
        }
        return null;
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public String getTitle() {
        return this.$dataModel.getTitle();
    }

    @Override // com.android.systemui.media.remedia.domain.model.MediaSessionModel
    public int getUid() {
        return this.$dataModel.getAppUid();
    }
}
