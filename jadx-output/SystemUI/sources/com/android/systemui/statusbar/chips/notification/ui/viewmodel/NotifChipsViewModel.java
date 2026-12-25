package com.android.systemui.statusbar.chips.notification.ui.viewmodel;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.logging.InstanceId;
import com.android.systemui.R;
import com.android.systemui.animation.ComposableControllerFactory;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.chips.ui.model.Chronometer;
import com.android.systemui.statusbar.chips.ui.model.ColorsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.domain.model.TopPinnedState;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotifChipsViewModel {
    public static final Companion Companion = new Companion();
    private final ActivityStarter activityStarter;
    private final CoroutineScope applicationScope;
    private final Flow chips;
    private final Flow chipsWithReturnAnimations;
    private final Flow chipsWithoutReturnAnimations;
    private final Context context;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final StatusBarNotificationChipsInteractor notifChipsInteractor;
    private final Flow notificationChipsWithPrunedContent;
    private final SystemClock systemClock;
    private Map<String, ? extends ChipTransitionHelper.Companion.TransitionAwareChipModel> latestChips = MapsKt__MapsKt.emptyMap();
    private Map<String, ? extends ChipTransitionHelper.Companion.TransitionState> latestTransitionStates = MapsKt__MapsKt.emptyMap();
    private final MutableStateFlow transitionStates = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());
    private final Map<String, ComposableControllerFactory> transitionControllerFactories = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PrunedNotificationChipModel {
        private final String appName;
        private final Chronometer chronometer;
        private final OngoingActivityChipModel.Content.Timer.Format chronometerFormat;
        private final ComponentName componentName;
        private final InstanceId instanceId;
        public final boolean isAppVisible;
        public final boolean isScreenShareNotification;
        private final String key;
        private final String packageName;
        private final Integer semanticStyle;
        private final StatusBarIconView statusBarChipIconView;
        private final List<String> textVariants;
        private final PromotedNotificationContentModel.When time;

        public PrunedNotificationChipModel(String str, String str2, String str3, ComponentName componentName, StatusBarIconView statusBarIconView, List<String> list, Chronometer chronometer, OngoingActivityChipModel.Content.Timer.Format format, Integer num, PromotedNotificationContentModel.When when, boolean z, InstanceId instanceId, boolean z2) {
            this.key = str;
            this.packageName = str2;
            this.appName = str3;
            this.componentName = componentName;
            this.statusBarChipIconView = statusBarIconView;
            this.textVariants = list;
            this.chronometer = chronometer;
            this.chronometerFormat = format;
            this.semanticStyle = num;
            this.time = when;
            this.isAppVisible = z;
            this.instanceId = instanceId;
            this.isScreenShareNotification = z2;
        }

        public final String component1() {
            return this.key;
        }

        public final PromotedNotificationContentModel.When component10() {
            return this.time;
        }

        public final InstanceId component12() {
            return this.instanceId;
        }

        public final String component2() {
            return this.packageName;
        }

        public final String component3() {
            return this.appName;
        }

        public final ComponentName component4() {
            return this.componentName;
        }

        public final StatusBarIconView component5() {
            return this.statusBarChipIconView;
        }

        public final List<String> component6() {
            return this.textVariants;
        }

        public final Chronometer component7() {
            return this.chronometer;
        }

        public final OngoingActivityChipModel.Content.Timer.Format component8() {
            return this.chronometerFormat;
        }

        public final Integer component9() {
            return this.semanticStyle;
        }

        public final PrunedNotificationChipModel copy(String str, String str2, String str3, ComponentName componentName, StatusBarIconView statusBarIconView, List<String> list, Chronometer chronometer, OngoingActivityChipModel.Content.Timer.Format format, Integer num, PromotedNotificationContentModel.When when, boolean z, InstanceId instanceId, boolean z2) {
            return new PrunedNotificationChipModel(str, str2, str3, componentName, statusBarIconView, list, chronometer, format, num, when, z, instanceId, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrunedNotificationChipModel)) {
                return false;
            }
            PrunedNotificationChipModel prunedNotificationChipModel = (PrunedNotificationChipModel) obj;
            return Intrinsics.areEqual(this.key, prunedNotificationChipModel.key) && Intrinsics.areEqual(this.packageName, prunedNotificationChipModel.packageName) && Intrinsics.areEqual(this.appName, prunedNotificationChipModel.appName) && Intrinsics.areEqual(this.componentName, prunedNotificationChipModel.componentName) && Intrinsics.areEqual(this.statusBarChipIconView, prunedNotificationChipModel.statusBarChipIconView) && Intrinsics.areEqual(this.textVariants, prunedNotificationChipModel.textVariants) && Intrinsics.areEqual(this.chronometer, prunedNotificationChipModel.chronometer) && this.chronometerFormat == prunedNotificationChipModel.chronometerFormat && Intrinsics.areEqual(this.semanticStyle, prunedNotificationChipModel.semanticStyle) && Intrinsics.areEqual(this.time, prunedNotificationChipModel.time) && this.isAppVisible == prunedNotificationChipModel.isAppVisible && Intrinsics.areEqual(this.instanceId, prunedNotificationChipModel.instanceId) && this.isScreenShareNotification == prunedNotificationChipModel.isScreenShareNotification;
        }

        public final String getAppName() {
            return this.appName;
        }

        public final Chronometer getChronometer() {
            return this.chronometer;
        }

        public final OngoingActivityChipModel.Content.Timer.Format getChronometerFormat() {
            return this.chronometerFormat;
        }

        public final ComponentName getComponentName() {
            return this.componentName;
        }

        public final InstanceId getInstanceId() {
            return this.instanceId;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final Integer getSemanticStyle() {
            return this.semanticStyle;
        }

        public final StatusBarIconView getStatusBarChipIconView() {
            return this.statusBarChipIconView;
        }

        public final List<String> getTextVariants() {
            return this.textVariants;
        }

        public final PromotedNotificationContentModel.When getTime() {
            return this.time;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, 31, this.packageName), 31, this.appName);
            ComponentName componentName = this.componentName;
            int iHashCode = (iM + (componentName == null ? 0 : componentName.hashCode())) * 31;
            StatusBarIconView statusBarIconView = this.statusBarChipIconView;
            int iHashCode2 = (iHashCode + (statusBarIconView == null ? 0 : statusBarIconView.hashCode())) * 31;
            List<String> list = this.textVariants;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            Chronometer chronometer = this.chronometer;
            int iHashCode4 = (this.chronometerFormat.hashCode() + ((iHashCode3 + (chronometer == null ? 0 : chronometer.hashCode())) * 31)) * 31;
            Integer num = this.semanticStyle;
            int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
            PromotedNotificationContentModel.When when = this.time;
            int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode5 + (when == null ? 0 : when.hashCode())) * 31, 31, this.isAppVisible);
            InstanceId instanceId = this.instanceId;
            return Boolean.hashCode(this.isScreenShareNotification) + ((iM2 + (instanceId != null ? instanceId.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.key;
            String str2 = this.packageName;
            String str3 = this.appName;
            ComponentName componentName = this.componentName;
            StatusBarIconView statusBarIconView = this.statusBarChipIconView;
            List<String> list = this.textVariants;
            Chronometer chronometer = this.chronometer;
            OngoingActivityChipModel.Content.Timer.Format format = this.chronometerFormat;
            Integer num = this.semanticStyle;
            PromotedNotificationContentModel.When when = this.time;
            InstanceId instanceId = this.instanceId;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("PrunedNotificationChipModel(key=", str, ", packageName=", str2, ", appName=");
            sbM.append(str3);
            sbM.append(", componentName=");
            sbM.append(componentName);
            sbM.append(", statusBarChipIconView=");
            sbM.append(statusBarIconView);
            sbM.append(", textVariants=");
            sbM.append(list);
            sbM.append(", chronometer=");
            sbM.append(chronometer);
            sbM.append(", chronometerFormat=");
            sbM.append(format);
            sbM.append(", semanticStyle=");
            sbM.append(num);
            sbM.append(", time=");
            sbM.append(when);
            sbM.append(", isAppVisible=");
            sbM.append(this.isAppVisible);
            sbM.append(", instanceId=");
            sbM.append(instanceId);
            sbM.append(", isScreenShareNotification=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.isScreenShareNotification);
        }
    }

    public NotifChipsViewModel(Context context, CoroutineScope coroutineScope, StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, SystemClock systemClock, ActivityStarter activityStarter, LogBuffer logBuffer) {
        this.context = context;
        this.applicationScope = coroutineScope;
        this.notifChipsInteractor = statusBarNotificationChipsInteractor;
        this.systemClock = systemClock;
        this.activityStarter = activityStarter;
        this.logBuffer = logBuffer;
        this.logger = new Logger(logBuffer, StatusBarChipLogTags.INSTANCE.pad("NotifChipVM"));
        Flow flowPairwise = FlowKt.pairwise(statusBarNotificationChipsInteractor.getAllNotificationChips(), CollectionsKt__CollectionsKt.emptyList());
        NotifChipsViewModel$special$$inlined$map$1 notifChipsViewModel$special$$inlined$map$1 = new NotifChipsViewModel$special$$inlined$map$1();
        notifChipsViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowPairwise;
        notifChipsViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(notifChipsViewModel$special$$inlined$map$1);
        this.notificationChipsWithPrunedContent = flowDistinctUntilChanged;
        this.chipsWithReturnAnimations = kotlinx.coroutines.flow.FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList()));
        Flow flowDistinctUntilChanged2 = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(kotlinx.coroutines.flow.FlowKt.combine(flowDistinctUntilChanged, headsUpNotificationInteractor.getStatusBarHeadsUpState(), new NotifChipsViewModel$chipsWithoutReturnAnimations$1(this, null)));
        this.chipsWithoutReturnAnimations = flowDistinctUntilChanged2;
        this.chips = flowDistinctUntilChanged2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel.PrunedNotificationChipModel access$toPrunedModel(com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel r19, com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel r20) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel.access$toPrunedModel(com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel, com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel):com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$PrunedNotificationChipModel");
    }

    public static OngoingActivityChipModel.Active toActivityChipModel$default(NotifChipsViewModel notifChipsViewModel, PrunedNotificationChipModel prunedNotificationChipModel, TopPinnedState topPinnedState) {
        OngoingActivityChipModel.Content textVariants;
        OngoingActivityChipModel.Content timer;
        notifChipsViewModel.getClass();
        OngoingActivityChipModel.ChipIcon.StatusBarNotificationIcon statusBarNotificationIcon = new OngoingActivityChipModel.ChipIcon.StatusBarNotificationIcon(prunedNotificationChipModel.getKey(), new ContentDescription.Loaded(notifChipsViewModel.context.getString(R.string.accessibility_desc_notification_icon, prunedNotificationChipModel.getAppName(), notifChipsViewModel.context.getString(R.string.ongoing_notification_extra_content_description))));
        ColorsModel systemThemedWithOverride = prunedNotificationChipModel.getSemanticStyle() != null ? new ColorsModel.SystemThemedWithOverride(null, Notification.semanticStyleToColorRes(prunedNotificationChipModel.getSemanticStyle().intValue()), null) : ColorsModel.SystemThemed.INSTANCE;
        boolean z = prunedNotificationChipModel.isAppVisible;
        OngoingActivityChipViewModel.Companion companion = OngoingActivityChipViewModel.Companion;
        boolean zIsShowingHeadsUpFromChipTap = companion.isShowingHeadsUpFromChipTap(topPinnedState, prunedNotificationChipModel.getKey());
        OngoingActivityChipModel.ClickBehavior clickBehaviorCreateNotificationToggleClickBehavior = companion.createNotificationToggleClickBehavior(notifChipsViewModel.applicationScope, notifChipsViewModel.notifChipsInteractor, notifChipsViewModel.logger, prunedNotificationChipModel.getKey(), zIsShowingHeadsUpFromChipTap);
        if (zIsShowingHeadsUpFromChipTap) {
            textVariants = OngoingActivityChipModel.Content.IconOnly.INSTANCE;
        } else if (prunedNotificationChipModel.getTextVariants() != null && prunedNotificationChipModel.getTextVariants().size() == 1) {
            textVariants = new OngoingActivityChipModel.Content.Text((String) CollectionsKt___CollectionsKt.first((List) prunedNotificationChipModel.getTextVariants()));
        } else if (prunedNotificationChipModel.getTextVariants() != null) {
            textVariants = new OngoingActivityChipModel.Content.TextVariants(prunedNotificationChipModel.getTextVariants());
        } else {
            if (prunedNotificationChipModel.getChronometer() != null) {
                timer = new OngoingActivityChipModel.Content.Timer(prunedNotificationChipModel.getChronometer(), prunedNotificationChipModel.getChronometerFormat(), notifChipsViewModel.systemClock);
                return new OngoingActivityChipModel.Active(prunedNotificationChipModel.getKey(), prunedNotificationChipModel.getKey(), prunedNotificationChipModel.isScreenShareNotification, prunedNotificationChipModel.getPackageName(), false, statusBarNotificationIcon, timer, systemThemedWithOverride, clickBehaviorCreateNotificationToggleClickBehavior, null, z, prunedNotificationChipModel.getInstanceId(), 6144);
            }
            textVariants = OngoingActivityChipModel.Content.IconOnly.INSTANCE;
        }
        timer = textVariants;
        return new OngoingActivityChipModel.Active(prunedNotificationChipModel.getKey(), prunedNotificationChipModel.getKey(), prunedNotificationChipModel.isScreenShareNotification, prunedNotificationChipModel.getPackageName(), false, statusBarNotificationIcon, timer, systemThemedWithOverride, clickBehaviorCreateNotificationToggleClickBehavior, null, z, prunedNotificationChipModel.getInstanceId(), 6144);
    }

    public final Flow getChips() {
        return this.chips;
    }
}
