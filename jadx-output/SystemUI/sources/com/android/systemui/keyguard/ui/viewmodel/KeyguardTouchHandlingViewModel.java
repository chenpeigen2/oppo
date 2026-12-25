package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardTouchHandlingViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(KeyguardTouchHandlingViewModel.class, "isLongPressHandlingEnabled", "isLongPressHandlingEnabled()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, KeyguardTouchHandlingViewModel.class, "isDoubleTapHandlingEnabled", "isDoubleTapHandlingEnabled()Z", 0)};
    private final Flow accessibilityOverlayBoundsWhenListeningForUdfps;
    private final FalsingManager falsingManager;
    private final KeyguardTouchHandlingInteractor interactor;
    private final State isCommunalAvailable$delegate;
    private final ReadOnlyProperty isDoubleTapHandlingEnabled$delegate;
    private final ReadOnlyProperty isLongPressHandlingEnabled$delegate;
    private final KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel;
    private final MSDLPlayer msdlPlayer;
    private final SceneInteractor sceneInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        KeyguardTouchHandlingViewModel create();
    }

    public KeyguardTouchHandlingViewModel(KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor, MSDLPlayer mSDLPlayer, FalsingManager falsingManager, KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, SceneInteractor sceneInteractor, CommunalInteractor communalInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor) {
        super(3, null, false);
        this.interactor = keyguardTouchHandlingInteractor;
        this.msdlPlayer = mSDLPlayer;
        this.falsingManager = falsingManager;
        this.keyguardSettingsMenuViewModel = keyguardSettingsMenuViewModel;
        this.sceneInteractor = sceneInteractor;
        this.accessibilityOverlayBoundsWhenListeningForUdfps = FlowKt.combine(keyguardTouchHandlingInteractor.getUdfpsAccessibilityOverlayBounds(), deviceEntryUdfpsInteractor.isListeningForUdfps(), new KeyguardTouchHandlingViewModel$accessibilityOverlayBoundsWhenListeningForUdfps$1(3, null));
        StateFlow stateFlowIsLongPressHandlingEnabled = keyguardTouchHandlingInteractor.isLongPressHandlingEnabled();
        Boolean bool = Boolean.FALSE;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) stateFlowIsLongPressHandlingEnabled, (StateFlow) bool);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isLongPressHandlingEnabled$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.isDoubleTapHandlingEnabled$delegate = hydratedStateOf((Flow) keyguardTouchHandlingInteractor.isDoubleTapHandlingEnabled(), (StateFlow) bool).provideDelegate(this, kPropertyArr[1]);
        this.isCommunalAvailable$delegate = hydratedStateOf(communalInteractor.isCommunalAvailable(), "KeyguardTouchHandlingViewModel.hydrator", bool);
    }

    public final Flow getAccessibilityOverlayBoundsWhenListeningForUdfps() {
        return this.accessibilityOverlayBoundsWhenListeningForUdfps;
    }

    public final void goToCommunalSceneViaA11yInteraction() {
        SceneInteractor.changeScene$default(this.sceneInteractor, Scenes.Communal, "Transitioning due to a11y interaction.", null, null, false, null, 60);
    }

    public final boolean isCommunalAvailable() {
        return ((Boolean) this.isCommunalAvailable$delegate.getValue()).booleanValue();
    }

    public final boolean isDoubleTapHandlingEnabled() {
        return ((Boolean) this.isDoubleTapHandlingEnabled$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final boolean isLongPressHandlingEnabled() {
        return ((Boolean) this.isLongPressHandlingEnabled$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final void onClick(float f, float f2) {
        this.interactor.onClick(f, f2);
    }

    public final void onDoubleClick() {
        this.interactor.onDoubleClick();
    }

    public final void onLongPress() {
        MSDLPlayer mSDLPlayer = this.msdlPlayer;
        MSDLToken mSDLToken = MSDLToken.LONG_PRESS;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
        this.interactor.onLongPress();
    }

    public final void onSceneClick() {
        this.interactor.getClass();
    }

    public final void onTouchedOutside() {
        this.interactor.hideMenu();
    }

    public final void openKeyguardSettingsPopupMenu() {
        this.keyguardSettingsMenuViewModel.openKeyguardSettingsPopupMenu();
    }
}
