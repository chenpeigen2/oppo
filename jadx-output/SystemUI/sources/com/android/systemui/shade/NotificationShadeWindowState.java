package com.android.systemui.shade;

import com.android.systemui.common.buffer.RingBuffer;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationShadeWindowState {
    public static final Companion Companion = new Companion();
    public static final List<String> TABLE_HEADERS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{OplusNotificationCommercializeControl.KEY_KEYGUARD_SHOWING, "keyguardOccluded", "keyguardNeedsInput", "panelVisible", OplusNotificationCommercializeControl.KEY_PANEL_EXPANDED, "notificationShadeFocusable", "glanceableHubShowing", "glanceableHubOrientationAware", "bouncerShowing", "keyguardFadingAway", "keyguardGoingAway", OplusNotificationCommercializeControl.KEY_QS_EXPANDED, "headsUpShowing", "lightRevealScrimOpaque", "pendingDisplayChange", "isSwitchingUsers", "forceCollapsed", "forceDozeBrightness", "forceUserActivity", "launchingActivity", "backdropShowing", "notTouchable", "forceOpenTokens", OplusNotificationCommercializeControl.KEY_STATUS_BAR_STATE, "remoteInputActive", "forcePluginOpen", "dozing", "scrimsVisibility", "backgroundBlurRadius", "communalVisible", "qsPanelVisible", "keyguardFadingIn", "keyguardIsAboutToOccluded", "isOnOrGoingToDream", "isAnimatingSurfaceBehind", "launchingActivityFromWidget"});
    private final Lazy asStringList$delegate;
    public int backgroundBlurRadius;
    public boolean bouncerShowing;
    public boolean communalVisible;
    public boolean dozing;
    public boolean dreaming;
    public boolean forceDozeBrightness;
    public boolean forceHideAfterActivityLaunch;
    public Set<Object> forceOpenTokens;
    public boolean forcePluginOpen;
    public boolean forceUserActivity;
    public boolean forceWindowCollapsed;
    public boolean glanceableHubOrientationAware;
    public boolean glanceableHubShowing;
    public boolean headsUpNotificationShowing;
    public boolean isAnimatingGoneToAod;
    public boolean isAnimatingSurfaceBehind;
    public boolean isOnOrGoingToDream;
    public boolean isSwitchingUsers;
    public boolean keyguardFadingAway;
    public boolean keyguardGoingAway;
    public boolean keyguardIsAboutToOccluded;
    public boolean keyguardNeedsInput;
    public boolean keyguardOccluded;
    public boolean keyguardShowing;
    public boolean launchingActivityFromNotification;
    public boolean launchingActivityFromWidget;
    public boolean lightRevealScrimOpaque;
    public boolean mediaBackdropShowing;
    public boolean notificationShadeFocusable;
    public boolean panelVisible;
    public boolean pendingDisplayChange;
    public boolean qsExpanded;
    public boolean qsPanelVisible;
    public boolean remoteInputActive;
    public int scrimsVisibility;
    public boolean shadeFadingIn;
    public boolean shadeOrQsExpanded;
    public int statusBarState;
    public boolean windowNotTouchable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Buffer {
        private final RingBuffer buffer = new RingBuffer(100, new NotificationShadeWindowState$Buffer$$ExternalSyntheticLambda0());

        public final void insert(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, Set<Object> set, int i, boolean z23, boolean z24, boolean z25, int i2, int i3, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, boolean z31, boolean z32, boolean z33) {
            NotificationShadeWindowState notificationShadeWindowState = (NotificationShadeWindowState) this.buffer.advance();
            notificationShadeWindowState.keyguardShowing = z;
            notificationShadeWindowState.keyguardOccluded = z2;
            notificationShadeWindowState.keyguardNeedsInput = z3;
            notificationShadeWindowState.panelVisible = z4;
            notificationShadeWindowState.shadeOrQsExpanded = z5;
            notificationShadeWindowState.notificationShadeFocusable = z6;
            notificationShadeWindowState.glanceableHubShowing = z7;
            notificationShadeWindowState.glanceableHubOrientationAware = z8;
            notificationShadeWindowState.bouncerShowing = z9;
            notificationShadeWindowState.keyguardFadingAway = z10;
            notificationShadeWindowState.keyguardGoingAway = z11;
            notificationShadeWindowState.qsExpanded = z12;
            notificationShadeWindowState.headsUpNotificationShowing = z13;
            notificationShadeWindowState.lightRevealScrimOpaque = z14;
            notificationShadeWindowState.pendingDisplayChange = z15;
            notificationShadeWindowState.isSwitchingUsers = z16;
            notificationShadeWindowState.forceWindowCollapsed = z17;
            notificationShadeWindowState.forceDozeBrightness = z18;
            notificationShadeWindowState.forceUserActivity = z19;
            notificationShadeWindowState.launchingActivityFromNotification = z20;
            notificationShadeWindowState.mediaBackdropShowing = z21;
            notificationShadeWindowState.windowNotTouchable = z22;
            notificationShadeWindowState.forceOpenTokens.clear();
            notificationShadeWindowState.forceOpenTokens.addAll(set);
            notificationShadeWindowState.statusBarState = i;
            notificationShadeWindowState.remoteInputActive = z23;
            notificationShadeWindowState.forcePluginOpen = z24;
            notificationShadeWindowState.dozing = z25;
            notificationShadeWindowState.scrimsVisibility = i2;
            notificationShadeWindowState.backgroundBlurRadius = i3;
            notificationShadeWindowState.communalVisible = z26;
            notificationShadeWindowState.qsPanelVisible = z27;
            notificationShadeWindowState.shadeFadingIn = z28;
            notificationShadeWindowState.keyguardIsAboutToOccluded = z29;
            notificationShadeWindowState.isOnOrGoingToDream = z30;
            notificationShadeWindowState.isAnimatingSurfaceBehind = z31;
            notificationShadeWindowState.isAnimatingGoneToAod = z32;
            notificationShadeWindowState.launchingActivityFromWidget = z33;
        }

        public final List<List<String>> toList() {
            RingBuffer ringBuffer = this.buffer;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ringBuffer, 10));
            Iterator it = ringBuffer.iterator();
            while (it.hasNext()) {
                arrayList.add(((NotificationShadeWindowState) it.next()).getAsStringList());
            }
            return arrayList;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public NotificationShadeWindowState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, Set<Object> set, int i, boolean z25, boolean z26, boolean z27, boolean z28, int i2, int i3, boolean z29, boolean z30, boolean z31, boolean z32, boolean z33, boolean z34, boolean z35) {
        this.keyguardShowing = z;
        this.keyguardOccluded = z2;
        this.keyguardIsAboutToOccluded = z3;
        this.keyguardNeedsInput = z4;
        this.panelVisible = z5;
        this.shadeOrQsExpanded = z6;
        this.notificationShadeFocusable = z7;
        this.bouncerShowing = z8;
        this.glanceableHubShowing = z9;
        this.glanceableHubOrientationAware = z10;
        this.keyguardFadingAway = z11;
        this.keyguardGoingAway = z12;
        this.qsExpanded = z13;
        this.headsUpNotificationShowing = z14;
        this.lightRevealScrimOpaque = z15;
        this.pendingDisplayChange = z16;
        this.isSwitchingUsers = z17;
        this.forceWindowCollapsed = z18;
        this.forceDozeBrightness = z19;
        this.forceUserActivity = z20;
        this.launchingActivityFromNotification = z21;
        this.forceHideAfterActivityLaunch = z22;
        this.mediaBackdropShowing = z23;
        this.windowNotTouchable = z24;
        this.forceOpenTokens = set;
        this.statusBarState = i;
        this.remoteInputActive = z25;
        this.forcePluginOpen = z26;
        this.dozing = z27;
        this.dreaming = z28;
        this.scrimsVisibility = i2;
        this.backgroundBlurRadius = i3;
        this.communalVisible = z29;
        this.qsPanelVisible = z30;
        this.shadeFadingIn = z31;
        this.isOnOrGoingToDream = z32;
        this.isAnimatingSurfaceBehind = z33;
        this.isAnimatingGoneToAod = z34;
        this.launchingActivityFromWidget = z35;
        NotificationShadeWindowState$$ExternalSyntheticLambda0 notificationShadeWindowState$$ExternalSyntheticLambda0 = new NotificationShadeWindowState$$ExternalSyntheticLambda0();
        notificationShadeWindowState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.asStringList$delegate = LazyKt__LazyJVMKt.lazy(notificationShadeWindowState$$ExternalSyntheticLambda0);
    }

    public final List<String> getAsStringList() {
        return (List) this.asStringList$delegate.getValue();
    }

    public final boolean isKeyguardShowingAndNotOccluded() {
        return this.keyguardShowing && !this.keyguardOccluded;
    }

    public /* synthetic */ NotificationShadeWindowState() {
        this(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, new LinkedHashSet(), 0, false, false, false, false, 0, 0, false, false, false, false, false, false, false);
    }
}
