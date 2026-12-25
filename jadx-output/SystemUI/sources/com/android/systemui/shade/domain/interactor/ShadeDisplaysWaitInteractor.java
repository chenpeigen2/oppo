package com.android.systemui.shade.domain.interactor;

import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.view.ChoreographerUtils;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.shade.ShadeStateTraceLogger;
import com.android.systemui.statusbar.notification.row.NotificationRebindingTracker;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeDisplaysWaitInteractor {
    private final ChoreographerUtils choreographerUtils;
    private final ConfigurationRepository configurationRepository;
    private final NotificationRebindingTracker notificationRebindingTracker;
    private final ShadeInteractor shadeInteractor;
    private final WindowRootView shadeRootView;
    private final TrackTracer t = new TrackTracer("ShadeDisplaysWaitInteractor", ShadeStateTraceLogger.TRACK_GROUP_NAME, 2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNextDoFrameDone$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShadeDisplaysWaitInteractor.this.waitForNextDoFrameDone(0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$1, reason: invalid class name and case insensitive filesystem */
    final class C15931 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C15931(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShadeDisplaysWaitInteractor.this.waitForNotificationsRebinding(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForOnMovedToDisplayDispatchedToView$1, reason: invalid class name and case insensitive filesystem */
    final class C15941 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C15941(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShadeDisplaysWaitInteractor.this.waitForOnMovedToDisplayDispatchedToView(0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForShadeExpanded$1, reason: invalid class name and case insensitive filesystem */
    final class C15951 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C15951(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShadeDisplaysWaitInteractor.this.waitForShadeExpanded(null, this);
        }
    }

    public ShadeDisplaysWaitInteractor(ShadeInteractor shadeInteractor, ChoreographerUtils choreographerUtils, WindowRootView windowRootView, NotificationRebindingTracker notificationRebindingTracker, ConfigurationRepository configurationRepository) {
        this.shadeInteractor = shadeInteractor;
        this.choreographerUtils = choreographerUtils;
        this.shadeRootView = windowRootView;
        this.notificationRebindingTracker = notificationRebindingTracker;
        this.configurationRepository = configurationRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitForNextDoFrameDone(int r11, java.lang.String r12, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNextDoFrameDone$1 r0 = (com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNextDoFrameDone$1 r0 = new com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor$waitForNextDoFrameDone$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = -1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3e
            int r10 = r0.I$3
            long r11 = r0.J$0
            java.lang.Object r1 = r0.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r0.L$1
            com.android.app.tracing.coroutines.TrackTracer r2 = (com.android.app.tracing.coroutines.TrackTracer) r2
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L3b
            goto Lb0
        L3b:
            r13 = move-exception
            goto Lc0
        L3e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L45:
            kotlin.ResultKt.throwOnFailure(r13)
            com.android.app.tracing.coroutines.TrackTracer r13 = r10.t
            long r5 = r13.getTraceTag()
            java.lang.String r2 = r13.getTrackName()
            boolean r7 = android.os.Trace.isEnabled()
            if (r7 == 0) goto L64
            java.util.concurrent.ThreadLocalRandom r7 = java.util.concurrent.ThreadLocalRandom.current()
            r8 = 2147483647(0x7fffffff, float:NaN)
            int r7 = r7.nextInt(r3, r8)
            goto L65
        L64:
            r7 = r4
        L65:
            if (r7 == r4) goto L83
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r12)
            java.lang.String r9 = "#waitForNextFrameDrawn(newDisplayId="
            r8.append(r9)
            r8.append(r11)
            java.lang.String r9 = ")"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            android.os.Trace.asyncTraceForTrackBegin(r5, r2, r8, r7)
        L83:
            com.android.systemui.common.ui.view.ChoreographerUtils r8 = r10.choreographerUtils     // Catch: java.lang.Throwable -> Lbe
            com.android.systemui.scene.ui.view.WindowRootView r10 = r10.shadeRootView     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.lang.Throwable -> Lbe
            r0.L$0 = r12     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)     // Catch: java.lang.Throwable -> Lbe
            r0.L$1 = r12     // Catch: java.lang.Throwable -> Lbe
            r0.L$2 = r2     // Catch: java.lang.Throwable -> Lbe
            r0.I$0 = r11     // Catch: java.lang.Throwable -> Lbe
            r11 = 0
            r0.I$1 = r11     // Catch: java.lang.Throwable -> Lbe
            r0.J$0 = r5     // Catch: java.lang.Throwable -> Lbe
            r0.I$2 = r11     // Catch: java.lang.Throwable -> Lbe
            r0.I$3 = r7     // Catch: java.lang.Throwable -> Lbe
            r0.I$4 = r11     // Catch: java.lang.Throwable -> Lbe
            r0.label = r3     // Catch: java.lang.Throwable -> Lbe
            com.android.systemui.common.ui.view.ChoreographerUtilsImpl r8 = (com.android.systemui.common.ui.view.ChoreographerUtilsImpl) r8     // Catch: java.lang.Throwable -> Lb8
            java.lang.Object r10 = r8.waitUntilNextDoFrameDone(r10, r0)     // Catch: java.lang.Throwable -> Lb8
            if (r10 != r1) goto Lad
            return r1
        Lad:
            r1 = r2
            r11 = r5
            r10 = r7
        Lb0:
            if (r10 == r4) goto Lb5
            android.os.Trace.asyncTraceForTrackEnd(r11, r1, r10)
        Lb5:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        Lb8:
            r10 = move-exception
            r13 = r10
        Lba:
            r1 = r2
            r11 = r5
            r10 = r7
            goto Lc0
        Lbe:
            r13 = move-exception
            goto Lba
        Lc0:
            if (r10 == r4) goto Lc5
            android.os.Trace.asyncTraceForTrackEnd(r11, r1, r10)
        Lc5:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.waitForNextDoFrameDone(int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitForNotificationsRebinding(java.lang.String r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.waitForNotificationsRebinding(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitForOnMovedToDisplayDispatchedToView(int r11, java.lang.String r12, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.waitForOnMovedToDisplayDispatchedToView(int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitForShadeExpanded(java.lang.String r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor.waitForShadeExpanded(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
