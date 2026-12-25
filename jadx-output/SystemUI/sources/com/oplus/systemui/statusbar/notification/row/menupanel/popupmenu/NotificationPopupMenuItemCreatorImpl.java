package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPopupMenuItemCreatorImpl implements NotificationPopupMenuItemCreator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationPopupMenuItemCreator";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$createMenuList$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationPopupMenuItemCreatorImpl.this.createMenuList(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$createNotificationDndItem$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C22701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C22701(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationPopupMenuItemCreatorImpl.this.createNotificationDndItem(false, null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$isNotificationSilent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C22711 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C22711(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationPopupMenuItemCreatorImpl.this.isNotificationSilent(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createMenuList(android.content.Context r18, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl.createMenuList(android.content.Context, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl] */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createNotificationDndItem(boolean r6, android.service.notification.StatusBarNotification r7, android.content.Context r8, com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$$ExternalSyntheticLambda0 r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl.C22701
            if (r0 == 0) goto L13
            r0 = r10
            com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$createNotificationDndItem$1 r0 = (com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl.C22701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$createNotificationDndItem$1 r0 = new com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$createNotificationDndItem$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r5 = r0.L$2
            r9 = r5
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r5 = r0.L$1
            r8 = r5
            android.content.Context r8 = (android.content.Context) r8
            java.lang.Object r5 = r0.L$0
            android.service.notification.StatusBarNotification r5 = (android.service.notification.StatusBarNotification) r5
            kotlin.ResultKt.throwOnFailure(r10)
            goto L58
        L38:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L3e:
            kotlin.ResultKt.throwOnFailure(r10)
            if (r6 == 0) goto La0
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r10
            r0.L$1 = r8
            r0.L$2 = r9
            r0.Z$0 = r6
            r0.label = r4
            java.lang.Object r10 = r5.isNotificationSilent(r7, r0)
            if (r10 != r1) goto L58
            return r1
        L58:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r5 = r10.booleanValue()
            if (r5 != 0) goto L80
            com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenu$MenuItem r5 = new com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenu$MenuItem
            com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation$Operation r6 = com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation.Operation.NOTIFICATION_SILENT
            android.content.res.Resources r7 = r8.getResources()
            r8 = 2131954923(0x7f130ceb, float:1.9546359E38)
            java.lang.String r7 = r7.getString(r8)
            r8 = 2131235744(0x7f0813a0, float:1.808769E38)
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            java.lang.Object r8 = r9.invoke(r8)
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            r5.<init>(r6, r7, r8)
            return r5
        L80:
            com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenu$MenuItem r5 = new com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenu$MenuItem
            com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation$Operation r6 = com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation.Operation.CANCEL_NOTIFICATION_SILENT
            android.content.res.Resources r7 = r8.getResources()
            r8 = 2131954918(0x7f130ce6, float:1.9546349E38)
            java.lang.String r7 = r7.getString(r8)
            r8 = 2131235741(0x7f08139d, float:1.8087685E38)
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            java.lang.Object r8 = r9.invoke(r8)
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            r5.<init>(r6, r7, r8)
            return r5
        La0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl.createNotificationDndItem(boolean, android.service.notification.StatusBarNotification, android.content.Context, com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$$ExternalSyntheticLambda0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isNotificationSilent(android.service.notification.StatusBarNotification r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r11 = this;
            java.lang.String r0 = "NotificationPopupMenuItemCreator-->"
            java.lang.String r1 = "isNotificationSilent "
            boolean r2 = r13 instanceof com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl.C22711
            if (r2 == 0) goto L17
            r2 = r13
            com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$isNotificationSilent$1 r2 = (com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl.C22711) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$isNotificationSilent$1 r2 = new com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$isNotificationSilent$1
            r2.<init>(r13)
        L1c:
            java.lang.Object r11 = r2.result
            java.lang.Object r13 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r4 = 8
            java.lang.String r5 = "NotificationPopupMenuItemCreator"
            java.lang.String r6 = "Notification"
            r7 = 0
            r8 = 1
            r9 = 0
            if (r3 == 0) goto L45
            if (r3 != r8) goto L3f
            java.lang.Object r12 = r2.L$1
            com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper r12 = (com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper) r12
            java.lang.Object r12 = r2.L$0
            android.service.notification.StatusBarNotification r12 = (android.service.notification.StatusBarNotification) r12
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L3d
            goto L70
        L3d:
            r11 = move-exception
            goto Lad
        L3f:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r7
        L45:
            kotlin.ResultKt.throwOnFailure(r11)
            if (r12 == 0) goto Lc1
            java.lang.Class<com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper> r11 = com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper.class
            com.android.systemui.DependencyEx r3 = com.android.systemui.DependencyEx.sDependency     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r11 = r3.getDependency(r11)     // Catch: java.lang.Throwable -> L3d
            com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper r11 = (com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper) r11     // Catch: java.lang.Throwable -> L3d
            kotlinx.coroutines.CoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getDefault()     // Catch: java.lang.Throwable -> L3d
            com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$isNotificationSilent$2$stowOption$1 r10 = new com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl$isNotificationSilent$2$stowOption$1     // Catch: java.lang.Throwable -> L3d
            r10.<init>(r11, r12, r7)     // Catch: java.lang.Throwable -> L3d
            r2.L$0 = r12     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Throwable -> L3d
            r2.L$1 = r11     // Catch: java.lang.Throwable -> L3d
            r2.I$0 = r9     // Catch: java.lang.Throwable -> L3d
            r2.label = r8     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r3, r10, r2)     // Catch: java.lang.Throwable -> L3d
            if (r11 != r13) goto L70
            return r13
        L70:
            java.lang.Number r11 = (java.lang.Number) r11     // Catch: java.lang.Throwable -> L3d
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L3d
            boolean r13 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L3d
            if (r13 == 0) goto La3
            boolean r13 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)     // Catch: java.lang.Throwable -> L3d
            if (r13 == 0) goto La3
            java.lang.String r13 = "SystemUi--Notification"
            java.lang.String r12 = r12.getPackageName()     // Catch: java.lang.Throwable -> L3d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3d
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L3d
            r2.append(r12)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r12 = ", stowOption="
            r2.append(r12)     // Catch: java.lang.Throwable -> L3d
            r2.append(r11)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r12 = r2.toString()     // Catch: java.lang.Throwable -> L3d
            java.lang.String r12 = r0.concat(r12)     // Catch: java.lang.Throwable -> L3d
            android.util.Log.d(r13, r12)     // Catch: java.lang.Throwable -> L3d
        La3:
            r12 = -1
            if (r11 != r12) goto La7
            goto La8
        La7:
            r8 = r9
        La8:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)     // Catch: java.lang.Throwable -> L3d
            return r11
        Lad:
            java.lang.Throwable r11 = com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0.m(r11)
            if (r11 == 0) goto Lbc
            java.lang.String r12 = "isNotificationSilent failed. "
            java.lang.String r11 = com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0.m(r12, r11)
            com.oplusos.systemui.common.util.LogUtil.e$default(r6, r5, r11, r7, r4)
        Lbc:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            return r11
        Lc1:
            java.lang.String r11 = "isNotificationSilent failed. sbn is null"
            com.oplusos.systemui.common.util.LogUtil.e$default(r6, r5, r11, r7, r4)
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl.isNotificationSilent(android.service.notification.StatusBarNotification, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
