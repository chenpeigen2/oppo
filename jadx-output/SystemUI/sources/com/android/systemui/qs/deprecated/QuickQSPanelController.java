package com.android.systemui.qs.deprecated;

import android.content.res.Resources;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.util.leak.RotationUtils;
import com.oplus.systemui.qs.tileex.QSTileExImpl;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QuickQSPanelController extends QSPanelControllerBase {
    public QuickQSPanelController(QuickQSPanel quickQSPanel, QSHost qSHost, IQSCustomizerController iQSCustomizerController, MetricsLogger metricsLogger, UiEventLogger uiEventLogger, QSLogger qSLogger, DumpManager dumpManager, SplitShadeStateController splitShadeStateController, MediaCarouselInteractor mediaCarouselInteractor, QSTileExImpl qSTileExImpl, ConfigurationController configurationController) {
        super(quickQSPanel, qSHost, iQSCustomizerController, metricsLogger, uiEventLogger, qSLogger, dumpManager, splitShadeStateController, qSTileExImpl);
    }

    private void setMaxTiles(int i) {
        ((QuickQSPanel) this.mView).setMaxTiles(i);
        setTiles();
    }

    public int getNumQuickTiles() {
        return ((QuickQSPanel) this.mView).getNumQuickTiles();
    }

    public int getRotation() {
        return RotationUtils.getRotation(getContext());
    }

    @Override // com.android.systemui.qs.deprecated.QSPanelControllerBase
    public final void onConfigurationChanged() throws Resources.NotFoundException {
        int integer = getResources().getInteger(R.integer.quick_qs_panel_max_tiles);
        if (integer != ((QuickQSPanel) this.mView).getNumQuickTiles()) {
            setMaxTiles(integer);
        }
        ((QuickQSPanel) this.mView).updatePadding();
    }

    @Override // com.android.systemui.qs.deprecated.QSPanelControllerBase
    public final void setTiles() {
        ArrayList arrayList = new ArrayList();
        Iterator<QSTile> it = this.mHost.getTiles().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            if (arrayList.size() == ((QuickQSPanel) this.mView).getNumQuickTiles() + 2) {
                break;
            }
        }
        setTiles(arrayList, true);
    }
}
