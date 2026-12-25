package com.android.systemui.statusbar.notification.stack;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.TopBottomRoundness;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationRoundnessManager implements Dumpable {
    public static final SourceType DISMISS_ANIMATION = SourceType.from("DismissAnimation");
    public HashSet mAnimatedChildren;
    public List mCurrentRoundables;
    public final NotificationRoundnessManagerExt mExt;
    public boolean mIsClearAllInProgress;
    public boolean mRoundForPulsingViews;

    public NotificationRoundnessManager(DumpManager dumpManager, NotificationRoundnessManagerExt notificationRoundnessManagerExt) {
        dumpManager.registerDumpable("NotificationRoundnessManager", this);
        this.mExt = notificationRoundnessManagerExt;
        this.mCurrentRoundables = new ArrayList();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("roundForPulsingViews="), this.mRoundForPulsingViews, printWriter, "isClearAllInProgress="), this.mIsClearAllInProgress, printWriter);
    }

    public void setAnimatedChildren(HashSet<ExpandableView> hashSet) {
        this.mAnimatedChildren = hashSet;
    }

    public void setClearAllInProgress(boolean z) {
        this.mIsClearAllInProgress = z;
    }

    public final void setRoundnessForAffectedViews(List list, boolean z) {
        if (list.size() != this.mCurrentRoundables.size()) {
            return;
        }
        boolean z2 = false;
        for (int i = 0; i < list.size(); i++) {
            Roundable roundable = (Roundable) this.mCurrentRoundables.get(i);
            TopBottomRoundness topBottomRoundness = (TopBottomRoundness) list.get(i);
            if (roundable != null) {
                SourceType sourceType = DISMISS_ANIMATION;
                if (z2) {
                    roundable.requestRoundness(topBottomRoundness.getTopRoundness(), topBottomRoundness.getBottomRoundness(), sourceType, z);
                } else {
                    roundable.requestBottomRoundness(topBottomRoundness.getBottomRoundness(), sourceType, z);
                    z2 = true;
                }
            }
        }
    }

    public void setShouldRoundPulsingViews(boolean z) {
        this.mRoundForPulsingViews = z;
    }

    public void setViewsAffectedBySwipe(List<Roundable> list) {
        ArrayList arrayList = new ArrayList(this.mCurrentRoundables);
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (list.contains(arrayList.get(i2))) {
                arrayList.set(i2, null);
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Roundable roundable = (Roundable) obj;
            if (roundable != null) {
                roundable.requestRoundnessReset(DISMISS_ANIMATION);
            }
        }
        this.mCurrentRoundables = list;
    }

    public void setRoundnessForAffectedViews(float f) {
        for (Roundable roundable : this.mCurrentRoundables) {
            if (roundable != null) {
                roundable.requestRoundness(f, f, DISMISS_ANIMATION);
            }
        }
    }
}
