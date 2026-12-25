package com.android.systemui.notetask;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.IBinder;
import android.os.UserHandle;
import com.android.internal.infra.AndroidFuture;
import com.android.internal.infra.ServiceConnector;
import com.android.systemui.notetask.INoteTaskBubblesService;
import com.android.wm.shell.bubbles.Bubbles;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.BiConsumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NoteTaskBubblesController {
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private final ServiceConnector<INoteTaskBubblesService> serviceConnector;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoteTaskBubblesService extends Service {
        private final Optional<Bubbles> mOptionalBubbles;

        public NoteTaskBubblesService(Optional<Bubbles> optional) {
            this.mOptionalBubbles = optional;
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return new INoteTaskBubblesService.Stub() { // from class: com.android.systemui.notetask.NoteTaskBubblesController$NoteTaskBubblesService$onBind$1
                @Override // com.android.systemui.notetask.INoteTaskBubblesService
                public boolean areBubblesAvailable() {
                    return this.this$0.mOptionalBubbles.isPresent();
                }

                @Override // com.android.systemui.notetask.INoteTaskBubblesService
                public void showOrHideNoteBubble(Intent intent2, UserHandle userHandle, Icon icon, NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior) {
                    Optional optional = this.this$0.mOptionalBubbles;
                    NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1 noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1 = new NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1();
                    noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1.$bubbleExpandBehavior = noteTaskBubbleExpandBehavior;
                    noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1.$intent = intent2;
                    noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1.$userHandle = userHandle;
                    noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1.$icon = icon;
                    VarHandle.storeStoreFence();
                    NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2 noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2 = new NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2();
                    noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2.this$0 = this;
                    VarHandle.storeStoreFence();
                    optional.ifPresentOrElse(noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1, noteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$2);
                }
            };
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.NoteTaskBubblesController$areBubblesAvailable$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = NoteTaskBubblesController.this.new AnonymousClass2(continuation);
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
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            NoteTaskBubblesController noteTaskBubblesController = NoteTaskBubblesController.this;
            this.L$0 = coroutineScope;
            this.L$1 = noteTaskBubblesController;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            AndroidFuture androidFuturePostForResult = noteTaskBubblesController.serviceConnector.postForResult(NoteTaskBubblesController$areBubblesAvailable$2$1$1.INSTANCE);
            NoteTaskBubblesController$areBubblesAvailable$2$1$2 noteTaskBubblesController$areBubblesAvailable$2$1$2 = new NoteTaskBubblesController$areBubblesAvailable$2$1$2();
            noteTaskBubblesController$areBubblesAvailable$2$1$2.$$this$withContext = coroutineScope;
            noteTaskBubblesController$areBubblesAvailable$2$1$2.$continuation = safeContinuation;
            VarHandle.storeStoreFence();
            androidFuturePostForResult.whenComplete(noteTaskBubblesController$areBubblesAvailable$2$1$2);
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.NoteTaskBubblesController$showOrHideNoteBubble$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14732 extends SuspendLambda implements Function2 {
        final /* synthetic */ NoteTaskBubbleExpandBehavior $bubbleExpandBehavior;
        final /* synthetic */ Icon $icon;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ UserHandle $userHandle;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.notetask.NoteTaskBubblesController$showOrHideNoteBubble$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements ServiceConnector.VoidJob {
            public /* synthetic */ NoteTaskBubbleExpandBehavior $bubbleExpandBehavior;
            public /* synthetic */ Icon $icon;
            public /* synthetic */ Intent $intent;
            public /* synthetic */ UserHandle $userHandle;

            public final void runNoResult(Object obj) {
                ((INoteTaskBubblesService) obj).showOrHideNoteBubble(this.$intent, this.$userHandle, this.$icon, this.$bubbleExpandBehavior);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.notetask.NoteTaskBubblesController$showOrHideNoteBubble$2$2, reason: invalid class name and collision with other inner class name */
        public final class C03232 implements BiConsumer {
            public /* synthetic */ CoroutineScope $$this$withContext;

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Throwable th = (Throwable) obj2;
                CoroutineScope coroutineScope = this.$$this$withContext;
                if (th != null) {
                    boolean z = Build.IS_DEBUGGABLE;
                    Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
                } else {
                    boolean z2 = Build.IS_DEBUGGABLE;
                    Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14732(Intent intent, UserHandle userHandle, Icon icon, NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior, Continuation continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$userHandle = userHandle;
            this.$icon = icon;
            this.$bubbleExpandBehavior = noteTaskBubbleExpandBehavior;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C14732 c14732 = NoteTaskBubblesController.this.new C14732(this.$intent, this.$userHandle, this.$icon, this.$bubbleExpandBehavior, continuation);
            c14732.L$0 = obj;
            return c14732;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14732) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ServiceConnector serviceConnector = NoteTaskBubblesController.this.serviceConnector;
            Intent intent = this.$intent;
            UserHandle userHandle = this.$userHandle;
            Icon icon = this.$icon;
            NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior = this.$bubbleExpandBehavior;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$intent = intent;
            anonymousClass1.$userHandle = userHandle;
            anonymousClass1.$icon = icon;
            anonymousClass1.$bubbleExpandBehavior = noteTaskBubbleExpandBehavior;
            VarHandle.storeStoreFence();
            AndroidFuture androidFuturePost = serviceConnector.post(anonymousClass1);
            C03232 c03232 = new C03232();
            c03232.$$this$withContext = coroutineScope;
            VarHandle.storeStoreFence();
            return androidFuturePost.whenComplete(c03232);
        }
    }

    public NoteTaskBubblesController(Context context, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.bgDispatcher = coroutineDispatcher;
        this.serviceConnector = new ServiceConnector.Impl(context, new Intent(context, (Class<?>) NoteTaskBubblesService.class), 1073741857, 0, NoteTaskBubblesController$serviceConnector$1.INSTANCE);
    }

    public Object areBubblesAvailable(Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(null), continuation);
    }

    public Object showOrHideNoteBubble(Intent intent, UserHandle userHandle, Icon icon, NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new C14732(intent, userHandle, icon, noteTaskBubbleExpandBehavior, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
