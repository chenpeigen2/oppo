package com.android.systemui.qs.tiles.impl.fontscaling.domain.interactor;

import android.content.Intent;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FontScalingTileUserActionInteractor implements QSTileUserActionInteractor {
    public static final Companion Companion = new Companion();
    private static final String INTERACTION_JANK_TAG = "font_scaling";
    private final ActivityStarter activityStarter;
    private final CoroutineContext coroutineContext;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final Provider fontScalingDialogDelegateProvider;
    private final KeyguardStateController keyguardStateController;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;
    private final QSSettingsPackageRepository settingsPackageRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FontScalingTileUserActionInteractor(CoroutineContext coroutineContext, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, Provider provider, KeyguardStateController keyguardStateController, DialogTransitionAnimator dialogTransitionAnimator, ActivityStarter activityStarter, QSSettingsPackageRepository qSSettingsPackageRepository) {
        this.coroutineContext = coroutineContext;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.fontScalingDialogDelegateProvider = provider;
        this.keyguardStateController = keyguardStateController;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.activityStarter = activityStarter;
        this.settingsPackageRepository = qSSettingsPackageRepository;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        boolean z = false;
        if (action instanceof QSTileUserAction.Click) {
            if (((QSTileUserAction.Click) qSTileInput.getAction()).getExpandable() != null && !((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) {
                z = true;
            }
            FontScalingTileUserActionInteractor$handleInput$2$runnable$1 fontScalingTileUserActionInteractor$handleInput$2$runnable$1 = new FontScalingTileUserActionInteractor$handleInput$2$runnable$1();
            fontScalingTileUserActionInteractor$handleInput$2$runnable$1.this$0 = this;
            fontScalingTileUserActionInteractor$handleInput$2$runnable$1.$animateFromExpandable = z;
            fontScalingTileUserActionInteractor$handleInput$2$runnable$1.$this_with = qSTileInput;
            VarHandle.storeStoreFence();
            Object objWithContext = BuildersKt.withContext(this.coroutineContext, new FontScalingTileUserActionInteractor$handleInput$2$1(this, fontScalingTileUserActionInteractor$handleInput$2$runnable$1, null), continuation);
            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objWithContext;
            }
        } else if (action instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), new Intent("android.settings.TEXT_READING_SETTINGS").setPackage(this.settingsPackageRepository.getSettingsPackageName()), false);
        } else if (!(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
