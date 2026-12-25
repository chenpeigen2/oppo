package com.android.systemui.statusbar.notification.stack.domain.interactor;

import android.content.Context;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SharedNotificationContainerInteractor {
    private final MutableStateFlow _topPosition;
    private final Flow configurationBasedDimensions;
    private final Context context;
    private final SharedNotificationContainerInteractorLogger logger;
    private final Flow notificationStackChanged;
    private final MutableStateFlow notificationStackChangedDebounced;
    private final MutableStateFlow notificationStackChangedInstant;
    private final Lazy oplusNotificationContainerEx;
    private final Lazy splitShadeStateController;
    private final StateFlow topPosition;
    private final Flow useExtraShelfSpace;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConfigurationBasedDimensions {
        public final int keyguardSplitShadeTopMargin;
        public final int marginBottom;
        public final int marginHorizontal;
        public final int marginTop;
        public final int marginTopLargeScreen;
        public final boolean useLargeScreenHeader;
        public final boolean useSplitShade;

        public ConfigurationBasedDimensions(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
            this.useSplitShade = z;
            this.useLargeScreenHeader = z2;
            this.marginHorizontal = i;
            this.marginBottom = i2;
            this.marginTop = i3;
            this.marginTopLargeScreen = i4;
            this.keyguardSplitShadeTopMargin = i5;
        }

        public final ConfigurationBasedDimensions copy(boolean z, boolean z2, int i, int i2, int i3, int i4, int i5) {
            return new ConfigurationBasedDimensions(i, i2, i3, i4, i5, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigurationBasedDimensions)) {
                return false;
            }
            ConfigurationBasedDimensions configurationBasedDimensions = (ConfigurationBasedDimensions) obj;
            return this.useSplitShade == configurationBasedDimensions.useSplitShade && this.useLargeScreenHeader == configurationBasedDimensions.useLargeScreenHeader && this.marginHorizontal == configurationBasedDimensions.marginHorizontal && this.marginBottom == configurationBasedDimensions.marginBottom && this.marginTop == configurationBasedDimensions.marginTop && this.marginTopLargeScreen == configurationBasedDimensions.marginTopLargeScreen && this.keyguardSplitShadeTopMargin == configurationBasedDimensions.keyguardSplitShadeTopMargin;
        }

        public final int getKeyguardSplitShadeTopMargin() {
            return this.keyguardSplitShadeTopMargin;
        }

        public final int getMarginBottom() {
            return this.marginBottom;
        }

        public final int getMarginHorizontal() {
            return this.marginHorizontal;
        }

        public final int getMarginTop() {
            return this.marginTop;
        }

        public final int getMarginTopLargeScreen() {
            return this.marginTopLargeScreen;
        }

        public final boolean getUseLargeScreenHeader() {
            return this.useLargeScreenHeader;
        }

        public final boolean getUseSplitShade() {
            return this.useSplitShade;
        }

        public final int hashCode() {
            return Integer.hashCode(this.keyguardSplitShadeTopMargin) + MonoSpline$$ExternalSyntheticOutline0.m(this.marginTopLargeScreen, MonoSpline$$ExternalSyntheticOutline0.m(this.marginTop, MonoSpline$$ExternalSyntheticOutline0.m(this.marginBottom, MonoSpline$$ExternalSyntheticOutline0.m(this.marginHorizontal, ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.useSplitShade) * 31, 31, this.useLargeScreenHeader), 31), 31), 31), 31);
        }

        public String toString() {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("ConfigurationBasedDimensions(useSplitShade=", ", useLargeScreenHeader=", ", marginHorizontal=", this.useSplitShade, this.useLargeScreenHeader);
            RectList$$ExternalSyntheticOutline0.m(this.marginHorizontal, this.marginBottom, ", marginBottom=", ", marginTop=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.marginTop, this.marginTopLargeScreen, ", marginTopLargeScreen=", ", keyguardSplitShadeTopMargin=", sbM);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.keyguardSplitShadeTopMargin, ")", sbM);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$notificationStackChanged$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ long J$0;
        /* synthetic */ long J$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            long jLongValue = ((Number) obj).longValue();
            long jLongValue2 = ((Number) obj2).longValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.J$0 = jLongValue;
            anonymousClass1.J$1 = jLongValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j = this.J$0;
            long j2 = this.J$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxLong(j + j2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public SharedNotificationContainerInteractor(Context context, Lazy lazy, ConfigurationInteractor configurationInteractor, KeyguardInteractor keyguardInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, Lazy lazy2, Lazy lazy3, SharedNotificationContainerInteractorLogger sharedNotificationContainerInteractorLogger) {
        this.context = context;
        this.splitShadeStateController = lazy;
        this.oplusNotificationContainerEx = lazy3;
        this.logger = sharedNotificationContainerInteractorLogger;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this._topPosition = MutableStateFlow;
        this.topPosition = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(0L);
        this.notificationStackChangedDebounced = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(0L);
        this.notificationStackChangedInstant = MutableStateFlow3;
        this.notificationStackChanged = FlowKt.flowCombine(FlowKt.debounce(MutableStateFlow2, 20L), MutableStateFlow3, new AnonymousClass1(3, null));
        Flow onAnyConfigurationChange = configurationInteractor.getOnAnyConfigurationChange();
        SharedNotificationContainerInteractor$special$$inlined$map$1 sharedNotificationContainerInteractor$special$$inlined$map$1 = new SharedNotificationContainerInteractor$special$$inlined$map$1();
        sharedNotificationContainerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = onAnyConfigurationChange;
        sharedNotificationContainerInteractor$special$$inlined$map$1.this$0 = this;
        sharedNotificationContainerInteractor$special$$inlined$map$1.$largeScreenHeaderHelperLazy$inlined = lazy2;
        VarHandle.storeStoreFence();
        this.configurationBasedDimensions = FlowKt.distinctUntilChanged(sharedNotificationContainerInteractor$special$$inlined$map$1);
        this.useExtraShelfSpace = FlowKt.combine(keyguardInteractor.getAmbientIndicationVisible(), deviceEntryUdfpsInteractor.isUdfpsSupported(), new SharedNotificationContainerInteractor$useExtraShelfSpace$1(3, null));
    }

    @Deprecated
    public static /* synthetic */ void getConfigurationBasedDimensions$annotations() {
    }

    public final Flow getConfigurationBasedDimensions() {
        return this.configurationBasedDimensions;
    }

    public final Flow getNotificationStackChanged() {
        return this.notificationStackChanged;
    }

    public final StateFlow getTopPosition() {
        return this.topPosition;
    }

    public final Flow getUseExtraShelfSpace() {
        return this.useExtraShelfSpace;
    }

    public final void notificationStackChanged() {
        MutableStateFlow mutableStateFlow = this.notificationStackChangedDebounced;
        mutableStateFlow.setValue(Long.valueOf(((Number) mutableStateFlow.getValue()).longValue() + 1));
    }

    public final void notificationsInStackChangedInstant() {
        MutableStateFlow mutableStateFlow = this.notificationStackChangedInstant;
        mutableStateFlow.setValue(Long.valueOf(((Number) mutableStateFlow.getValue()).longValue() + 1));
    }

    public final void setTopPosition(float f) {
        this._topPosition.setValue(Float.valueOf(f));
    }
}
