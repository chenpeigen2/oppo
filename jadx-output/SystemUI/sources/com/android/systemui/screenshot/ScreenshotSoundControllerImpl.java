package com.android.systemui.screenshot;

import android.media.MediaActionSound;
import android.media.MediaPlayer;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotSoundControllerImpl implements ScreenshotSoundController {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ScreenshotSoundControllerImpl";
    private final CoroutineDispatcher bgDispatcher;
    private final CoroutineScope coroutineScope;
    private final Deferred forcedShutterSound;
    private final Deferred player;
    private final ScreenshotSoundPolicy soundPolicy;
    private final ScreenshotSoundProvider soundProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$playScreenshotSound$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenshotSoundControllerImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
        
            if (r1.releaseScreenshotSound(r7) != r0) goto L42;
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f A[Catch: IllegalStateException -> 0x0028, TryCatch #0 {IllegalStateException -> 0x0028, blocks: (B:11:0x0024, B:34:0x0073, B:36:0x0077, B:14:0x002a, B:27:0x005b, B:29:0x005f, B:15:0x002e, B:21:0x0044, B:24:0x004e, B:31:0x0066, B:18:0x0035), top: B:44:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0077 A[Catch: IllegalStateException -> 0x0028, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x0028, blocks: (B:11:0x0024, B:34:0x0073, B:36:0x0077, B:14:0x002a, B:27:0x005b, B:29:0x005f, B:15:0x002e, B:21:0x0044, B:24:0x004e, B:31:0x0066, B:18:0x0035), top: B:44:0x000b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.IllegalStateException {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L32
                if (r1 == r6) goto L2e
                if (r1 == r5) goto L2a
                if (r1 == r4) goto L24
                if (r1 != r3) goto L1e
                java.lang.Object r7 = r7.L$0
                java.lang.IllegalStateException r7 = (java.lang.IllegalStateException) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L96
            L1e:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r2
            L24:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.IllegalStateException -> L28
                goto L73
            L28:
                r8 = move-exception
                goto L7e
            L2a:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.IllegalStateException -> L28
                goto L5b
            L2e:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.IllegalStateException -> L28
                goto L44
            L32:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.systemui.screenshot.ScreenshotSoundControllerImpl r8 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.this     // Catch: java.lang.IllegalStateException -> L28
                com.android.systemui.screenshot.ScreenshotSoundPolicy r8 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.access$getSoundPolicy$p(r8)     // Catch: java.lang.IllegalStateException -> L28
                r7.label = r6     // Catch: java.lang.IllegalStateException -> L28
                java.lang.Object r8 = r8.shouldForceShutterSound(r7)     // Catch: java.lang.IllegalStateException -> L28
                if (r8 != r0) goto L44
                goto L95
            L44:
                java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.IllegalStateException -> L28
                boolean r8 = r8.booleanValue()     // Catch: java.lang.IllegalStateException -> L28
                com.android.systemui.screenshot.ScreenshotSoundControllerImpl r1 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.this
                if (r8 == 0) goto L66
                kotlinx.coroutines.Deferred r8 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.access$getForcedShutterSound$p(r1)     // Catch: java.lang.IllegalStateException -> L28
                r7.label = r5     // Catch: java.lang.IllegalStateException -> L28
                java.lang.Object r8 = r8.await(r7)     // Catch: java.lang.IllegalStateException -> L28
                if (r8 != r0) goto L5b
                goto L95
            L5b:
                android.media.MediaActionSound r8 = (android.media.MediaActionSound) r8     // Catch: java.lang.IllegalStateException -> L28
                if (r8 == 0) goto L7d
                r1 = 0
                r8.play(r1)     // Catch: java.lang.IllegalStateException -> L28
                kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.IllegalStateException -> L28
                return r7
            L66:
                kotlinx.coroutines.Deferred r8 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.access$getPlayer$p(r1)     // Catch: java.lang.IllegalStateException -> L28
                r7.label = r4     // Catch: java.lang.IllegalStateException -> L28
                java.lang.Object r8 = r8.await(r7)     // Catch: java.lang.IllegalStateException -> L28
                if (r8 != r0) goto L73
                goto L95
            L73:
                android.media.MediaPlayer r8 = (android.media.MediaPlayer) r8     // Catch: java.lang.IllegalStateException -> L28
                if (r8 == 0) goto L7d
                r8.start()     // Catch: java.lang.IllegalStateException -> L28
                kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.IllegalStateException -> L28
                return r7
            L7d:
                return r2
            L7e:
                java.lang.String r1 = "ScreenshotSoundControllerImpl"
                java.lang.String r2 = "Screenshot sound failed to play"
                android.util.Log.w(r1, r2, r8)
                com.android.systemui.screenshot.ScreenshotSoundControllerImpl r1 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.this
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r7.L$0 = r8
                r7.label = r3
                java.lang.Object r7 = r1.releaseScreenshotSound(r7)
                if (r7 != r0) goto L96
            L95:
                return r0
            L96:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ScreenshotSoundControllerImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$playScreenshotSoundAsync$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenshotSoundControllerImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenshotSoundControllerImpl screenshotSoundControllerImpl = ScreenshotSoundControllerImpl.this;
                this.label = 1;
                if (screenshotSoundControllerImpl.playScreenshotSound(this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2, reason: invalid class name and case insensitive filesystem */
    final class C15682 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ScreenshotSoundControllerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ScreenshotSoundControllerImpl screenshotSoundControllerImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenshotSoundControllerImpl;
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
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Deferred deferred = this.this$0.player;
                    this.label = 1;
                    obj = deferred.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                MediaPlayer mediaPlayer = (MediaPlayer) obj;
                if (mediaPlayer == null) {
                    return null;
                }
                mediaPlayer.release();
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$2, reason: invalid class name and collision with other inner class name */
        final class C04082 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ScreenshotSoundControllerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04082(ScreenshotSoundControllerImpl screenshotSoundControllerImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenshotSoundControllerImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04082(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04082) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Deferred deferred = this.this$0.forcedShutterSound;
                    this.label = 1;
                    obj = deferred.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                MediaActionSound mediaActionSound = (MediaActionSound) obj;
                if (mediaActionSound == null) {
                    return null;
                }
                mediaActionSound.release();
                return Unit.INSTANCE;
            }
        }

        public C15682(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenshotSoundControllerImpl.this.new C15682(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15682) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            if (kotlinx.coroutines.TimeoutKt.m11127withTimeoutKLykuaI(r6, r9, r8) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
        
            if (r9 == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
        
            return r0;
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
                java.lang.String r2 = "ScreenshotSoundControllerImpl"
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L23
                if (r1 == r5) goto L1d
                if (r1 != r3) goto L17
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L15
                goto L7b
            L15:
                r9 = move-exception
                goto L66
            L17:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r4
            L1d:
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
                goto L4e
            L21:
                r9 = move-exception
                goto L3e
            L23:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlin.time.Duration$Companion r9 = kotlin.time.Duration.Companion     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
                kotlin.time.DurationUnit r9 = kotlin.time.DurationUnit.SECONDS     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
                long r6 = kotlin.time.DurationKt.toDuration(r5, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
                com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$1 r9 = new com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$1     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
                com.android.systemui.screenshot.ScreenshotSoundControllerImpl r1 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.this     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
                r9.<init>(r1, r4)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
                r8.label = r5     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
                java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.m11127withTimeoutKLykuaI(r6, r9, r8)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L21
                if (r9 != r0) goto L4e
                goto L65
            L3e:
                com.android.systemui.screenshot.ScreenshotSoundControllerImpl r1 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.this
                kotlinx.coroutines.Deferred r1 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.access$getPlayer$p(r1)
                kotlinx.coroutines.Job$Key r6 = kotlinx.coroutines.Job.Key
                r1.cancel(r4)
                java.lang.String r1 = "Error releasing screenshot sound"
                android.util.Log.w(r2, r1, r9)
            L4e:
                kotlin.time.Duration$Companion r9 = kotlin.time.Duration.Companion     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L15
                kotlin.time.DurationUnit r9 = kotlin.time.DurationUnit.SECONDS     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L15
                long r5 = kotlin.time.DurationKt.toDuration(r5, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L15
                com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$2 r9 = new com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSound$2$2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L15
                com.android.systemui.screenshot.ScreenshotSoundControllerImpl r1 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.this     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L15
                r9.<init>(r1, r4)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L15
                r8.label = r3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L15
                java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.m11127withTimeoutKLykuaI(r5, r9, r8)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L15
                if (r9 != r0) goto L7b
            L65:
                return r0
            L66:
                com.android.systemui.screenshot.ScreenshotSoundControllerImpl r8 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.this
                kotlinx.coroutines.Deferred r8 = com.android.systemui.screenshot.ScreenshotSoundControllerImpl.access$getForcedShutterSound$p(r8)
                kotlinx.coroutines.Job$Key r0 = kotlinx.coroutines.Job.Key
                r8.cancel(r4)
                java.lang.String r8 = "Error releasing shutter sound"
                int r8 = android.util.Log.w(r2, r8, r9)
                java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            L7b:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ScreenshotSoundControllerImpl.C15682.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotSoundControllerImpl$releaseScreenshotSoundAsync$1, reason: invalid class name and case insensitive filesystem */
    final class C15691 extends SuspendLambda implements Function2 {
        int label;

        public C15691(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenshotSoundControllerImpl.this.new C15691(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15691) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenshotSoundControllerImpl screenshotSoundControllerImpl = ScreenshotSoundControllerImpl.this;
                this.label = 1;
                if (screenshotSoundControllerImpl.releaseScreenshotSound(this) == coroutine_suspended) {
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

    public ScreenshotSoundControllerImpl(ScreenshotSoundProvider screenshotSoundProvider, ScreenshotSoundPolicy screenshotSoundPolicy, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.soundProvider = screenshotSoundProvider;
        this.soundPolicy = screenshotSoundPolicy;
        this.coroutineScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.player = CoroutineTracingKt.asyncTraced$default(coroutineScope, "loadScreenshotSound", coroutineDispatcher, new ScreenshotSoundControllerImpl$player$1(this, null), 4);
        this.forcedShutterSound = CoroutineTracingKt.asyncTraced$default(coroutineScope, "loadForcedCameraSound", coroutineDispatcher, new ScreenshotSoundControllerImpl$forcedShutterSound$1(this, null), 4);
    }

    @Override // com.android.systemui.screenshot.ScreenshotSoundController
    public Object playScreenshotSound(Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(null), continuation);
    }

    public final void playScreenshotSoundAsync() {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.screenshot.ScreenshotSoundController
    public Object releaseScreenshotSound(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new C15682(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void releaseScreenshotSoundAsync() {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new C15691(null), 7);
    }
}
