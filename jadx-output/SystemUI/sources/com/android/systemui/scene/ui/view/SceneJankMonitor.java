package com.android.systemui.scene.ui.view;

import android.view.View;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.scene.shared.model.Overlays;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneJankMonitor extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final ReadOnlyProperty authMethod$delegate;
    private final DeviceUnlockedInteractor deviceUnlockedInteractor;
    private final InteractionJankMonitor interactionJankMonitor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SceneJankMonitor create();
    }

    public static Unit $r8$lambda$MOHr66ad5rKOflTgeZVy4VckJHY(SceneJankMonitor sceneJankMonitor, int i) {
        sceneJankMonitor.interactionJankMonitor.end(i);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$hZTVNaJUa1JPxyr2SFNZqL3WNok(String str, SceneJankMonitor sceneJankMonitor, View view, int i) {
        InteractionJankMonitor interactionJankMonitor = sceneJankMonitor.interactionJankMonitor;
        if (str == null) {
            interactionJankMonitor.begin(view, i);
        } else {
            interactionJankMonitor.begin(view, i, str);
        }
        return Unit.INSTANCE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SceneJankMonitor.class, "authMethod", "getAuthMethod()Lcom/android/systemui/authentication/shared/model/AuthenticationMethodModel;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public SceneJankMonitor(AuthenticationInteractor authenticationInteractor, DeviceUnlockedInteractor deviceUnlockedInteractor, InteractionJankMonitor interactionJankMonitor) {
        super(3, null, false);
        this.deviceUnlockedInteractor = deviceUnlockedInteractor;
        this.interactionJankMonitor = interactionJankMonitor;
        this.authMethod$delegate = hydratedStateOf(authenticationInteractor.getAuthenticationMethod(), (StateFlow) null).provideDelegate(this, $$delegatedProperties[0]);
    }

    private final AuthenticationMethodModel getAuthMethod() {
        return (AuthenticationMethodModel) this.authMethod$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void onTransitionEnd(ContentKey contentKey, ContentKey contentKey2, Integer num) {
        SceneJankMonitor$$ExternalSyntheticLambda1 sceneJankMonitor$$ExternalSyntheticLambda1 = new SceneJankMonitor$$ExternalSyntheticLambda1();
        sceneJankMonitor$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        orCalculated(num, contentKey, contentKey2, sceneJankMonitor$$ExternalSyntheticLambda1);
    }

    public final void onTransitionStart(View view, ContentKey contentKey, ContentKey contentKey2, Integer num, String str) {
        SceneJankMonitor$$ExternalSyntheticLambda0 sceneJankMonitor$$ExternalSyntheticLambda0 = new SceneJankMonitor$$ExternalSyntheticLambda0();
        sceneJankMonitor$$ExternalSyntheticLambda0.f$0 = str;
        sceneJankMonitor$$ExternalSyntheticLambda0.f$1 = this;
        sceneJankMonitor$$ExternalSyntheticLambda0.f$2 = view;
        VarHandle.storeStoreFence();
        orCalculated(num, contentKey, contentKey2, sceneJankMonitor$$ExternalSyntheticLambda0);
    }

    public final void orCalculated(Integer num, ContentKey contentKey, ContentKey contentKey2, Function1 function1) {
        int i;
        if (num == null) {
            boolean z = ((DeviceUnlockStatus) this.deviceUnlockedInteractor.getDeviceUnlockStatus().getValue()).isUnlocked;
            OverlayKey overlayKey = Overlays.Bouncer;
            if (Intrinsics.areEqual(contentKey2, overlayKey)) {
                AuthenticationMethodModel authMethod = getAuthMethod();
                if ((authMethod instanceof AuthenticationMethodModel.Pin) || (authMethod instanceof AuthenticationMethodModel.Sim)) {
                    i = 19;
                } else if (authMethod instanceof AuthenticationMethodModel.Pattern) {
                    i = 18;
                } else {
                    if (authMethod instanceof AuthenticationMethodModel.Password) {
                        i = 17;
                    }
                    num = null;
                }
                num = i;
            } else {
                if (Intrinsics.areEqual(contentKey, overlayKey) && z) {
                    AuthenticationMethodModel authMethod2 = getAuthMethod();
                    if ((authMethod2 instanceof AuthenticationMethodModel.Pin) || (authMethod2 instanceof AuthenticationMethodModel.Sim)) {
                        i = 22;
                    } else if (authMethod2 instanceof AuthenticationMethodModel.Pattern) {
                        i = 21;
                    } else if (authMethod2 instanceof AuthenticationMethodModel.Password) {
                        i = 20;
                    }
                    num = i;
                }
                num = null;
            }
        }
        if (num != null) {
            function1.invoke(num);
        }
    }
}
