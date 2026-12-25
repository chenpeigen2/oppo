package com.oplus.systemui;

import android.content.Context;
import android.view.MotionEvent;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.OplusExpandHelperEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.material.GroupSlideExpandParams;
import com.oplus.systemui.notification.material.NotificationSpotLightDelegate;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusExpandHelperExImpl extends OplusExpandHelperEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusExpandHelperExImpl";
    private final Context context;
    public boolean expandTriggeredFlag;
    public int groupSlideExpandThreshold;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusExpandHelperExImpl(Context context) {
        this.context = context;
    }

    private final int getGroupSlideExpandThreshold() {
        GroupSlideExpandParams.Companion companion = GroupSlideExpandParams.Companion;
        return companion.isOliveDebugMode() ? MathKt.roundToInt(companion.getSlideExpandThreshold(this.context) * this.context.getResources().getDisplayMetrics().density) : this.groupSlideExpandThreshold;
    }

    private final float getGroupSlideExpandVelocityThreshold() {
        return GroupSlideExpandParams.Companion.getSlideExpandVelocityThreshold(this.context);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.OplusExpandHelperEx
    public int getKeepRowExpandDifferenceSize() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.pull_down_keep_row_expand_difference_size);
    }

    @Override // com.android.systemui.OplusExpandHelperEx
    public void init(Context context) {
        GroupSlideExpandParams.Companion.init(context);
        this.groupSlideExpandThreshold = context.getResources().getDimensionPixelSize(R.dimen.notification_pull_expand_threshold);
    }

    @Override // com.android.systemui.OplusExpandHelperEx
    public void initDimens(Context context) {
        this.groupSlideExpandThreshold = context.getResources().getDimensionPixelSize(R.dimen.notification_pull_expand_threshold);
    }

    @Override // com.android.systemui.OplusExpandHelperEx
    public final boolean isExpandTriggered() {
        return this.expandTriggeredFlag;
    }

    @Override // com.android.systemui.OplusExpandHelperEx
    public final void resetExpandTriggerFlag() {
        this.expandTriggeredFlag = false;
    }

    @Override // com.android.systemui.OplusExpandHelperEx
    public void triggerExpand(ExpandableView expandableView, MotionEvent motionEvent, float f, float f2, float f3, String str) {
        if (!this.expandTriggeredFlag && (expandableView instanceof ExpandableNotificationRow)) {
            float fAbs = Math.abs(motionEvent.getRawY() - f2);
            if (fAbs < Math.abs(motionEvent.getRawX() - f)) {
                return;
            }
            boolean z = false;
            boolean z2 = fAbs >= ((float) getGroupSlideExpandThreshold());
            boolean z3 = f3 >= getGroupSlideExpandVelocityThreshold();
            if (z2 || z3) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                boolean z4 = expandableNotificationRow.mIsSummaryWithChildren;
                boolean z5 = z4 && !expandableNotificationRow.mChildrenExpanded;
                if (!z4 && !expandableNotificationRow.isExpanded(false)) {
                    z = true;
                }
                if (z5 || z) {
                    String key = expandableNotificationRow.getKey();
                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("oplus pull expand source=", str, " distanceTriggered=", z2, " velocityTriggered=");
                    sbM.append(z3);
                    sbM.append(" key=");
                    sbM.append(key);
                    LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
                    expandableNotificationRow.mExpandClickListener.onClick(expandableNotificationRow);
                    this.expandTriggeredFlag = true;
                }
                if (z5) {
                    NotificationSpotLightDelegate.Companion.suppressUntilPointerUp(expandableView, true);
                }
            }
        }
    }
}
