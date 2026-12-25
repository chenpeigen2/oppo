package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import android.content.Intent;
import android.safetycenter.SafetyCenterManager;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.sensorprivacy.domain.model.SensorPrivacyToggleTileModel;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SensorPrivacyToggleTileUserActionInteractor implements QSTileUserActionInteractor {
    private final ActivityStarter activityStarter;
    private final KeyguardInteractor keyguardInteractor;
    public Intent longClickIntent;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;
    private final SafetyCenterManager safetyCenterManager;
    public final int sensorId;
    private final IndividualSensorPrivacyController sensorPrivacyController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SensorPrivacyToggleTileUserActionInteractor create(int i);
    }

    public SensorPrivacyToggleTileUserActionInteractor(QSTileIntentUserInputHandler qSTileIntentUserInputHandler, KeyguardInteractor keyguardInteractor, ActivityStarter activityStarter, IndividualSensorPrivacyController individualSensorPrivacyController, SafetyCenterManager safetyCenterManager, int i) {
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.keyguardInteractor = keyguardInteractor;
        this.activityStarter = activityStarter;
        this.sensorPrivacyController = individualSensorPrivacyController;
        this.safetyCenterManager = safetyCenterManager;
        this.sensorId = i;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            boolean z = ((SensorPrivacyToggleTileModel) qSTileInput.getData()).isBlocked;
            if (((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).mSensorPrivacyManager.requiresAuthentication() && ((Boolean) this.keyguardInteractor.isKeyguardDismissible().getValue()).booleanValue() && this.keyguardInteractor.isKeyguardCurrentlyShowing()) {
                ActivityStarter activityStarter = this.activityStarter;
                SensorPrivacyToggleTileUserActionInteractor$handleInput$2$1 sensorPrivacyToggleTileUserActionInteractor$handleInput$2$1 = new SensorPrivacyToggleTileUserActionInteractor$handleInput$2$1();
                sensorPrivacyToggleTileUserActionInteractor$handleInput$2$1.this$0 = this;
                sensorPrivacyToggleTileUserActionInteractor$handleInput$2$1.$blocked = z;
                VarHandle.storeStoreFence();
                activityStarter.postQSRunnableDismissingKeyguard(sensorPrivacyToggleTileUserActionInteractor$handleInput$2$1);
                return Unit.INSTANCE;
            }
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).setSensorBlocked(1, this.sensorId, !z);
        } else {
            if (action instanceof QSTileUserAction.LongClick) {
                if (this.longClickIntent == null) {
                    this.longClickIntent = new Intent(this.safetyCenterManager.isSafetyCenterEnabled() ? "android.settings.PRIVACY_CONTROLS" : "android.settings.PRIVACY_SETTINGS");
                }
                QSTileIntentUserInputHandler qSTileIntentUserInputHandler = this.qsTileIntentUserActionHandler;
                Expandable expandable = ((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable();
                Intent intent = this.longClickIntent;
                qSTileIntentUserInputHandler.handle(expandable, intent != null ? intent : null, false);
            } else if (!(action instanceof QSTileUserAction.ToggleClick)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return Unit.INSTANCE;
    }
}
