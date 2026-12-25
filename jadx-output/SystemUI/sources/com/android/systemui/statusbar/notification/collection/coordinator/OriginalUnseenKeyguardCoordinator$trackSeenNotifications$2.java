package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Set<NotificationEntry> $notificationsSeenWhileLocked;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Set set, Continuation continuation) {
        super(2, continuation);
        this.this$0 = originalUnseenKeyguardCoordinator;
        this.$notificationsSeenWhileLocked = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2 originalUnseenKeyguardCoordinator$trackSeenNotifications$2 = new OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2(this.this$0, this.$notificationsSeenWhileLocked, continuation);
        originalUnseenKeyguardCoordinator$trackSeenNotifications$2.Z$0 = ((Boolean) obj).booleanValue();
        return originalUnseenKeyguardCoordinator$trackSeenNotifications$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r6 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:
    
        if (r6 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r6.Z$0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1d
            if (r2 == r5) goto L18
            if (r2 != r4) goto L12
            goto L18
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L18:
            kotlin.ResultKt.throwOnFailure(r7)
            goto La2
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            if (r0 == 0) goto L44
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r7 = r6.this$0
            java.util.Set<com.android.systemui.statusbar.notification.collection.NotificationEntry> r2 = r6.$notificationsSeenWhileLocked
            r6.Z$0 = r0
            r6.label = r5
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$Companion r0 = com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator.Companion
            r7.getClass()
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileLocked$2 r0 = new com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileLocked$2
            r0.<init>(r7, r2, r3)
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r7) goto L3f
            goto L41
        L3f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L41:
            if (r6 != r1) goto La2
            goto La1
        L44:
            java.util.Set<com.android.systemui.statusbar.notification.collection.NotificationEntry> r7 = r6.$notificationsSeenWhileLocked
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L79
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r7 = r6.this$0
            java.util.Set r7 = com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator.access$getUnseenNotifications$p(r7)
            java.util.Set<com.android.systemui.statusbar.notification.collection.NotificationEntry> r2 = r6.$notificationsSeenWhileLocked
            java.util.Collection r2 = (java.util.Collection) r2
            r7.removeAll(r2)
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r7 = r6.this$0
            com.android.systemui.statusbar.notification.collection.coordinator.KeyguardCoordinatorLogger r7 = com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator.access$getLogger$p(r7)
            java.util.Set<com.android.systemui.statusbar.notification.collection.NotificationEntry> r2 = r6.$notificationsSeenWhileLocked
            int r2 = r2.size()
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r5 = r6.this$0
            java.util.Set r5 = com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator.access$getUnseenNotifications$p(r5)
            int r5 = r5.size()
            r7.logAllMarkedSeenOnUnlock(r2, r5)
            java.util.Set<com.android.systemui.statusbar.notification.collection.NotificationEntry> r7 = r6.$notificationsSeenWhileLocked
            r7.clear()
        L79:
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r7 = r6.this$0
            com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter r7 = r7.getUnseenNotifFilter()
            java.lang.String r2 = "keyguard no longer showing"
            r7.invalidateList(r2)
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator r7 = r6.this$0
            r6.Z$0 = r0
            r6.label = r4
            r7.getClass()
            com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2 r0 = new com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2
            r0.<init>(r7, r3)
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r7) goto L9d
            goto L9f
        L9d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L9f:
            if (r6 != r1) goto La2
        La1:
            return r1
        La2:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
