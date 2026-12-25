package com.android.systemui.shade;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TrackGroupUtils;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.CoreStartable;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeStateTraceLogger implements CoreStartable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ShadeStateTraceLogger";

    @Deprecated
    public static final String TRACK_GROUP_NAME = "shade";
    private final ConfigurationRepository configurationRepository;
    private final Context context;
    private final LogBuffer logBuffer;
    private final CoroutineScope scope;
    private final Lazy shadeDisplaysRepository;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C04321 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C04331 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ TraceStateLogger $stateLogger;

                public /* synthetic */ C04331(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            this.$stateLogger.log(String.valueOf(((Boolean) obj).booleanValue()));
                            break;
                        default:
                            this.$stateLogger.log(((ShadeMode) obj).toString());
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04321(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04321(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04321) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getClass();
                    TraceStateLogger traceStateLogger = new TraceStateLogger(TrackGroupUtils.trackGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "isFullWidthShade"), false, false, false, 14);
                    StateFlow stateFlowIsFullWidthShade = this.this$0.shadeModeInteractor.isFullWidthShade();
                    C04331 c04331 = new C04331(0);
                    c04331.$stateLogger = traceStateLogger;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(traceStateLogger);
                    this.label = 1;
                    if (stateFlowIsFullWidthShade.collect(c04331, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getClass();
                    TraceStateLogger traceStateLogger = new TraceStateLogger(TrackGroupUtils.trackGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "shadeMode"), false, false, false, 14);
                    StateFlow shadeMode = this.this$0.shadeModeInteractor.getShadeMode();
                    C04321.C04331 c04331 = new C04321.C04331(i2);
                    c04331.$stateLogger = traceStateLogger;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(traceStateLogger);
                    this.label = 1;
                    if (shadeMode.collect(c04331, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$3$1, reason: invalid class name and collision with other inner class name */
            public final class C04341 implements FlowCollector {
                public static final C04341 INSTANCE = new C04341(0);
                public static final C04341 INSTANCE$1 = new C04341(1);
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ C04341(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            TrackTracer.Companion.instantForGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "shadeExpansion", ((Number) obj).floatValue());
                            break;
                        default:
                            TrackTracer.Companion.instantForGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "displayId", ((Number) obj).intValue());
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow shadeExpansion = this.this$0.shadeInteractor.getShadeExpansion();
                    C04341 c04341 = C04341.INSTANCE;
                    this.label = 1;
                    if (shadeExpansion.collect(c04341, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow displayId = ((ShadeDisplaysRepository) this.this$0.shadeDisplaysRepository.get()).getDisplayId();
                    AnonymousClass3.C04341 c04341 = AnonymousClass3.C04341.INSTANCE$1;
                    this.label = 1;
                    if (displayId.collect(c04341, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$5$1, reason: invalid class name and collision with other inner class name */
            public final class C04351 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ ShadeStateTraceLogger this$0;

                public /* synthetic */ C04351(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            Configuration configuration = (Configuration) obj;
                            TrackTracer.Companion.instantForGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "configurationChange#smallestScreenWidthDp", configuration.smallestScreenWidthDp);
                            LogBuffer logBuffer = this.this$0.logBuffer;
                            LogLevel logLevel = LogLevel.DEBUG;
                            final int i = 0;
                            Function1 function1 = new Function1() { // from class: com.android.systemui.shade.ShadeStateTraceLogger$start$1$5$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int int1;
                                    int int2;
                                    String str;
                                    String str2;
                                    LogMessage logMessage = (LogMessage) obj2;
                                    switch (i) {
                                        case 0:
                                            int1 = logMessage.getInt1();
                                            int2 = logMessage.getInt2();
                                            str = "New configuration change from Shade window. smallestScreenWidthDp: ";
                                            str2 = ", densityDpi: ";
                                            break;
                                        default:
                                            int1 = logMessage.getInt1();
                                            int2 = logMessage.getInt2();
                                            str = "New shadeHeaderHeight: ";
                                            str2 = ", displayId: ";
                                            break;
                                    }
                                    return TextFieldBuffer$$ExternalSyntheticOutline0.m(int1, int2, str, str2);
                                }
                            };
                            LogBuffer.Companion.getClass();
                            if (!LogBuffer.isLogBufferDisabled) {
                                LogMessage logMessageObtain = logBuffer.obtain(ShadeStateTraceLogger.TAG, logLevel, function1, null);
                                logMessageObtain.setInt1(configuration.smallestScreenWidthDp);
                                logMessageObtain.setInt2(configuration.densityDpi);
                                logBuffer.commit(logMessageObtain);
                            }
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            int iIntValue = ((Number) pair.component1()).intValue();
                            int iIntValue2 = ((Number) pair.component2()).intValue();
                            TrackTracer.Companion.instantForGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "shadeHeaderHeight", iIntValue);
                            LogBuffer logBuffer2 = this.this$0.logBuffer;
                            LogLevel logLevel2 = LogLevel.DEBUG;
                            final int i2 = 1;
                            Function1 function12 = new Function1() { // from class: com.android.systemui.shade.ShadeStateTraceLogger$start$1$5$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int int1;
                                    int int2;
                                    String str;
                                    String str2;
                                    LogMessage logMessage = (LogMessage) obj2;
                                    switch (i2) {
                                        case 0:
                                            int1 = logMessage.getInt1();
                                            int2 = logMessage.getInt2();
                                            str = "New configuration change from Shade window. smallestScreenWidthDp: ";
                                            str2 = ", densityDpi: ";
                                            break;
                                        default:
                                            int1 = logMessage.getInt1();
                                            int2 = logMessage.getInt2();
                                            str = "New shadeHeaderHeight: ";
                                            str2 = ", displayId: ";
                                            break;
                                    }
                                    return TextFieldBuffer$$ExternalSyntheticOutline0.m(int1, int2, str, str2);
                                }
                            };
                            LogBuffer.Companion.getClass();
                            if (!LogBuffer.isLogBufferDisabled) {
                                LogMessage logMessageObtain2 = logBuffer2.obtain(ShadeStateTraceLogger.TAG, logLevel2, function12, null);
                                logMessageObtain2.setInt1(iIntValue);
                                logMessageObtain2.setInt1(iIntValue2);
                                logBuffer2.commit(logMessageObtain2);
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow configurationValues = this.this$0.configurationRepository.getConfigurationValues();
                    ShadeStateTraceLogger shadeStateTraceLogger = this.this$0;
                    C04351 c04351 = new C04351(0);
                    c04351.this$0 = shadeStateTraceLogger;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (configurationValues.collect(c04351, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow onAnyConfigurationChange = this.this$0.configurationRepository.getOnAnyConfigurationChange();
                    ShadeStateTraceLogger shadeStateTraceLogger = this.this$0;
                    ShadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1 shadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1 = new ShadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1();
                    shadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = onAnyConfigurationChange;
                    shadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1.this$0 = shadeStateTraceLogger;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(shadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1);
                    ShadeStateTraceLogger shadeStateTraceLogger2 = this.this$0;
                    AnonymousClass5.C04351 c04351 = new AnonymousClass5.C04351(i2);
                    c04351.this$0 = shadeStateTraceLogger2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(c04351, this) == coroutine_suspended) {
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ShadeStateTraceLogger.this.new AnonymousClass1(continuation);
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
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new C04321(ShadeStateTraceLogger.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(ShadeStateTraceLogger.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(ShadeStateTraceLogger.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(ShadeStateTraceLogger.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(ShadeStateTraceLogger.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(ShadeStateTraceLogger.this, null), 3);
            return Unit.INSTANCE;
        }
    }

    public ShadeStateTraceLogger(ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, Lazy lazy, ConfigurationRepository configurationRepository, CoroutineScope coroutineScope, LogBuffer logBuffer, Context context) {
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.shadeDisplaysRepository = lazy;
        this.configurationRepository = configurationRepository;
        this.scope = coroutineScope;
        this.logBuffer = logBuffer;
        this.context = context;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, TAG, null, null, new AnonymousClass1(null), 6);
    }
}
