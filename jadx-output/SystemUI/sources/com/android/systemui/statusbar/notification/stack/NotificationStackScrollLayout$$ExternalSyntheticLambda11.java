package com.android.systemui.statusbar.notification.stack;

import android.graphics.Rect;
import android.util.IndentingPrintWriter;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.io.PrintWriter;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda11 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayout f$0;
    public /* synthetic */ IndentingPrintWriter f$1;
    public /* synthetic */ String[] f$2;

    @Override // java.lang.Runnable
    public final void run() {
        Rect outlineRect;
        int i;
        int i2;
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        PrintWriter printWriter = this.f$1;
        String[] strArr = this.f$2;
        int i3 = NotificationStackScrollLayout.$r8$clinit;
        int childCount = notificationStackScrollLayout.getChildCount();
        printWriter.println("Number of children: " + childCount);
        printWriter.println();
        for (int i4 = 0; i4 < childCount; i4++) {
            ExpandableView expandableView = (ExpandableView) notificationStackScrollLayout.getChildAt(i4);
            printWriter.println();
            if (expandableView instanceof ActivatableNotificationView) {
                ActivatableNotificationView activatableNotificationView = (ActivatableNotificationView) expandableView;
                if (activatableNotificationView.mDrawingAppearAnimation) {
                    StringBuilder sb = new StringBuilder();
                    if (activatableNotificationView.mHasCustomOutline && ((i = (outlineRect = activatableNotificationView.getOutlineRect()).top) < 0 || (i2 = outlineRect.bottom) < 0 || i2 <= i)) {
                        sb.append(" invalidOutline:(");
                        sb.append(outlineRect.top);
                        sb.append(",");
                        sb.append(outlineRect.bottom);
                        sb.append(")");
                        printWriter.print(" [!] Animating INVALID OUTLINE: " + (activatableNotificationView instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) activatableNotificationView).getKey() : expandableView.toString()));
                        printWriter.print(" appearFraction: ".concat(String.format(Locale.US, "%.3f", Float.valueOf(activatableNotificationView.getAppearAnimationFraction()))));
                        printWriter.print(sb);
                        printWriter.println();
                    }
                }
            }
            if (expandableView != null) {
                expandableView.dump(printWriter, strArr);
            }
            printWriter.println();
        }
        int transientViewCount = notificationStackScrollLayout.getTransientViewCount();
        printWriter.println("Transient Views: " + transientViewCount);
        for (int i5 = 0; i5 < transientViewCount; i5++) {
            ExpandableView expandableView2 = (ExpandableView) notificationStackScrollLayout.getTransientView(i5);
            if (expandableView2 != null) {
                expandableView2.dump(printWriter, strArr);
            }
        }
        View swipedView = notificationStackScrollLayout.mSwipeHelper.getSwipedView();
        printWriter.println("Swiped view: " + swipedView);
        if (swipedView instanceof ExpandableView) {
            ((ExpandableView) swipedView).dump(printWriter, strArr);
        }
    }
}
