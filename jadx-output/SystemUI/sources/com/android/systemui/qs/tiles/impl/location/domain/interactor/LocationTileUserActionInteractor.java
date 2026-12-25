package com.android.systemui.qs.tiles.impl.location.domain.interactor;

import android.content.Intent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.location.domain.model.LocationTileModel;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.LocationController;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationTileUserActionInteractor implements QSTileUserActionInteractor {
    private final ActivityStarter activityStarter;
    private final CoroutineScope applicationScope;
    private final CoroutineContext coroutineContext;
    private final KeyguardStateController keyguardController;
    private final LocationController locationController;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;

    public LocationTileUserActionInteractor(CoroutineContext coroutineContext, CoroutineScope coroutineScope, LocationController locationController, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, ActivityStarter activityStarter, KeyguardStateController keyguardStateController) {
        this.coroutineContext = coroutineContext;
        this.applicationScope = coroutineScope;
        this.locationController = locationController;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.activityStarter = activityStarter;
        this.keyguardController = keyguardStateController;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            boolean z = ((LocationTileModel) qSTileInput.getData()).isEnabled;
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardController;
            if (keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing) {
                ActivityStarter activityStarter = this.activityStarter;
                LocationTileUserActionInteractor$handleInput$2$1 locationTileUserActionInteractor$handleInput$2$1 = new LocationTileUserActionInteractor$handleInput$2$1();
                locationTileUserActionInteractor$handleInput$2$1.this$0 = this;
                locationTileUserActionInteractor$handleInput$2$1.$wasEnabled = z;
                VarHandle.storeStoreFence();
                activityStarter.postQSRunnableDismissingKeyguard(locationTileUserActionInteractor$handleInput$2$1);
            } else {
                Object objWithContext = BuildersKt.withContext(this.coroutineContext, new LocationTileUserActionInteractor$handleInput$2$2(this, z, null), continuation);
                if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objWithContext;
                }
            }
        } else if (action instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), false);
        } else if (!(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
