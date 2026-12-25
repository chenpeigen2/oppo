package com.android.systemui.qs.tiles.dialog;

import android.app.Dialog;
import android.util.Log;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentManager;
import com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy;
import com.android.systemui.retail.domain.interactor.RetailModeInteractor;
import com.android.systemui.retail.domain.interactor.impl.RetailModeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InternetDialogManager {
    public static final Companion Companion = new Companion();
    private static final String INTERACTION_JANK_TAG = "internet";
    private static SystemUIDialog dialog;
    private final CoroutineDispatcher bgDispatcher;
    private final InternetDetailsContentManager.Factory contentManagerFactory;
    public CoroutineScope coroutineScope;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final InternetDialogDelegateLegacy.Factory internetDialogDelegateLegacyFactory;
    private final RetailModeInteractor retailModeInteractor;
    private final ShadeDialogContextInteractor shadeDialogContextInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final SystemUIDialog.Factory systemUIDialogFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SystemUIDialog getDialog() {
            return InternetDialogManager.dialog;
        }

        public final void setDialog(SystemUIDialog systemUIDialog) {
            InternetDialogManager.dialog = systemUIDialog;
        }
    }

    public InternetDialogManager(DialogTransitionAnimator dialogTransitionAnimator, InternetDetailsContentManager.Factory factory, InternetDialogDelegateLegacy.Factory factory2, SystemUIDialog.Factory factory3, ShadeDialogContextInteractor shadeDialogContextInteractor, CoroutineDispatcher coroutineDispatcher, ShadeModeInteractor shadeModeInteractor, RetailModeInteractor retailModeInteractor) {
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.contentManagerFactory = factory;
        this.internetDialogDelegateLegacyFactory = factory2;
        this.systemUIDialogFactory = factory3;
        this.shadeDialogContextInteractor = shadeDialogContextInteractor;
        this.bgDispatcher = coroutineDispatcher;
        this.shadeModeInteractor = shadeModeInteractor;
        this.retailModeInteractor = retailModeInteractor;
    }

    public final void create(boolean z, boolean z2, boolean z3, Expandable expandable) {
        if (this.shadeModeInteractor.isDualShade()) {
            ((RetailModeInteractorImpl) this.retailModeInteractor).isInRetailMode();
        }
        if (dialog != null) {
            if (InternetDialogManagerKt.DEBUG) {
                Log.d("InternetDialogFactory", "InternetDialog is showing, do not create it twice.");
                return;
            }
            return;
        }
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(this.bgDispatcher.plus(TracingKt.newTracingContext("InternetDialogScope")));
        this.coroutineScope = CoroutineScope;
        InternetDialogDelegateLegacy.Factory factory = this.internetDialogDelegateLegacyFactory;
        if (CoroutineScope == null) {
            CoroutineScope = null;
        }
        dialog = factory.create(z, z2, z3, CoroutineScope).createDialog();
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(new DialogCuj(58, "internet")) : null;
        if (controllerDialogTransitionController == null) {
            SystemUIDialog systemUIDialog = dialog;
            if (systemUIDialog != null) {
                systemUIDialog.show();
                return;
            }
            return;
        }
        TransitionAnimator.Companion.getClass();
        DialogTransitionAnimator dialogTransitionAnimator = this.dialogTransitionAnimator;
        SystemUIDialog systemUIDialog2 = dialog;
        systemUIDialog2.getClass();
        dialogTransitionAnimator.show((Dialog) systemUIDialog2, controllerDialogTransitionController, true);
    }

    public final void destroyDialog() {
        if (InternetDialogManagerKt.DEBUG) {
            Log.d("InternetDialogFactory", "destroyDialog");
        }
        if (dialog != null) {
            CoroutineScope coroutineScope = this.coroutineScope;
            if (coroutineScope == null) {
                coroutineScope = null;
            }
            CoroutineScopeKt.cancel(coroutineScope, null);
        }
        dialog = null;
    }
}
