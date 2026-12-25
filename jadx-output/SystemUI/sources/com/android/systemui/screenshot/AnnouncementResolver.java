package com.android.systemui.screenshot;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.screenshot.data.repository.ProfileTypeRepository;
import com.android.systemui.screenshot.resources.Messages;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AnnouncementResolver {
    private final CoroutineScope mainScope;
    private final Messages messages;
    private final ProfileTypeRepository profileTypes;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnnouncementResolver.this.getScreenshotAnnouncement(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer<String> $announceCallback;
        final /* synthetic */ int $userId;
        Object L$0;
        int label;
        final /* synthetic */ AnnouncementResolver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Consumer consumer, AnnouncementResolver announcementResolver, int i, Continuation continuation) {
            super(2, continuation);
            this.$announceCallback = consumer;
            this.this$0 = announcementResolver;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$announceCallback, this.this$0, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Consumer consumer;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Consumer<String> consumer2 = this.$announceCallback;
                AnnouncementResolver announcementResolver = this.this$0;
                int i2 = this.$userId;
                this.L$0 = consumer2;
                this.label = 1;
                Object screenshotAnnouncement = announcementResolver.getScreenshotAnnouncement(i2, this);
                if (screenshotAnnouncement == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = screenshotAnnouncement;
                consumer = consumer2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                consumer = (Consumer) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            consumer.accept(obj);
            return Unit.INSTANCE;
        }
    }

    public AnnouncementResolver(Messages messages, ProfileTypeRepository profileTypeRepository, CoroutineScope coroutineScope) {
        this.messages = messages;
        this.profileTypes = profileTypeRepository;
        this.mainScope = coroutineScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getScreenshotAnnouncement(int r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.screenshot.AnnouncementResolver.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$1 r0 = (com.android.systemui.screenshot.AnnouncementResolver.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$1 r0 = new com.android.systemui.screenshot.AnnouncementResolver$getScreenshotAnnouncement$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.screenshot.data.repository.ProfileTypeRepository r6 = r4.profileTypes
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.getProfileType(r5, r0)
            if (r6 != r1) goto L40
            return r1
        L40:
            com.android.systemui.screenshot.data.model.ProfileType r6 = (com.android.systemui.screenshot.data.model.ProfileType) r6
            int r5 = r6.ordinal()
            com.android.systemui.screenshot.resources.Messages r4 = r4.messages
            if (r5 == r3) goto L57
            r6 = 2
            if (r5 == r6) goto L52
            java.lang.String r4 = r4.getSavingScreenshotAnnouncement()
            return r4
        L52:
            java.lang.String r4 = r4.getSavingToWorkProfileAnnouncement()
            return r4
        L57:
            java.lang.String r4 = r4.getSavingToPrivateProfileAnnouncement()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.AnnouncementResolver.getScreenshotAnnouncement(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void getScreenshotAnnouncement(int i, Consumer<String> consumer) {
        CoroutineTracingKt.launchTraced$default(this.mainScope, null, null, null, new AnonymousClass2(consumer, this, i, null), 7);
    }
}
