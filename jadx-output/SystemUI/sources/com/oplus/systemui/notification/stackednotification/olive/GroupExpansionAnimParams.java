package com.oplus.systemui.notification.stackednotification.olive;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import android.view.animation.Interpolator;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.notification.OplusPhysicsInterpolator;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Scalar;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.olivelink.SpringType;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GroupExpansionAnimParams {
    public static final boolean DEBUG_OLIVE;
    public static final GroupExpansionAnimParams INSTANCE = new GroupExpansionAnimParams();
    private static final String SERVER_NAME = "组通知展开/收起";
    private static final Lazy childrenCollapsedInterpolatorSet$delegate;
    private static final Lazy childrenExpandedInterpolatorSet$delegate;
    private static final Lazy childrenExpandedToNtfCenterInterpolatorSet$delegate;
    private static final ValueProviderStrategy valueProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DebugValueProvider implements ValueProviderStrategy {
        @Override // com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.ValueProviderStrategy
        public Interpolator getInterpolator(Spring spring, double d, double d2) {
            if (spring == null) {
                return new OplusPhysicsInterpolator(d, d2, null);
            }
            GroupExpansionAnimParams.INSTANCE.getClass();
            return new OplusPhysicsInterpolator(spring.bounce(), spring.response(), null);
        }

        @Override // com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.ValueProviderStrategy
        public <T extends Number> T getScalar(Scalar scalar, T t) {
            T t2;
            return (scalar == null || (t2 = (T) scalar.get()) == null) ? t : t2;
        }

        @Override // com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.ValueProviderStrategy
        public void initOliveServer(Context context) {
            OliveLinkConnector.INSTANCE.start(context, GroupExpansionAnimParams.SERVER_NAME);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class GroupCollapseParams extends OLiveLinkGroup {
        public static final GroupCollapseParams INSTANCE;
        private static final Scalar collapseChildScaleDelay;
        private static final Scalar collapseChildScaleDelayExtra;
        private static final Spring collapseChildScaleSpring;
        private static final Spring collapseChildTranslationYSpring;
        private static final Scalar collapseDuration;
        private static final Spring collapseGroupContentAlphaSpring;
        private static final Spring collapseGroupHeaderAlphaSpring;
        private static final Spring collapseGroupHeightSpring;
        private static final Spring collapseProgressSpring;
        private static final Scalar collapseSplit;

        static {
            GroupCollapseParams groupCollapseParams = new GroupCollapseParams(GroupExpansionAnimParams.SERVER_NAME, "组通知收起场景");
            INSTANCE = groupCollapseParams;
            collapseChildScaleDelay = groupCollapseParams.safeScalar("子通知缩放基础延时", 0L);
            collapseChildScaleDelayExtra = groupCollapseParams.safeScalar("子通知缩放额外延时", 0L);
            collapseProgressSpring = OLiveLinkGroup.safeSpring$default(groupCollapseParams, "整体进度控制(alpha+高度剪裁)", 0.01f, 0.4f);
            collapseDuration = groupCollapseParams.safeScalar("收起时长", 900L);
            collapseGroupHeaderAlphaSpring = OLiveLinkGroup.safeSpring$default(groupCollapseParams, "标题Alpha", 0.01f, 0.36f);
            collapseGroupContentAlphaSpring = OLiveLinkGroup.safeSpring$default(groupCollapseParams, "子卡内容Alpha", 0.01f, 0.3f);
            collapseChildScaleSpring = OLiveLinkGroup.safeSpring$default(groupCollapseParams, "各子通知缩放", 0.01f, 0.99f);
            collapseChildTranslationYSpring = OLiveLinkGroup.safeSpring$default(groupCollapseParams, "各子通知位移", 0.01f, 0.35f);
            collapseGroupHeightSpring = OLiveLinkGroup.safeSpring$default(groupCollapseParams, "整组高度", 0.01f, 0.38f);
            collapseSplit = groupCollapseParams.safeScalar("遮罩淡出和剪裁分割点", Float.valueOf(0.4f));
        }

        public final Scalar getCollapseChildScaleDelay() {
            return collapseChildScaleDelay;
        }

        public final Scalar getCollapseChildScaleDelayExtra() {
            return collapseChildScaleDelayExtra;
        }

        public final Spring getCollapseChildScaleSpring() {
            return collapseChildScaleSpring;
        }

        public final Spring getCollapseChildTranslationYSpring() {
            return collapseChildTranslationYSpring;
        }

        public final Scalar getCollapseDuration() {
            return collapseDuration;
        }

        public final Spring getCollapseGroupContentAlphaSpring() {
            return collapseGroupContentAlphaSpring;
        }

        public final Spring getCollapseGroupHeaderAlphaSpring() {
            return collapseGroupHeaderAlphaSpring;
        }

        public final Spring getCollapseGroupHeightSpring() {
            return collapseGroupHeightSpring;
        }

        public final Spring getCollapseProgressSpring() {
            return collapseProgressSpring;
        }

        public final Scalar getCollapseSplit() {
            return collapseSplit;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class GroupExpandParams extends OLiveLinkGroup {
        public static final GroupExpandParams INSTANCE;
        private static final Scalar expandChildScaleDelay;
        private static final Scalar expandChildScaleDelayExtra;
        private static final Spring expandChildScaleSpring;
        private static final Spring expandChildTranslationYSpring;
        private static final Scalar expandDuration;
        private static final Spring expandGroupContentAlphaSpring;
        private static final Spring expandGroupHeaderAlphaSpring;
        private static final Spring expandGroupHeightSpring;
        private static final Spring expandProgressSpring;
        private static final Scalar expandSplit;

        static {
            GroupExpandParams groupExpandParams = new GroupExpandParams(GroupExpansionAnimParams.SERVER_NAME, "组通知展开场景");
            INSTANCE = groupExpandParams;
            expandChildScaleDelay = groupExpandParams.safeScalar("子通知缩放基础延时", 0L);
            expandChildScaleDelayExtra = groupExpandParams.safeScalar("子通知缩放额外延时", 0L);
            expandProgressSpring = OLiveLinkGroup.safeSpring$default(groupExpandParams, "整体进度控制(alpha+高度剪裁)", 0.01f, 0.5f);
            expandDuration = groupExpandParams.safeScalar("展开时长", 800L);
            expandGroupHeaderAlphaSpring = OLiveLinkGroup.safeSpring$default(groupExpandParams, "标题Alpha", 0.01f, 0.3f);
            expandGroupContentAlphaSpring = OLiveLinkGroup.safeSpring$default(groupExpandParams, "子卡内容Alpha", 0.01f, 0.3f);
            expandChildScaleSpring = OLiveLinkGroup.safeSpring$default(groupExpandParams, "各子通知缩放", 0.2f, 0.99f);
            expandChildTranslationYSpring = OLiveLinkGroup.safeSpring$default(groupExpandParams, "各子通知位移", 0.3f, 0.4f);
            expandGroupHeightSpring = OLiveLinkGroup.safeSpring$default(groupExpandParams, "整组高度", 0.2f, 0.45f);
            expandSplit = groupExpandParams.safeScalar("遮罩淡出和剪裁分割点", Float.valueOf(0.3f));
        }

        public final Scalar getExpandChildScaleDelay() {
            return expandChildScaleDelay;
        }

        public final Scalar getExpandChildScaleDelayExtra() {
            return expandChildScaleDelayExtra;
        }

        public final Spring getExpandChildScaleSpring() {
            return expandChildScaleSpring;
        }

        public final Spring getExpandChildTranslationYSpring() {
            return expandChildTranslationYSpring;
        }

        public final Scalar getExpandDuration() {
            return expandDuration;
        }

        public final Spring getExpandGroupContentAlphaSpring() {
            return expandGroupContentAlphaSpring;
        }

        public final Spring getExpandGroupHeaderAlphaSpring() {
            return expandGroupHeaderAlphaSpring;
        }

        public final Spring getExpandGroupHeightSpring() {
            return expandGroupHeightSpring;
        }

        public final Spring getExpandProgressSpring() {
            return expandProgressSpring;
        }

        public final Scalar getExpandSplit() {
            return expandSplit;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class GroupExpandParamsForLockScreenToNtfCenter extends OLiveLinkGroup {
        public static final GroupExpandParamsForLockScreenToNtfCenter INSTANCE;
        private static final Spring expandChildScaleSpring;
        private static final Spring expandChildTranslationYSpring;
        private static final Spring expandGroupContentAlphaSpring;
        private static final Spring expandGroupHeaderAlphaSpring;
        private static final Spring expandGroupHeightSpring;
        private static final Spring expandProgressSpring;

        static {
            GroupExpandParamsForLockScreenToNtfCenter groupExpandParamsForLockScreenToNtfCenter = new GroupExpandParamsForLockScreenToNtfCenter(GroupExpansionAnimParams.SERVER_NAME, "组通知展开场景-锁屏到锁屏通知中心");
            INSTANCE = groupExpandParamsForLockScreenToNtfCenter;
            expandProgressSpring = OLiveLinkGroup.safeSpring$default(groupExpandParamsForLockScreenToNtfCenter, "整体进度控制(alpha+高度剪裁)", 0.01f, 0.5f);
            expandGroupHeaderAlphaSpring = OLiveLinkGroup.safeSpring$default(groupExpandParamsForLockScreenToNtfCenter, "标题Alpha", 0.01f, 0.3f);
            expandGroupContentAlphaSpring = OLiveLinkGroup.safeSpring$default(groupExpandParamsForLockScreenToNtfCenter, "子卡内容Alpha", 0.01f, 0.3f);
            expandChildScaleSpring = OLiveLinkGroup.safeSpring$default(groupExpandParamsForLockScreenToNtfCenter, "各子通知缩放", 0.2f, 0.99f);
            expandChildTranslationYSpring = OLiveLinkGroup.safeSpring$default(groupExpandParamsForLockScreenToNtfCenter, "各子通知位移", 0.0f, 0.3f);
            expandGroupHeightSpring = OLiveLinkGroup.safeSpring$default(groupExpandParamsForLockScreenToNtfCenter, "整组高度", 0.0f, 0.33f);
        }

        public final Spring getExpandChildScaleSpring() {
            return expandChildScaleSpring;
        }

        public final Spring getExpandChildTranslationYSpring() {
            return expandChildTranslationYSpring;
        }

        public final Spring getExpandGroupContentAlphaSpring() {
            return expandGroupContentAlphaSpring;
        }

        public final Spring getExpandGroupHeaderAlphaSpring() {
            return expandGroupHeaderAlphaSpring;
        }

        public final Spring getExpandGroupHeightSpring() {
            return expandGroupHeightSpring;
        }

        public final Spring getExpandProgressSpring() {
            return expandProgressSpring;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InterpolatorSet {
        private final Interpolator childScaleInterpolator;
        private final Interpolator childTranslationInterpolator;
        private final Interpolator groupContentAlphaInterpolator;
        private final Interpolator groupExpansionProgressInterpolator;
        private final Interpolator groupHeaderAlphaInterpolator;
        private final Interpolator groupHeightInterpolator;

        public InterpolatorSet(Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, Interpolator interpolator4, Interpolator interpolator5, Interpolator interpolator6) {
            this.groupExpansionProgressInterpolator = interpolator;
            this.groupHeaderAlphaInterpolator = interpolator2;
            this.groupContentAlphaInterpolator = interpolator3;
            this.childScaleInterpolator = interpolator4;
            this.groupHeightInterpolator = interpolator5;
            this.childTranslationInterpolator = interpolator6;
        }

        public final Interpolator component1() {
            return this.groupExpansionProgressInterpolator;
        }

        public final Interpolator component2() {
            return this.groupHeaderAlphaInterpolator;
        }

        public final Interpolator component3() {
            return this.groupContentAlphaInterpolator;
        }

        public final Interpolator component4() {
            return this.childScaleInterpolator;
        }

        public final Interpolator component5() {
            return this.groupHeightInterpolator;
        }

        public final Interpolator component6() {
            return this.childTranslationInterpolator;
        }

        public final InterpolatorSet copy(Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, Interpolator interpolator4, Interpolator interpolator5, Interpolator interpolator6) {
            return new InterpolatorSet(interpolator, interpolator2, interpolator3, interpolator4, interpolator5, interpolator6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InterpolatorSet)) {
                return false;
            }
            InterpolatorSet interpolatorSet = (InterpolatorSet) obj;
            return Intrinsics.areEqual(this.groupExpansionProgressInterpolator, interpolatorSet.groupExpansionProgressInterpolator) && Intrinsics.areEqual(this.groupHeaderAlphaInterpolator, interpolatorSet.groupHeaderAlphaInterpolator) && Intrinsics.areEqual(this.groupContentAlphaInterpolator, interpolatorSet.groupContentAlphaInterpolator) && Intrinsics.areEqual(this.childScaleInterpolator, interpolatorSet.childScaleInterpolator) && Intrinsics.areEqual(this.groupHeightInterpolator, interpolatorSet.groupHeightInterpolator) && Intrinsics.areEqual(this.childTranslationInterpolator, interpolatorSet.childTranslationInterpolator);
        }

        public final Interpolator getChildScaleInterpolator() {
            return this.childScaleInterpolator;
        }

        public final Interpolator getChildTranslationInterpolator() {
            return this.childTranslationInterpolator;
        }

        public final Interpolator getGroupContentAlphaInterpolator() {
            return this.groupContentAlphaInterpolator;
        }

        public final Interpolator getGroupExpansionProgressInterpolator() {
            return this.groupExpansionProgressInterpolator;
        }

        public final Interpolator getGroupHeaderAlphaInterpolator() {
            return this.groupHeaderAlphaInterpolator;
        }

        public final Interpolator getGroupHeightInterpolator() {
            return this.groupHeightInterpolator;
        }

        public final int hashCode() {
            return this.childTranslationInterpolator.hashCode() + ((this.groupHeightInterpolator.hashCode() + ((this.childScaleInterpolator.hashCode() + ((this.groupContentAlphaInterpolator.hashCode() + ((this.groupHeaderAlphaInterpolator.hashCode() + (this.groupExpansionProgressInterpolator.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "InterpolatorSet(groupExpansionProgressInterpolator=" + this.groupExpansionProgressInterpolator + ", groupHeaderAlphaInterpolator=" + this.groupHeaderAlphaInterpolator + ", groupContentAlphaInterpolator=" + this.groupContentAlphaInterpolator + ", childScaleInterpolator=" + this.childScaleInterpolator + ", groupHeightInterpolator=" + this.groupHeightInterpolator + ", childTranslationInterpolator=" + this.childTranslationInterpolator + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class OLiveLinkGroup {
        private final String groupName;
        private final String serverName;

        public OLiveLinkGroup(String str, String str2) {
            this.serverName = str;
            this.groupName = str2;
        }

        public static /* synthetic */ Spring safeSpring$default(OLiveLinkGroup oLiveLinkGroup, String str, float f, float f2) {
            return oLiveLinkGroup.safeSpring(str, f, f2, 0.0f, SpringType.SPRING_ANIMATION);
        }

        public final <T extends Number> Scalar safeScalar(String str, T t) {
            return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, this.serverName, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.groupName, IssueRecordingState.TAG_TITLE_DELIMITER, str), this.groupName, t, 16);
        }

        public final Spring safeSpring(String str, float f, float f2, float f3, SpringType springType) {
            return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, this.serverName, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.groupName, IssueRecordingState.TAG_TITLE_DELIMITER, str), f, f2, f3, 0.0f, 0.0f, springType, null, this.groupName, 352);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReleaseValueProvider implements ValueProviderStrategy {
        @Override // com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.ValueProviderStrategy
        public Interpolator getInterpolator(Spring spring, double d, double d2) {
            return new OplusPhysicsInterpolator(d, d2, null);
        }

        @Override // com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.ValueProviderStrategy
        public <T extends Number> T getScalar(Scalar scalar, T t) {
            return t;
        }

        @Override // com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.ValueProviderStrategy
        public void initOliveServer(Context context) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ValueProviderStrategy {
        Interpolator getInterpolator(Spring spring, double d, double d2);

        <T extends Number> T getScalar(Scalar scalar, T t);

        void initOliveServer(Context context);
    }

    /* renamed from: $r8$lambda$-QOQ7nhh-ffUzNWRDOXuc5vyt7Q, reason: not valid java name */
    public static InterpolatorSet m10343$r8$lambda$QOQ7nhhffUzNWRDOXuc5vyt7Q() {
        ValueProviderStrategy valueProviderStrategy = valueProvider;
        boolean z = DEBUG_OLIVE;
        return new InterpolatorSet(z ? valueProviderStrategy.getInterpolator(GroupExpandParamsForLockScreenToNtfCenter.INSTANCE.getExpandProgressSpring(), 0.01d, 0.5d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.5d), z ? valueProviderStrategy.getInterpolator(GroupExpandParamsForLockScreenToNtfCenter.INSTANCE.getExpandGroupHeaderAlphaSpring(), 0.01d, 0.3d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.3d), z ? valueProviderStrategy.getInterpolator(GroupExpandParamsForLockScreenToNtfCenter.INSTANCE.getExpandGroupContentAlphaSpring(), 0.01d, 0.3d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.3d), z ? valueProviderStrategy.getInterpolator(GroupExpandParamsForLockScreenToNtfCenter.INSTANCE.getExpandChildScaleSpring(), 0.2d, 0.9d) : valueProviderStrategy.getInterpolator(null, 0.2d, 0.9d), z ? valueProviderStrategy.getInterpolator(GroupExpandParamsForLockScreenToNtfCenter.INSTANCE.getExpandGroupHeightSpring(), 0.0d, 0.33d) : valueProviderStrategy.getInterpolator(null, 0.0d, 0.33d), z ? valueProviderStrategy.getInterpolator(GroupExpandParamsForLockScreenToNtfCenter.INSTANCE.getExpandChildTranslationYSpring(), 0.0d, 0.3d) : valueProviderStrategy.getInterpolator(null, 0.0d, 0.3d));
    }

    public static InterpolatorSet $r8$lambda$HMHer_d4KwCIwgq2vVEBJcvntRs() {
        ValueProviderStrategy valueProviderStrategy = valueProvider;
        boolean z = DEBUG_OLIVE;
        return new InterpolatorSet(z ? valueProviderStrategy.getInterpolator(GroupCollapseParams.INSTANCE.getCollapseProgressSpring(), 0.01d, 0.4d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.4d), z ? valueProviderStrategy.getInterpolator(GroupCollapseParams.INSTANCE.getCollapseGroupHeaderAlphaSpring(), 0.01d, 0.36d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.36d), z ? valueProviderStrategy.getInterpolator(GroupCollapseParams.INSTANCE.getCollapseGroupContentAlphaSpring(), 0.01d, 0.3d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.3d), z ? valueProviderStrategy.getInterpolator(GroupCollapseParams.INSTANCE.getCollapseChildScaleSpring(), 0.01d, 0.99d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.99d), z ? valueProviderStrategy.getInterpolator(GroupCollapseParams.INSTANCE.getCollapseGroupHeightSpring(), 0.01d, 0.38d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.38d), z ? valueProviderStrategy.getInterpolator(GroupCollapseParams.INSTANCE.getCollapseChildTranslationYSpring(), 0.01d, 0.35d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.35d));
    }

    /* renamed from: $r8$lambda$kJ9zpt4LN8Ou7oLhwlJ-Xsw9xLg, reason: not valid java name */
    public static InterpolatorSet m10344$r8$lambda$kJ9zpt4LN8Ou7oLhwlJXsw9xLg() {
        ValueProviderStrategy valueProviderStrategy = valueProvider;
        boolean z = DEBUG_OLIVE;
        return new InterpolatorSet(z ? valueProviderStrategy.getInterpolator(GroupExpandParams.INSTANCE.getExpandProgressSpring(), 0.01d, 0.5d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.5d), z ? valueProviderStrategy.getInterpolator(GroupExpandParams.INSTANCE.getExpandGroupHeaderAlphaSpring(), 0.01d, 0.3d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.3d), z ? valueProviderStrategy.getInterpolator(GroupExpandParams.INSTANCE.getExpandGroupContentAlphaSpring(), 0.01d, 0.3d) : valueProviderStrategy.getInterpolator(null, 0.01d, 0.3d), z ? valueProviderStrategy.getInterpolator(GroupExpandParams.INSTANCE.getExpandChildScaleSpring(), 0.2d, 0.99d) : valueProviderStrategy.getInterpolator(null, 0.2d, 0.99d), z ? valueProviderStrategy.getInterpolator(GroupExpandParams.INSTANCE.getExpandGroupHeightSpring(), 0.2d, 0.45d) : valueProviderStrategy.getInterpolator(null, 0.2d, 0.45d), z ? valueProviderStrategy.getInterpolator(GroupExpandParams.INSTANCE.getExpandChildTranslationYSpring(), 0.3d, 0.4d) : valueProviderStrategy.getInterpolator(null, 0.3d, 0.4d));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    static {
        /*
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams r0 = new com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams
            r0.<init>()
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.INSTANCE = r0
            boolean r0 = android.os.Build.IS_DEBUGGABLE
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L38
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            com.android.systemui.DependencyEx r3 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r3.getDependency(r0)
            android.content.Context r0 = (android.content.Context) r0
            android.content.ContentResolver r3 = r0.getContentResolver()
            java.lang.String r4 = "oplus_debug_group_expansion_anim"
            int r0 = r0.getUserId()
            java.lang.String r0 = android.provider.Settings.System.getStringForUser(r3, r4, r0)
            if (r0 == 0) goto L33
            java.lang.Boolean r0 = kotlin.text.StringsKt__StringsKt.toBooleanStrictOrNull(r0)
            if (r0 == 0) goto L33
            boolean r0 = r0.booleanValue()
            goto L34
        L33:
            r0 = r2
        L34:
            if (r0 == 0) goto L38
            r0 = r1
            goto L39
        L38:
            r0 = r2
        L39:
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.DEBUG_OLIVE = r0
            if (r0 == 0) goto L43
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$DebugValueProvider r0 = new com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$DebugValueProvider
            r0.<init>()
            goto L48
        L43:
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$ReleaseValueProvider r0 = new com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$ReleaseValueProvider
            r0.<init>()
        L48:
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.valueProvider = r0
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$$ExternalSyntheticLambda0
            r0.<init>()
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.childrenCollapsedInterpolatorSet$delegate = r0
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$$ExternalSyntheticLambda0
            r0.<init>()
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.childrenExpandedToNtfCenterInterpolatorSet$delegate = r0
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams$$ExternalSyntheticLambda0
            r1 = 2
            r0.<init>()
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.childrenExpandedInterpolatorSet$delegate = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams.<clinit>():void");
    }

    public static long getChildScaleDelayBase(boolean z) {
        boolean z2 = DEBUG_OLIVE;
        if (z) {
            ValueProviderStrategy valueProviderStrategy = valueProvider;
            return (z2 ? valueProviderStrategy.getScalar(GroupExpandParams.INSTANCE.getExpandChildScaleDelay(), 0L) : valueProviderStrategy.getScalar(null, 0L)).longValue();
        }
        ValueProviderStrategy valueProviderStrategy2 = valueProvider;
        return (z2 ? valueProviderStrategy2.getScalar(GroupCollapseParams.INSTANCE.getCollapseChildScaleDelay(), 0L) : valueProviderStrategy2.getScalar(null, 0L)).longValue();
    }

    public static long getChildScaleDelayExtra(boolean z) {
        boolean z2 = DEBUG_OLIVE;
        if (z) {
            ValueProviderStrategy valueProviderStrategy = valueProvider;
            return (z2 ? valueProviderStrategy.getScalar(GroupExpandParams.INSTANCE.getExpandChildScaleDelayExtra(), 0L) : valueProviderStrategy.getScalar(null, 0L)).longValue();
        }
        ValueProviderStrategy valueProviderStrategy2 = valueProvider;
        return (z2 ? valueProviderStrategy2.getScalar(GroupCollapseParams.INSTANCE.getCollapseChildScaleDelayExtra(), 0L) : valueProviderStrategy2.getScalar(null, 0L)).longValue();
    }

    private final InterpolatorSet getChildrenCollapsedInterpolatorSet() {
        return (InterpolatorSet) childrenCollapsedInterpolatorSet$delegate.getValue();
    }

    private final InterpolatorSet getChildrenExpandedInterpolatorSet() {
        return (InterpolatorSet) childrenExpandedInterpolatorSet$delegate.getValue();
    }

    private final InterpolatorSet getChildrenExpandedToNtfCenterInterpolatorSet() {
        return (InterpolatorSet) childrenExpandedToNtfCenterInterpolatorSet$delegate.getValue();
    }

    public static long getDuration(boolean z) {
        boolean z2 = DEBUG_OLIVE;
        if (z) {
            ValueProviderStrategy valueProviderStrategy = valueProvider;
            return (z2 ? valueProviderStrategy.getScalar(GroupExpandParams.INSTANCE.getExpandDuration(), 800L) : valueProviderStrategy.getScalar(null, 800L)).longValue();
        }
        ValueProviderStrategy valueProviderStrategy2 = valueProvider;
        return (z2 ? valueProviderStrategy2.getScalar(GroupCollapseParams.INSTANCE.getCollapseDuration(), 900L) : valueProviderStrategy2.getScalar(null, 900L)).longValue();
    }

    public static float getSplitPoint(boolean z) {
        boolean z2 = DEBUG_OLIVE;
        if (z) {
            ValueProviderStrategy valueProviderStrategy = valueProvider;
            Float fValueOf = Float.valueOf(0.3f);
            return (z2 ? valueProviderStrategy.getScalar(GroupExpandParams.INSTANCE.getExpandSplit(), fValueOf) : valueProviderStrategy.getScalar(null, fValueOf)).floatValue();
        }
        ValueProviderStrategy valueProviderStrategy2 = valueProvider;
        Float fValueOf2 = Float.valueOf(0.4f);
        return (z2 ? valueProviderStrategy2.getScalar(GroupCollapseParams.INSTANCE.getCollapseSplit(), fValueOf2) : valueProviderStrategy2.getScalar(null, fValueOf2)).floatValue();
    }

    public final InterpolatorSet getInterpolatorSet(boolean z, boolean z2) {
        return z ? z2 ? getChildrenExpandedToNtfCenterInterpolatorSet() : getChildrenExpandedInterpolatorSet() : getChildrenCollapsedInterpolatorSet();
    }

    public final void initOlive(Context context) {
        valueProvider.initOliveServer(context);
    }
}
