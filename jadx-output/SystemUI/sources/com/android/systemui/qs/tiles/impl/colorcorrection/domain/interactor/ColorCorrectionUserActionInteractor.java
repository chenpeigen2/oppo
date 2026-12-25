package com.android.systemui.qs.tiles.impl.colorcorrection.domain.interactor;

import android.content.Intent;
import com.android.systemui.accessibility.data.repository.ColorCorrectionRepository;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.colorcorrection.domain.model.ColorCorrectionTileModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ColorCorrectionUserActionInteractor implements QSTileUserActionInteractor {
    private final ColorCorrectionRepository colorCorrectionRepository;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;
    private final QSSettingsPackageRepository settingsPackageRepository;

    public ColorCorrectionUserActionInteractor(ColorCorrectionRepository colorCorrectionRepository, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, QSSettingsPackageRepository qSSettingsPackageRepository) {
        this.colorCorrectionRepository = colorCorrectionRepository;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.settingsPackageRepository = qSSettingsPackageRepository;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            Object isEnabled = this.colorCorrectionRepository.setIsEnabled(!((ColorCorrectionTileModel) qSTileInput.getData()).isEnabled, qSTileInput.getUser(), continuation);
            if (isEnabled == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return isEnabled;
            }
        } else if (action instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), new Intent("com.android.settings.ACCESSIBILITY_COLOR_SPACE_SETTINGS").setPackage(this.settingsPackageRepository.getSettingsPackageName()), false);
        } else if (!(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
