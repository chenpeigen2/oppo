package com.oplus.systemui.statusbar.seeding;

import android.app.Notification;
import android.content.Context;
import android.os.Process;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.oplus.systemui.statusbar.notification.livealert.data.interactor.OplusLiveAlertNotificationOptions;
import com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LiveAlertChipModel {
    public static final Companion Companion = new Companion();
    private static final Gson GSON = new Gson();
    private static final String NOTIFICATION_CHANNELID = "live_alert";
    private static final String PKG_NAME = "com.android.systemui";
    private static final String TAG = "LiveAlertChipModel";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CastToOtherDeviceChipModel extends LiveAlertChipModel {
        private final OplusLiveAlertViewModel.OplusChipType chipType;
        private final OngoingActivityChipModel model;

        public CastToOtherDeviceChipModel(OplusLiveAlertViewModel.OplusChipType oplusChipType, OngoingActivityChipModel ongoingActivityChipModel) {
            this.chipType = oplusChipType;
            this.model = ongoingActivityChipModel;
        }

        public final OplusLiveAlertViewModel.OplusChipType component1() {
            return this.chipType;
        }

        public final OngoingActivityChipModel component2() {
            return this.model;
        }

        public final CastToOtherDeviceChipModel copy(OplusLiveAlertViewModel.OplusChipType oplusChipType, OngoingActivityChipModel ongoingActivityChipModel) {
            return new CastToOtherDeviceChipModel(oplusChipType, ongoingActivityChipModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CastToOtherDeviceChipModel)) {
                return false;
            }
            CastToOtherDeviceChipModel castToOtherDeviceChipModel = (CastToOtherDeviceChipModel) obj;
            return this.chipType == castToOtherDeviceChipModel.chipType && Intrinsics.areEqual(this.model, castToOtherDeviceChipModel.model);
        }

        @Override // com.oplus.systemui.statusbar.seeding.LiveAlertChipModel
        public OplusLiveAlertViewModel.OplusChipType getChipType() {
            return this.chipType;
        }

        @Override // com.oplus.systemui.statusbar.seeding.LiveAlertChipModel
        public OngoingActivityChipModel getModel() {
            return this.model;
        }

        public final int hashCode() {
            return this.model.hashCode() + (this.chipType.hashCode() * 31);
        }

        public String toString() {
            return "CastToOtherDeviceChipModel(chipType=" + this.chipType + ", model=" + this.model + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LiveAlertSbnChipModel {
        private final OngoingActivityChipModel mode;
        private final StatusBarNotification sbn;

        public LiveAlertSbnChipModel(StatusBarNotification statusBarNotification, OngoingActivityChipModel ongoingActivityChipModel) {
            this.sbn = statusBarNotification;
            this.mode = ongoingActivityChipModel;
        }

        public final StatusBarNotification component1() {
            return this.sbn;
        }

        public final OngoingActivityChipModel component2() {
            return this.mode;
        }

        public final LiveAlertSbnChipModel copy(StatusBarNotification statusBarNotification, OngoingActivityChipModel ongoingActivityChipModel) {
            return new LiveAlertSbnChipModel(statusBarNotification, ongoingActivityChipModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveAlertSbnChipModel)) {
                return false;
            }
            LiveAlertSbnChipModel liveAlertSbnChipModel = (LiveAlertSbnChipModel) obj;
            return Intrinsics.areEqual(this.sbn, liveAlertSbnChipModel.sbn) && Intrinsics.areEqual(this.mode, liveAlertSbnChipModel.mode);
        }

        public final OngoingActivityChipModel getMode() {
            return this.mode;
        }

        public final StatusBarNotification getSbn() {
            return this.sbn;
        }

        public final int hashCode() {
            StatusBarNotification statusBarNotification = this.sbn;
            return this.mode.hashCode() + ((statusBarNotification == null ? 0 : statusBarNotification.hashCode()) * 31);
        }

        public String toString() {
            return "LiveAlertSbnChipModel(sbn=" + this.sbn + ", mode=" + this.mode + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScreenRecordChipModel extends LiveAlertChipModel {
        private final OplusLiveAlertViewModel.OplusChipType chipType;
        private final OngoingActivityChipModel model;

        public ScreenRecordChipModel(OplusLiveAlertViewModel.OplusChipType oplusChipType, OngoingActivityChipModel ongoingActivityChipModel) {
            this.chipType = oplusChipType;
            this.model = ongoingActivityChipModel;
        }

        public final OplusLiveAlertViewModel.OplusChipType component1() {
            return this.chipType;
        }

        public final OngoingActivityChipModel component2() {
            return this.model;
        }

        public final ScreenRecordChipModel copy(OplusLiveAlertViewModel.OplusChipType oplusChipType, OngoingActivityChipModel ongoingActivityChipModel) {
            return new ScreenRecordChipModel(oplusChipType, ongoingActivityChipModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ScreenRecordChipModel)) {
                return false;
            }
            ScreenRecordChipModel screenRecordChipModel = (ScreenRecordChipModel) obj;
            return this.chipType == screenRecordChipModel.chipType && Intrinsics.areEqual(this.model, screenRecordChipModel.model);
        }

        @Override // com.oplus.systemui.statusbar.seeding.LiveAlertChipModel
        public OplusLiveAlertViewModel.OplusChipType getChipType() {
            return this.chipType;
        }

        @Override // com.oplus.systemui.statusbar.seeding.LiveAlertChipModel
        public OngoingActivityChipModel getModel() {
            return this.model;
        }

        public final int hashCode() {
            return this.model.hashCode() + (this.chipType.hashCode() * 31);
        }

        public String toString() {
            return "ScreenRecordChipModel(chipType=" + this.chipType + ", model=" + this.model + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShareToAppChipModel extends LiveAlertChipModel {
        private final OplusLiveAlertViewModel.OplusChipType chipType;
        private final OngoingActivityChipModel model;

        public ShareToAppChipModel(OplusLiveAlertViewModel.OplusChipType oplusChipType, OngoingActivityChipModel ongoingActivityChipModel) {
            this.chipType = oplusChipType;
            this.model = ongoingActivityChipModel;
        }

        public final OplusLiveAlertViewModel.OplusChipType component1() {
            return this.chipType;
        }

        public final OngoingActivityChipModel component2() {
            return this.model;
        }

        public final ShareToAppChipModel copy(OplusLiveAlertViewModel.OplusChipType oplusChipType, OngoingActivityChipModel ongoingActivityChipModel) {
            return new ShareToAppChipModel(oplusChipType, ongoingActivityChipModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShareToAppChipModel)) {
                return false;
            }
            ShareToAppChipModel shareToAppChipModel = (ShareToAppChipModel) obj;
            return this.chipType == shareToAppChipModel.chipType && Intrinsics.areEqual(this.model, shareToAppChipModel.model);
        }

        @Override // com.oplus.systemui.statusbar.seeding.LiveAlertChipModel
        public OplusLiveAlertViewModel.OplusChipType getChipType() {
            return this.chipType;
        }

        @Override // com.oplus.systemui.statusbar.seeding.LiveAlertChipModel
        public OngoingActivityChipModel getModel() {
            return this.model;
        }

        public final int hashCode() {
            return this.model.hashCode() + (this.chipType.hashCode() * 31);
        }

        public String toString() {
            return "ShareToAppChipModel(chipType=" + this.chipType + ", model=" + this.model + ")";
        }
    }

    private final void setLiverAlertNotificationOption(Notification notification) {
        if (notification != null) {
            try {
                notification.extras.putString("oplusLiveAlertOptions", GSON.toJson(new OplusLiveAlertNotificationOptions(true, "com.android.systemui", 0, CollectionsKt__CollectionsKt.arrayListOf(8), CollectionsKt__CollectionsKt.arrayListOf(8), null)));
            } catch (JsonIOException e) {
                LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, "entryToLiveAlert failed: " + e, null, 8);
            }
        }
    }

    public final StatusBarNotification createStatusBarNotification(Notification notification, UserHandle userHandle) {
        return new StatusBarNotification("com.android.systemui", "com.android.systemui", getChipType().getValue(), getChipType().name(), Process.myUid(), Process.myPid(), notification, userHandle, "", System.currentTimeMillis());
    }

    public abstract OplusLiveAlertViewModel.OplusChipType getChipType();

    public abstract OngoingActivityChipModel getModel();

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.service.notification.StatusBarNotification toNotification(android.graphics.drawable.Icon r18, android.content.Context r19, android.os.UserHandle r20) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.seeding.LiveAlertChipModel.toNotification(android.graphics.drawable.Icon, android.content.Context, android.os.UserHandle):android.service.notification.StatusBarNotification");
    }

    public StatusBarNotification toNotification(Context context, UserHandle userHandle) {
        return createStatusBarNotification(new Notification.Builder(context, NOTIFICATION_CHANNELID).build(), userHandle);
    }
}
