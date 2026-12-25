package com.android.systemui.screenshot.policy;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screenshot.ImageCapture;
import com.android.systemui.screenshot.ScreenshotData;
import com.android.systemui.screenshot.ScreenshotRequestProcessor;
import com.android.systemui.screenshot.data.repository.DisplayContentRepository;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PolicyRequestProcessor implements ScreenshotRequestProcessor {
    private final CoroutineDispatcher background;
    private final ImageCapture capture;
    private final ComponentName defaultComponent;
    private final UserHandle defaultOwner;
    private final DisplayContentRepository displayTasks;
    private final List<CapturePolicy> policies;
    private final ScreenshotPolicy policy;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.policy.PolicyRequestProcessor$modify$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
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
            return PolicyRequestProcessor.this.modify((ScreenshotData) null, (CaptureParameters) null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.policy.PolicyRequestProcessor$modify$2, reason: invalid class name */
    final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PolicyRequestProcessor.this.modify((ScreenshotData) null, (LegacyCaptureParameters) null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.policy.PolicyRequestProcessor$process$1, reason: invalid class name and case insensitive filesystem */
    final class C15761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C15761(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PolicyRequestProcessor.this.process(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.policy.PolicyRequestProcessor$replaceWithScreenshot$1, reason: invalid class name and case insensitive filesystem */
    final class C15771 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C15771(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PolicyRequestProcessor.this.replaceWithScreenshot(null, null, null, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.policy.PolicyRequestProcessor$replaceWithTaskSnapshot$1, reason: invalid class name and case insensitive filesystem */
    final class C15781 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C15781(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PolicyRequestProcessor.this.replaceWithTaskSnapshot(null, null, null, 0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PolicyRequestProcessor(CoroutineDispatcher coroutineDispatcher, ImageCapture imageCapture, DisplayContentRepository displayContentRepository, List<? extends CapturePolicy> list, ScreenshotPolicy screenshotPolicy, UserHandle userHandle, ComponentName componentName, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) {
        this.background = coroutineDispatcher;
        this.capture = imageCapture;
        this.displayTasks = displayContentRepository;
        this.policies = list;
        this.policy = screenshotPolicy;
        this.defaultOwner = userHandle;
        this.defaultComponent = componentName;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0100, code lost:
    
        if (r15 == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object modify(com.android.systemui.screenshot.ScreenshotData r13, com.android.systemui.screenshot.policy.CaptureParameters r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.policy.PolicyRequestProcessor.modify(com.android.systemui.screenshot.ScreenshotData, com.android.systemui.screenshot.policy.CaptureParameters, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.android.systemui.screenshot.ScreenshotRequestProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object process(com.android.systemui.screenshot.ScreenshotData r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.policy.PolicyRequestProcessor.process(com.android.systemui.screenshot.ScreenshotData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object replaceWithScreenshot(com.android.systemui.screenshot.ScreenshotData r18, android.content.ComponentName r19, android.os.UserHandle r20, int r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            boolean r5 = r4 instanceof com.android.systemui.screenshot.policy.PolicyRequestProcessor.C15771
            if (r5 == 0) goto L1d
            r5 = r4
            com.android.systemui.screenshot.policy.PolicyRequestProcessor$replaceWithScreenshot$1 r5 = (com.android.systemui.screenshot.policy.PolicyRequestProcessor.C15771) r5
            int r6 = r5.label
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1d
            int r6 = r6 - r7
            r5.label = r6
            goto L22
        L1d:
            com.android.systemui.screenshot.policy.PolicyRequestProcessor$replaceWithScreenshot$1 r5 = new com.android.systemui.screenshot.policy.PolicyRequestProcessor$replaceWithScreenshot$1
            r5.<init>(r4)
        L22:
            java.lang.Object r4 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r7 = r5.label
            r8 = 0
            r9 = 1
            if (r7 == 0) goto L4d
            if (r7 != r9) goto L47
            java.lang.Object r0 = r5.L$3
            java.lang.Integer r0 = (java.lang.Integer) r0
            java.lang.Object r1 = r5.L$2
            android.os.UserHandle r1 = (android.os.UserHandle) r1
            java.lang.Object r2 = r5.L$1
            android.content.ComponentName r2 = (android.content.ComponentName) r2
            java.lang.Object r3 = r5.L$0
            com.android.systemui.screenshot.ScreenshotData r3 = (com.android.systemui.screenshot.ScreenshotData) r3
            kotlin.ResultKt.throwOnFailure(r4)
            r11 = r1
            r12 = r2
            r9 = r3
            goto L8c
        L47:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r8
        L4d:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Capturing screenshot: "
            r4.<init>(r7)
            r4.append(r1)
            java.lang.String r7 = " / "
            r4.append(r7)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            java.lang.String r7 = "PolicyRequestProcessor"
            android.util.Log.i(r7, r4)
            r4 = r18
            r5.L$0 = r4
            r5.L$1 = r1
            r5.L$2 = r2
            r5.L$3 = r8
            r5.I$0 = r3
            r5.label = r9
            kotlinx.coroutines.CoroutineDispatcher r7 = r0.background
            com.android.systemui.screenshot.policy.PolicyRequestProcessor$captureDisplay$2 r9 = new com.android.systemui.screenshot.policy.PolicyRequestProcessor$captureDisplay$2
            r9.<init>(r0, r3, r8)
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r7, r9, r5)
            if (r0 != r6) goto L87
            return r6
        L87:
            r12 = r1
            r11 = r2
            r9 = r4
            r4 = r0
            r0 = r8
        L8c:
            r15 = r4
            android.graphics.Bitmap r15 = (android.graphics.Bitmap) r15
            if (r15 == 0) goto Lb1
            android.graphics.Rect r14 = new android.graphics.Rect
            int r1 = r15.getWidth()
            int r2 = r15.getHeight()
            r3 = 0
            r14.<init>(r3, r3, r1, r2)
            if (r0 == 0) goto La7
            int r0 = r0.intValue()
        La5:
            r13 = r0
            goto La9
        La7:
            r0 = -1
            goto La5
        La9:
            r10 = 1
            r16 = 1858(0x742, float:2.604E-42)
            com.android.systemui.screenshot.ScreenshotData r0 = com.android.systemui.screenshot.ScreenshotData.copy$default(r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
        Lb1:
            java.lang.String r0 = "Failed to capture screenshot"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.policy.PolicyRequestProcessor.replaceWithScreenshot(com.android.systemui.screenshot.ScreenshotData, android.content.ComponentName, android.os.UserHandle, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object replaceWithTaskSnapshot(com.android.systemui.screenshot.ScreenshotData r18, android.content.ComponentName r19, android.os.UserHandle r20, int r21, android.graphics.Rect r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r23
            boolean r5 = r4 instanceof com.android.systemui.screenshot.policy.PolicyRequestProcessor.C15781
            if (r5 == 0) goto L1d
            r5 = r4
            com.android.systemui.screenshot.policy.PolicyRequestProcessor$replaceWithTaskSnapshot$1 r5 = (com.android.systemui.screenshot.policy.PolicyRequestProcessor.C15781) r5
            int r6 = r5.label
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1d
            int r6 = r6 - r7
            r5.label = r6
            goto L22
        L1d:
            com.android.systemui.screenshot.policy.PolicyRequestProcessor$replaceWithTaskSnapshot$1 r5 = new com.android.systemui.screenshot.policy.PolicyRequestProcessor$replaceWithTaskSnapshot$1
            r5.<init>(r4)
        L22:
            java.lang.Object r4 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r7 = r5.label
            r8 = 0
            r9 = 1
            if (r7 == 0) goto L51
            if (r7 != r9) goto L4b
            int r0 = r5.I$0
            java.lang.Object r1 = r5.L$3
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r2 = r5.L$2
            android.os.UserHandle r2 = (android.os.UserHandle) r2
            java.lang.Object r3 = r5.L$1
            android.content.ComponentName r3 = (android.content.ComponentName) r3
            java.lang.Object r5 = r5.L$0
            com.android.systemui.screenshot.ScreenshotData r5 = (com.android.systemui.screenshot.ScreenshotData) r5
            kotlin.ResultKt.throwOnFailure(r4)
            r13 = r0
            r14 = r1
            r12 = r3
            r9 = r5
        L49:
            r11 = r2
            goto L8e
        L4b:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r8
        L51:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Capturing task snapshot: "
            r4.<init>(r7)
            r4.append(r1)
            java.lang.String r7 = " / "
            r4.append(r7)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            java.lang.String r7 = "PolicyRequestProcessor"
            android.util.Log.i(r7, r4)
            com.android.systemui.screenshot.ImageCapture r0 = r0.capture
            r4 = r18
            r5.L$0 = r4
            r5.L$1 = r1
            r5.L$2 = r2
            r7 = r22
            r5.L$3 = r7
            r5.I$0 = r3
            r5.label = r9
            java.lang.Object r0 = r0.captureTask(r3, r5)
            if (r0 != r6) goto L88
            return r6
        L88:
            r12 = r1
            r13 = r3
            r9 = r4
            r14 = r7
            r4 = r0
            goto L49
        L8e:
            r15 = r4
            android.graphics.Bitmap r15 = (android.graphics.Bitmap) r15
            if (r15 == 0) goto L9b
            r10 = 3
            r16 = 1858(0x742, float:2.604E-42)
            com.android.systemui.screenshot.ScreenshotData r0 = com.android.systemui.screenshot.ScreenshotData.copy$default(r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
        L9b:
            java.lang.String r0 = "Failed to capture task"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.policy.PolicyRequestProcessor.replaceWithTaskSnapshot(com.android.systemui.screenshot.ScreenshotData, android.content.ComponentName, android.os.UserHandle, int, android.graphics.Rect, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a0, code lost:
    
        if (r11 == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d5, code lost:
    
        if (r11 == r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object modify(com.android.systemui.screenshot.ScreenshotData r9, com.android.systemui.screenshot.policy.LegacyCaptureParameters r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.policy.PolicyRequestProcessor.modify(com.android.systemui.screenshot.ScreenshotData, com.android.systemui.screenshot.policy.LegacyCaptureParameters, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
