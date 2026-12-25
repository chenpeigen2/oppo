package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.kairos.util.WithPrev;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModelKairos;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconBinderKairos$$ExternalSyntheticLambda24 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LocationBasedMobileViewModelKairos f$0;
    public /* synthetic */ ViewGroup f$1;
    public /* synthetic */ ImageView f$2;
    public /* synthetic */ Object f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos = this.f$0;
                ViewGroup viewGroup = this.f$1;
                ImageView imageView = this.f$2;
                SignalDrawable signalDrawable = (SignalDrawable) this.f$3;
                WithPrev withPrev = (WithPrev) obj2;
                SignalIconModel signalIconModel = (SignalIconModel) withPrev.previousValue;
                SignalIconModel signalIconModel2 = (SignalIconModel) withPrev.newValue;
                boolean z = signalIconModel == null || (signalIconModel.getClass() != signalIconModel2.getClass() && ((signalIconModel instanceof SignalIconModel.Satellite) || (signalIconModel2 instanceof SignalIconModel.Satellite))) || ((signalIconModel instanceof SignalIconModel.CellularTypeIconModel) && (signalIconModel2 instanceof SignalIconModel.CellularTypeIconModel) && ((SignalIconModel.CellularTypeIconModel) signalIconModel).getNumberOfLevels() != ((SignalIconModel.CellularTypeIconModel) signalIconModel2).getNumberOfLevels());
                if (signalIconModel2 instanceof SignalIconModel.CellularTypeIconModel) {
                    SignalIconModel.CellularTypeIconModel cellularTypeIconModel = (SignalIconModel.CellularTypeIconModel) signalIconModel2;
                    int signalDrawableState = cellularTypeIconModel.toSignalDrawableState();
                    VerboseMobileViewLogger verboseLogger = locationBasedMobileViewModelKairos.getVerboseLogger();
                    if (verboseLogger != null) {
                        verboseLogger.logBinderReceivedSignalCellularTypeIcon(viewGroup, locationBasedMobileViewModelKairos.getSubscriptionId(), cellularTypeIconModel, signalDrawableState, z);
                    }
                    imageView.setImageDrawable(signalDrawable);
                    signalDrawable.setLevel(signalDrawableState);
                    VerboseMobileViewLogger verboseLogger2 = locationBasedMobileViewModelKairos.getVerboseLogger();
                    if (verboseLogger2 != null) {
                        verboseLogger2.logBinderSignalIconResult(viewGroup, locationBasedMobileViewModelKairos.getSubscriptionId(), signalDrawable.unpackLevel(signalDrawable.getLevel()));
                    }
                } else if (signalIconModel2 instanceof SignalIconModel.Satellite) {
                    VerboseMobileViewLogger verboseLogger3 = locationBasedMobileViewModelKairos.getVerboseLogger();
                    if (verboseLogger3 != null) {
                        verboseLogger3.logBinderReceivedSignalSatelliteIcon(viewGroup, locationBasedMobileViewModelKairos.getSubscriptionId(), (SignalIconModel.Satellite) signalIconModel2);
                    }
                    IconViewBinder.INSTANCE.bind(((SignalIconModel.Satellite) signalIconModel2).getIcon(), imageView);
                }
                if (z) {
                    imageView.requestLayout();
                }
                break;
            default:
                LocationBasedMobileViewModelKairos locationBasedMobileViewModelKairos2 = this.f$0;
                ViewGroup viewGroup2 = this.f$1;
                FrameLayout frameLayout = (FrameLayout) this.f$3;
                ImageView imageView2 = this.f$2;
                Icon.Resource resource = (Icon.Resource) obj2;
                VerboseMobileViewLogger verboseLogger4 = locationBasedMobileViewModelKairos2.getVerboseLogger();
                if (verboseLogger4 != null) {
                    verboseLogger4.logBinderReceivedNetworkTypeIcon(viewGroup2, locationBasedMobileViewModelKairos2.getSubscriptionId(), resource);
                }
                if (resource != null) {
                    IconViewBinder.INSTANCE.bind(resource, imageView2);
                }
                int visibility = frameLayout.getVisibility();
                frameLayout.setVisibility(resource == null ? 8 : 0);
                if (visibility != frameLayout.getVisibility()) {
                    viewGroup2.requestLayout();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
