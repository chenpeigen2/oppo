package com.oplus.systemui.statusbar.notification.collection;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.helper.NotificationCommHelper;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.notification.extbutton.model.NotificationExtButtonEntry;
import com.oplus.systemui.statusbar.notification.OplusRoundImageDrawable;
import com.oplus.systemui.statusbar.notification.collection.inflation.OplusHeadsUpAvalancheControl;
import com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper;
import com.oplus.systemui.statusbar.notification.util.OplusNotificationSmallIconUtil;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil$$ExternalSyntheticLambda4;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationEntryExImpl extends OplusListEntryExImpl implements OplusNotificationEntryEx {
    private static final String CLAZZ_NAME = "android.app.Notification";
    public static final Companion Companion = new Companion();
    private static final String FIELD = "creationTime";
    private static final String MCS_HEADS_UP_STAY_TIME = "mcs_headsup_stay_time";
    private static final String MCS_HIDDEN_IN_GROUP_RES_LIST = "hidden_in_group_res_list";
    private static final String MCS_IS_SINGLE_JOIN_GROUP = "is_single_join_group";
    private static final String MCS_NOTIFICATION_TYPE = "mcs_category";
    private static final String MCS_NOTIFICATION_VOIP = "voip";
    private static final String TAG = "OplusNotificationEntryE";
    private final Context context;
    private String encryptionKey;
    public int exposureFlagMask;
    public int exposureFlagValue;
    public int forceExpandedStyle;
    public int forceTopStyle;
    public boolean isClickFromIcdf;
    public boolean isClose;
    public int isMcsTop;
    public boolean isMcsVoipNotification;
    public boolean isOldWrapper;
    public boolean isShown;
    public boolean isSysUIHighPriority;
    private final NotificationKeyguardHelper keyguardHelper;
    private final KeyguardStateController keyguardStateController;
    public int mcsHeadsUpStayTime;
    private OplusNotificationEntryEx.McsInfo mcsInfo;
    private NotificationExtButtonEntry notificationExtButtonEntry;
    public int notificationIndex;
    public long notificationShowTime;
    public int notifyState;
    private final OplusHeadsUpAvalancheControl oplusAvalanche;
    private Drawable oplusLabel;
    private OplusRoundImageDrawable oplusMcsBg;
    private Drawable oplusMcsIconRes;
    public long postTime;
    public boolean showHeadsUp;
    private final StatusBarStateController statusBarStateController;
    public boolean suppressPromotionAnimations;
    public long updateTime;
    public int useAppIconForSmallIcon;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusNotificationEntryExImpl(Context context, NotificationKeyguardHelper notificationKeyguardHelper, KeyguardStateController keyguardStateController, StatusBarStateController statusBarStateController, OplusHeadsUpAvalancheControl oplusHeadsUpAvalancheControl) {
        super(context);
        this.context = context;
        this.keyguardHelper = notificationKeyguardHelper;
        this.keyguardStateController = keyguardStateController;
        this.statusBarStateController = statusBarStateController;
        this.oplusAvalanche = oplusHeadsUpAvalancheControl;
        this.notifyState = -1;
        this.notificationIndex = -1;
        this.forceExpandedStyle = -1;
        this.forceTopStyle = -1;
        this.encryptionKey = "";
        this.postTime = -1L;
        this.useAppIconForSmallIcon = -1;
        this.mcsInfo = new OplusNotificationEntryEx.McsInfo();
        this.mcsHeadsUpStayTime = -1;
        this.isMcsTop = -1;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void collectNotificationInfo(boolean z, NotificationListContainer notificationListContainer, NotificationEntry notificationEntry) {
        if (notificationListContainer == null || notificationEntry == null) {
            return;
        }
        setVisibleState(z);
        ViewGroup viewParentForNotification = notificationListContainer.getViewParentForNotification();
        setNotificationIndex(viewParentForNotification != null ? viewParentForNotification.indexOfChild(notificationEntry.getRow()) : -1);
    }

    @Override // com.oplus.systemui.statusbar.notification.collection.OplusListEntryExImpl, com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    public String getEncryptionKey() {
        return this.encryptionKey;
    }

    public final int getForceExpandedStyle() {
        return this.forceExpandedStyle;
    }

    public final int getForceTopStyle() {
        return this.forceTopStyle;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public OplusNotificationEntryEx.McsInfo getMcsInfo() {
        return this.mcsInfo;
    }

    public final NotificationExtButtonEntry getNotificationExtButtonEntry() {
        return this.notificationExtButtonEntry;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public int getNotificationIndex() {
        return this.notificationIndex;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public long getNotificationShowTime() {
        return this.notificationShowTime;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public int getNotifyState() {
        return this.notifyState;
    }

    public final Drawable getOplusLabel() {
        return this.oplusLabel;
    }

    public final OplusRoundImageDrawable getOplusMcsBg() {
        return this.oplusMcsBg;
    }

    public final Drawable getOplusMcsIconRes() {
        return this.oplusMcsIconRes;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public long getPostTime() {
        long postTime;
        StatusBarNotification sbn;
        if (this.postTime != Long.MAX_VALUE) {
            if (shouldResetPostTime()) {
                postTime = 0;
            } else {
                NotificationEntry notificationEntry = (NotificationEntry) getBase();
                postTime = (notificationEntry == null || (sbn = notificationEntry.getSbn()) == null) ? -1L : sbn.getPostTime();
            }
            this.postTime = postTime;
        }
        return this.postTime;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public boolean getShowHeadsUp() {
        return this.showHeadsUp;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public boolean getSuppressPromotionAnimations() {
        return this.suppressPromotionAnimations;
    }

    @Override // com.oplus.systemui.statusbar.notification.collection.OplusListEntryExImpl, com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    public long getUpdateTime() {
        OplusNotificationEntryEx ex;
        NotificationEntry notificationEntry = (NotificationEntry) getBase();
        if (notificationEntry == null) {
            return 0L;
        }
        NotificationEntry representativeEntry = notificationEntry.getRepresentativeEntry();
        return (representativeEntry == null || (ex = representativeEntry.getEx()) == null) ? this.updateTime : ex == this ? this.updateTime : ex.getUpdateTime();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl.init():void");
    }

    public final void onExposure(int i) {
        int i2;
        StatusBarNotification sbn;
        Notification notification;
        StatusBarNotification sbn2;
        StatusBarNotification sbn3;
        Notification notification2;
        StatusBarNotification sbn4;
        ExpandableNotificationRow row;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        StatusBarNotification sbn5;
        Notification notification3;
        StatusBarNotification sbn6;
        int i3 = i | this.exposureFlagMask;
        this.exposureFlagMask = i3;
        int i4 = this.exposureFlagValue;
        if ((i4 & i3) != i3) {
            int i5 = i3 & (~i4);
            boolean shouldEncrypted = false;
            if ((i5 & 4) == 4) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    StringBuilder sb = new StringBuilder("OplusNotificationEntryE-->");
                    NotificationEntry notificationEntry = (NotificationEntry) getBase();
                    String key = (notificationEntry == null || (sbn6 = notificationEntry.getSbn()) == null) ? null : sbn6.getKey();
                    NotificationEntry notificationEntry2 = (NotificationEntry) getBase();
                    ExifInterface$$ExternalSyntheticOutline1.m(sb, "expose: " + key + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + ((notificationEntry2 == null || (sbn5 = notificationEntry2.getSbn()) == null || (notification3 = sbn5.getNotification()) == null) ? null : Integer.valueOf(notification3.describeContents())) + ", 4 ", "SystemUi--Notification");
                }
                i2 = 1;
            } else if ((i5 & 2) == 2) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    StringBuilder sb2 = new StringBuilder("OplusNotificationEntryE-->");
                    NotificationEntry notificationEntry3 = (NotificationEntry) getBase();
                    String key2 = (notificationEntry3 == null || (sbn4 = notificationEntry3.getSbn()) == null) ? null : sbn4.getKey();
                    NotificationEntry notificationEntry4 = (NotificationEntry) getBase();
                    ExifInterface$$ExternalSyntheticOutline1.m(sb2, "expose: " + key2 + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + ((notificationEntry4 == null || (sbn3 = notificationEntry4.getSbn()) == null || (notification2 = sbn3.getNotification()) == null) ? null : Integer.valueOf(notification2.describeContents())) + ", 2 ", "SystemUi--Notification");
                }
                i2 = 1000;
            } else if ((i5 & 8) == 8) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    StringBuilder sb3 = new StringBuilder("OplusNotificationEntryE-->");
                    NotificationEntry notificationEntry5 = (NotificationEntry) getBase();
                    String key3 = (notificationEntry5 == null || (sbn2 = notificationEntry5.getSbn()) == null) ? null : sbn2.getKey();
                    NotificationEntry notificationEntry6 = (NotificationEntry) getBase();
                    ExifInterface$$ExternalSyntheticOutline1.m(sb3, "expose: " + key3 + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + ((notificationEntry6 == null || (sbn = notificationEntry6.getSbn()) == null || (notification = sbn.getNotification()) == null) ? null : Integer.valueOf(notification.describeContents())) + ", 8 ", "SystemUi--Notification");
                }
                i2 = 0;
            } else {
                i2 = -1;
            }
            if (i2 != -1) {
                long jCurrentTimeMillis = getNotificationShowTime() <= 0 ? System.currentTimeMillis() : getNotificationShowTime();
                NotificationEntry notificationEntry7 = (NotificationEntry) getBase();
                if (notificationEntry7 != null && (row = notificationEntry7.getRow()) != null && (oplusExpandableNotificationRowEx = row.mRowEx) != null) {
                    shouldEncrypted = oplusExpandableNotificationRowEx.getShouldEncrypted();
                }
                Context context = this.context;
                NotificationEntry notificationEntry8 = (NotificationEntry) getBase();
                StatusBarNotification sbn7 = notificationEntry8 != null ? notificationEntry8.getSbn() : null;
                Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
                ThreadManager threadManager = ThreadManager.getInstance();
                NotificationStatisticUtil$$ExternalSyntheticLambda4 notificationStatisticUtil$$ExternalSyntheticLambda4 = new NotificationStatisticUtil$$ExternalSyntheticLambda4();
                notificationStatisticUtil$$ExternalSyntheticLambda4.f$0 = context;
                notificationStatisticUtil$$ExternalSyntheticLambda4.f$1 = sbn7;
                notificationStatisticUtil$$ExternalSyntheticLambda4.f$2 = i2;
                notificationStatisticUtil$$ExternalSyntheticLambda4.f$3 = shouldEncrypted;
                notificationStatisticUtil$$ExternalSyntheticLambda4.f$4 = jCurrentTimeMillis;
                VarHandle.storeStoreFence();
                threadManager.postInThread(notificationStatisticUtil$$ExternalSyntheticLambda4);
            }
            this.exposureFlagValue |= this.exposureFlagMask;
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void onNotificationExposure(ActiveNotificationModel activeNotificationModel, NotificationVisibility[] notificationVisibilityArr) {
        ExpandableNotificationRow row;
        ExpandableNotificationRow row2;
        if (activeNotificationModel.getRow() != null && (((row = activeNotificationModel.getRow()) == null || row.getClipBottomAmount() != 0) && (row2 = activeNotificationModel.getRow()) != null && !row2.isGroupExpanded())) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusNotificationEntryE-->In the folded state, if the sub-notification has a clip bottom amount, it will not be drawn on the UI");
                return;
            }
            return;
        }
        String key = activeNotificationModel.getKey();
        for (NotificationVisibility notificationVisibility : notificationVisibilityArr) {
            if (notificationVisibility.visible && Intrinsics.areEqual(notificationVisibility.key, key)) {
                if (notificationVisibility.location != NotificationVisibility.NotificationLocation.LOCATION_FIRST_HEADS_UP) {
                    onExposure(this.statusBarStateController.getState() == 1 ? 4 : 8);
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusNotificationEntryE-->kecf onNotificationExposure banner");
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setClickFromIcdf(boolean z) {
        this.isClickFromIcdf = z;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setClose(boolean z) {
        this.isClose = z;
    }

    public final void setForceExpandedStyle(int i) {
        this.forceExpandedStyle = i;
    }

    public final void setForceTopStyle(int i) {
        this.forceTopStyle = i;
    }

    public final void setHeadsUpEnd() {
        NotificationEntry notificationEntry = (NotificationEntry) getBase();
        if (notificationEntry != null) {
            this.oplusAvalanche.endEntry(notificationEntry);
        }
    }

    public final void setNotificationExtButtonEntry(NotificationExtButtonEntry notificationExtButtonEntry) {
        this.notificationExtButtonEntry = notificationExtButtonEntry;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setNotificationIndex(int i) {
        this.notificationIndex = i;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setNotificationShowTime(long j) {
        this.notificationShowTime = j;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setNotifyState(int i) {
        this.notifyState = i;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setOldWrapper(boolean z) {
        this.isOldWrapper = z;
    }

    public final void setOplusLabel(Drawable drawable) {
        this.oplusLabel = drawable;
    }

    public final void setOplusMcsBg(OplusRoundImageDrawable oplusRoundImageDrawable) {
        this.oplusMcsBg = oplusRoundImageDrawable;
        this.mcsInfo = OplusNotificationEntryEx.McsInfo.copy$default(this.mcsInfo, false, null, oplusRoundImageDrawable != null, oplusRoundImageDrawable != null, 3);
    }

    public final void setOplusMcsIconRes(Drawable drawable) {
        this.oplusMcsIconRes = drawable;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setRemoveByNewComing(boolean z) {
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setShowHeadsUp(boolean z) {
        this.showHeadsUp = z;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setShown(boolean z) {
        this.isShown = z;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setSuppressPromotionAnimations(boolean z) {
        this.suppressPromotionAnimations = z;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setSysUIHighPriority(boolean z) {
        this.isSysUIHighPriority = z;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx
    public void setVisibleState(boolean z) {
    }

    public final boolean shouldResetPostTime() {
        StatusBarNotification sbn;
        boolean z = ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing;
        boolean z2 = this.statusBarStateController.getState() == 1;
        NotificationEntry notificationEntry = (NotificationEntry) getBase();
        return (((((notificationEntry == null || (sbn = notificationEntry.getSbn()) == null) ? 0L : sbn.getPostTime()) > (NotificationCommHelper.Companion.getInstance().getLastGoKeyguardTime() - 10000) ? 1 : (((notificationEntry == null || (sbn = notificationEntry.getSbn()) == null) ? 0L : sbn.getPostTime()) == (NotificationCommHelper.Companion.getInstance().getLastGoKeyguardTime() - 10000) ? 0 : -1)) < 0) && z) || (z2 && !z);
    }

    public final boolean useAppIconForSmallIcon() {
        StatusBarNotification sbn;
        if (this.useAppIconForSmallIcon == -1) {
            NotificationEntry notificationEntry = (NotificationEntry) getBase();
            this.useAppIconForSmallIcon = OplusNotificationSmallIconUtil.useAppIconForSmallIcon((notificationEntry == null || (sbn = notificationEntry.getSbn()) == null) ? null : sbn.getNotification()) ? 1 : 0;
        }
        return this.useAppIconForSmallIcon > 0;
    }
}
