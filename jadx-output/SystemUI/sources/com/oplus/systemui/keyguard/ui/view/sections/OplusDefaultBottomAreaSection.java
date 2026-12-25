package com.oplus.systemui.keyguard.ui.view.sections;

import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardIndicationAreaViewModel;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder;
import com.oplus.systemui.keyguard.ui.view.OplusKeyguardBottomAreaView;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusDefaultBottomAreaSection extends KeyguardSection {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusDefaultBottomAreaSection";
    private final Context context;
    private final KeyguardIndicationController indicationController;
    private final OplusKeyguardBottomAreaController keyguardBottomAreaController;
    private final OplusKeyguardBottomAreaView keyguardBottomAreaView;
    private final OplusKeyguardBottomAreaViewModel keyguardBottomAreaViewModel;
    private final KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel;
    private final Lazy oplusKeyguardStyleBaseUIController;
    private final Lazy oplusKeyguardUnlockAnimationController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusDefaultBottomAreaSection(Context context, OplusKeyguardBottomAreaView oplusKeyguardBottomAreaView, OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, KeyguardIndicationController keyguardIndicationController, Lazy lazy, Lazy lazy2) {
        this.context = context;
        this.keyguardBottomAreaView = oplusKeyguardBottomAreaView;
        this.keyguardBottomAreaViewModel = oplusKeyguardBottomAreaViewModel;
        this.keyguardBottomAreaController = oplusKeyguardBottomAreaController;
        this.keyguardIndicationAreaViewModel = keyguardIndicationAreaViewModel;
        this.indicationController = keyguardIndicationController;
        this.oplusKeyguardStyleBaseUIController = lazy;
        this.oplusKeyguardUnlockAnimationController = lazy2;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        OplusKeyguardBottomAreaViewBinder.bind(this.context, this.keyguardBottomAreaView, this.keyguardBottomAreaViewModel, this.keyguardBottomAreaController, (OplusKeyguardStyleBaseUIControllerImpl) this.oplusKeyguardStyleBaseUIController.get(), (OplusKeyguardUnlockAnimationControllerExImpl) this.oplusKeyguardUnlockAnimationController.get());
        ViewGroup viewGroup = (ViewGroup) this.keyguardBottomAreaView.findViewById(R.id.keyguard_indication_area);
        if (viewGroup != null) {
            KeyguardIndicationAreaBinder.bind(viewGroup, this.keyguardIndicationAreaViewModel, this.indicationController);
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusDefaultBottomAreaSection-->can not find bottomAreaViewId");
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
    }
}
