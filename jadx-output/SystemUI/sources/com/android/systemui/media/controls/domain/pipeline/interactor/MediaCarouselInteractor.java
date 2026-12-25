package com.android.systemui.media.controls.domain.pipeline.interactor;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import com.android.systemui.CoreStartable;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.media.controls.domain.pipeline.MediaDataCombineLatest;
import com.android.systemui.media.controls.domain.pipeline.MediaDataFilterImpl;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import com.android.systemui.media.controls.domain.pipeline.MediaSessionBasedFilter;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaFlags;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.media.remedia.data.repository.MediaPipelineRepository;
import com.android.systemui.media.remedia.data.repository.MediaRepository;
import com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.media.OplusMediaPlayerInfo;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaCarouselInteractor implements MediaDataManager, CoreStartable {
    public static final Companion Companion = new Companion();
    private final StateFlow allowMediaOnLockscreen;
    private final StateFlow hasActiveMedia;
    private final StateFlow hasAnyMedia;
    private final Flow isLockedAndHidden;
    private final Flow isOnLockscreen;
    private final MediaDataCombineLatest mediaDataCombineLatest;
    private final MediaDataFilterImpl mediaDataFilter;
    private final MediaDataProcessor mediaDataProcessor;
    private final MediaDeviceManager mediaDeviceManager;
    private final MediaPipelineRepository mediaPipelineRepository;
    private final MediaRepository mediaRepository;
    private final MediaResumeListener mediaResumeListener;
    private final MediaSessionBasedFilter mediaSessionBasedFilter;
    private final MediaTimeoutListener mediaTimeoutListener;
    private final MediaUiEventLogger mediaUiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Void getUnsupported() {
            throw new IllegalStateException("Code path not supported when SceneContainerFlag or media_controls_in_compose is enabled");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor$isLockedAndHidden$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public MediaCarouselInteractor(CoroutineScope coroutineScope, MediaDataProcessor mediaDataProcessor, MediaTimeoutListener mediaTimeoutListener, MediaResumeListener mediaResumeListener, MediaSessionBasedFilter mediaSessionBasedFilter, MediaDeviceManager mediaDeviceManager, MediaDataCombineLatest mediaDataCombineLatest, MediaDataFilterImpl mediaDataFilterImpl, MediaPipelineRepository mediaPipelineRepository, MediaRepository mediaRepository, MediaUiEventLogger mediaUiEventLogger, KeyguardTransitionInteractor keyguardTransitionInteractor, DeviceEntryInteractor deviceEntryInteractor) {
        this.mediaDataProcessor = mediaDataProcessor;
        this.mediaTimeoutListener = mediaTimeoutListener;
        this.mediaResumeListener = mediaResumeListener;
        this.mediaSessionBasedFilter = mediaSessionBasedFilter;
        this.mediaDeviceManager = mediaDeviceManager;
        this.mediaDataCombineLatest = mediaDataCombineLatest;
        this.mediaDataFilter = mediaDataFilterImpl;
        this.mediaPipelineRepository = mediaPipelineRepository;
        this.mediaRepository = mediaRepository;
        this.mediaUiEventLogger = mediaUiEventLogger;
        StateFlow currentUserEntries = mediaPipelineRepository.getCurrentUserEntries();
        MediaCarouselInteractor$special$$inlined$map$1 mediaCarouselInteractor$special$$inlined$map$1 = new MediaCarouselInteractor$special$$inlined$map$1(0);
        mediaCarouselInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = currentUserEntries;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.hasActiveMedia = FlowKt.stateIn(mediaCarouselInteractor$special$$inlined$map$1, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        StateFlow currentUserEntries2 = mediaPipelineRepository.getCurrentUserEntries();
        MediaCarouselInteractor$special$$inlined$map$1 mediaCarouselInteractor$special$$inlined$map$12 = new MediaCarouselInteractor$special$$inlined$map$1(1);
        mediaCarouselInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = currentUserEntries2;
        VarHandle.storeStoreFence();
        this.hasAnyMedia = FlowKt.stateIn(mediaCarouselInteractor$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        StateFlow allowMediaPlayerOnLockscreen = mediaPipelineRepository.getAllowMediaPlayerOnLockscreen();
        this.allowMediaOnLockscreen = allowMediaPlayerOnLockscreen;
        Flow flowCombine = FlowKt.combine(keyguardTransitionInteractor.isFinishedIn(Scenes.Gone, KeyguardState.GONE), keyguardTransitionInteractor.isInTransition(Edge.Companion.create$default(Edge.Companion, null, KeyguardState.DOZING, 1), null), deviceEntryInteractor.isDeviceEntered(), new MediaCarouselInteractor$isOnLockscreen$1(4, null));
        this.isOnLockscreen = flowCombine;
        this.isLockedAndHidden = FlowKt.combine(allowMediaPlayerOnLockscreen, flowCombine, new AnonymousClass1(3, null));
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void addListener(MediaDataManager.Listener listener) {
        this.mediaDataFilter.addListener(listener);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void addResumptionControls(int i, MediaDescription mediaDescription, Runnable runnable, MediaSession.Token token, String str, PendingIntent pendingIntent, String str2) {
        this.mediaDataProcessor.addResumptionControls(i, mediaDescription, runnable, token, str, pendingIntent, str2);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ boolean checkPlayBackStateActive(PlaybackState playbackState, String str, String str2, CharSequence charSequence, CharSequence charSequence2) {
        return super.checkPlayBackStateActive(playbackState, str, str2, charSequence, charSequence2);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ MediaButton createOplusActionsFromState(String str, MediaController mediaController, MediaFlags mediaFlags, UserHandle userHandle, List list, MediaData mediaData) {
        return super.createOplusActionsFromState(str, mediaController, mediaFlags, userHandle, list, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public boolean dismissMediaData(String str, long j, boolean z) {
        return this.mediaDataProcessor.dismissMediaData(str, j, z);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        this.mediaDeviceManager.dump(printWriter);
    }

    public final StateFlow getAllowMediaOnLockscreen() {
        return this.allowMediaOnLockscreen;
    }

    public final StateFlow getHasActiveMedia() {
        return this.hasActiveMedia;
    }

    public final StateFlow getHasAnyMedia() {
        return this.hasAnyMedia;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ MediaData getMediaData(String str) {
        return super.getMediaData(str);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ MediaSession.Token getSessionToken(StatusBarNotification statusBarNotification) {
        return super.getSessionToken(statusBarNotification);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean hasActiveMedia() {
        return this.mediaPipelineRepository.hasActiveMedia();
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean hasAnyMedia() {
        return this.mediaPipelineRepository.hasAnyMedia();
    }

    public final Flow isLockedAndHidden() {
        return this.isLockedAndHidden;
    }

    public final Flow isOnLockscreen$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.isOnLockscreen;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ boolean isOplusCustomMediaNotification(boolean z, NotificationEntry notificationEntry) {
        return super.isOplusCustomMediaNotification(z, notificationEntry);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ Bitmap loadBitmapFromUri(MediaMetadata mediaMetadata) {
        return super.loadBitmapFromUri(mediaMetadata);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ void notifyMediaDataLoaded(String str, String str2, MediaData mediaData) {
        super.notifyMediaDataLoaded(str, str2, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ void onMediaDataLoaded(String str, String str2, MediaData mediaData, String str3) {
        super.onMediaDataLoaded(str, str2, mediaData, str3);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ void onMediaPlayerAdded(OplusMediaPlayerInfo oplusMediaPlayerInfo) {
        super.onMediaPlayerAdded(oplusMediaPlayerInfo);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ void onMediaPlayerAddedForce(OplusMediaPlayerInfo oplusMediaPlayerInfo, String str) {
        super.onMediaPlayerAddedForce(oplusMediaPlayerInfo, str);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ void onMediaPlayerRemove(OplusMediaPlayerInfo oplusMediaPlayerInfo) {
        super.onMediaPlayerRemove(oplusMediaPlayerInfo);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void onNotificationAdded(String str, NotificationEntry notificationEntry) {
        this.mediaDataProcessor.onNotificationAdded(str, notificationEntry.getSbn());
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void onNotificationRemoved(String str) {
        this.mediaDataProcessor.onNotificationRemoved(str);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ void onStateUpdate(String str, PlaybackState playbackState) {
        super.onStateUpdate(str, playbackState);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void onSwipeToDismiss() {
        this.mediaUiEventLogger.logSwipeDismiss();
        ((MediaRepositoryImpl) this.mediaRepository).setSwipedAway(true);
        this.mediaDataFilter.onSwipeToDismiss();
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public /* bridge */ /* synthetic */ void removeEntry(NotificationEntry notificationEntry) {
        super.removeEntry(notificationEntry);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void removeListener(MediaDataManager.Listener listener) {
        this.mediaDataFilter.removeListener(listener);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    /* renamed from: setInactive, reason: merged with bridge method [inline-methods] */
    public Void mo6089setInactive(String str, boolean z, boolean z2) {
        Companion.getUnsupported();
        throw new KotlinNothingValueException();
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void setMediaResumptionEnabled(boolean z) {
        this.mediaDataProcessor.setMediaResumptionEnabled(z);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public void setResumeAction(String str, Runnable runnable) {
        this.mediaDataProcessor.setResumeAction(str, runnable);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
