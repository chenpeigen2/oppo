package com.oplus.systemui.notification.row.oplusgroup;

import android.graphics.drawable.Drawable;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusNotificationGroupExtImpl$updateGroupSummaryIcon$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationChildrenContainer $childrenContainer;
    final /* synthetic */ NotificationEntry $entry;
    final /* synthetic */ OplusGroupNotificationRowIconView $groupIcon;
    final /* synthetic */ ExpandableNotificationRow $row;
    final /* synthetic */ Drawable $summaryDrawable;
    final /* synthetic */ CachingIconView $summaryIcon;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ OplusNotificationGroupExtImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusNotificationGroupExtImpl$updateGroupSummaryIcon$1(NotificationEntry notificationEntry, Drawable drawable, OplusNotificationGroupExtImpl oplusNotificationGroupExtImpl, ExpandableNotificationRow expandableNotificationRow, CachingIconView cachingIconView, OplusGroupNotificationRowIconView oplusGroupNotificationRowIconView, NotificationChildrenContainer notificationChildrenContainer, Continuation continuation) {
        super(2, continuation);
        this.$entry = notificationEntry;
        this.$summaryDrawable = drawable;
        this.this$0 = oplusNotificationGroupExtImpl;
        this.$row = expandableNotificationRow;
        this.$summaryIcon = cachingIconView;
        this.$groupIcon = oplusGroupNotificationRowIconView;
        this.$childrenContainer = notificationChildrenContainer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusNotificationGroupExtImpl$updateGroupSummaryIcon$1(this.$entry, this.$summaryDrawable, this.this$0, this.$row, this.$summaryIcon, this.$groupIcon, this.$childrenContainer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusNotificationGroupExtImpl$updateGroupSummaryIcon$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 != r3) goto L14
            java.lang.Object r0 = r5.L$0
            com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L39
        L14:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r2
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.statusbar.notification.collection.NotificationEntry r6 = r5.$entry
            if (r6 == 0) goto L3d
            com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl r1 = r5.this$0
            com.oplus.systemui.notification.icon.SharedIconManager r1 = com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl.access$getSharedIconManager$p(r1)
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$0 = r4
            r4 = 0
            r5.I$0 = r4
            r5.label = r3
            java.lang.Object r6 = r1.getSharedNotificationIcon(r6, r4, r5)
            if (r6 != r0) goto L39
            return r0
        L39:
            android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6
            if (r6 != 0) goto L3f
        L3d:
            android.graphics.drawable.Drawable r6 = r5.$summaryDrawable
        L3f:
            com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl r0 = r5.this$0
            com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper r0 = com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl.access$getHeaderWrapper$p(r0)
            if (r0 == 0) goto L4a
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r0.mRow
            goto L4b
        L4a:
            r0 = r2
        L4b:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r1 = r5.$row
            if (r0 != r1) goto Lad
            if (r1 == 0) goto L55
            com.android.systemui.statusbar.notification.collection.NotificationEntry r2 = r1.getEntry()
        L55:
            com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = r5.$entry
            if (r2 != r0) goto Lad
            com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl r0 = r5.this$0
            com.android.internal.widget.CachingIconView r0 = com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl.access$getIcon$p(r0)
            com.android.internal.widget.CachingIconView r1 = r5.$summaryIcon
            if (r0 != r1) goto Lad
            com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl r0 = r5.this$0
            com.oplus.systemui.notification.row.oplusgroup.OplusGroupNotificationRowIconView r0 = com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl.access$getOplusIcon$p(r0)
            com.oplus.systemui.notification.row.oplusgroup.OplusGroupNotificationRowIconView r1 = r5.$groupIcon
            if (r0 == r1) goto L6e
            goto Lad
        L6e:
            com.android.internal.widget.CachingIconView r0 = r5.$summaryIcon
            r2 = 2131363400(0x7f0a0648, float:1.8346608E38)
            java.lang.Object r0 = r0.getTag(r2)
            r1.setTag(r2, r0)
            com.oplus.systemui.notification.row.oplusgroup.OplusGroupNotificationRowIconView r0 = r5.$groupIcon
            r0.setImageDrawable(r6)
            com.oplus.systemui.notification.row.oplusgroup.OplusGroupNotificationRowIconView r0 = r5.$groupIcon
            com.android.internal.widget.CachingIconView r1 = r5.$summaryIcon
            java.lang.CharSequence r1 = r1.getContentDescription()
            r0.setContentDescription(r1)
            com.android.internal.widget.CachingIconView r0 = r5.$summaryIcon
            android.graphics.drawable.Drawable$ConstantState r1 = r6.getConstantState()
            if (r1 == 0) goto La0
            android.graphics.drawable.Drawable r1 = r1.newDrawable()
            if (r1 == 0) goto La0
            android.graphics.drawable.Drawable r1 = r1.mutate()
            if (r1 != 0) goto L9f
            goto La0
        L9f:
            r6 = r1
        La0:
            r0.setImageDrawable(r6)
            com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl r6 = r5.this$0
            com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer r5 = r5.$childrenContainer
            r6.initIcon(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        Lad:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl$updateGroupSummaryIcon$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
