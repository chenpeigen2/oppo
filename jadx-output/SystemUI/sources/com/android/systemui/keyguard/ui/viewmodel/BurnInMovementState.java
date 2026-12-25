package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.ui.geometry.Offset;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BurnInMovementState extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(BurnInMovementState.class, SurfaceAnimValueHolder.PROPERTY_TRANSLATION, "getTranslation-F1C5BW0()J", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, BurnInMovementState.class, SurfaceAnimValueHolder.PROPERTY_SCALE, "getScale()Lcom/android/systemui/keyguard/ui/viewmodel/BurnInScaleViewModel;", 0)};
    private final AodBurnInViewModel aodBurnInViewModel;
    private final ReadOnlyProperty scale$delegate;
    private final ReadOnlyProperty translation$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        BurnInMovementState create();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BurnInMovementState(AodBurnInViewModel aodBurnInViewModel) {
        super(3, null, false);
        this.aodBurnInViewModel = aodBurnInViewModel;
        StateFlow movement = aodBurnInViewModel.getMovement();
        BurnInMovementState$special$$inlined$map$1 burnInMovementState$special$$inlined$map$1 = new BurnInMovementState$special$$inlined$map$1(0 == true ? 1 : 0);
        burnInMovementState$special$$inlined$map$1.$this_unsafeTransform$inlined = movement;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) burnInMovementState$special$$inlined$map$1, (BurnInMovementState$special$$inlined$map$1) Offset.m2828boximpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)));
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.translation$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        StateFlow movement2 = aodBurnInViewModel.getMovement();
        BurnInMovementState$special$$inlined$map$1 burnInMovementState$special$$inlined$map$12 = new BurnInMovementState$special$$inlined$map$1(1);
        burnInMovementState$special$$inlined$map$12.$this_unsafeTransform$inlined = movement2;
        VarHandle.storeStoreFence();
        this.scale$delegate = hydratedStateOf((Flow) burnInMovementState$special$$inlined$map$12, (BurnInMovementState$special$$inlined$map$1) new BurnInScaleViewModel(0.9f, false)).provideDelegate(this, kPropertyArr[1]);
    }

    public final BurnInScaleViewModel getScale() {
        return (BurnInScaleViewModel) this.scale$delegate.getValue(this, $$delegatedProperties[1]);
    }

    /* renamed from: getTranslation-F1C5BW0, reason: not valid java name */
    public final long m6041getTranslationF1C5BW0() {
        return ((Offset) this.translation$delegate.getValue(this, $$delegatedProperties[0])).packedValue;
    }
}
