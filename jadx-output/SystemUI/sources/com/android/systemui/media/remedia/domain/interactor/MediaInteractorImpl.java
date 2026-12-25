package com.android.systemui.media.remedia.domain.interactor;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.util.Log;
import com.android.internal.logging.InstanceId;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.data.repository.MediaRepository;
import com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl;
import com.android.systemui.media.remedia.domain.model.MediaActionModel;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaInteractorImpl implements MediaInteractor {
    private static final String TAG = "MediaInteractor";
    private final ActivityIntentHelper activityIntentHelper;
    private final ActivityStarter activityStarter;
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final Flow isOnLockscreen;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final NotificationLockscreenUserManager lockscreenUserManager;
    private final MediaDataProcessor mediaDataProcessor;
    private final MediaOutputDialogManager mediaOutputDialogManager;
    private final MediaRepository repository;
    public static final Companion Companion = new Companion();
    private static final Intent settingsIntent = new Intent("android.settings.ACTION_MEDIA_CONTROLS_SETTINGS");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaInteractorImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            MediaInteractorImpl.access$resetState(MediaInteractorImpl.this);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaInteractorImpl(Context context, CoroutineScope coroutineScope, MediaRepository mediaRepository, MediaDataProcessor mediaDataProcessor, KeyguardStateController keyguardStateController, ActivityStarter activityStarter, ActivityIntentHelper activityIntentHelper, NotificationLockscreenUserManager notificationLockscreenUserManager, MediaOutputDialogManager mediaOutputDialogManager, DeviceEntryInteractor deviceEntryInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        this.repository = mediaRepository;
        this.mediaDataProcessor = mediaDataProcessor;
        this.keyguardStateController = keyguardStateController;
        this.activityStarter = activityStarter;
        this.activityIntentHelper = activityIntentHelper;
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.mediaOutputDialogManager = mediaOutputDialogManager;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        StateFlow stateFlowIsDeviceEntered = deviceEntryInteractor.isDeviceEntered();
        MediaInteractorImpl$special$$inlined$map$1 mediaInteractorImpl$special$$inlined$map$1 = new MediaInteractorImpl$special$$inlined$map$1();
        mediaInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsDeviceEntered;
        VarHandle.storeStoreFence();
        this.isOnLockscreen = mediaInteractorImpl$special$$inlined$map$1;
        FlowKt.launchIn(FlowKt.onEach(mediaRepository.getVisualStabilityListenerFlow(), new AnonymousClass2(null)), coroutineScope);
    }

    public static final void access$resetState(MediaInteractorImpl mediaInteractorImpl) {
        Iterator<T> it = mediaInteractorImpl.repository.getKeysNeedRemoval().iterator();
        while (it.hasNext()) {
            mediaInteractorImpl.hide((InstanceId) it.next(), 0L, ((MediaRepositoryImpl) mediaInteractorImpl.repository).isUserInitiatedRemovalQueued());
        }
        ((MediaRepositoryImpl) mediaInteractorImpl.repository).getKeysNeedRemoval().clear();
        ((MediaRepositoryImpl) mediaInteractorImpl.repository).reorderMedia();
    }

    public static final void access$startOutputSwitcherClick(MediaInteractorImpl mediaInteractorImpl, MediaDataModel mediaDataModel, Expandable expandable) {
        PendingIntent intent;
        MediaDeviceData outputDevice = mediaDataModel.getOutputDevice();
        if (outputDevice == null || (intent = outputDevice.getIntent()) == null) {
            mediaInteractorImpl.mediaOutputDialogManager.createAndShowWithController(mediaDataModel.getPackageName(), true, expandable != null ? expandable.dialogTransitionController(new DialogCuj(58, MediaOutputDialogManager.INTERACTION_JANK_TAG)) : null, UserHandle.getUserHandleForUid(mediaDataModel.getAppUid()), mediaDataModel.getToken(), null, null, false);
            return;
        }
        InstanceId instanceId = mediaDataModel.getInstanceId();
        if (intent.isActivity()) {
            if (mediaInteractorImpl.launchOverLockscreen(null, intent)) {
                return;
            }
            mediaInteractorImpl.activityStarter.postStartActivityDismissingKeyguard(intent);
        } else {
            Log.w(TAG, "Device pending intent of instanceId=" + instanceId + " is not an activity.");
        }
    }

    public static MediaActionModel getMediaActionModel(MediaAction mediaAction, Integer num) {
        Drawable icon = mediaAction.getIcon();
        if (icon == null) {
            return MediaActionModel.None.INSTANCE;
        }
        int iIntValue = num != null ? num.intValue() : -1;
        CharSequence contentDescription = mediaAction.getContentDescription();
        Icon.Loaded loaded = new Icon.Loaded(icon, contentDescription != null ? new ContentDescription.Loaded(contentDescription.toString()) : null, (Integer) null, 12);
        MediaInteractorImpl$$ExternalSyntheticLambda0 mediaInteractorImpl$$ExternalSyntheticLambda0 = new MediaInteractorImpl$$ExternalSyntheticLambda0();
        mediaInteractorImpl$$ExternalSyntheticLambda0.f$0 = mediaAction;
        VarHandle.storeStoreFence();
        return new MediaActionModel.Action(iIntValue, loaded, mediaInteractorImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public boolean getAllowMediaOnLockscreen() {
        return this.repository.getAllowMediaOnLockscreen();
    }

    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    public final CoroutineScope getApplicationScope() {
        return this.applicationScope;
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public int getCurrentCarouselIndex() {
        return this.repository.getCurrentCarouselIndex();
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public boolean getHasActiveMedia() {
        List<MediaDataModel> currentMedia = this.repository.getCurrentMedia();
        if ((currentMedia instanceof Collection) && currentMedia.isEmpty()) {
            return false;
        }
        Iterator<T> it = currentMedia.iterator();
        while (it.hasNext()) {
            if (((MediaDataModel) it.next()).isActive) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public boolean getHasAnyMedia() {
        return !this.repository.getCurrentMedia().isEmpty();
    }

    public final MediaDataProcessor getMediaDataProcessor() {
        return this.mediaDataProcessor;
    }

    public final MediaRepository getRepository() {
        return this.repository;
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public List<MediaSessionModel> getSessions() {
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1;
        List<MediaDataModel> currentMedia = this.repository.getCurrentMedia();
        ArrayList arrayList = new ArrayList();
        for (MediaDataModel mediaDataModel : currentMedia) {
            if (mediaDataModel.getNeedsImmediateRemoval()) {
                hide(mediaDataModel.getInstanceId(), 0L, ((MediaRepositoryImpl) this.repository).isSwipedAway());
                mediaInteractorImpl$toMediaSessionModel$1 = null;
            } else {
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$12 = new MediaInteractorImpl$toMediaSessionModel$1();
                mediaInteractorImpl$toMediaSessionModel$12.$dataModel = mediaDataModel;
                mediaInteractorImpl$toMediaSessionModel$12.this$0 = this;
                VarHandle.storeStoreFence();
                mediaInteractorImpl$toMediaSessionModel$1 = mediaInteractorImpl$toMediaSessionModel$12;
            }
            if (mediaInteractorImpl$toMediaSessionModel$1 != null) {
                arrayList.add(mediaInteractorImpl$toMediaSessionModel$1);
            }
        }
        return arrayList;
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public boolean getShouldScrollToFirst() {
        return this.repository.getShouldScrollToFirst();
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public void hide(InstanceId instanceId, long j, boolean z) {
        this.mediaDataProcessor.dismissMediaData(instanceId, j, z);
    }

    public final boolean isGutsVisible() {
        return ((MediaRepositoryImpl) this.repository).isGutsVisible();
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public Flow isOnLockscreen() {
        return this.isOnLockscreen;
    }

    public final boolean launchOverLockscreen(Expandable expandable, PendingIntent pendingIntent) throws PendingIntent.CanceledException {
        if (!((KeyguardStateControllerImpl) this.keyguardStateController).mShowing || !this.activityIntentHelper.wouldPendingShowOverLockscreen(this.lockscreenUserManager.getCurrentUserId(), pendingIntent)) {
            return false;
        }
        try {
            if (expandable != null) {
                this.activityStarter.startPendingIntentMaybeDismissingKeyguard(pendingIntent, null, expandable.activityTransitionController(31));
                return true;
            }
            BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
            broadcastOptionsMakeBasic.setInteractive(true);
            broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
            pendingIntent.send(broadcastOptionsMakeBasic.toBundle());
            return true;
        } catch (PendingIntent.CanceledException unused) {
            Log.e(TAG, "pending intent was canceled");
            return true;
        }
    }

    public final void openMediaSettings() {
        this.activityStarter.startActivity(settingsIntent, true);
    }

    public final void resetScrollToFirst() {
        ((MediaRepositoryImpl) this.repository).setShouldScrollToFirst(false);
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public void seek(InstanceId instanceId, long j) {
        this.repository.seek(instanceId, j);
    }

    @Override // com.android.systemui.media.remedia.domain.interactor.MediaInteractor
    public void setIsGutsVisible(boolean z) {
        ((MediaRepositoryImpl) this.repository).setGutsVisible(z);
    }

    public final void startClickIntent(Expandable expandable, PendingIntent pendingIntent) {
        if (launchOverLockscreen(expandable, pendingIntent)) {
            return;
        }
        this.activityStarter.postStartActivityDismissingKeyguard(pendingIntent, expandable.activityTransitionController(31));
    }

    public final void storeCurrentCarouselIndex(int i) {
        ((MediaRepositoryImpl) this.repository).setCurrentCarouselIndex(i);
    }
}
