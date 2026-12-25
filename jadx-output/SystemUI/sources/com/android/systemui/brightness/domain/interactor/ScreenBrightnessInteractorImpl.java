package com.android.systemui.brightness.domain.interactor;

import com.android.systemui.brightness.data.repository.ScreenBrightnessRepository;
import com.android.systemui.brightness.domain.model.GammaBrightness;
import com.android.systemui.brightness.domain.model.GammaBrightnessExtKt;
import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenBrightnessInteractorImpl implements ScreenBrightnessInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TABLE_COLUMN_BRIGHTNESS = "brightness";

    @Deprecated
    public static final String TABLE_PREFIX_GAMMA = "gamma";
    private final CoroutineScope applicationScope;
    private final StateFlow brightnessOverriddenByWindow;
    private final Flow gammaBrightness;
    private final ScreenBrightnessRepository screenBrightnessRepository;
    private final TableLogBuffer tableBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenBrightnessInteractorImpl(ScreenBrightnessRepository screenBrightnessRepository, CoroutineScope coroutineScope, TableLogBuffer tableLogBuffer) {
        this.screenBrightnessRepository = screenBrightnessRepository;
        this.applicationScope = coroutineScope;
        this.tableBuffer = tableLogBuffer;
        Flow flowM5537logDiffForTableMDRYUY = GammaBrightnessExtKt.m5537logDiffForTableMDRYUY(FlowKt.combine(screenBrightnessRepository.getLinearBrightness(), screenBrightnessRepository.getMinLinearBrightness(), screenBrightnessRepository.getMaxLinearBrightness(), new ScreenBrightnessInteractorImpl$gammaBrightness$1$1(this, null)), tableLogBuffer, TABLE_PREFIX_GAMMA, "brightness", null);
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3);
        GammaBrightness gammaBrightness = new GammaBrightness();
        gammaBrightness.value = 0;
        VarHandle.storeStoreFence();
        this.gammaBrightness = FlowKt.stateIn(flowM5537logDiffForTableMDRYUY, coroutineScope, sharingStartedWhileSubscribed$default, gammaBrightness);
        this.brightnessOverriddenByWindow = screenBrightnessRepository.isBrightnessOverriddenByWindow();
    }

    private static /* synthetic */ void getApplicationScope$annotations() {
    }

    private static /* synthetic */ void getTableBuffer$annotations() {
    }

    @Override // com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor
    public StateFlow getBrightnessOverriddenByWindow() {
        return this.brightnessOverriddenByWindow;
    }

    @Override // com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor
    public Flow getGammaBrightness() {
        return this.gammaBrightness;
    }

    @Override // com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor
    /* renamed from: getMaxGammaBrightness-EFqf-m4 */
    public int mo5531getMaxGammaBrightnessEFqfm4() {
        return 65535;
    }

    @Override // com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor
    /* renamed from: getMinGammaBrightness-EFqf-m4 */
    public int mo5532getMinGammaBrightnessEFqfm4() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor
    /* renamed from: setBrightness-mbjqfMo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo5533setBrightnessmbjqfMo(int r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setBrightness$1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setBrightness$1 r0 = (com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setBrightness$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setBrightness$1 r0 = new com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setBrightness$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.L$0
            com.android.systemui.brightness.data.repository.ScreenBrightnessRepository r6 = (com.android.systemui.brightness.data.repository.ScreenBrightnessRepository) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.brightness.data.repository.ScreenBrightnessRepository r8 = r6.screenBrightnessRepository
            int r2 = r6.mo5532getMinGammaBrightnessEFqfm4()
            int r4 = r6.mo5531getMaxGammaBrightnessEFqfm4()
            int r2 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r7, r2, r4)
            r0.L$0 = r8
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.m5535toLinearBrightness4EP0OfE(r2, r0)
            if (r6 != r1) goto L52
            return r1
        L52:
            r5 = r8
            r8 = r6
            r6 = r5
        L55:
            com.android.systemui.brightness.data.model.LinearBrightness r8 = (com.android.systemui.brightness.data.model.LinearBrightness) r8
            float r7 = r8.floatValue
            r6.mo5528setBrightnessZb0n0tE(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl.mo5533setBrightnessmbjqfMo(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor
    /* renamed from: setTemporaryBrightness-mbjqfMo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo5534setTemporaryBrightnessmbjqfMo(int r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setTemporaryBrightness$1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setTemporaryBrightness$1 r0 = (com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setTemporaryBrightness$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setTemporaryBrightness$1 r0 = new com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$setTemporaryBrightness$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.L$0
            com.android.systemui.brightness.data.repository.ScreenBrightnessRepository r6 = (com.android.systemui.brightness.data.repository.ScreenBrightnessRepository) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.brightness.data.repository.ScreenBrightnessRepository r8 = r6.screenBrightnessRepository
            int r2 = r6.mo5532getMinGammaBrightnessEFqfm4()
            int r4 = r6.mo5531getMaxGammaBrightnessEFqfm4()
            int r2 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r7, r2, r4)
            r0.L$0 = r8
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.m5535toLinearBrightness4EP0OfE(r2, r0)
            if (r6 != r1) goto L52
            return r1
        L52:
            r5 = r8
            r8 = r6
            r6 = r5
        L55:
            com.android.systemui.brightness.data.model.LinearBrightness r8 = (com.android.systemui.brightness.data.model.LinearBrightness) r8
            float r7 = r8.floatValue
            r6.mo5529setTemporaryBrightnessZb0n0tE(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl.mo5534setTemporaryBrightnessmbjqfMo(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: toLinearBrightness-4EP0OfE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5535toLinearBrightness4EP0OfE(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$toLinearBrightness$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$toLinearBrightness$1 r0 = (com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$toLinearBrightness$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$toLinearBrightness$1 r0 = new com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl$toLinearBrightness$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2b
            int r5 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2b:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.brightness.data.repository.ScreenBrightnessRepository r4 = r4.screenBrightnessRepository
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.getMinMaxLinearBrightness(r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r4 = r6.getFirst()
            com.android.systemui.brightness.data.model.LinearBrightness r4 = (com.android.systemui.brightness.data.model.LinearBrightness) r4
            float r4 = r4.floatValue
            java.lang.Object r6 = r6.getSecond()
            com.android.systemui.brightness.data.model.LinearBrightness r6 = (com.android.systemui.brightness.data.model.LinearBrightness) r6
            float r6 = r6.floatValue
            float r4 = com.android.settingslib.display.BrightnessUtils.convertGammaToLinearFloat(r4, r6, r5)
            com.android.systemui.brightness.data.model.LinearBrightness r4 = com.android.systemui.brightness.data.model.LinearBrightness.m5524boximpl(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractorImpl.m5535toLinearBrightness4EP0OfE(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
