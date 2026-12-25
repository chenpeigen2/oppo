package com.oplus.systemui.notification.row.menupanel;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.notification.animation.AlphaState;
import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateExKt;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.row.OplusNotificationPopupMenu;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import com.oplus.systemui.notification.row.menupanel.session.CancelTouchPrepare;
import com.oplus.systemui.notification.row.menupanel.session.GotoLockShadePrepare;
import com.oplus.systemui.notification.row.menupanel.session.MetaBallBlendPrepare;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuHost;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuNotificationActions;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareAll;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareChain;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareKt;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionRequest;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuTrack;
import com.oplus.systemui.notification.row.menupanel.session.WaitNsslAnimPrepare;
import com.oplus.systemui.notification.row.menupanel.session.WaitPressAnimPrepare;
import com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguardImpl;
import com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplus.systemui.util.NotificationUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationPopupMenuImpl extends OplusNotificationPopupMenu {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ExpandableNotificationRowControllerExtImpl";
    public final boolean allowLongPress;
    private final Context context;
    private final Lazy lockScreenExtStateController;
    private final Lazy notificationDependOnKeyguard;
    private final NotificationPanelViewController notificationPanelViewController;
    private final NotificationStackScrollLayoutController notificationStackScrollLayoutController;
    private final OverlayMenuNotificationActions overlayMenuActions;
    private final OverlayMenuSessionController overlayMenuSession;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.OplusNotificationPopupMenuImpl$init$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ExpandableNotificationRow.LongPressListener {
        public /* synthetic */ ExpandableNotificationRow $row;
        public /* synthetic */ OplusNotificationPopupMenuImpl this$0;

        @Override // com.android.systemui.statusbar.notification.row.ExpandableNotificationRow.LongPressListener
        public final boolean onLongPress(ExpandableNotificationRow expandableNotificationRow, int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem) {
            OplusNotificationEntryEx ex;
            OplusNotificationEntryEx ex2;
            OplusNotificationPopupMenuImpl oplusNotificationPopupMenuImpl = this.this$0;
            boolean z = NotificationStatisticUtil.sIsSwipeLeftToShowMenu;
            ExpandableNotificationRow expandableNotificationRow2 = this.$row;
            String encryptionKey = null;
            if (z) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    NotificationEntry entry = expandableNotificationRow2.getEntry();
                    if (entry != null && (ex = entry.getEx()) != null) {
                        encryptionKey = ex.getEncryptionKey();
                    }
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("click setting icon onLongPress-- ", encryptionKey, "ExpandableNotificationRowControllerExtImpl-->", "SystemUi--Notification");
                }
                OplusNotificationPopupMenuImpl.access$recordRowLongPress(oplusNotificationPopupMenuImpl, expandableNotificationRow2);
                oplusNotificationPopupMenuImpl.tryShowPopupMenu(expandableNotificationRow2, false);
                return true;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                NotificationEntry entry2 = expandableNotificationRow2.getEntry();
                if (entry2 != null && (ex2 = entry2.getEx()) != null) {
                    encryptionKey = ex2.getEncryptionKey();
                }
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onLongPress-- ", encryptionKey, "ExpandableNotificationRowControllerExtImpl-->", "SystemUi--Notification");
            }
            OplusNotificationPopupMenuImpl.access$recordRowLongPress(oplusNotificationPopupMenuImpl, expandableNotificationRow2);
            oplusNotificationPopupMenuImpl.tryShowPopupMenu(expandableNotificationRow2, true);
            return true;
        }
    }

    /* renamed from: $r8$lambda$S_l-o1K5jyinArO5UwK-GT--Jl4, reason: not valid java name */
    public static Unit m10334$r8$lambda$S_lo1K5jyinArO5UwKGTJl4(OplusNotificationPopupMenuImpl oplusNotificationPopupMenuImpl, OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0) {
        if (oplusNotificationPopupMenuImpl.statusBarStateController.getState() != 1) {
            oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: $r8$lambda$h3aPOJetDbshPOpkWDWb4v-WNvo, reason: not valid java name */
    public static boolean m10335$r8$lambda$h3aPOJetDbshPOpkWDWb4vWNvo(OplusNotificationPopupMenuImpl oplusNotificationPopupMenuImpl, ExpandableNotificationRow expandableNotificationRow, Ref$ObjectRef ref$ObjectRef, OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2, int i) {
        OverlayMenuNotificationActions overlayMenuNotificationActions = oplusNotificationPopupMenuImpl.overlayMenuActions;
        T t = ref$ObjectRef.element;
        return overlayMenuNotificationActions.handleItemClick(expandableNotificationRow, (t == 0 ? null : (OverlayMenuSessionRequest) t).getItems(), i, oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2);
    }

    public static Unit $r8$lambda$wUVF2Ixub1VO_nR6fzx0G3onhEk(OplusNotificationPopupMenuImpl oplusNotificationPopupMenuImpl) {
        NotificationListContainer notificationListContainer = oplusNotificationPopupMenuImpl.notificationStackScrollLayoutController.getNotificationListContainer();
        NotificationSwipeActionHelper swipeActionHelper = notificationListContainer != null ? notificationListContainer.getSwipeActionHelper() : null;
        OverlayMenuPrepareKt.resetExposedMenuView(swipeActionHelper instanceof NotificationSwipeHelper ? (NotificationSwipeHelper) swipeActionHelper : null);
        oplusNotificationPopupMenuImpl.notificationStackScrollLayoutController.mView.setOverScrollAmount(0.0f, true, true, true);
        return Unit.INSTANCE;
    }

    public OplusNotificationPopupMenuImpl(Context context, Lazy lazy, boolean z, StatusBarStateController statusBarStateController, NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationPanelViewController notificationPanelViewController, Lazy lazy2, OverlayMenuSessionController overlayMenuSessionController, OverlayMenuNotificationActions overlayMenuNotificationActions) {
        this.context = context;
        this.notificationDependOnKeyguard = lazy;
        this.allowLongPress = z;
        this.statusBarStateController = statusBarStateController;
        this.notificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.notificationPanelViewController = notificationPanelViewController;
        this.lockScreenExtStateController = lazy2;
        this.overlayMenuSession = overlayMenuSessionController;
        this.overlayMenuActions = overlayMenuNotificationActions;
    }

    public static final void access$recordRowLongPress(OplusNotificationPopupMenuImpl oplusNotificationPopupMenuImpl, ExpandableNotificationRow expandableNotificationRow) {
        String str;
        if (NotificationStatisticUtil.sIsSwipeLeftToShowMenu) {
            NotificationStatisticUtil.setSwipeLeftToShowMenu(false);
            str = "right_menu_settings";
        } else {
            str = "long_press";
        }
        boolean z = expandableNotificationRow.mIsHeadsUp;
        Context context = oplusNotificationPopupMenuImpl.context;
        if (z) {
            NotificationStatisticUtil.collectNotificationMenuEvent(context, expandableNotificationRow.getEntry(), "", str, 1000);
        } else {
            NotificationStatisticUtil.collectNotificationMenuEvent(context, expandableNotificationRow.getEntry(), "", str, oplusNotificationPopupMenuImpl.statusBarStateController.getState());
        }
    }

    public final boolean getAllowLongPress() {
        return this.allowLongPress;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.oplus.systemui.notification.row.OplusNotificationPopupMenu
    public void init(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow) {
        super.init(notificationEntry, expandableNotificationRow);
        if (this.allowLongPress) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$row = expandableNotificationRow;
            VarHandle.storeStoreFence();
            expandableNotificationRow.setLongPressListener(anonymousClass1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [T, com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionRequest, java.lang.Object] */
    public final void tryShowPopupMenu(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        NotificationShadeWindowView notificationShadeWindowView;
        StatusBarNotification sbn;
        AlphaState rowAlpha;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        int i = 1;
        if (expandableNotificationRow.mIsSummaryWithChildren && (oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx) != null && ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).isOriginConversation()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "ExpandableNotificationRowControllerExtImpl-->tryShowPopupMenu-- isOriginConversation");
            }
            expandableNotificationRow.mExpandClickListener.onClick(expandableNotificationRow);
            return;
        }
        if (this.overlayMenuSession.isShowing()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "ExpandableNotificationRowControllerExtImpl-->canShowPopupMenu--Panel isShowing!");
            }
        } else if (expandableNotificationRow.isChildInGroup() && !expandableNotificationRow.isGroupExpanded()) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "canShowPopupMenu-- isChildInGroup and is not group expanded, ignore longPress!", null, 8);
        } else if (expandableNotificationRow.mExpandAnimationRunning) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "canShowPopupMenu-- isExpandAnimationRunning, ignore longPress!", null, 8);
        } else if (expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.isGroupExpanded() && expandableNotificationRow.getAttachedChildren().size() > 1) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "canShowPopupMenu-- isSummaryWithChildren, ignore longPress!", null, 8);
        } else {
            RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(expandableNotificationRow);
            if (((rowAnimationStateEx == null || (rowAlpha = ((RowAnimationStateExImpl) rowAnimationStateEx).getRowAlpha(null)) == null) ? 1.0f : rowAlpha.getAlpha()) < 1.0f) {
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "canShowPopupMenu-- row animationStateEx alpha < 1, ignore longPress!", null, 8);
            } else {
                NotificationCenterHelper notificationCenterHelper = (NotificationCenterHelper) DependencyEx.sDependency.getDependency(NotificationCenterHelper.class);
                Context context = this.context;
                NotificationEntry entry = expandableNotificationRow.getEntry();
                if (!notificationCenterHelper.isNoPopmenuByPkg(context, (entry == null || (sbn = entry.getSbn()) == null) ? null : sbn.getPackageName())) {
                    CentralSurfaces centralSurfaces = this.notificationPanelViewController.mCentralSurfaces;
                    if (centralSurfaces != null && (notificationShadeWindowView = centralSurfaces.getNotificationShadeWindowView()) != null) {
                        NotificationUtil.sendCancelMotionEvent(notificationShadeWindowView, " tryShowPopupMenu");
                    }
                    int i2 = 0;
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0(i2);
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    if (expandableNotificationRow.mIsHeadsUp && expandableNotificationRow.mPinnedStatus.isPinned()) {
                        expandableNotificationRow.mRowEx.setBoostFrameRate(true);
                    }
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1(i2);
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1.f$0 = this;
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1.f$1 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2(i2);
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2.f$0 = ref$ObjectRef;
                    VarHandle.storeStoreFence();
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3(0);
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3.f$0 = ref$ObjectRef;
                    VarHandle.storeStoreFence();
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda32 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3(1);
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda32.f$0 = ref$ObjectRef;
                    VarHandle.storeStoreFence();
                    OverlayMenuHost overlayMenuHostFromKeyguardShowing = OverlayMenuHost.Companion.fromKeyguardShowing(((NotificationDependOnKeyguardImpl) ((NotificationDependOnKeyguard) this.notificationDependOnKeyguard.get())).isKeyguardShowing());
                    Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                    OverlayMenuTrack overlayMenuTrack = OverlayMenuTrack.NOTIFICATION;
                    OverlayMenuPlacement overlayMenuPlacement = (expandableNotificationRow.mPinnedStatus.isPinned() || expandableNotificationRow.mIsHeadsUp) ? OverlayMenuPlacement.BANNER : OverlayMenuPlacement.SHADE;
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda6 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda6 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda6();
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda6.f$0 = this;
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda6.f$1 = expandableNotificationRow;
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda6.f$2 = ref$ObjectRef2;
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda6.f$3 = oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2;
                    VarHandle.storeStoreFence();
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda7 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda7 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda7();
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda7.f$0 = oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda32;
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda7.f$1 = oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1;
                    VarHandle.storeStoreFence();
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda12 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1(i);
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda12.f$0 = this;
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda12.f$1 = oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda13 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1(2);
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda13.f$0 = oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1;
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda13.f$1 = oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda3;
                    VarHandle.storeStoreFence();
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda02 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0(i);
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda02.f$0 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    ?? overlayMenuSessionRequest = new OverlayMenuSessionRequest(overlayMenuTrack, (View) expandableNotificationRow, overlayMenuPlacement, overlayMenuHostFromKeyguardShowing, (Function1) oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda6, (Function1) oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda7, (Function0) oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda12, false, (Function0) oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda13, oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda02, 1152);
                    ref$ObjectRef2.element = overlayMenuSessionRequest;
                    CentralSurfaces centralSurfaces2 = this.notificationPanelViewController.mCentralSurfaces;
                    NotificationShadeWindowView notificationShadeWindowView2 = centralSurfaces2 != null ? centralSurfaces2.getNotificationShadeWindowView() : null;
                    List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    listCreateListBuilder.add(new CancelTouchPrepare(notificationShadeWindowView2, " tryShowPopupMenu"));
                    listCreateListBuilder.add(new MetaBallBlendPrepare(expandableNotificationRow));
                    if (this.statusBarStateController.getState() == 1) {
                        listCreateListBuilder.add(new GotoLockShadePrepare((ILockScreenExtStateController) this.lockScreenExtStateController.get(), oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0));
                    } else if (z && (ScrimUtil.isMiddleOrHighAnimLevel(this.context, false) || ScrimUtil.isBPAnimLevel(false))) {
                        listCreateListBuilder.add(new WaitPressAnimPrepare(expandableNotificationRow));
                    }
                    listCreateListBuilder.add(new WaitNsslAnimPrepare(this.notificationStackScrollLayoutController.getView()));
                    OverlayMenuPrepareChain overlayMenuPrepareChain = new OverlayMenuPrepareChain(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
                    OverlayMenuNotificationActions overlayMenuNotificationActions = this.overlayMenuActions;
                    OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda22 = new OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda2(1);
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda22.f$0 = overlayMenuSessionRequest;
                    VarHandle.storeStoreFence();
                    if (this.overlayMenuSession.requestShow(overlayMenuSessionRequest, new OverlayMenuPrepareAll(CollectionsKt__CollectionsKt.listOf((Object[]) new OverlayMenuPrepare[]{overlayMenuPrepareChain, overlayMenuNotificationActions.createItemsPrepare(expandableNotificationRow, oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda22)})))) {
                        return;
                    }
                    oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
                    return;
                }
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "canShowPopupMenu--pkg is in blacklist ", null, 8);
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "ExpandableNotificationRowControllerExtImpl-->tryShowPopupMenu-- can not show!");
        }
    }
}
