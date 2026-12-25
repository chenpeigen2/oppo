package com.oplus.systemui.notification.row.menupanel.overlay;

import android.content.Context;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner;
import com.oplus.systemui.statusbar.notification.row.menupanel.NotificationViewCloner;
import com.oplus.systemui.statusbar.notification.row.menupanel.RoundClipView;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BannerPlacementAdapter implements OverlayMenuPlacementAdapter {
    public static final Companion Companion = new Companion();
    private final NotificationViewCloner cloner;
    private final Context context;
    private final OverlayMenuPlacement placement = OverlayMenuPlacement.BANNER;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.overlay.BannerPlacementAdapter$cloneCard$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BannerPlacementAdapter.this.cloneCard(null, null, this);
        }
    }

    public BannerPlacementAdapter(Context context, NotificationViewCloner notificationViewCloner) {
        this.context = context;
        this.cloner = notificationViewCloner;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public void animateCloneBack(View view, View view2) {
        RoundClipView roundClipView = view instanceof RoundClipView ? (RoundClipView) view : null;
        if (roundClipView == null) {
            return;
        }
        ExpandableNotificationRow expandableNotificationRow = view2 instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view2 : null;
        if (expandableNotificationRow == null) {
            return;
        }
        NotificationRowCloner notificationRowCloner = (NotificationRowCloner) this.cloner;
        notificationRowCloner.getClass();
        notificationRowCloner.animateTo(roundClipView, expandableNotificationRow);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object cloneCard(android.view.View r6, com.oplusos.systemui.common.blurability.ViewBlurProxy r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.oplus.systemui.notification.row.menupanel.overlay.BannerPlacementAdapter.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.notification.row.menupanel.overlay.BannerPlacementAdapter$cloneCard$1 r0 = (com.oplus.systemui.notification.row.menupanel.overlay.BannerPlacementAdapter.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.notification.row.menupanel.overlay.BannerPlacementAdapter$cloneCard$1 r0 = new com.oplus.systemui.notification.row.menupanel.overlay.BannerPlacementAdapter$cloneCard$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L38
            boolean r5 = r0.Z$0
            java.lang.Object r6 = r0.L$2
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r6 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r6
            java.lang.Object r7 = r0.L$1
            com.oplusos.systemui.common.blurability.ViewBlurProxy r7 = (com.oplusos.systemui.common.blurability.ViewBlurProxy) r7
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6b
        L38:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r6 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r8 == 0) goto L48
            r3 = r6
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r3 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r3
        L48:
            if (r3 == 0) goto L8f
            boolean r8 = r3.mIsHeadsUp
            com.oplus.systemui.statusbar.notification.row.menupanel.NotificationViewCloner r5 = r5.cloner
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r6
            r0.L$2 = r3
            r0.Z$0 = r8
            r0.label = r4
            java.lang.Object r5 = r5.clone(r3, r7, r0)
            if (r5 != r1) goto L67
            return r1
        L67:
            r6 = r8
            r8 = r5
            r5 = r6
            r6 = r3
        L6b:
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r7 = r8.component1()
            com.oplus.systemui.statusbar.notification.row.menupanel.RoundClipView r7 = (com.oplus.systemui.statusbar.notification.row.menupanel.RoundClipView) r7
            java.lang.Object r8 = r8.component2()
            android.graphics.Rect r8 = (android.graphics.Rect) r8
            boolean r0 = r6.mHeadsupDisappearRunning
            if (r0 != 0) goto L87
            boolean r6 = r6.mIsHeadsUp
            if (r6 != r5) goto L87
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r7, r8)
            return r5
        L87:
            com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuCloneAbortedException r5 = new com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuCloneAbortedException
            java.lang.String r6 = "BANNER clone discarded: hun state changed"
            r5.<init>(r6)
            throw r5
        L8f:
            com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuCloneAbortedException r5 = new com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuCloneAbortedException
            java.lang.String r6 = "BANNER clone requires ExpandableNotificationRow"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.menupanel.overlay.BannerPlacementAdapter.cloneCard(android.view.View, com.oplusos.systemui.common.blurability.ViewBlurProxy, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public final long dismissPanelDurationMs() {
        return 250L;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public OverlayMenuPlacement getPlacement() {
        return this.placement;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public final boolean lockNsslScrolling() {
        return false;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public int panelBackgroundColor(View view) {
        return OverlayMenuPlacementAdapterKt.overlayMenuPanelBackgroundColor(this.context, true);
    }
}
