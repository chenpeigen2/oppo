package com.oplus.systemui.notification.extbutton.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.extbutton.ExtButtonRowData;
import com.oplus.systemui.notification.extbutton.ExtButtonRowDataKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtButtonsHost {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.ui.ExtButtonsHost$ensureAttachedAsync$2, reason: invalid class name */
    public final class AnonymousClass2 implements AsyncLayoutInflater.OnInflateFinishedListener {
        public /* synthetic */ Function1 $onReady;
        public /* synthetic */ ExpandableNotificationRow $row;

        @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
        public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
            Function1 function1 = this.$onReady;
            ExpandableNotificationRow expandableNotificationRow = this.$row;
            NotificationExtButtonView notificationExtButtonView = view instanceof NotificationExtButtonView ? (NotificationExtButtonView) view : null;
            if (notificationExtButtonView == null) {
                function1.invoke(null);
                return;
            }
            notificationExtButtonView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 48));
            NotificationExtButtonView notificationExtButtonView2 = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).getNotificationExtButtonView();
            if (notificationExtButtonView2 != null && notificationExtButtonView2 != notificationExtButtonView) {
                notificationExtButtonView2.unbind();
                if (notificationExtButtonView2.getParent() == expandableNotificationRow) {
                    expandableNotificationRow.removeView(notificationExtButtonView2);
                }
            }
            if (notificationExtButtonView.getParent() != expandableNotificationRow) {
                ViewParent parent = notificationExtButtonView.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(notificationExtButtonView);
                }
                expandableNotificationRow.addView(notificationExtButtonView);
            }
            ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow).setNotificationExtButtonView(notificationExtButtonView);
            function1.invoke(notificationExtButtonView);
        }
    }

    public final void detach(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonRowData extButtonRowData = ExtButtonRowDataKt.extButtonRowData(expandableNotificationRow);
        NotificationExtButtonView notificationExtButtonView = extButtonRowData.getNotificationExtButtonView();
        extButtonRowData.setNotificationExtButtonView(null);
        if (notificationExtButtonView != null) {
            notificationExtButtonView.unbind();
            if (notificationExtButtonView.getParent() == expandableNotificationRow) {
                expandableNotificationRow.removeView(notificationExtButtonView);
            }
        }
    }

    public final void ensureAttachedAsync(ExpandableNotificationRow expandableNotificationRow, Function1 function1) {
        NotificationExtButtonView attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow);
        if (attachedNotificationExtButtonView != null) {
            function1.invoke(attachedNotificationExtButtonView);
            return;
        }
        if (!expandableNotificationRow.isAttachedToWindow()) {
            function1.invoke(null);
            return;
        }
        AsyncLayoutInflater asyncLayoutInflater = new AsyncLayoutInflater(expandableNotificationRow.getContext());
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$onReady = function1;
        anonymousClass2.$row = expandableNotificationRow;
        VarHandle.storeStoreFence();
        asyncLayoutInflater.inflate(R.layout.oplus_notification_ext_button, expandableNotificationRow, anonymousClass2);
    }
}
