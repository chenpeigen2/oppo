package com.oplus.systemui.volume.utils.material;

import android.view.View;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.view.OplusVolumeDialogView$initODICaptionsH$1;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplus.systemui.volume.view.OplusVolumeSettingsButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class VolumeBgBlurHostKt {
    public static final OplusVolumeRow findTaggedVolumeRow(View view) {
        Object parent = view;
        while (true) {
            if (!(parent instanceof View)) {
                return null;
            }
            View view2 = (View) parent;
            Object tag = view2.getTag();
            OplusVolumeRow oplusVolumeRow = tag instanceof OplusVolumeRow ? (OplusVolumeRow) tag : null;
            if (oplusVolumeRow != null) {
                return oplusVolumeRow;
            }
            parent = view2.getParent();
        }
    }

    public static final List<View> panelCaptureHosts(VolumeBgBlurHost volumeBgBlurHost) {
        int size = visibleRows(volumeBgBlurHost).size();
        OplusVolumeDialogView$initODICaptionsH$1 oplusVolumeDialogView$initODICaptionsH$1 = (OplusVolumeDialogView$initODICaptionsH$1) volumeBgBlurHost;
        ArrayList arrayList = new ArrayList(oplusVolumeDialogView$initODICaptionsH$1.sideAccessoryHosts().size() + size + 1);
        Iterator<T> it = visibleRows(oplusVolumeDialogView$initODICaptionsH$1).iterator();
        while (it.hasNext()) {
            OplusVolumeSeekBar slider = ((OplusVolumeRow) it.next()).getSlider();
            if (slider != null) {
                arrayList.add(slider);
            }
        }
        arrayList.addAll(oplusVolumeDialogView$initODICaptionsH$1.sideAccessoryHosts());
        OplusVolumeSettingsButton oplusVolumeSettingsButton = oplusVolumeDialogView$initODICaptionsH$1.this$0.mSettingsButton;
        if (oplusVolumeSettingsButton != null) {
            arrayList.add(oplusVolumeSettingsButton);
        }
        return arrayList;
    }

    public static final List<View> sideUnionHosts(VolumeBgBlurHost volumeBgBlurHost) {
        OplusVolumeDialogView$initODICaptionsH$1 oplusVolumeDialogView$initODICaptionsH$1 = (OplusVolumeDialogView$initODICaptionsH$1) volumeBgBlurHost;
        ArrayList arrayList = new ArrayList(oplusVolumeDialogView$initODICaptionsH$1.sideAccessoryHosts().size() + oplusVolumeDialogView$initODICaptionsH$1.sideRows().size());
        Iterator it = oplusVolumeDialogView$initODICaptionsH$1.sideRows().iterator();
        while (it.hasNext()) {
            OplusVolumeSeekBar slider = ((OplusVolumeRow) it.next()).getSlider();
            if (slider != null) {
                arrayList.add(slider);
            }
        }
        arrayList.addAll(oplusVolumeDialogView$initODICaptionsH$1.sideAccessoryHosts());
        return arrayList;
    }

    public static final List<OplusVolumeRow> visibleRows(VolumeBgBlurHost volumeBgBlurHost) {
        OplusVolumeDialogView$initODICaptionsH$1 oplusVolumeDialogView$initODICaptionsH$1 = (OplusVolumeDialogView$initODICaptionsH$1) volumeBgBlurHost;
        if (!oplusVolumeDialogView$initODICaptionsH$1.isExpanded()) {
            return oplusVolumeDialogView$initODICaptionsH$1.sideRows();
        }
        List<OplusVolumeRow> listPanelRows = oplusVolumeDialogView$initODICaptionsH$1.panelRows();
        if (listPanelRows.isEmpty()) {
            listPanelRows = oplusVolumeDialogView$initODICaptionsH$1.sideRows();
        }
        return listPanelRows;
    }
}
