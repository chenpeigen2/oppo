package com.android.systemui.lifecycle;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class RepeatWhenAttachedKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String CURRENT_CLASS_NAME = "com.android.systemui.lifecycle.RepeatWhenAttachedKt";
    private static final String DEFAULT_TRACE_NAME = "repeatWhenAttached";
    private static final String JAVA_ADAPTER_CLASS_NAME = "com.android.systemui.util.kotlin.JavaAdapterKt";
    private static final CoroutineContext MAIN_DISPATCHER_SINGLETON = Dispatchers.getMain().plus(TracingKt.newTracingContext("RepeatWhenAttached"));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatOnWindowLifecycle$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RepeatWhenAttachedKt.repeatOnWindowLifecycle(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1, reason: invalid class name and case insensitive filesystem */
    public final class C14241 implements DisposableHandle {
        public /* synthetic */ Ref$ObjectRef $lifecycleOwner;
        public /* synthetic */ RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 $onAttachListener;
        public /* synthetic */ View $view;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            Assert.isMainThread();
            Ref$ObjectRef ref$ObjectRef = this.$lifecycleOwner;
            ViewLifecycleOwner viewLifecycleOwner = (ViewLifecycleOwner) ref$ObjectRef.element;
            if (viewLifecycleOwner != null) {
                viewLifecycleOwner.onDestroy();
            }
            ref$ObjectRef.element = null;
            this.$view.removeOnAttachStateChangeListener(this.$onAttachListener);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$1, reason: invalid class name and case insensitive filesystem */
    final class C14251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RepeatWhenAttachedKt.repeatWhenAttachedToWindow(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        /* synthetic */ boolean Z$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $block;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.$block;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (function2.invoke(coroutineScope, this) == coroutine_suspended) {
                        return coroutine_suspended;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, null);
                    this.Z$0 = z;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RepeatWhenAttachedKt.repeatWhenWindowHasFocus(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14272 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        /* synthetic */ boolean Z$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $block;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.$block;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (function2.invoke(coroutineScope, this) == coroutine_suspended) {
                        return coroutine_suspended;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14272(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C14272 c14272 = new C14272(this.$block, continuation);
            c14272.Z$0 = ((Boolean) obj).booleanValue();
            return c14272;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((C14272) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, null);
                    this.Z$0 = z;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14281 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RepeatWhenAttachedKt.repeatWhenWindowIsVisible(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14292 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        /* synthetic */ boolean Z$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $block;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.$block;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (function2.invoke(coroutineScope, this) == coroutine_suspended) {
                        return coroutine_suspended;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14292(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C14292 c14292 = new C14292(this.$block, continuation);
            c14292.Z$0 = ((Boolean) obj).booleanValue();
            return c14292;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((C14292) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, null);
                    this.Z$0 = z;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
    
        if (repeatWhenWindowHasFocus(r7, r9, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00aa, code lost:
    
        if (repeatWhenWindowIsVisible(r7, r9, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
    
        if (repeatWhenAttachedToWindow(r7, r9, r0) == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object repeatOnWindowLifecycle(android.view.View r7, com.android.systemui.lifecycle.WindowLifecycleState r8, kotlin.jvm.functions.Function2 r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof com.android.systemui.lifecycle.RepeatWhenAttachedKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatOnWindowLifecycle$1 r0 = (com.android.systemui.lifecycle.RepeatWhenAttachedKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatOnWindowLifecycle$1 r0 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatOnWindowLifecycle$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L62
            if (r2 == r6) goto L52
            if (r2 == r5) goto L42
            if (r2 == r4) goto L32
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L32:
            java.lang.Object r7 = r0.L$2
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r7 = r0.L$1
            com.android.systemui.lifecycle.WindowLifecycleState r7 = (com.android.systemui.lifecycle.WindowLifecycleState) r7
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8a
        L42:
            java.lang.Object r7 = r0.L$2
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r7 = r0.L$1
            com.android.systemui.lifecycle.WindowLifecycleState r7 = (com.android.systemui.lifecycle.WindowLifecycleState) r7
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lad
        L52:
            java.lang.Object r7 = r0.L$2
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r7 = r0.L$1
            com.android.systemui.lifecycle.WindowLifecycleState r7 = (com.android.systemui.lifecycle.WindowLifecycleState) r7
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lcc
        L62:
            kotlin.ResultKt.throwOnFailure(r10)
            int r10 = r8.ordinal()
            if (r10 == 0) goto Lb1
            if (r10 == r6) goto L92
            if (r10 != r5) goto L8e
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r10
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r7 = repeatWhenWindowHasFocus(r7, r9, r0)
            if (r7 != r1) goto L8a
            goto Lcb
        L8a:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        L8e:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        L92:
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r10
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$2 = r8
            r0.label = r5
            java.lang.Object r7 = repeatWhenWindowIsVisible(r7, r9, r0)
            if (r7 != r1) goto Lad
            goto Lcb
        Lad:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        Lb1:
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r10
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$2 = r8
            r0.label = r6
            java.lang.Object r7 = repeatWhenAttachedToWindow(r7, r9, r0)
            if (r7 != r1) goto Lcc
        Lcb:
            return r1
        Lcc:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatOnWindowLifecycle(android.view.View, com.android.systemui.lifecycle.WindowLifecycleState, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, androidx.lifecycle.LifecycleOwner, com.android.systemui.lifecycle.ViewLifecycleOwner] */
    public static final DisposableHandle repeatWhenAttached(View view, CoroutineContext coroutineContext, boolean z, Function3 function3) {
        if (z) {
            Assert.isMainThread();
        }
        CoroutineContext coroutineContextPlus = MAIN_DISPATCHER_SINGLETON.plus(coroutineContext);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 = new RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1();
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$lifecycleOwner = ref$ObjectRef;
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$view = view;
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$lifecycleCoroutineContext = coroutineContextPlus;
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$block = function3;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1);
        if (view.isAttachedToWindow()) {
            ?? viewLifecycleOwner = new ViewLifecycleOwner(view, false);
            viewLifecycleOwner.onCreate();
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, coroutineContextPlus, null, new RepeatWhenAttachedKt$createLifecycleOwnerAndRun$1$1(function3, viewLifecycleOwner, view, null), 5);
            ref$ObjectRef.element = viewLifecycleOwner;
        }
        C14241 c14241 = new C14241();
        c14241.$lifecycleOwner = ref$ObjectRef;
        c14241.$view = view;
        c14241.$onAttachListener = repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1;
        VarHandle.storeStoreFence();
        return c14241;
    }

    public static /* synthetic */ DisposableHandle repeatWhenAttached$default(View view, CoroutineContext coroutineContext, Function3 function3, int i) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return repeatWhenAttached(view, coroutineContext, (i & 2) != 0, function3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0083, code lost:
    
        if (kotlinx.coroutines.DelayKt.awaitCancellation(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object repeatWhenAttachedToWindow(android.view.View r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.android.systemui.lifecycle.RepeatWhenAttachedKt.C14251
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$1 r0 = (com.android.systemui.lifecycle.RepeatWhenAttachedKt.C14251) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$1 r0 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L2f
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L2f:
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L86
        L3b:
            java.lang.Object r7 = r0.L$1
            r8 = r7
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L71
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.util.Assert.isMainThread()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1 r9 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1
            r9.<init>(r7, r3)
            kotlinx.coroutines.flow.Flow r9 = com.android.systemui.utils.coroutines.flow.FlowConflatedKt.conflatedCallbackFlow(r9)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$2 r2 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$2
            r2.<init>(r8, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r6
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.collectLatest(r9, r2, r0)
            if (r9 != r1) goto L71
            goto L85
        L71:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            if (r7 != r1) goto L86
        L85:
            return r1
        L86:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatWhenAttachedToWindow(android.view.View, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0098, code lost:
    
        if (kotlinx.coroutines.DelayKt.awaitCancellation(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object repeatWhenWindowHasFocus(android.view.View r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.android.systemui.lifecycle.RepeatWhenAttachedKt.C14261
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$1 r0 = (com.android.systemui.lifecycle.RepeatWhenAttachedKt.C14261) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$1 r0 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L2f
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L2f:
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9b
        L3b:
            java.lang.Object r7 = r0.L$1
            r8 = r7
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L86
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.util.Assert.isMainThread()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1 r9 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1
            r9.<init>(r7, r3)
            kotlinx.coroutines.flow.Flow r9 = com.android.systemui.utils.coroutines.flow.FlowConflatedKt.conflatedCallbackFlow(r9)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$special$$inlined$map$1 r2 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$special$$inlined$map$1
            r2.<init>()
            r2.$this_unsafeTransform$inlined = r9
            r2.$this_currentViewTreeObserver$inlined = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isWindowFocused$1 r9 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isWindowFocused$1
            r9.<init>(r7, r3)
            kotlinx.coroutines.flow.Flow r9 = com.android.systemui.utils.coroutines.flow.LatestConflatedKt.flatMapLatestConflated(r2, r9)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$2 r2 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$2
            r2.<init>(r8, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r6
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.collectLatest(r9, r2, r0)
            if (r9 != r1) goto L86
            goto L9a
        L86:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            if (r7 != r1) goto L9b
        L9a:
            return r1
        L9b:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatWhenWindowHasFocus(android.view.View, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0098, code lost:
    
        if (kotlinx.coroutines.DelayKt.awaitCancellation(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object repeatWhenWindowIsVisible(android.view.View r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.android.systemui.lifecycle.RepeatWhenAttachedKt.C14281
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$1 r0 = (com.android.systemui.lifecycle.RepeatWhenAttachedKt.C14281) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$1 r0 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L2f
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L2f:
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9b
        L3b:
            java.lang.Object r7 = r0.L$1
            r8 = r7
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r7 = r0.L$0
            android.view.View r7 = (android.view.View) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L86
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.util.Assert.isMainThread()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1 r9 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1
            r9.<init>(r7, r3)
            kotlinx.coroutines.flow.Flow r9 = com.android.systemui.utils.coroutines.flow.FlowConflatedKt.conflatedCallbackFlow(r9)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$special$$inlined$map$1 r2 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$special$$inlined$map$1
            r2.<init>()
            r2.$this_unsafeTransform$inlined = r9
            r2.$this_currentViewTreeObserver$inlined = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isWindowVisible$1 r9 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isWindowVisible$1
            r9.<init>(r7, r3)
            kotlinx.coroutines.flow.Flow r9 = com.android.systemui.utils.coroutines.flow.LatestConflatedKt.flatMapLatestConflated(r2, r9)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$2 r2 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$2
            r2.<init>(r8, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r6
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.collectLatest(r9, r2, r0)
            if (r9 != r1) goto L86
            goto L9a
        L86:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            if (r7 != r1) goto L9b
        L9a:
            return r1
        L9b:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatWhenWindowIsVisible(android.view.View, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
