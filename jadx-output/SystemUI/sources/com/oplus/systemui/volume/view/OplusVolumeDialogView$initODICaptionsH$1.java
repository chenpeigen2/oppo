package com.oplus.systemui.volume.view;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.volume.OplusCaptionsToggleImageButton;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.VolumeListAdapter;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurHost;
import com.oplus.systemui.volume.utils.material.VolumePlatformBlurSession;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeDialogView$initODICaptionsH$1 implements OplusCaptionsToggleImageButton.ConfirmedTapListener, VolumePlatformBlurSession.Host, OplusVolumeSeekBar.OnBottomDeformedListener, VolumeBgBlurHost {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusVolumeDialogView this$0;

    public /* synthetic */ OplusVolumeDialogView$initODICaptionsH$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.systemui.volume.utils.material.VolumeBgBlurHost
    public Context context() {
        return this.this$0.getContext();
    }

    @Override // com.oplus.systemui.volume.utils.material.VolumePlatformBlurSession.Host, com.oplus.systemui.volume.utils.material.VolumeBgBlurHost
    public View dialogView() {
        switch (this.$r8$classId) {
            case 1:
                return ((OplusVolumeDialogView$initODICaptionsH$1) this.this$0.volumeBgBlurHost).this$0.mDialogView;
            default:
                return this.this$0.mDialogView;
        }
    }

    @Override // com.oplus.systemui.volume.utils.material.VolumePlatformBlurSession.Host
    public void forEachBarBlurHost(Function1 function1) {
        this.this$0.blurHostHelper.forEachBarLikeHost(function1);
    }

    public boolean isExpanded() {
        return this.this$0.getVolumeInteractor().mExpanded;
    }

    @Override // com.oplus.systemui.volume.utils.material.VolumeBgBlurHost
    public List panelRows() {
        VolumeListAdapter volumeListAdapter = this.this$0.getVolumeListAdapter();
        ArrayList<OplusVolumeRow> panelShowList = volumeListAdapter != null ? volumeListAdapter.getPanelShowList() : null;
        return panelShowList == null ? CollectionsKt__CollectionsKt.emptyList() : panelShowList;
    }

    @Override // com.oplus.systemui.volume.utils.material.VolumeBgBlurHost
    public View settingsButton() {
        return this.this$0.mSettingsButton;
    }

    @Override // com.oplus.systemui.volume.utils.material.VolumeBgBlurHost
    public List sideAccessoryHosts() {
        OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
        return CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new OplusVolumeSideAccessoryButton[]{oplusVolumeDialogView.mMoreRowStreamLl, oplusVolumeDialogView.mAppVolumeAdjustFl, oplusVolumeDialogView.mODICaptionsView});
    }

    @Override // com.oplus.systemui.volume.utils.material.VolumeBgBlurHost
    public List sideRows() {
        VolumeListAdapter volumeListAdapter = this.this$0.getVolumeListAdapter();
        ArrayList<OplusVolumeRow> sideShowList = volumeListAdapter != null ? volumeListAdapter.getSideShowList() : null;
        return sideShowList == null ? CollectionsKt__CollectionsKt.emptyList() : sideShowList;
    }

    @Override // com.oplus.systemui.volume.utils.material.VolumeBgBlurHost
    public List volumeRows() {
        VolumeListAdapter volumeListAdapter = this.this$0.getVolumeListAdapter();
        ArrayList<OplusVolumeRow> volumeRowList = volumeListAdapter != null ? volumeListAdapter.getVolumeRowList() : null;
        return volumeRowList == null ? CollectionsKt__CollectionsKt.emptyList() : volumeRowList;
    }
}
