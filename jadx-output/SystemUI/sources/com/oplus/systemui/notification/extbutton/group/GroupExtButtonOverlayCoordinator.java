package com.oplus.systemui.notification.extbutton.group;

import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx;
import com.oplus.systemui.notification.extbutton.ExtButtonRowData;
import com.oplus.systemui.notification.extbutton.model.NotificationExtButtonEntry;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GroupExtButtonOverlayCoordinator {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.group.GroupExtButtonOverlayCoordinator$inflateMirror$1, reason: invalid class name */
    public final class AnonymousClass1 implements AsyncLayoutInflater.OnInflateFinishedListener {
        public /* synthetic */ Function1 $onReady;

        @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
        public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
            this.$onReady.invoke(view instanceof NotificationExtButtonView ? (NotificationExtButtonView) view : null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014 A[PHI: r3
  0x0014: PHI (r3v23 java.lang.Integer) = (r3v3 java.lang.Integer), (r3v6 java.lang.Integer) binds: [B:7:0x0012, B:13:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addHiddenMirror(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4, com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView r5) {
        /*
            r3 = this;
            int r3 = r4.getWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r0 = r3.intValue()
            r1 = 0
            if (r0 <= 0) goto L10
            goto L11
        L10:
            r3 = r1
        L11:
            r0 = 0
            if (r3 == 0) goto L19
        L14:
            int r3 = r3.intValue()
            goto L2d
        L19:
            com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer r3 = r4.getChildrenContainer()
            if (r3 == 0) goto L28
            int r3 = r3.getWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L29
        L28:
            r3 = r1
        L29:
            if (r3 == 0) goto L2c
            goto L14
        L2c:
            r3 = r0
        L2d:
            if (r3 <= 0) goto L3c
            r2 = 1073741824(0x40000000, float:2.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0)
            r5.measure(r3, r0)
        L3c:
            int r3 = r5.getMeasuredHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r0 = r3.intValue()
            if (r0 <= 0) goto L4b
            goto L4c
        L4b:
            r3 = r1
        L4c:
            if (r3 == 0) goto L53
            int r3 = r3.intValue()
            goto L74
        L53:
            int r3 = r5.getHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r0 = r3.intValue()
            if (r0 <= 0) goto L62
            r1 = r3
        L62:
            if (r1 == 0) goto L69
            int r3 = r1.intValue()
            goto L74
        L69:
            android.content.res.Resources r3 = r4.getResources()
            r0 = 2131170666(0x7f07156a, float:1.7955697E38)
            int r3 = r3.getDimensionPixelSize(r0)
        L74:
            com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer r4 = r4.getChildrenContainer()
            if (r4 == 0) goto L81
            com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx r4 = r4.mOverlayEx
            if (r4 == 0) goto L81
            r4.addHiddenOverlayExtButton(r5, r3)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.extbutton.group.GroupExtButtonOverlayCoordinator.addHiddenMirror(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView):void");
    }

    public final void bindMirror(NotificationExtButtonView notificationExtButtonView, NotificationExtButtonEntry notificationExtButtonEntry) {
        notificationExtButtonView.setVisibility(0);
        notificationExtButtonView.setClickable(false);
        notificationExtButtonView.setFocusable(false);
        NotificationExtButtonView.bind$default(notificationExtButtonView, notificationExtButtonEntry, null, 4);
    }

    public final void detachOverlayExtButton(ExpandableNotificationRow expandableNotificationRow, ExtButtonRowData extButtonRowData) {
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx;
        NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
        if (childrenContainer != null && (notificationChildrenContainerOverlayEx = childrenContainer.mOverlayEx) != null) {
            notificationChildrenContainerOverlayEx.detachOverlayExtButton();
        }
        extButtonRowData.setGroupExpansionExtButtonVisibleHeight(null);
    }

    public final NotificationExtButtonView getOverlayExtButtonView(ExpandableNotificationRow expandableNotificationRow) {
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx;
        NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
        View overlayExtButtonView = (childrenContainer == null || (notificationChildrenContainerOverlayEx = childrenContainer.mOverlayEx) == null) ? null : notificationChildrenContainerOverlayEx.getOverlayExtButtonView();
        if (overlayExtButtonView instanceof NotificationExtButtonView) {
            return (NotificationExtButtonView) overlayExtButtonView;
        }
        return null;
    }

    public final void hideOverlayExtButton(ExpandableNotificationRow expandableNotificationRow, ExtButtonRowData extButtonRowData) {
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx;
        NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
        if (childrenContainer != null && (notificationChildrenContainerOverlayEx = childrenContainer.mOverlayEx) != null) {
            notificationChildrenContainerOverlayEx.hideOverlayExtButton();
        }
        extButtonRowData.setGroupExpansionExtButtonVisibleHeight(null);
    }

    public final void inflateMirror(ExpandableNotificationRow expandableNotificationRow, Function1 function1) {
        AsyncLayoutInflater asyncLayoutInflater = new AsyncLayoutInflater(expandableNotificationRow.getContext());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onReady = function1;
        VarHandle.storeStoreFence();
        asyncLayoutInflater.inflate(R.layout.oplus_notification_ext_button, null, anonymousClass1);
    }

    public final void showOverlayExtButton(ExpandableNotificationRow expandableNotificationRow, NotificationExtButtonView notificationExtButtonView, int i, int i2, ExtButtonRowData extButtonRowData) {
        float fFloatValue;
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx;
        extButtonRowData.setGroupExpansionExtButtonVisibleHeight(Integer.valueOf(i2 < 0 ? 0 : i2));
        float bottomCornerRadius = expandableNotificationRow.getBottomCornerRadius();
        Float fValueOf = Float.valueOf(bottomCornerRadius);
        if (bottomCornerRadius <= 0.0f) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            float maxRadius = expandableNotificationRow.getMaxRadius();
            Float fValueOf2 = maxRadius > 0.0f ? Float.valueOf(maxRadius) : null;
            fFloatValue = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
        }
        notificationExtButtonView.updateSwipeGeometry(0.0f, fFloatValue);
        NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
        if (childrenContainer == null || (notificationChildrenContainerOverlayEx = childrenContainer.mOverlayEx) == null) {
            return;
        }
        notificationChildrenContainerOverlayEx.attachOverlayExtButton(notificationExtButtonView, i, i2);
    }
}
