package com.android.systemui.statusbar.notification.stack;

import android.content.res.Resources;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.util.ConvenienceExtensionsKt;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationStackSizeCalculator {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final ReadWriteProperty dividerHeight$delegate;
    private final LockscreenShadeTransitionController lockscreenShadeTransitionController;
    private final ReadWriteProperty maxKeyguardNotifications$delegate;
    public boolean maxNotificationsExcludesMedia;
    private final MediaDataManager mediaDataManager;
    public boolean minimalismSettingEnabled;
    private final Lazy notificationSectionsManagerEx;
    private final Resources resources;
    public boolean saveSpaceOnLockscreen;
    private final CoroutineScope scope;
    private final SeenNotificationsInteractor seenNotificationsInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final SplitShadeStateController splitShadeStateController;
    private final SysuiStatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackSizeCalculator$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationStackSizeCalculator.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationStackSizeCalculator notificationStackSizeCalculator = NotificationStackSizeCalculator.this;
                this.label = 1;
                if (NotificationStackSizeCalculator.access$trackLockScreenNotificationMinimalismSettingChanges(notificationStackSizeCalculator, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class BucketTypeCounter {
        public int important;
        public int ongoing;
        public int other;

        public BucketTypeCounter(int i, int i2, int i3) {
            this.ongoing = i;
            this.important = i2;
            this.other = i3;
        }

        public final BucketTypeCounter copy(int i, int i2, int i3) {
            return new BucketTypeCounter(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BucketTypeCounter)) {
                return false;
            }
            BucketTypeCounter bucketTypeCounter = (BucketTypeCounter) obj;
            return this.ongoing == bucketTypeCounter.ongoing && this.important == bucketTypeCounter.important && this.other == bucketTypeCounter.other;
        }

        public final int getImportant() {
            return this.important;
        }

        public final int getOngoing() {
            return this.ongoing;
        }

        public final int getOther() {
            return this.other;
        }

        public final int hashCode() {
            return Integer.hashCode(this.other) + MonoSpline$$ExternalSyntheticOutline0.m(this.important, Integer.hashCode(this.ongoing) * 31, 31);
        }

        public final void incrementForBucket(Integer num) {
            if ((num != null && num.intValue() == 1) || num == null) {
                return;
            }
            if (num.intValue() == 8) {
                this.ongoing++;
                return;
            }
            if (num.intValue() == 2) {
                this.important++;
            } else if (num.intValue() == 9) {
                this.important++;
            } else {
                this.other++;
            }
        }

        public final void setImportant(int i) {
            this.important = i;
        }

        public final void setOngoing(int i) {
            this.ongoing = i;
        }

        public final void setOther(int i) {
            this.other = i;
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.other, ")", FloatList$$ExternalSyntheticOutline0.m("BucketTypeCounter(ongoing=", this.ongoing, this.important, ", important=", ", other="));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class FitResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FitResult[] $VALUES;
        public static final FitResult FIT;
        public static final FitResult FIT_IF_SAVE_SPACE;
        public static final FitResult NO_FIT;

        static {
            FitResult fitResult = new FitResult("FIT", 0);
            FIT = fitResult;
            FitResult fitResult2 = new FitResult("FIT_IF_SAVE_SPACE", 1);
            FIT_IF_SAVE_SPACE = fitResult2;
            FitResult fitResult3 = new FitResult("NO_FIT", 2);
            NO_FIT = fitResult3;
            FitResult[] fitResultArr = {fitResult, fitResult2, fitResult3};
            $VALUES = fitResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fitResultArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static FitResult valueOf(String str) {
            return (FitResult) Enum.valueOf(FitResult.class, str);
        }

        public static FitResult[] values() {
            return (FitResult[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SpaceNeeded {
        public float whenEnoughSpace;
        public float whenSavingSpace;

        public SpaceNeeded(float f, float f2) {
            this.whenEnoughSpace = f;
            this.whenSavingSpace = f2;
        }

        public final SpaceNeeded copy(float f, float f2) {
            return new SpaceNeeded(f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpaceNeeded)) {
                return false;
            }
            SpaceNeeded spaceNeeded = (SpaceNeeded) obj;
            return Float.compare(this.whenEnoughSpace, spaceNeeded.whenEnoughSpace) == 0 && Float.compare(this.whenSavingSpace, spaceNeeded.whenSavingSpace) == 0;
        }

        public final float getWhenEnoughSpace() {
            return this.whenEnoughSpace;
        }

        public final float getWhenSavingSpace() {
            return this.whenSavingSpace;
        }

        public final int hashCode() {
            return Float.hashCode(this.whenSavingSpace) + (Float.hashCode(this.whenEnoughSpace) * 31);
        }

        public final void setWhenEnoughSpace(float f) {
            this.whenEnoughSpace = f;
        }

        public final void setWhenSavingSpace(float f) {
            this.whenSavingSpace = f;
        }

        public String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m("SpaceNeeded(whenEnoughSpace=", this.whenEnoughSpace, ", whenSavingSpace=", this.whenSavingSpace, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StackHeight {
        public final float notifsHeight;
        public final float notifsHeightSavingSpace;
        public final float shelfHeightWithSpaceBefore;
        public final boolean shouldForceIntoShelf;

        public StackHeight(float f, float f2, float f3, boolean z) {
            this.notifsHeight = f;
            this.notifsHeightSavingSpace = f2;
            this.shelfHeightWithSpaceBefore = f3;
            this.shouldForceIntoShelf = z;
        }

        public final StackHeight copy(float f, float f2, float f3, boolean z) {
            return new StackHeight(f, f2, f3, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StackHeight)) {
                return false;
            }
            StackHeight stackHeight = (StackHeight) obj;
            return Float.compare(this.notifsHeight, stackHeight.notifsHeight) == 0 && Float.compare(this.notifsHeightSavingSpace, stackHeight.notifsHeightSavingSpace) == 0 && Float.compare(this.shelfHeightWithSpaceBefore, stackHeight.shelfHeightWithSpaceBefore) == 0 && this.shouldForceIntoShelf == stackHeight.shouldForceIntoShelf;
        }

        public final float getNotifsHeight() {
            return this.notifsHeight;
        }

        public final float getNotifsHeightSavingSpace() {
            return this.notifsHeightSavingSpace;
        }

        public final float getShelfHeightWithSpaceBefore() {
            return this.shelfHeightWithSpaceBefore;
        }

        public final boolean getShouldForceIntoShelf() {
            return this.shouldForceIntoShelf;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldForceIntoShelf) + ChangeSize$$ExternalSyntheticOutline0.m(this.shelfHeightWithSpaceBefore, ChangeSize$$ExternalSyntheticOutline0.m(this.notifsHeightSavingSpace, Float.hashCode(this.notifsHeight) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("StackHeight(notifsHeight=", this.notifsHeight, ", notifsHeightSavingSpace=", this.notifsHeightSavingSpace, ", shelfHeightWithSpaceBefore=");
            sbM.append(this.shelfHeightWithSpaceBefore);
            sbM.append(", shouldForceIntoShelf=");
            sbM.append(this.shouldForceIntoShelf);
            sbM.append(")");
            return sbM.toString();
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(NotificationStackSizeCalculator.class, "maxKeyguardNotifications", "getMaxKeyguardNotifications()I", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, new MutablePropertyReference1Impl(NotificationStackSizeCalculator.class, "dividerHeight", "getDividerHeight()F", 0)};
    }

    public NotificationStackSizeCalculator(SysuiStatusBarStateController sysuiStatusBarStateController, LockscreenShadeTransitionController lockscreenShadeTransitionController, MediaDataManager mediaDataManager, Resources resources, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, SeenNotificationsInteractor seenNotificationsInteractor, CoroutineScope coroutineScope, Lazy lazy) {
        this.statusBarStateController = sysuiStatusBarStateController;
        this.lockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mediaDataManager = mediaDataManager;
        this.resources = resources;
        this.splitShadeStateController = splitShadeStateController;
        this.shadeModeInteractor = shadeModeInteractor;
        this.seenNotificationsInteractor = seenNotificationsInteractor;
        this.scope = coroutineScope;
        this.notificationSectionsManagerEx = lazy;
        Delegates delegates = Delegates.INSTANCE;
        this.maxKeyguardNotifications$delegate = delegates.notNull();
        this.dividerHeight$delegate = delegates.notNull();
        updateResources();
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    public static final Object access$trackLockScreenNotificationMinimalismSettingChanges(NotificationStackSizeCalculator notificationStackSizeCalculator, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(notificationStackSizeCalculator.seenNotificationsInteractor.isLockScreenNotificationMinimalismEnabled(), new NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2(notificationStackSizeCalculator, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static FitResult canStackFitInSpace(StackHeight stackHeight, float f, float f2) {
        float f3 = stackHeight.notifsHeight;
        float f4 = stackHeight.notifsHeightSavingSpace;
        float f5 = stackHeight.shelfHeightWithSpaceBefore;
        if (f5 == 0.0f) {
            return f3 <= f ? FitResult.FIT : f4 <= f ? FitResult.FIT_IF_SAVE_SPACE : FitResult.NO_FIT;
        }
        float f6 = f + f2;
        return f3 + f5 <= f6 ? FitResult.FIT : f4 + f5 <= f6 ? FitResult.FIT_IF_SAVE_SPACE : FitResult.NO_FIT;
    }

    private final float getDividerHeight() {
        return ((Number) this.dividerHeight$delegate.getValue(this, $$delegatedProperties[1])).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getLimitLockScreenToOneImportant() {
        return this.minimalismSettingEnabled;
    }

    private final int getMaxKeyguardNotifications() {
        return ((Number) this.maxKeyguardNotifications$delegate.getValue(this, $$delegatedProperties[0])).intValue();
    }

    private final void setDividerHeight(float f) {
        this.dividerHeight$delegate.setValue(this, $$delegatedProperties[1], Float.valueOf(f));
    }

    private final void setMaxKeyguardNotifications(int i) {
        this.maxKeyguardNotifications$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    public final float calculateGapAndDividerHeight(NotificationStackScrollLayout notificationStackScrollLayout, ExpandableView expandableView, ExpandableView expandableView2, int i) {
        if (i == 0) {
            return 0.0f;
        }
        return notificationStackScrollLayout.mStackScrollAlgorithm.getGapHeightForChild(notificationStackScrollLayout.mSectionsManager, i, expandableView2, expandableView, notificationStackScrollLayout.mAmbientState.getFractionToShade(), notificationStackScrollLayout.mAmbientState.isOnKeyguard()) + getDividerHeight();
    }

    public final float computeHeight(NotificationStackScrollLayout notificationStackScrollLayout, int i, float f, String str) {
        Sequence sequence = SequencesKt__SequenceBuilderKt.sequence(new NotificationStackSizeCalculator$computeHeightPerNotificationLimit$1(this, notificationStackScrollLayout, f, null));
        NotificationStackSizeCalculator$$ExternalSyntheticLambda2 notificationStackSizeCalculator$$ExternalSyntheticLambda2 = new NotificationStackSizeCalculator$$ExternalSyntheticLambda2(0);
        notificationStackSizeCalculator$$ExternalSyntheticLambda2.f$0 = sequence;
        VarHandle.storeStoreFence();
        StackHeight stackHeight = (StackHeight) SequencesKt___SequencesKt.elementAtOrElse(sequence, i, notificationStackSizeCalculator$$ExternalSyntheticLambda2);
        float f2 = stackHeight.notifsHeight;
        float f3 = stackHeight.notifsHeightSavingSpace;
        float f4 = stackHeight.shelfHeightWithSpaceBefore;
        return this.saveSpaceOnLockscreen ? f3 + f4 : f2 + f4;
    }

    public final int computeMaxKeyguardNotifications(NotificationStackScrollLayout notificationStackScrollLayout, float f, float f2, float f3) {
        if (f + f2 <= 0.0f) {
            return 0;
        }
        Sequence sequence = SequencesKt__SequenceBuilderKt.sequence(new NotificationStackSizeCalculator$computeHeightPerNotificationLimit$1(this, notificationStackScrollLayout, f3, null));
        boolean z = this.mediaDataManager.hasActiveMedia() && !this.splitShadeStateController.shouldUseSplitNotificationShade(this.resources);
        NotificationStackSizeCalculator$$ExternalSyntheticLambda0 notificationStackSizeCalculator$$ExternalSyntheticLambda0 = new NotificationStackSizeCalculator$$ExternalSyntheticLambda0(0);
        notificationStackSizeCalculator$$ExternalSyntheticLambda0.f$0 = this;
        notificationStackSizeCalculator$$ExternalSyntheticLambda0.f$1 = f;
        notificationStackSizeCalculator$$ExternalSyntheticLambda0.f$2 = f2;
        VarHandle.storeStoreFence();
        int iCount = SequencesKt___SequencesKt.count(SequencesKt___SequencesKt.takeWhile(sequence, notificationStackSizeCalculator$$ExternalSyntheticLambda0)) - 1;
        if (iCount >= (z ? 2 : 1)) {
            this.saveSpaceOnLockscreen = false;
        } else {
            this.saveSpaceOnLockscreen = true;
            NotificationStackSizeCalculator$$ExternalSyntheticLambda0 notificationStackSizeCalculator$$ExternalSyntheticLambda02 = new NotificationStackSizeCalculator$$ExternalSyntheticLambda0(1);
            notificationStackSizeCalculator$$ExternalSyntheticLambda02.f$0 = this;
            notificationStackSizeCalculator$$ExternalSyntheticLambda02.f$1 = f;
            notificationStackSizeCalculator$$ExternalSyntheticLambda02.f$2 = f2;
            VarHandle.storeStoreFence();
            iCount = SequencesKt___SequencesKt.count(SequencesKt___SequencesKt.takeWhile(sequence, notificationStackSizeCalculator$$ExternalSyntheticLambda02)) - 1;
        }
        Sequence map = SequencesKt___SequencesKt.map(ConvenienceExtensionsKt.getChildren(notificationStackScrollLayout), new NotificationStackSizeCalculator$$ExternalSyntheticLambda4());
        NotificationStackSizeCalculator$$ExternalSyntheticLambda2 notificationStackSizeCalculator$$ExternalSyntheticLambda2 = new NotificationStackSizeCalculator$$ExternalSyntheticLambda2(i);
        notificationStackSizeCalculator$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        for (ExpandableView expandableView : SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(map, notificationStackSizeCalculator$$ExternalSyntheticLambda2))) {
            if (expandableView instanceof ExpandableNotificationRow) {
                ((ExpandableNotificationRow) expandableView).setSaveSpaceOnLockscreen(this.saveSpaceOnLockscreen);
            }
        }
        if (onLockscreen()) {
            i = (this.maxNotificationsExcludesMedia && z) ? 1 : 0;
            int maxKeyguardNotifications = getMaxKeyguardNotifications();
            if (i != 0 && maxKeyguardNotifications != Integer.MAX_VALUE) {
                maxKeyguardNotifications++;
            }
            iCount = Math.min(maxKeyguardNotifications, iCount);
        }
        return Math.max(0, iCount);
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "NotificationStackSizeCalculator saveSpaceOnLockscreen=", this.saveSpaceOnLockscreen);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "NotificationStackSizeCalculator limitLockScreenToOneImportant=", getLimitLockScreenToOneImportant());
    }

    public final SpaceNeeded getSpaceNeeded(ExpandableView expandableView, int i, ExpandableView expandableView2, NotificationStackScrollLayout notificationStackScrollLayout, boolean z, SpaceNeeded spaceNeeded) {
        float minHeight;
        EntryAdapter entryAdapter;
        isShowable(expandableView, z);
        float heightWithoutLockscreenConstraints = expandableView.getHeightWithoutLockscreenConstraints();
        float fCalculateGapAndDividerHeight = calculateGapAndDividerHeight(notificationStackScrollLayout, expandableView2, expandableView, i);
        boolean z2 = expandableView instanceof ExpandableNotificationRow;
        boolean z3 = z2 && (entryAdapter = ((ExpandableNotificationRow) expandableView).getEntryAdapter()) != null && entryAdapter.canPeek();
        if (z) {
            if (z2) {
                if (!z3) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                    if (expandableNotificationRow.isPromotedOngoing() || (expandableNotificationRow.mIsBundle && expandableNotificationRow.isGroupExpanded())) {
                    }
                }
                minHeight = heightWithoutLockscreenConstraints;
            }
            minHeight = expandableView.getMinHeight(true);
        } else {
            minHeight = heightWithoutLockscreenConstraints;
        }
        float f = minHeight + fCalculateGapAndDividerHeight;
        if (z) {
            heightWithoutLockscreenConstraints = expandableView.getMinHeight(true);
        }
        spaceNeeded.setWhenEnoughSpace(f);
        spaceNeeded.setWhenSavingSpace(heightWithoutLockscreenConstraints + fCalculateGapAndDividerHeight);
        return spaceNeeded;
    }

    public final boolean isShowable(ExpandableView expandableView, boolean z) {
        boolean z2;
        if (expandableView.getVisibility() == 8 || ((z2 = expandableView instanceof NotificationShelf))) {
            return false;
        }
        if (!z || ((OplusNotificationSectionsManagerEx) this.notificationSectionsManagerEx.get()).isOplusCustomContainer(expandableView)) {
            return true;
        }
        return expandableView instanceof ExpandableNotificationRow ? (z2 || expandableView.getVisibility() == 8 || ((ExpandableNotificationRow) expandableView).mRemoved) ? false : true : (expandableView instanceof MediaContainerView) && ((MediaContainerView) expandableView).getIntrinsicHeight() != 0;
    }

    public final boolean onLockscreen() {
        return this.statusBarStateController.getState() == 1 && this.lockscreenShadeTransitionController.getFractionToShade() == 0.0f;
    }

    public final void updateResources() {
        int integer = this.resources.getInteger(R.integer.keyguard_max_notification_count);
        if (integer < 0) {
            integer = Integer.MAX_VALUE;
        }
        setMaxKeyguardNotifications(integer);
        this.maxNotificationsExcludesMedia = true;
        setDividerHeight(Math.max(1.0f, this.resources.getDimensionPixelSize(R.dimen.notification_divider_height)));
    }
}
