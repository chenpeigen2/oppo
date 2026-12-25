package com.oplus.systemui.volume.utils.material;

import android.view.ViewGroup;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.view.OplusVolumeDialogView$initODICaptionsH$1;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplus.systemui.volume.view.OplusVolumeSettingsButton;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumePlatformBlurHostHelper$sam$java_lang_Runnable$0 implements Runnable {
    public final /* synthetic */ int $r8$classId = 1;
    public /* synthetic */ Object function;

    public VolumePlatformBlurHostHelper$sam$java_lang_Runnable$0(Function0 function0) {
        this.function = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Function0) this.function).invoke();
                break;
            default:
                ViewGroup viewGroup = ((OplusVolumeDialogView$initODICaptionsH$1) ((VolumePlatformBlurHostHelper) this.function).host).this$0.mDialogView;
                if (viewGroup != null && viewGroup.isAttachedToWindow()) {
                    VolumePlatformBlurHostHelper volumePlatformBlurHostHelper = (VolumePlatformBlurHostHelper) this.function;
                    List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    List list = listCreateListBuilder;
                    Iterator it = ((OplusVolumeDialogView$initODICaptionsH$1) volumePlatformBlurHostHelper.host).volumeRows().iterator();
                    while (it.hasNext()) {
                        OplusVolumeSeekBar slider = ((OplusVolumeRow) it.next()).getSlider();
                        if (slider != null) {
                            list.add(slider);
                        }
                    }
                    listCreateListBuilder.addAll(((OplusVolumeDialogView$initODICaptionsH$1) volumePlatformBlurHostHelper.host).sideAccessoryHosts());
                    OplusVolumeSettingsButton oplusVolumeSettingsButton = ((OplusVolumeDialogView$initODICaptionsH$1) volumePlatformBlurHostHelper.host).this$0.mSettingsButton;
                    if (oplusVolumeSettingsButton != null) {
                        listCreateListBuilder.add(oplusVolumeSettingsButton);
                    }
                    VolumeBlurManager.refreshVolumePlatformMixColors(viewGroup, CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ VolumePlatformBlurHostHelper$sam$java_lang_Runnable$0() {
    }
}
