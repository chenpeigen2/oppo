package com.android.systemui.media.remedia.ui.viewmodel;

import android.content.Context;
import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.MediaLoggerImpl;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractor;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.model.MediaActionModel;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private final MutableIntState cardMaxWidth$delegate;
    private final State cards$delegate;
    private final MediaCarouselVisibility carouselVisibility;
    private final Context context;
    private final State currentIndex$delegate;
    private final MediaFalsingSystem falsingSystem;
    private final MediaInteractor interactor;
    private final ReadOnlyProperty isOnLockscreen$delegate;
    private final MutableState isScrubbing$delegate;
    private Function0 isVisible;
    public int latestCurrentIndex;
    private List<? extends MediaCardViewModel> latestVersion;
    private final MediaLogger mediaLogger;
    private final MediaUiEventLogger mediaUiEventLogger;
    private final State scrollToFirst$delegate;
    private final MutableFloatState seekProgress$delegate;
    private final MutableIntState selectedCardIndex$delegate;
    private final MediaSettingsButtonViewModel settingsButtonViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        MediaViewModel create(Context context, MediaCarouselVisibility mediaCarouselVisibility);
    }

    /* renamed from: $r8$lambda$--jNI56RojUhyRcPUaKrM8D5M-0, reason: not valid java name */
    public static Unit m6117$r8$lambda$jNI56RojUhyRcPUaKrM8D5M0(MediaViewModel mediaViewModel, MediaActionModel mediaActionModel, MediaSessionModel mediaSessionModel, Function0 function0) {
        MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel;
        mediaViewModel.mediaUiEventLogger.logTapAction(((MediaActionModel.Action) mediaActionModel).getId(), mediaInteractorImpl$toMediaSessionModel$1.getUid(), mediaInteractorImpl$toMediaSessionModel$1.getPackageName(), mediaInteractorImpl$toMediaSessionModel$1.getKey());
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$NMHNmcHk4p48aTIlXoVyryJH0FU(MediaViewModel mediaViewModel, MediaActionModel.Action action, MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1, Function0 function0) {
        mediaViewModel.mediaUiEventLogger.logTapAction(action.getId(), mediaInteractorImpl$toMediaSessionModel$1.getUid(), mediaInteractorImpl$toMediaSessionModel$1.getPackageName(), mediaInteractorImpl$toMediaSessionModel$1.getKey());
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$X03VbXDj3LKvdBvE6gr_-R8kbCQ, reason: not valid java name */
    public static int m6119$r8$lambda$X03VbXDj3LKvdBvE6gr_R8kbCQ(MediaViewModel mediaViewModel) {
        if (((Boolean) mediaViewModel.isVisible.invoke()).booleanValue() || mediaViewModel.interactor.getSessions().size() == mediaViewModel.latestVersion.size()) {
            mediaViewModel.latestCurrentIndex = mediaViewModel.interactor.getCurrentCarouselIndex();
        }
        return mediaViewModel.latestCurrentIndex;
    }

    public static List $r8$lambda$dbE9UK_ymaV3hhzEoGHaA86LmQ0(MediaViewModel mediaViewModel) {
        List<MediaSessionModel> sessions = mediaViewModel.interactor.getSessions();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sessions, 10));
        int i = 0;
        int i2 = 0;
        for (Object obj : sessions) {
            int i3 = i2 + 1;
            MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel = null;
            MediaViewModel$$ExternalSyntheticLambda8 mediaViewModel$$ExternalSyntheticLambda8 = null;
            mediaPlayPauseActionViewModel = null;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MediaSessionModel mediaSessionModel = (MediaSessionModel) obj;
            boolean z = i2 == mediaViewModel.getSelectedCardIndex();
            boolean z2 = ((Boolean) mediaViewModel.isScrubbing$delegate.getValue()).booleanValue() && z;
            MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = new MediaViewModel$cards$2$1$1();
            mediaViewModel$cards$2$1$1.$session = mediaSessionModel;
            mediaViewModel$cards$2$1$1.this$0 = mediaViewModel;
            mediaViewModel$cards$2$1$1.$isCurrentSessionAndScrubbing = z2;
            mediaViewModel$cards$2$1$1.$sessionIndex = i2;
            mediaViewModel$cards$2$1$1.$isCurrentSession = z;
            MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel;
            mediaViewModel$cards$2$1$1.key = mediaInteractorImpl$toMediaSessionModel$1.getKey();
            mediaViewModel$cards$2$1$1.icon = mediaInteractorImpl$toMediaSessionModel$1.getAppIcon();
            mediaViewModel$cards$2$1$1.title = mediaInteractorImpl$toMediaSessionModel$1.getTitle();
            mediaViewModel$cards$2$1$1.subtitle = mediaInteractorImpl$toMediaSessionModel$1.getSubtitle();
            mediaViewModel$cards$2$1$1.isExplicit = mediaInteractorImpl$toMediaSessionModel$1.$dataModel.isExplicit;
            mediaViewModel$cards$2$1$1.actionButtonLayout = mediaInteractorImpl$toMediaSessionModel$1.getActionButtonLayout();
            MediaActionModel playPauseAction = mediaInteractorImpl$toMediaSessionModel$1.getPlayPauseAction();
            if (playPauseAction instanceof MediaActionModel.Action) {
                MediaSessionState state = mediaInteractorImpl$toMediaSessionModel$1.getState();
                MediaActionModel.Action action = (MediaActionModel.Action) playPauseAction;
                Icon icon = action.getIcon();
                Function0 onClick = action.getOnClick();
                if (onClick != null) {
                    mediaViewModel$$ExternalSyntheticLambda8 = new MediaViewModel$$ExternalSyntheticLambda8(i);
                    mediaViewModel$$ExternalSyntheticLambda8.f$0 = mediaViewModel;
                    mediaViewModel$$ExternalSyntheticLambda8.f$1 = action;
                    mediaViewModel$$ExternalSyntheticLambda8.f$2 = mediaInteractorImpl$toMediaSessionModel$1;
                    mediaViewModel$$ExternalSyntheticLambda8.f$3 = onClick;
                    VarHandle.storeStoreFence();
                }
                mediaPlayPauseActionViewModel = new MediaPlayPauseActionViewModel(state, icon, mediaViewModel$$ExternalSyntheticLambda8);
            } else if (!(playPauseAction instanceof MediaActionModel.None) && !(playPauseAction instanceof MediaActionModel.ReserveSpace)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            mediaViewModel$cards$2$1$1.playPauseAction = mediaPlayPauseActionViewModel;
            MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0();
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0.f$0 = mediaViewModel;
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0.f$1 = z;
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0.f$2 = mediaInteractorImpl$toMediaSessionModel$1;
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0.f$3 = i2;
            VarHandle.storeStoreFence();
            mediaViewModel$cards$2$1$1.onClick = mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0;
            mediaViewModel$cards$2$1$1.contentDescription = mediaViewModel.context.getString(R.string.controls_media_playing_item_description, mediaInteractorImpl$toMediaSessionModel$1.getTitle(), mediaInteractorImpl$toMediaSessionModel$1.getSubtitle(), mediaInteractorImpl$toMediaSessionModel$1.getAppName());
            MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1(i);
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1.f$0 = mediaViewModel;
            mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1.f$1 = mediaInteractorImpl$toMediaSessionModel$1;
            VarHandle.storeStoreFence();
            mediaViewModel$cards$2$1$1.onLongClick = mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda1;
            VarHandle.storeStoreFence();
            arrayList.add(mediaViewModel$cards$2$1$1);
            i2 = i3;
        }
        if (((Boolean) mediaViewModel.isVisible.invoke()).booleanValue()) {
            if (mediaViewModel.latestVersion.size() != arrayList.size()) {
                ((MediaLoggerImpl) mediaViewModel.mediaLogger).logMediaCarouselSize(arrayList.size());
            }
            mediaViewModel.latestVersion = arrayList;
        }
        return mediaViewModel.latestVersion;
    }

    public static Unit $r8$lambda$nAjAx1YKHn85ijIhuJ_Okypz20c(MediaViewModel mediaViewModel, MediaActionModel.Action action, MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1, Function0 function0) {
        MediaFalsingSystem mediaFalsingSystem = mediaViewModel.falsingSystem;
        MediaViewModel$$ExternalSyntheticLambda8 mediaViewModel$$ExternalSyntheticLambda8 = new MediaViewModel$$ExternalSyntheticLambda8(1);
        mediaViewModel$$ExternalSyntheticLambda8.f$0 = mediaViewModel;
        mediaViewModel$$ExternalSyntheticLambda8.f$1 = action;
        mediaViewModel$$ExternalSyntheticLambda8.f$2 = mediaInteractorImpl$toMediaSessionModel$1;
        mediaViewModel$$ExternalSyntheticLambda8.f$3 = function0;
        VarHandle.storeStoreFence();
        mediaFalsingSystem.runIfNotFalseTap(2, mediaViewModel$$ExternalSyntheticLambda8);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$w5OfL3R2JJuXP_vcoDF7D18FUtQ(MediaViewModel mediaViewModel, MediaActionModel mediaActionModel, MediaSessionModel mediaSessionModel, Function0 function0) {
        MediaFalsingSystem mediaFalsingSystem = mediaViewModel.falsingSystem;
        MediaViewModel$$ExternalSyntheticLambda6 mediaViewModel$$ExternalSyntheticLambda6 = new MediaViewModel$$ExternalSyntheticLambda6(1);
        mediaViewModel$$ExternalSyntheticLambda6.f$0 = mediaViewModel;
        mediaViewModel$$ExternalSyntheticLambda6.f$1 = mediaActionModel;
        mediaViewModel$$ExternalSyntheticLambda6.f$2 = mediaSessionModel;
        mediaViewModel$$ExternalSyntheticLambda6.f$3 = function0;
        VarHandle.storeStoreFence();
        mediaFalsingSystem.runIfNotFalseTap(2, mediaViewModel$$ExternalSyntheticLambda6);
        return Unit.INSTANCE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MediaViewModel.class, "isOnLockscreen", "isOnLockscreen()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaViewModel(MediaInteractor mediaInteractor, MediaFalsingSystem mediaFalsingSystem, MediaLogger mediaLogger, MediaUiEventLogger mediaUiEventLogger, Context context, MediaCarouselVisibility mediaCarouselVisibility) {
        int i = 3;
        super(i, null, false);
        this.interactor = mediaInteractor;
        this.falsingSystem = mediaFalsingSystem;
        this.mediaLogger = mediaLogger;
        this.mediaUiEventLogger = mediaUiEventLogger;
        this.context = context;
        this.carouselVisibility = mediaCarouselVisibility;
        this.isScrubbing$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        this.seekProgress$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.selectedCardIndex$delegate = SnapshotIntStateKt.mutableIntStateOf(mediaInteractor.getCurrentCarouselIndex());
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda0 = new MediaViewModel$$ExternalSyntheticLambda0(1);
        mediaViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.currentIndex$delegate = SnapshotStateKt.derivedStateOf(mediaViewModel$$ExternalSyntheticLambda0);
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda02 = new MediaViewModel$$ExternalSyntheticLambda0(2);
        mediaViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.scrollToFirst$delegate = SnapshotStateKt.derivedStateOf(mediaViewModel$$ExternalSyntheticLambda02);
        this.cardMaxWidth$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.latestVersion = CollectionsKt__CollectionsKt.emptyList();
        this.isVisible = new MediaViewModel$$ExternalSyntheticLambda3();
        this.isOnLockscreen$delegate = hydratedStateOf(mediaInteractor.isOnLockscreen(), (Flow) Boolean.TRUE).provideDelegate(this, $$delegatedProperties[0]);
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda03 = new MediaViewModel$$ExternalSyntheticLambda0(i);
        mediaViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.cards$delegate = SnapshotStateKt.derivedStateOf(mediaViewModel$$ExternalSyntheticLambda03);
        Icon.Resource resource = new Icon.Resource(R.drawable.ic_media_settings, new ContentDescription.Resource(R.string.controls_media_settings_button));
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda04 = new MediaViewModel$$ExternalSyntheticLambda0(4);
        mediaViewModel$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.settingsButtonViewModel = new MediaSettingsButtonViewModel(resource, mediaViewModel$$ExternalSyntheticLambda04);
    }

    public static final String access$formatTimeContentDescription(MediaViewModel mediaViewModel, long j) {
        Duration.Companion companion = Duration.Companion;
        long jM11104toLongimpl = Duration.m11104toLongimpl(DurationKt.toDuration(j, DurationUnit.MILLISECONDS), DurationUnit.SECONDS);
        long j2 = jM11104toLongimpl >= 3600 ? jM11104toLongimpl / 3600 : 0L;
        long j3 = jM11104toLongimpl - (3600 * j2);
        long j4 = j3 >= 60 ? j3 / 60 : 0L;
        long j5 = j3 - (60 * j4);
        ArrayList arrayList = new ArrayList();
        if (j2 > 0) {
            arrayList.add(new Measure(Long.valueOf(j2), MeasureUnit.HOUR));
        }
        if (j4 > 0) {
            arrayList.add(new Measure(Long.valueOf(j4), MeasureUnit.MINUTE));
        }
        arrayList.add(new Measure(Long.valueOf(j5), MeasureUnit.SECOND));
        MeasureFormat measureFormat = MeasureFormat.getInstance(Locale.getDefault(), MeasureFormat.FormatWidth.WIDE);
        Measure[] measureArr = (Measure[]) arrayList.toArray(new Measure[0]);
        return measureFormat.formatMeasures((Measure[]) Arrays.copyOf(measureArr, measureArr.length));
    }

    public static final MediaSecondaryActionViewModel access$toSecondaryActionViewModel(MediaViewModel mediaViewModel, MediaActionModel mediaActionModel, MediaSessionModel mediaSessionModel) {
        MediaViewModel$$ExternalSyntheticLambda6 mediaViewModel$$ExternalSyntheticLambda6 = null;
        if (!(mediaActionModel instanceof MediaActionModel.Action)) {
            if (mediaActionModel instanceof MediaActionModel.ReserveSpace) {
                return MediaSecondaryActionViewModel.ReserveSpace.INSTANCE;
            }
            if (mediaActionModel instanceof MediaActionModel.None) {
                return MediaSecondaryActionViewModel.None.INSTANCE;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        MediaActionModel.Action action = (MediaActionModel.Action) mediaActionModel;
        Icon icon = action.getIcon();
        Function0 onClick = action.getOnClick();
        if (onClick != null) {
            mediaViewModel$$ExternalSyntheticLambda6 = new MediaViewModel$$ExternalSyntheticLambda6(0);
            mediaViewModel$$ExternalSyntheticLambda6.f$0 = mediaViewModel;
            mediaViewModel$$ExternalSyntheticLambda6.f$1 = mediaActionModel;
            mediaViewModel$$ExternalSyntheticLambda6.f$2 = mediaSessionModel;
            mediaViewModel$$ExternalSyntheticLambda6.f$3 = onClick;
            VarHandle.storeStoreFence();
        }
        return new MediaSecondaryActionViewModel.Action(icon, mediaViewModel$$ExternalSyntheticLambda6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getSeekProgress() {
        return this.seekProgress$delegate.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSelectedCardIndex() {
        return ((SnapshotMutableIntStateImpl) this.selectedCardIndex$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScrubbing(boolean z) {
        this.isScrubbing$delegate.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSeekProgress(float f) {
        ((SnapshotMutableFloatStateImpl) this.seekProgress$delegate).setFloatValue(f);
    }

    private final void setSelectedCardIndex(int i) {
        ((SnapshotMutableIntStateImpl) this.selectedCardIndex$delegate).setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit settingsButtonViewModel$lambda$7(MediaViewModel mediaViewModel) {
        MediaFalsingSystem mediaFalsingSystem = mediaViewModel.falsingSystem;
        MediaViewModel$$ExternalSyntheticLambda0 mediaViewModel$$ExternalSyntheticLambda0 = new MediaViewModel$$ExternalSyntheticLambda0(0);
        mediaViewModel$$ExternalSyntheticLambda0.f$0 = mediaViewModel;
        VarHandle.storeStoreFence();
        mediaFalsingSystem.runIfNotFalseTap(1, mediaViewModel$$ExternalSyntheticLambda0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit settingsButtonViewModel$lambda$7$lambda$6(MediaViewModel mediaViewModel) {
        mediaViewModel.mediaUiEventLogger.logCarouselSettings();
        ((MediaInteractorImpl) mediaViewModel.interactor).openMediaSettings();
        return Unit.INSTANCE;
    }

    public final int getCardMaxWidth() {
        return ((SnapshotMutableIntStateImpl) this.cardMaxWidth$delegate).getIntValue();
    }

    public final List<MediaCardViewModel> getCards() {
        return (List) this.cards$delegate.getValue();
    }

    public final int getCurrentIndex() {
        return ((Number) this.currentIndex$delegate.getValue()).intValue();
    }

    public final MediaLogger getMediaLogger() {
        return this.mediaLogger;
    }

    public final MediaUiEventLogger getMediaUiEventLogger() {
        return this.mediaUiEventLogger;
    }

    public final boolean getScrollToFirst() {
        return ((Boolean) this.scrollToFirst$delegate.getValue()).booleanValue();
    }

    public final MediaSettingsButtonViewModel getSettingsButtonViewModel() {
        return this.settingsButtonViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isCarouselVisible() {
        /*
            r4 = this;
            com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility r0 = r4.carouselVisibility
            int r0 = r0.ordinal()
            kotlin.reflect.KProperty[] r1 = com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.$$delegatedProperties
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L34
            if (r0 != r3) goto L2f
            com.android.systemui.media.remedia.domain.interactor.MediaInteractor r0 = r4.interactor
            boolean r0 = r0.getHasActiveMedia()
            if (r0 == 0) goto L55
            kotlin.properties.ReadOnlyProperty r0 = r4.isOnLockscreen$delegate
            r1 = r1[r2]
            java.lang.Object r0 = r0.getValue(r4, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L54
            com.android.systemui.media.remedia.domain.interactor.MediaInteractor r4 = r4.interactor
            boolean r4 = r4.getAllowMediaOnLockscreen()
            if (r4 == 0) goto L55
            goto L54
        L2f:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            r4 = 0
            return r4
        L34:
            com.android.systemui.media.remedia.domain.interactor.MediaInteractor r0 = r4.interactor
            boolean r0 = r0.getHasAnyMedia()
            if (r0 == 0) goto L55
            kotlin.properties.ReadOnlyProperty r0 = r4.isOnLockscreen$delegate
            r1 = r1[r2]
            java.lang.Object r0 = r0.getValue(r4, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L54
            com.android.systemui.media.remedia.domain.interactor.MediaInteractor r4 = r4.interactor
            boolean r4 = r4.getAllowMediaOnLockscreen()
            if (r4 == 0) goto L55
        L54:
            return r3
        L55:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.isCarouselVisible():boolean");
    }

    public final void onCardSelected(int i) {
        if (i == getSelectedCardIndex()) {
            return;
        }
        if (((Boolean) this.isVisible.invoke()).booleanValue() && (i < 0 || i >= getCards().size())) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid card index "));
            return;
        }
        setSelectedCardIndex(i);
        if (getSelectedCardIndex() != getCurrentIndex()) {
            this.mediaUiEventLogger.logMediaCarouselPage(getSelectedCardIndex());
        }
        ((MediaInteractorImpl) this.interactor).storeCurrentCarouselIndex(getSelectedCardIndex());
        this.interactor.setIsGutsVisible(false);
    }

    public final void onCardVisible(int i, boolean z) {
        MediaSessionModel mediaSessionModel = (MediaSessionModel) CollectionsKt___CollectionsKt.getOrNull(this.interactor.getSessions(), i);
        if (mediaSessionModel != null) {
            ((MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel).getOnSessionVisible().invoke(Boolean.valueOf(z));
        }
    }

    public final void onScrollToFirstCard() {
        ((MediaInteractorImpl) this.interactor).resetScrollToFirst();
    }

    public final void setCardMaxWidth(int i) {
        ((SnapshotMutableIntStateImpl) this.cardMaxWidth$delegate).setIntValue(i);
    }

    public final void setVisibility(Function0 function0) {
        this.isVisible = function0;
    }
}
