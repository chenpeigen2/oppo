package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AodBurnInSection extends KeyguardSection {
    public AodBurnInLayer burnInLayer;
    private final KeyguardClockViewModel clockViewModel;
    private final Context context;
    private final Lazy emptyView$delegate;
    private final KeyguardRootView rootView;

    /* renamed from: $r8$lambda$4UK6p-HWFjEkKy4dzVjts7bqJLY, reason: not valid java name */
    public static View m6036$r8$lambda$4UK6pHWFjEkKy4dzVjts7bqJLY(AodBurnInSection aodBurnInSection) {
        View view = new View(aodBurnInSection.context, null);
        view.setId(R.id.burn_in_layer_empty_view);
        view.setVisibility(8);
        return view;
    }

    public AodBurnInSection(Context context, KeyguardRootView keyguardRootView, KeyguardClockViewModel keyguardClockViewModel) {
        this.context = context;
        this.rootView = keyguardRootView;
        this.clockViewModel = keyguardClockViewModel;
        AodBurnInSection$$ExternalSyntheticLambda0 aodBurnInSection$$ExternalSyntheticLambda0 = new AodBurnInSection$$ExternalSyntheticLambda0();
        aodBurnInSection$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.emptyView$delegate = LazyKt__LazyJVMKt.lazy(aodBurnInSection$$ExternalSyntheticLambda0);
    }

    private final View getEmptyView() {
        return (View) this.emptyView$delegate.getValue();
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        if (getEmptyView().getParent() != null) {
            ViewParent parent = getEmptyView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(getEmptyView());
            }
        }
        constraintLayout.addView(getEmptyView());
        AodBurnInLayer aodBurnInLayer = new AodBurnInLayer(this.context);
        aodBurnInLayer.setId(R.id.burn_in_layer);
        aodBurnInLayer.registerListener(aodBurnInLayer.getRootView());
        aodBurnInLayer.addView(getEmptyView());
        this.burnInLayer = aodBurnInLayer;
        constraintLayout.addView(aodBurnInLayer);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.constrainHeight(R.id.burn_in_layer_empty_view, 1);
        constraintSet.constrainWidth(R.id.burn_in_layer_empty_view, 0);
        constraintSet.connect(R.id.burn_in_layer_empty_view, 4, 0, 4);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        KeyguardClockViewModel keyguardClockViewModel = this.clockViewModel;
        AodBurnInLayer aodBurnInLayer = this.burnInLayer;
        if (aodBurnInLayer == null) {
            aodBurnInLayer = null;
        }
        keyguardClockViewModel.setBurnInLayer(aodBurnInLayer);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        AodBurnInLayer aodBurnInLayer = this.burnInLayer;
        if (aodBurnInLayer == null) {
            aodBurnInLayer = null;
        }
        aodBurnInLayer.unregisterListener(this.rootView);
        ExtensionsKt.removeView(constraintLayout, R.id.burn_in_layer);
    }
}
