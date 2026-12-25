package com.android.systemui.keyboard.docking.ui.viewmodel;

import android.content.Context;
import android.view.WindowManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.keyboard.docking.domain.interactor.KeyboardDockingIndicationInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardDockingIndicationViewModel {
    private static final Companion Companion = new Companion();
    private final MutableStateFlow _edgeGlow;
    private final CoroutineScope backgroundScope;
    private final Context context;
    private final StateFlow edgeGlow;
    private final Flow keyboardConnected;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.docking.ui.viewmodel.KeyboardDockingIndicationViewModel$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConfigurationInteractor $configurationInteractor;
        int label;
        final /* synthetic */ KeyboardDockingIndicationViewModel this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyboard.docking.ui.viewmodel.KeyboardDockingIndicationViewModel$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02011 implements FlowCollector {
            public /* synthetic */ KeyboardDockingIndicationViewModel this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                KeyboardDockingIndicationViewModel keyboardDockingIndicationViewModel = this.this$0;
                keyboardDockingIndicationViewModel._edgeGlow.setValue(keyboardDockingIndicationViewModel.createEffectConfig());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ConfigurationInteractor configurationInteractor, KeyboardDockingIndicationViewModel keyboardDockingIndicationViewModel, Continuation continuation) {
            super(2, continuation);
            this.$configurationInteractor = configurationInteractor;
            this.this$0 = keyboardDockingIndicationViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$configurationInteractor, this.this$0, continuation);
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
                Flow onAnyConfigurationChange = this.$configurationInteractor.getOnAnyConfigurationChange();
                KeyboardDockingIndicationViewModel keyboardDockingIndicationViewModel = this.this$0;
                C02011 c02011 = new C02011();
                c02011.this$0 = keyboardDockingIndicationViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (onAnyConfigurationChange.collect(c02011, this) == coroutine_suspended) {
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
    public final class Companion {
    }

    public KeyboardDockingIndicationViewModel(WindowManager windowManager, Context context, KeyboardDockingIndicationInteractor keyboardDockingIndicationInteractor, ConfigurationInteractor configurationInteractor, CoroutineScope coroutineScope) {
        this.windowManager = windowManager;
        this.context = context;
        this.backgroundScope = coroutineScope;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(createEffectConfig());
        this._edgeGlow = MutableStateFlow;
        this.edgeGlow = FlowKt.asStateFlow(MutableStateFlow);
        this.keyboardConnected = keyboardDockingIndicationInteractor.getOnKeyboardConnected();
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(configurationInteractor, this, null), 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.systemui.surfaceeffects.core.glowboxeffect.GlowBoxConfig createEffectConfig() {
        /*
            r24 = this;
            r0 = r24
            android.view.WindowManager r1 = r0.windowManager
            android.view.WindowMetrics r1 = r1.getCurrentWindowMetrics()
            android.graphics.Rect r1 = r1.getBounds()
            int r2 = r1.width()
            float r2 = (float) r2
            int r1 = r1.height()
            float r1 = (float) r1
            android.content.Context r3 = r0.context
            android.view.Display r3 = r3.getDisplay()
            int r3 = r3.getRotation()
            r4 = 1133903872(0x43960000, float:300.0)
            r5 = 1101004800(0x41a00000, float:20.0)
            r6 = 1056964608(0x3f000000, float:0.5)
            if (r3 == 0) goto L34
            r7 = 1
            r8 = -1013579776(0xffffffffc3960000, float:-300.0)
            r9 = 0
            if (r3 == r7) goto L52
            r7 = 2
            if (r3 == r7) goto L4a
            r7 = 3
            if (r3 == r7) goto L3f
        L34:
            float r8 = r1 * r6
            float r3 = r2 + r4
            r15 = r1
            r12 = r2
            r10 = r3
            r14 = r5
            r11 = r8
            r13 = r11
            goto L59
        L3f:
            float r8 = r2 * r6
            float r3 = r1 + r4
            r13 = r1
            r14 = r2
            r11 = r3
            r15 = r5
            r10 = r8
            r12 = r10
            goto L59
        L4a:
            float r6 = r6 * r1
            r15 = r1
            r14 = r5
            r11 = r6
            r13 = r11
            r10 = r8
            r12 = r9
            goto L59
        L52:
            float r6 = r6 * r2
            r14 = r2
            r15 = r5
            r10 = r6
            r12 = r10
            r11 = r8
            r13 = r9
        L59:
            com.android.systemui.surfaceeffects.core.glowboxeffect.GlowBoxConfig r9 = new com.android.systemui.surfaceeffects.core.glowboxeffect.GlowBoxConfig
            android.content.Context r0 = r0.context
            r1 = 16843829(0x1010435, float:2.3696576E-38)
            android.content.res.ColorStateList r0 = com.android.settingslib.Utils.getColorAttr(r1, r0)
            int r16 = r0.getDefaultColor()
            r20 = 800(0x320, double:3.953E-321)
            r22 = 800(0x320, double:3.953E-321)
            r17 = 1143930880(0x442f0000, float:700.0)
            r18 = 3000(0xbb8, double:1.482E-320)
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r20, r22)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.docking.ui.viewmodel.KeyboardDockingIndicationViewModel.createEffectConfig():com.android.systemui.surfaceeffects.core.glowboxeffect.GlowBoxConfig");
    }

    public final StateFlow getEdgeGlow() {
        return this.edgeGlow;
    }

    public final Flow getKeyboardConnected() {
        return this.keyboardConnected;
    }
}
