package com.android.systemui.statusbar.notification.collection;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusNotificationEntryEx extends OplusListEntryEx {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TAG = "OplusNotificationEntryE";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String TAG = "OplusNotificationEntryE";
    }

    default void collectNotificationInfo(boolean z, NotificationListContainer notificationListContainer, NotificationEntry notificationEntry) {
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    /* bridge */ /* synthetic */ default String getEncryptionKey() {
        return super.getEncryptionKey();
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    /* synthetic */ boolean getHasBeShowed();

    default McsInfo getMcsInfo() {
        return new McsInfo();
    }

    int getNotificationIndex();

    long getNotificationShowTime();

    int getNotifyState();

    default long getPostTime() {
        return -1L;
    }

    boolean getShowHeadsUp();

    boolean getSuppressPromotionAnimations();

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    /* bridge */ /* synthetic */ default long getUpdateTime() {
        return super.getUpdateTime();
    }

    default void onNotificationExposure(ActiveNotificationModel activeNotificationModel, NotificationVisibility[] notificationVisibilityArr) {
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);

    void setClickFromIcdf(boolean z);

    void setClose(boolean z);

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    /* synthetic */ void setHasBeShowed(boolean z);

    void setNotificationIndex(int i);

    void setNotificationShowTime(long j);

    void setNotifyState(int i);

    void setOldWrapper(boolean z);

    void setRemoveByNewComing(boolean z);

    void setShowHeadsUp(boolean z);

    void setShown(boolean z);

    void setSuppressPromotionAnimations(boolean z);

    void setSysUIHighPriority(boolean z);

    void setVisibleState(boolean z);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class McsInfo {
        private final List<Integer> hiddenIdsInGroup;
        public final boolean hideExpandButton;
        public final boolean hideTime;
        public final boolean isTopLevel;

        public McsInfo(boolean z, List<Integer> list, boolean z2, boolean z3) {
            this.isTopLevel = z;
            this.hiddenIdsInGroup = list;
            this.hideExpandButton = z2;
            this.hideTime = z3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ McsInfo copy$default(McsInfo mcsInfo, boolean z, List list, boolean z2, boolean z3, int i) {
            if ((i & 1) != 0) {
                z = mcsInfo.isTopLevel;
            }
            if ((i & 2) != 0) {
                list = mcsInfo.hiddenIdsInGroup;
            }
            if ((i & 4) != 0) {
                z2 = mcsInfo.hideExpandButton;
            }
            if ((i & 8) != 0) {
                z3 = mcsInfo.hideTime;
            }
            return mcsInfo.copy(z, list, z2, z3);
        }

        public final List<Integer> component2() {
            return this.hiddenIdsInGroup;
        }

        public final McsInfo copy(boolean z, List<Integer> list, boolean z2, boolean z3) {
            return new McsInfo(z, list, z2, z3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof McsInfo)) {
                return false;
            }
            McsInfo mcsInfo = (McsInfo) obj;
            return this.isTopLevel == mcsInfo.isTopLevel && Intrinsics.areEqual(this.hiddenIdsInGroup, mcsInfo.hiddenIdsInGroup) && this.hideExpandButton == mcsInfo.hideExpandButton && this.hideTime == mcsInfo.hideTime;
        }

        public final List<Integer> getHiddenIdsInGroup() {
            return this.hiddenIdsInGroup;
        }

        public final boolean getHideExpandButton() {
            return this.hideExpandButton;
        }

        public final boolean getHideTime() {
            return this.hideTime;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.hideTime) + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isTopLevel) * 31, 31, this.hiddenIdsInGroup), 31, this.hideExpandButton);
        }

        public String toString() {
            List<Integer> list = this.hiddenIdsInGroup;
            StringBuilder sb = new StringBuilder("McsInfo(isTopLevel=");
            sb.append(this.isTopLevel);
            sb.append(", hiddenIdsInGroup=");
            sb.append(list);
            sb.append(", hideExpandButton=");
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", hideTime=", ")", sb, this.hideExpandButton, this.hideTime);
        }

        public /* synthetic */ McsInfo() {
            this(false, CollectionsKt__CollectionsKt.emptyList(), false, false);
        }
    }
}
