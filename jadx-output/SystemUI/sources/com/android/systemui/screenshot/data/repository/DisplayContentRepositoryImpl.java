package com.android.systemui.screenshot.data.repository;

import android.app.IActivityTaskManager;
import com.android.systemui.screenshot.proxy.ScreenshotProxy;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DisplayContentRepositoryImpl implements DisplayContentRepository {
    private final IActivityTaskManager atmService;
    private final CoroutineDispatcher background;
    private final ScreenshotProxy screenshotProxy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$getDisplayContent$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisplayContentRepositoryImpl.this.new AnonymousClass2(this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            List allRootTaskInfosOnDisplay = DisplayContentRepositoryImpl.this.atmService.getAllRootTaskInfosOnDisplay(this.$displayId);
            DisplayContentRepositoryImpl displayContentRepositoryImpl = DisplayContentRepositoryImpl.this;
            int i2 = this.$displayId;
            allRootTaskInfosOnDisplay.getClass();
            this.L$0 = SpillingKt.nullOutSpilledVariable(allRootTaskInfosOnDisplay);
            this.label = 1;
            Object objAccess$toDisplayTasksModel = DisplayContentRepositoryImpl.access$toDisplayTasksModel(displayContentRepositoryImpl, i2, allRootTaskInfosOnDisplay, this);
            return objAccess$toDisplayTasksModel == coroutine_suspended ? coroutine_suspended : objAccess$toDisplayTasksModel;
        }
    }

    public DisplayContentRepositoryImpl(IActivityTaskManager iActivityTaskManager, ScreenshotProxy screenshotProxy, CoroutineDispatcher coroutineDispatcher) {
        this.atmService = iActivityTaskManager;
        this.screenshotProxy = screenshotProxy;
        this.background = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$toDisplayTasksModel(com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl r4, int r5, java.util.List r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1 r0 = (com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1 r0 = new com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl$toDisplayTasksModel$1
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            int r5 = r0.I$1
            java.lang.Object r4 = r0.L$0
            r6 = r4
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L33:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.screenshot.proxy.ScreenshotProxy r4 = r4.screenshotProxy
            r0.L$0 = r6
            r0.I$0 = r5
            r0.I$1 = r5
            r0.label = r3
            java.lang.Object r7 = r4.isNotificationShadeExpanded(r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r4 = r7.booleanValue()
            com.android.systemui.screenshot.data.model.SystemUiState r7 = new com.android.systemui.screenshot.data.model.SystemUiState
            r7.<init>(r4)
            com.android.systemui.screenshot.data.model.DisplayContentModel r4 = new com.android.systemui.screenshot.data.model.DisplayContentModel
            r4.<init>(r5, r7, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl.access$toDisplayTasksModel(com.android.systemui.screenshot.data.repository.DisplayContentRepositoryImpl, int, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.screenshot.data.repository.DisplayContentRepository
    public Object getDisplayContent(int i, Continuation continuation) {
        return BuildersKt.withContext(this.background, new AnonymousClass2(i, null), continuation);
    }
}
