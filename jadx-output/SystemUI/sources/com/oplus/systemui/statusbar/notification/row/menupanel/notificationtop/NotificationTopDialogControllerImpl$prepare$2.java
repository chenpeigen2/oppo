package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import androidx.appcompat.app.AlertDialog;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class NotificationTopDialogControllerImpl$prepare$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<String> $notificationTopSet;
    Object L$0;
    int label;
    final /* synthetic */ NotificationTopDialogControllerImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl$prepare$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ NotificationTopDialogControllerImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl$prepare$2$1$1, reason: invalid class name and collision with other inner class name */
        final /* synthetic */ class C09101 extends FunctionReferenceImpl implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                NotificationTopDialogControllerImpl.access$onPositiveOperation((NotificationTopDialogControllerImpl) this.receiver);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl$prepare$2$1$2, reason: invalid class name */
        final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                NotificationTopDialogControllerImpl.access$onNegativeOperation((NotificationTopDialogControllerImpl) this.receiver);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl$prepare$2$1$3, reason: invalid class name */
        final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                NotificationTopDialogControllerImpl.access$onCancel((NotificationTopDialogControllerImpl) this.receiver);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NotificationTopDialogControllerImpl notificationTopDialogControllerImpl, Continuation continuation) {
            super(2, continuation);
            this.this$0 = notificationTopDialogControllerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            AlertDialog alertDialogCreateAlertDialog = null;
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.adapter = new NotificationTopItemAdapter(this.this$0.context, this.this$0.notificationTopDialogItems);
            NotificationTopDialogControllerImpl notificationTopDialogControllerImpl = this.this$0;
            NotificationTopDialogControllerImpl.ChoiceItemClickListener choiceItemClickListener = new NotificationTopDialogControllerImpl.ChoiceItemClickListener();
            choiceItemClickListener.this$0 = notificationTopDialogControllerImpl;
            VarHandle.storeStoreFence();
            NotificationTopItemAdapter notificationTopItemAdapter = notificationTopDialogControllerImpl.adapter;
            if (notificationTopItemAdapter != null) {
                notificationTopItemAdapter.setChoiceItemClickListener(choiceItemClickListener);
            }
            this.this$0.notificationTopDialogCreator = NotificationTopDialogCreator.Companion.newInstance();
            NotificationTopDialogControllerImpl notificationTopDialogControllerImpl2 = this.this$0;
            NotificationTopDialogCreator notificationTopDialogCreator = notificationTopDialogControllerImpl2.notificationTopDialogCreator;
            if (notificationTopDialogCreator != null) {
                alertDialogCreateAlertDialog = ((NotificationTopDialogCreatorImpl) notificationTopDialogCreator).createAlertDialog(this.this$0.context, this.this$0.adapter, new C09101(0, this.this$0, NotificationTopDialogControllerImpl.class, "onPositiveOperation", "onPositiveOperation()V", 0), new AnonymousClass2(0, this.this$0, NotificationTopDialogControllerImpl.class, "onNegativeOperation", "onNegativeOperation()V", 0), new AnonymousClass3(0, this.this$0, NotificationTopDialogControllerImpl.class, "onCancel", "onCancel()V", 0));
            }
            notificationTopDialogControllerImpl2.alertDialog = alertDialogCreateAlertDialog;
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationTopDialogControllerImpl$prepare$2(NotificationTopDialogControllerImpl notificationTopDialogControllerImpl, List list, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationTopDialogControllerImpl;
        this.$notificationTopSet = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationTopDialogControllerImpl$prepare$2(this.this$0, this.$notificationTopSet, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationTopDialogControllerImpl$prepare$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r9, r1, r8) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r9)
            goto L74
        L13:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r4
        L19:
            java.lang.Object r1 = r8.L$0
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl r1 = (com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L55
        L21:
            kotlin.ResultKt.throwOnFailure(r9)
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl r1 = r8.this$0
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogItemCreator$Companion r9 = com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogItemCreator.Companion
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogItemCreator r9 = r9.newInstance()
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl r5 = r8.this$0
            android.content.Context r5 = com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl.access$getContext$p(r5)
            java.util.List<java.lang.String> r6 = r8.$notificationTopSet
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl r7 = r8.this$0
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage r7 = com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl.access$getNotificationTopListManage$p(r7)
            if (r7 == 0) goto L47
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl r7 = (com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl) r7
            int r7 = r7.getCurrentUserId()
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            goto L48
        L47:
            r7 = r4
        L48:
            r8.L$0 = r1
            r8.label = r3
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogItemCreatorImpl r9 = (com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogItemCreatorImpl) r9
            java.lang.Object r9 = r9.createDialogItems(r5, r6, r7, r8)
            if (r9 != r0) goto L55
            goto L73
        L55:
            java.util.Collection r9 = (java.util.Collection) r9
            java.util.List r9 = kotlin.collections.CollectionsKt___CollectionsKt.toMutableList(r9)
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl.access$setNotificationTopDialogItems$p(r1, r9)
            kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl$prepare$2$1 r1 = new com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl$prepare$2$1
            com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl r3 = r8.this$0
            r1.<init>(r3, r4)
            r8.L$0 = r4
            r8.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r8)
            if (r8 != r0) goto L74
        L73:
            return r0
        L74:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogControllerImpl$prepare$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
