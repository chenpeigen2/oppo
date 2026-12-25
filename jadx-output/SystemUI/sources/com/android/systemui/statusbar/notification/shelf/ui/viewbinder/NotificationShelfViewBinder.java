package com.android.systemui.statusbar.notification.shelf.ui.viewbinder;

import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusUtilsEx;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerShelfViewBinder;
import com.android.systemui.statusbar.notification.row.ui.viewbinder.ActivatableNotificationViewBinder;
import com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationShelfViewBinder {
    public static final NotificationShelfViewBinder INSTANCE = new NotificationShelfViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ FalsingManager $falsingManager;
        final /* synthetic */ NotificationIconContainerShelfViewBinder $nicBinder;
        final /* synthetic */ NotificationShelf $shelf;
        final /* synthetic */ NotificationShelfViewModel $viewModel;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NotificationShelf notificationShelf, NotificationShelfViewModel notificationShelfViewModel, FalsingManager falsingManager, NotificationIconContainerShelfViewBinder notificationIconContainerShelfViewBinder, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = notificationShelfViewModel;
            this.$shelf = notificationShelf;
            this.$falsingManager = falsingManager;
            this.$nicBinder = notificationIconContainerShelfViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$shelf, this.$viewModel, this.$falsingManager, this.$nicBinder, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (((OplusUtilsEx) DependencyEx.sDependency.getDependency(OplusUtilsEx.class)).isOplusLogic()) {
                    return Unit.INSTANCE;
                }
                ActivatableNotificationViewBinder.INSTANCE.bind(this.$viewModel, this.$shelf, this.$falsingManager);
                NotificationShelf notificationShelf = this.$shelf;
                NotificationShelfViewModel notificationShelfViewModel = this.$viewModel;
                NotificationIconContainerShelfViewBinder notificationIconContainerShelfViewBinder = this.$nicBinder;
                String str = Trace.isTagEnabled(4096L) ? "NotifShelf#bindShelfIcons" : null;
                boolean z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new NotificationShelfViewBinder$bind$2$1$1$1(notificationIconContainerShelfViewBinder, notificationShelf, null), 7);
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new NotificationShelfViewBinder$bind$2$1$2(notificationShelfViewModel, notificationShelf, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new NotificationShelfViewBinder$bind$2$1$3(notificationShelfViewModel, notificationShelf, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new NotificationShelfViewBinder$bind$2$1$5(notificationShelfViewModel, notificationShelf, null), 7);
                    NotificationShelfViewBinder notificationShelfViewBinder = NotificationShelfViewBinder.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = notificationShelf;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(notificationShelf);
                    this.I$0 = 0;
                    this.label = 1;
                    if (NotificationShelfViewBinder.access$registerViewListenersWhileAttached(notificationShelfViewBinder, notificationShelf, notificationShelfViewModel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } finally {
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$registerViewListenersWhileAttached(com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder r4, com.android.systemui.statusbar.NotificationShelf r5, com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1 r0 = (com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1 r0 = new com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$1
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r4 = r0.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L2f
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        L2f:
            java.lang.Object r5 = r0.L$1
            com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel r5 = (com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel) r5
            java.lang.Object r5 = r0.L$0
            com.android.systemui.statusbar.NotificationShelf r5 = (com.android.systemui.statusbar.NotificationShelf) r5
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Throwable -> L3b
            goto L5e
        L3b:
            r4 = move-exception
            goto L64
        L3d:
            kotlin.ResultKt.throwOnFailure(r4)
            com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$2 r4 = new com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$registerViewListenersWhileAttached$2     // Catch: java.lang.Throwable -> L3b
            r4.<init>()     // Catch: java.lang.Throwable -> L3b
            r4.$viewModel = r6     // Catch: java.lang.Throwable -> L3b
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L3b
            r5.setOnClickListener(r4)     // Catch: java.lang.Throwable -> L3b
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Throwable -> L3b
            r0.L$1 = r4     // Catch: java.lang.Throwable -> L3b
            r0.label = r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L3b
            if (r4 != r7) goto L5e
            return r7
        L5e:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L3b
            r4.<init>()     // Catch: java.lang.Throwable -> L3b
            throw r4     // Catch: java.lang.Throwable -> L3b
        L64:
            r5.setOnClickListener(r2)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder.access$registerViewListenersWhileAttached(com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder, com.android.systemui.statusbar.NotificationShelf, com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object bind(NotificationShelf notificationShelf, NotificationShelfViewModel notificationShelfViewModel, FalsingManager falsingManager, NotificationIconContainerShelfViewBinder notificationIconContainerShelfViewBinder, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(notificationShelf, notificationShelfViewModel, falsingManager, notificationIconContainerShelfViewBinder, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
